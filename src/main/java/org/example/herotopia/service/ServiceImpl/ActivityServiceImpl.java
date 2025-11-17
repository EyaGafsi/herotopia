package org.example.herotopia.service.ServiceImpl;

import org.example.herotopia.entity.Activity;
import org.example.herotopia.repository.ActivityRepository;
import org.example.herotopia.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ActivityServiceImpl implements ActivityService {

@Autowired
    private  ActivityRepository activityRepository;


    public Activity createActivity(Activity activity) {
        return activityRepository.save(activity);
    }

    public List<Activity> getAllActivities() {
        return activityRepository.findAll();
    }

    public Activity getActivityById(Long id) {
        return activityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Activity not found with id: " + id));
    }

    public Activity updateActivity(Long id, Activity newActivity) {
        Activity existing = getActivityById(id);

        existing.setTitle(newActivity.getTitle());
        existing.setStartDate(newActivity.getStartDate());
        existing.setType(newActivity.getType());
        existing.setLocation(newActivity.getLocation());
        existing.setDescription(newActivity.getDescription());

        return activityRepository.save(existing);
    }

    public void deleteActivity(Long id) {
        activityRepository.deleteById(id);
    }
}
