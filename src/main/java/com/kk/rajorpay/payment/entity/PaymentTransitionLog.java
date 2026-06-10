package com.kk.rajorpay.payment.entity;

import com.kk.rajorpay.common.enums.PaymentActor;
import com.kk.rajorpay.common.enums.PaymentEvent;
import com.kk.rajorpay.common.enums.PaymentStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "payment_transition_log")
public class PaymentTransitionLog {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "payment_id", nullable = false)
    private Payment payment;

    @Enumerated(EnumType.STRING)
    @Column(name = "from_status", length = 30)
    private PaymentStatus fromStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "event", length = 30, nullable = false)
    private PaymentEvent event;

    @Column(name = "to_status", length = 30)
    private PaymentStatus toStatus;

    @Column(name = "actor", length = 100)
    @Enumerated(EnumType.STRING)
    private PaymentActor actor; // Could be user ID, system, etc.

    @Column(name = "occurred_at", nullable = false)
    private LocalDateTime occuredAt;
}
