package com.manam.leave_management.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.manam.leave_management.beans.TblRequestLeaveBean;
import com.manam.leave_management.entity.TblBalanceLogs;
import com.manam.leave_management.entity.TblBalances;
import com.manam.leave_management.entity.TblLeaveType;
import com.manam.leave_management.entity.TblRequest;
import com.manam.leave_management.entity.TblUser;
import com.manam.leave_management.enums.BalanceType;
import com.manam.leave_management.enums.Decision;
import com.manam.leave_management.repository.TblBalanceLogsRepository;
import com.manam.leave_management.repository.TblLeaveBalanceRepository;
import com.manam.leave_management.repository.TblLeaveTypeRepository;
import com.manam.leave_management.repository.TblRequestLeaveRepository;
import com.manam.leave_management.repository.TblUserRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class TblLeaveRequestService {

	@Autowired
	TblRequestLeaveRepository requestLeaveRepository;

	@Autowired
	TblLeaveBalanceRepository tblLeaveBalanceRepository;

	@Autowired
	TblUserRepository userRepo;

	@Autowired
	TblLeaveTypeRepository leaveTypeRepo;

	@Autowired
	TblBalanceLogsRepository tblBalanceLogRepository;

	public TblRequestLeaveBean applyLeave(TblRequestLeaveBean requestBean) {
		// 1. Fetch the user
		TblUser user = userRepo.findById(requestBean.getUserId())
				.orElseThrow(() -> new EntityNotFoundException("User not found"));

		// 2. Fetch leave type
		TblLeaveType leaveType = leaveTypeRepo.findByName(requestBean.getType().name())
				.orElseThrow(() -> new EntityNotFoundException("Leave type not found"));

		// 3. Calculate days
		int daysRequested = calculateDays(requestBean.getFromDate(), requestBean.getToDate());

		// 4. Fetch existing balance
		TblBalances existingBalance = tblLeaveBalanceRepository.findByUserIdAndLeaveTypeId(user.getId(),
				leaveType.getId());

		if (existingBalance == null) {
			throw new IllegalArgumentException("No balance record found for this leave type.");
		}

		if (daysRequested > existingBalance.getPending()) {
			throw new IllegalArgumentException("Insufficient leave balance.");
		}

		// 5. Create the leave request
		TblRequest tblRequest = new TblRequest();
		tblRequest.setUser(user);
		tblRequest.setType(requestBean.getType());
		tblRequest.setReason(requestBean.getReason());
		tblRequest.setFromDate(requestBean.getFromDate());
		tblRequest.setToDate(requestBean.getToDate());
		tblRequest.setAttachment(""); // or from requestBean
		tblRequest.setDecision(Decision.PENDING);
		tblRequest.setDecidedBy(null); // will be set later
		tblRequest.setLastUpdatedOn(new Date());

		// 6. Save request first to get generated ID
		TblRequest savedRequest = requestLeaveRepository.save(tblRequest);
		requestBean.setDecision(Decision.PENDING);
		// 7. Update the balance (mark pending days)
		int previousPending = existingBalance.getPending();
		existingBalance.setPending(previousPending + daysRequested);
		existingBalance.setLastUpdatedOn(new Date());
		existingBalance.setRequest(savedRequest); // optional: link balance with this request
		tblLeaveBalanceRepository.save(existingBalance);

		// 8. Create a balance log entry
//		TblBalanceLogs log = new TblBalanceLogs();
//		BalanceType balanceType = BalanceType.valueOf(requestBean.getType().name());
//		log.setType(balanceType);
//		log.setUser(user);
//		log.setTblLeaveType(leaveType);
//		log.setAllocatedBalance(existingBalance.getAllocatedBalance());
//		log.setUsedBalance(existingBalance.getUsed());
//		log.setCarriedOver(0); // Not applicable here
//		log.setDoneBy(user.getId()); // Or admin/system ID if it's not self-requested
//		log.setCreatedOn(new Date());
//		log.setLastUpdatedOn(new Date());

//		tblBalanceLogRepository.save(log);
		// 9. Return result
		requestBean.setId(savedRequest.getId());
		return requestBean;
	}

	private int calculateDays(Date from, Date to) {
		long diffInMillies = to.getTime() - from.getTime();
		return (int) (diffInMillies / (1000 * 60 * 60 * 24)) + 1;
	}

	public TblRequestLeaveBean decideLeaveRequest2(TblRequestLeaveBean requestBean, String loginId) throws Exception {
		// Validate inputs

		// 1. Fetch leave request
		TblRequest request = requestLeaveRepository.findById(requestBean.getId()).orElseThrow(
				() -> new EntityNotFoundException("Leave request with ID " + requestBean.getId() + " not found."));

		// 2. Check if already processed (Extra Check )
		if (!request.getDecision().equals(Decision.PENDING)) {

			throw new IllegalStateException("Leave request has already been processed.");
		}

		// 3. Fetch user and leave type
		TblUser user = request.getUser();
		if (user == null) {
			throw new EntityNotFoundException("User for the leave request not found.");
		}

		TblLeaveType leaveType = leaveTypeRepo.findByName(request.getType().name())
				.orElseThrow(() -> new EntityNotFoundException("Leave type not found."));

		TblBalances balance = tblLeaveBalanceRepository.findByUserIdAndLeaveTypeId(user.getId(), leaveType.getId());
		if (balance == null) {
			throw new EntityNotFoundException("Leave balance not found for user.");
		}

		// Check Decision
		if (requestBean.getDecision() == Decision.APPROVED) {

			// 4. Calculate number of days
			int days = calculateDays(request.getFromDate(), request.getToDate());

			// check if user have enogh balance or not
			if (days > balance.getPending()) {
				throw new Exception("Does not have sufficent balance.");
			}

			// UPDATE bALANCE
			balance.setUsed(balance.getUsed() + days);// leave used now
			balance.setPending(balance.getPending() - days);
			
			balance.setLastUpdatedOn(new Date());
			
			tblLeaveBalanceRepository.save(balance);
			
			
			// 8. Create balance log ()
			TblBalanceLogs log = new TblBalanceLogs();
			log.setType(BalanceType.valueOf(request.getType().name()));
			log.setUser(user);
			log.setTblLeaveType(leaveType);
			log.setAllocatedBalance(balance.getAllocatedBalance());
			log.setUsedBalance(balance.getUsed());
			log.setCarriedOver(0);
			log.setDoneBy(requestBean.getDecidedBy());
			log.setCreatedOn(new Date());
			log.setLastUpdatedOn(new Date());

			tblBalanceLogRepository.save(log);

		}

		// set status
		request.setDecision(requestBean.getDecision());

		// set decision by
		
		// Fetch the user (for decidedBy) using loginId
		TblUser decidedByUser = userRepo.findByLoginId(loginId);

		// Set the decidedBy ID
		request.setDecidedBy(decidedByUser.getId());

		
		// set decision by
//		TblUser decidedByUser = userRepo.findById(requestBean.getDecidedBy())
//		        .orElseThrow(() -> new EntityNotFoundException("DecidedBy user not found with ID: " + requestBean.getDecidedBy()));
//		request.setDecidedBy(decidedByUser.getName());
//

	//  setDecidedBy(requestBean.getDecidedBy());

		// reason

		request.setReason(requestBean.getReason());

		// 7. Save changes
		requestLeaveRepository.save(request);
		

	

		// 9. Prepare and return response
		TblRequestLeaveBean responseBean = new TblRequestLeaveBean();
		responseBean.setId(request.getId());
		responseBean.setUserId(user.getId());
		responseBean.setType(request.getType());
		responseBean.setFromDate(request.getFromDate());
		responseBean.setToDate(request.getToDate());
		responseBean.setReason(request.getReason());
		responseBean.setDecision(request.getDecision());
		responseBean.setDecidedBy(request.getDecidedBy());

		return responseBean;

	}

	public void softDeleteRequest(TblRequestLeaveBean payload) {
		Long id = payload.getId();
		Optional<TblRequest> optionalRequest = requestLeaveRepository.findById(id);

		if (!optionalRequest.isPresent()) {
			throw new EntityNotFoundException("Leave request not found with id: " + id);
		}

		TblRequest request = optionalRequest.get();
		
		if (!Decision.PENDING.equals(request.getDecision())) {
			 throw new IllegalStateException("Only PENDING leave  request can be deleted ");
		
		 }
		request.setDeleted(true);
		request.setLastUpdatedOn(new Date());
		// Save the updated entity
		requestLeaveRepository.save(request);
	}

	public TblRequestLeaveBean updateLeave(TblRequestLeaveBean requestBean) {
		// 1. Fetch the existing leave request
		TblRequest existingRequest = requestLeaveRepository.findById(requestBean.getId())
				.orElseThrow(() -> new EntityNotFoundException("Leave request not found"));

		// 2. Allow update only if decision is still pending
		if (!Decision.PENDING.equals(existingRequest.getDecision())) {
			throw new IllegalStateException("Cannot update a leave request that is already processed.");
		}

		// 3. Fetch the user
		TblUser user = userRepo.findById(requestBean.getUserId())
				.orElseThrow(() -> new EntityNotFoundException("User not found"));

		// 4. Fetch leave type
		TblLeaveType leaveType = leaveTypeRepo.findByName(requestBean.getType().name())
				.orElseThrow(() -> new EntityNotFoundException("Leave type not found"));

		// 5. Recalculate days
		int newDaysRequested = calculateDays(requestBean.getFromDate(), requestBean.getToDate());
		int oldDaysRequested = calculateDays(existingRequest.getFromDate(), existingRequest.getToDate());

		// 6. Fetch existing balance
		TblBalances existingBalance = tblLeaveBalanceRepository.findByUserIdAndLeaveTypeId(user.getId(),
				leaveType.getId());

		if (existingBalance == null) {
			throw new IllegalArgumentException("No balance record found for this leave type.");
		}

//		    // 7. Recalculate available balance by restoring old pending days
//		    int available = existingBalance.getAllocatedBalance() - existingBalance.getUsed()
//		            - (existingBalance.getPending() - oldDaysRequested);

		if (existingBalance.getPending() < newDaysRequested) {
			throw new IllegalArgumentException("Insufficient leave balance for update.");
		}

		// 8. Update request fields
		existingRequest.setFromDate(requestBean.getFromDate());
		existingRequest.setToDate(requestBean.getToDate());
		existingRequest.setReason(requestBean.getReason());
		existingRequest.setType(requestBean.getType());
		existingRequest.setLastUpdatedOn(new Date());

		TblRequest updatedRequest = requestLeaveRepository.save(existingRequest);

		// 9. Update balance: remove old pending, add new
		existingBalance.setPending(existingBalance.getPending() - oldDaysRequested + newDaysRequested);
		existingBalance.setLastUpdatedOn(new Date());
		tblLeaveBalanceRepository.save(existingBalance);

		// 10. Create a log (optional for updates)
//		    TblBalanceLogs log = new TblBalanceLogs();
//		    log.setType(BalanceType.valueOf(requestBean.getType().name()));
//		    log.setUser(user);
//		    log.setTblLeaveType(leaveType);
//		    log.setAllocatedBalance(existingBalance.getAllocatedBalance());
//		    log.setUsedBalance(existingBalance.getUsed());
//		    log.setCarriedOver(0);
//		    log.setDoneBy(user.getId());
//		    log.setCreatedOn(new Date());
//		    log.setLastUpdatedOn(new Date());

//		    tblBalanceLogRepository.save(log);

		// 11. Return updated requestBean
		requestBean.setDecision(updatedRequest.getDecision());
		requestBean.setId(updatedRequest.getId());

		return requestBean;

	}

	public List<TblRequestLeaveBean> getAllLeaveRequest() {
		
		List<TblRequestLeaveBean> list = new ArrayList<TblRequestLeaveBean>();
		List<TblRequest> requestLeave  =requestLeaveRepository.findAll();
		for(TblRequest request :requestLeave ) {
			
			TblRequestLeaveBean bean= new TblRequestLeaveBean();
			bean.setUserId(request.getUser().getId());
			bean.setType(request.getType());
			bean.setReason(request.getReason());
			bean.setDecision(request.getDecision());
			bean.setFromDate(request.getFromDate());
			bean.setToDate(request.getToDate());
			bean.setDecidedBy(request.getDecidedBy());
			bean.setId(request.getId());
			
			  // Calculate duration in days
		    long diffInMillies = request.getToDate().getTime() - request.getFromDate().getTime();
		    int duration = (int) (diffInMillies / (1000 * 60 * 60 * 24)) + 1;
		    bean.setDuration(duration);
			
			list.add(bean);
			
		}
		
		return list;
	}

}

