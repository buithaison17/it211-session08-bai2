package com.example.bai2.aspect;

import com.example.bai2.model.dto.request.TicketDTO;
import com.example.bai2.model.entity.ErrorLog;
import com.example.bai2.model.entity.Ticket;
import com.example.bai2.repository.ErrorLogRepository;
import com.example.bai2.service.TicketService;
import lombok.AllArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Aspect
@AllArgsConstructor
public class TicketAspect {
    private final TicketService ticketService;
    private ErrorLogRepository errorLogRepository;

    @AfterThrowing("execution(* com.example.bai2.service.*.*(..))")
    public void logging(JoinPoint joinPoint) {
        ErrorLog errorLog = ErrorLog.builder()
                .timestamp(LocalDateTime.now())
                .methodName(joinPoint.getSignature().toLongString())
                .exceptionMessage(joinPoint.getSignature().toLongString())
                .build();
        errorLogRepository.save(errorLog);
    }

    @Before("execution(* com.example.bai2.service.TicketService.cancelTicket(..))")
    public void beforeCancelTicket(JoinPoint joinPoint) {
        Long id = (Long) joinPoint.getArgs()[0];
        Ticket ticket = ticketService.findById(id);
        // Lây thời gian bay trừ thời gian hiện tại nhỏ hơn 24 mới được huỷ vé
        LocalDateTime departureTime = ticket.getFlight().getDepartureTime();
        LocalDateTime now = LocalDateTime.now();
        if (departureTime.isBefore(now.minusHours(24))) {
            throw new RuntimeException("Không thể huỷ vé trước 24 giờ");
        }
    }

    @Around("execution(* com.example.bai2.service.TicketService.bookTicket(..))")
    public Object handleArguments(ProceedingJoinPoint joinPoint) {
        // Chuẩn hoá dữ liệu đầu vào
        TicketDTO ticketDTO = (TicketDTO) joinPoint.getArgs()[0];
        ticketDTO.setPassengerName(ticketDTO.getPassengerName().trim().toLowerCase());
        Object[] objects = new Object[]{ticketDTO};
        try {
            joinPoint.proceed(objects);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return joinPoint;
    }
}
