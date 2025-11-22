package entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class Defect {
	// TODO
	 private int num;
	    private LocalDate dateGenerated;
	    private LocalTime startTime;
	    private LocalTime stopTime;
	    private int timeDifference;
	    private String detail;
	    private String injected;
	    private String removed;
	    private String category;
	    private String status;
	    private String fix;

	    public Defect(int num, LocalDate dateGenerated, LocalTime startTime, LocalTime stopTime, int timeDifference, String detail, String injected, String removed, String category, String status, String fix){
	        this.num = num;
	        this.dateGenerated = dateGenerated;
	        this.startTime = startTime;
	        this.stopTime = stopTime;
	        this.timeDifference = timeDifference;
	        this.detail = detail;
	        this.injected = injected;
	        this.removed = removed;
	        this.category = category;
	        this.status = status;
	        this.fix = fix;
	    }

	    public int getNum(){
	        return num;
	    }

	    public void setNum(int num){
	        this.num = num;
	    }

	    public LocalDate getDateGenerated(){
	        return dateGenerated;
	    }

	    public void setDateGenerated(LocalDate dateGenerated){
	        this.dateGenerated = dateGenerated;
	    }

	    public LocalTime getStartTime(){
	        return startTime;
	    }

	    public void setStartTime(LocalTime startTime){
	        this.startTime = startTime;
	    }

	    public LocalTime getStopTime(){
	        return stopTime;
	    }

	    public void setStopTime(LocalTime stopTime){
	        this.stopTime = stopTime;
	    }

	    public int getTimeDifference(){
	        return timeDifference;
	    }

	    public void setTimeDifference(LocalTime startTime, LocalTime stopTime){
	        long differenceOfTime = ChronoUnit.MINUTES.between(startTime, stopTime); 
	        this.timeDifference = (int)differenceOfTime;
	    }

	    public String getDetail(){
	        return detail;
	    }

	    public void setDetail(String detail){
	        this.detail = detail;
	    }

	    public String getRemoved(){
	        return removed;
	    }

	    public void setRemoved(String removed){
	        this.removed = removed;
	    }
	    public String getCategory(){
	        return category;
	    }

	    public void setCategory(String category){
	        this.category = category;
	    }

	    public String getStatus(){
	        return status;
	    }

	    public void setStatus(String status){
	        this.status = status;
	    }

	    public String getFix(){
	        return fix;
	    }

	    public void setFix(String fix){
	        this.fix = fix;
	    }

	    public void print(){
	        System.out.println("Num " + num + " dateGenerated: " + dateGenerated + " startTime: " + startTime + " stopTime: " + stopTime + " timeDifference: " + timeDifference + " detail: " + detail + " injected: " + injected + " removed: " + removed + " category: " + category + " status: " + status + " fix: " + fix);
	    }

	    //Customized toString method in order to form something what would be similar to a .csv without using the extension but still follows the pattern.
	    @Override
	    public String toString(){
	        return "Defect" + "," + num + "," + dateGenerated + "," + startTime + "," + stopTime + "," + timeDifference + "," + detail + "," + injected + "," + removed + "," + category + "," + status + "," + fix;
	    }
}