//	public TblRequestLeaveBean decideLeaveRequest(Long requestId, Decision decision, Long decidedById) {
//		// Validate inputs
//		if (requestId == null || decision == null || decidedById == null) {
//			throw new IllegalArgumentException("Request ID, Decision, and Decided By ID must not be null.");
//		}
//
//		// 1. Fetch leave request
//		TblRequest request = requestLeaveRepository.findById(requestId)
//				.orElseThrow(() -> new EntityNotFoundException("Leave request with ID " + requestId + " not found."));
//
//		// 2. Check if already processed
//		if (!request.getDecision().equals(Decision.PENDING)) {
//			throw new IllegalStateException("Leave request has already been processed.");
//		}
//
//		// 3. Fetch user and leave type
//		TblUser user = request.getUser();
//		if (user == null) {
//			throw new EntityNotFoundException("User for the leave request not found.");
//		}
//
//		TblLeaveType leaveType = leaveTypeRepo.findByName(request.getType().name())
//				.orElseThrow(() -> new EntityNotFoundException("Leave type not found."));
//
//		TblBalances balance = tblLeaveBalanceRepository.findByUserIdAndLeaveTypeId(user.getId(), leaveType.getId());
//		if (balance == null) {
//			throw new EntityNotFoundException("Leave balance not found for user.");
//		}
//
//		// 4. Calculate number of days
//		int days = calculateDays(request.getFromDate(), request.getToDate());
//
//		// 5. Update balance
//		if (decision == Decision.APPROVED) {
//			balance.setUsed(balance.getUsed() + days);
//		}
//		// In both APPROVED and REJECTED, reduce pending
//		balance.setPending(Math.max(0, balance.getPending() - days)); // Safe guard
//		balance.setLastUpdatedOn(new Date());
//
//		// 6. Update request
//		TblUser decider = userRepo.findById(decidedById)
//				.orElseThrow(() -> new EntityNotFoundException("Decider not found."));
//
//		request.setDecision(decision);
//		request.setDecidedBy(decider.getId());
//		request.setLastUpdatedOn(new Date());
//
//		// 7. Save changes
//		requestLeaveRepository.save(request);
//		tblLeaveBalanceRepository.save(balance);
//
//		// 8. Create balance log
//		TblBalanceLogs log = new TblBalanceLogs();
//		log.setType(BalanceType.valueOf(request.getType().name()));
//		log.setUser(user);
//		log.setTblLeaveType(leaveType);
//		log.setAllocatedBalance(balance.getAllocatedBalance());
//		log.setUsedBalance(balance.getUsed());
//		log.setCarriedOver(0);
//		log.setDoneBy(decidedById);
//		log.setCreatedOn(new Date());
//		log.setLastUpdatedOn(new Date());
//
//		tblBalanceLogRepository.save(log);
//
//		// 9. Prepare and return response
//		TblRequestLeaveBean responseBean = new TblRequestLeaveBean();
//		responseBean.setId(request.getId());
//		responseBean.setUserId(user.getId());
//		responseBean.setType(request.getType());
//		responseBean.setFromDate(request.getFromDate());
//		responseBean.setToDate(request.getToDate());
//		responseBean.setReason(request.getReason());
//		responseBean.setDecision(request.getDecision());
//
//		return responseBean;
//
//	}
