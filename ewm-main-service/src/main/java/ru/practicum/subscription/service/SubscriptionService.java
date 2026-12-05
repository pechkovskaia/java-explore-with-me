package ru.practicum.subscription.service;

public interface SubscriptionService {

    void subscribe(Long subscribeId, Long targetId);

    void unsubscribe(Long subscriberId, Long targetId);

    long getSubscriptionsCount(Long userId);

    long getSubscribersCount(Long userId);

}
