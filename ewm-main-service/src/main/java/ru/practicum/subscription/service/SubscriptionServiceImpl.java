package ru.practicum.subscription.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.practicum.subscription.repository.SubscriptionRepository;
import ru.practicum.user.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import ru.practicum.exception.ConflictException;
import ru.practicum.exception.NotFoundException;
import ru.practicum.subscription.model.Subscription;
import ru.practicum.user.model.User;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public void subscribe(Long subscriberId, Long targetId) {
        User subscriber = getUserOrThrow(subscriberId);
        User target = getUserOrThrow(targetId);

        if (subscriberId.equals(targetId)) {
            throw new ConflictException("Нельзя подписаться на самого себя");
        }

        if (subscriptionRepository.existsBySubscriber_IdAndTarget_Id(subscriberId, targetId)) {
            throw new ConflictException("Такая подписка уже существует");
        }

        Subscription subscription = Subscription.builder()
                .subscriber(subscriber)
                .target(target)
                .build();

        try {
            subscriptionRepository.saveAndFlush(subscription);
        } catch (DataIntegrityViolationException e) {
            throw new ConflictException("Такая подписка уже существует");
        }
    }

    @Override
    @Transactional
    public void unsubscribe(Long subscriberId, Long targetId) {
        getUserOrThrow(subscriberId);
        getUserOrThrow(targetId);

        Subscription subscription = subscriptionRepository
                .findBySubscriber_IdAndTarget_Id(subscriberId, targetId)
                .orElseThrow(() -> new NotFoundException("Subscription not found"));

        subscriptionRepository.delete(subscription);
    }

    @Override
    public long getSubscriptionsCount(Long userId) {
        getUserOrThrow(userId);
        return subscriptionRepository.countBySubscriber_Id(userId);
    }

    @Override
    public long getSubscribersCount(Long userId) {
        getUserOrThrow(userId);
        return subscriptionRepository.countByTarget_Id(userId);
    }

    private User getUserOrThrow(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(
                        "Пользователь с id=" + userId + " не найден"));
    }
}
