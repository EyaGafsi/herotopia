package org.example.herotopia.service;

import org.example.herotopia.entity.Activity;

import java.util.List;

public interface ActivityService {

     Activity createActivity(Activity activity);
     List<Activity> getAllActivities();
     Activity getActivityById(Long id) ;
     Activity updateActivity(Long id, Activity newActivity) ;
     void deleteActivity(Long id);
}
