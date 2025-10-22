package sis.admin.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sis.admin.Entity.Time;
import sis.admin.Repository.TimeRepo;

import java.util.List;

@Service
public class TimeService {

    @Autowired
    private TimeRepo timeRepo;

    public Time saveTimeDetails(Time time)
    {
        return timeRepo.save(time);
    }

    public List<Time> getAllTimeDetails()
    {
        return timeRepo.findAll();
    }

    public Time getTimeDetailsById(int id)
    {
        return timeRepo.findById(id).orElse(null);
    }

    public Time updateTimeDetails(Time time)
    {
        Time updateTime = timeRepo.findById(time.getId()).orElse(null);
        if(updateTime != null)
        {
            updateTime.setClassStart(time.getClassStart());
            updateTime.setClassEnd(time.getClassEnd());
            updateTime.setTimeInfo(time.getTimeInfo());

            timeRepo.save(updateTime);
            return updateTime;
        }

        return null;
    }

    public String deleteClassTimeDetails(int id)
    {
        timeRepo.deleteById(id);
        return "deleted!" + id;
    }

    public List<String> getTimeInfo() {
        return timeRepo.findTimeInfo();
    }
}
