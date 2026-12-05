package ru.practicum.subscription.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.practicum.subscription.model.Subscription;

import java.util.Optional;


public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    boolean existsBySubscriber_IdAndTarget_Id(Long subscriberId, long targetId);

    Optional<Subscription> findBySubscriber_IdAndTarget_Id(Long subscriberId, long targetId);

    long countBySubscriber_Id(Long subscriberId);

    long countByTarget_Id(Long targetId);
    }

