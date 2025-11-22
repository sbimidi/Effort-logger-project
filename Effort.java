package entity;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.time.LocalDate;

//Simulates the effort class for the purposes of this prototype with possible tweaks later on. This is to validate the idea of bheing able to encrypt Effort objects and store comma delimited data that isnt necessarily classified as a csv.
public class Effort {
	// TODO
			 	private int num;
			    private LocalDate dateGenerated;
			    private LocalTime startTime;
			    private LocalTime stopTime;
			    private int timeDifference;
			    private String lifeCycleStep;
			    private String effortCategory;
			    private String deliverableInterruption;
 

			    public Effort(int num, LocalDate dateGenerated, LocalTime startTime, LocalTime stopTime, int timeDifference, String lifeCycleStep, String effortCategory, String deliverableInterruption){
			        this.num = num;
			        this.dateGenerated = dateGenerated;
			        this.startTime = startTime;
			        this.stopTime = stopTime;
			        this.timeDifference = timeDifference;
			        this.lifeCycleStep = lifeCycleStep;
			        this.effortCategory = effortCategory;
			        this.deliverableInterruption = deliverableInterruption;
		 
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

			    public String getLifeCycleStep(){
			        return lifeCycleStep;
			    }

			    public void setLifeCycleStep(String lifeCycleStep){
			        this.lifeCycleStep = lifeCycleStep;
			    }

			    public String getEffortCategory(){
			        return effortCategory;
			    }

			    public void setEffortCategory(String effortCategory){
			        this.effortCategory = effortCategory;
			    }
			    public String getDeliverableInterruption(){
			        return deliverableInterruption;
			    }

			    public void setDeliverableInterruption(String deliverableInterruption){
			        this.deliverableInterruption = deliverableInterruption;
			    }

			   

			    public void print(){
			        System.out.println("Num " + num + " dateGenerated: " + dateGenerated + " startTime: " + startTime + " stopTime: " + stopTime + " timeDifference: " + timeDifference + " lifeCycleStep: " + lifeCycleStep + " effortCategory: " + effortCategory + " deliverableInterruption: " + deliverableInterruption );
			    }

			    //Customized toString method in order to form something what would be similar to a .csv without using the extension but still follows the pattern.
			    @Override
			    public String toString(){
			        return "Defect" + "," + num + "," + dateGenerated + "," + startTime + "," + stopTime + "," + timeDifference  + "," + lifeCycleStep + "," + effortCategory + "," + deliverableInterruption;
			    }

    
}