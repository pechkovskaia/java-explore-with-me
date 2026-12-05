package ru.practicum.subscription.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.practicum.subscription.service.SubscriptionService;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping("/{userId}/subscriptions/{targetId}")
    @ResponseStatus(HttpStatus.CREATED)
    public void subscribe(@PathVariable Long userId,
                          @PathVariable Long targetId) {
        subscriptionService.subscribe(userId, targetId);
    }

    @DeleteMapping("/{userId}/subscriptions/{targetId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unsubscribe(@PathVariable Long userId,
                            @PathVariable Long targetId) {
        subscriptionService.unsubscribe(userId, targetId);
    }

    @GetMapping("/{userId}/subscriptions/count")
    public long getSubscriptionsCount(@PathVariable Long userId) {
        return subscriptionService.getSubscriptionsCount(userId);
    }

    @GetMapping("/{userId}/subscribers/count")
    public long getSubscribersCount(@PathVariable Long userId) {
        return subscriptionService.getSubscribersCount(userId);
    }
}
