package com.basespringboot.service;

import com.basespringboot.dto.WorkoutRequest;
import com.basespringboot.dto.WorkoutResponse;
import com.basespringboot.entity.User;
import com.basespringboot.entity.Workout;
import com.basespringboot.repository.UserRepository;
import com.basespringboot.repository.WorkoutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WorkoutService {

    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;

    @Transactional
    public WorkoutResponse create(WorkoutRequest request) {
        User user = getUserOrThrow(request.userId());
        Workout workout = new Workout();
        applyRequest(workout, request, user);
        return toResponse(workoutRepository.save(workout));
    }

    public List<WorkoutResponse> findAll() {
        return workoutRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public List<WorkoutResponse> findByUserId(Long userId) {
        getUserOrThrow(userId);
        return workoutRepository.findByUserId(userId).stream()
                .map(this::toResponse)
                .toList();
    }

    public WorkoutResponse findById(Long id) {
        return toResponse(getWorkoutOrThrow(id));
    }

    @Transactional
    public WorkoutResponse update(Long id, WorkoutRequest request) {
        Workout workout = getWorkoutOrThrow(id);
        User user = getUserOrThrow(request.userId());
        applyRequest(workout, request, user);
        return toResponse(workoutRepository.save(workout));
    }

    @Transactional
    public void delete(Long id) {
        workoutRepository.delete(getWorkoutOrThrow(id));
    }

    private void applyRequest(Workout workout, WorkoutRequest request, User user) {
        workout.setType(request.type());
        workout.setDate(request.date());
        workout.setDurationMinutes(request.durationMinutes());
        workout.setUser(user);
    }

    private Workout getWorkoutOrThrow(Long id) {
        return workoutRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Workout " + id + " not found"));
    }

    private User getUserOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User " + id + " not found"));
    }

    private WorkoutResponse toResponse(Workout workout) {
        return new WorkoutResponse(
                workout.getId(),
                workout.getType(),
                workout.getDate(),
                workout.getDurationMinutes(),
                workout.getUser().getId()
        );
    }
}
