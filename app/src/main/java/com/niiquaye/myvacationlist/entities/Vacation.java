package com.niiquaye.myvacationlist.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(tableName = "vacations")
public class Vacation {

    @PrimaryKey(autoGenerate = true)
    private int vacationID;
    private String vacationTitle;
    private String lodging;
    private String vacationStartDate;
    private String vacationEndDate;
    private String vacationDescription;

    public Vacation(int vacationID, String vacationTitle, String lodging, String vacationStartDate,
                    String vacationEndDate, String vacationDescription) {
        this.vacationID = vacationID;
        this.vacationTitle = vacationTitle;
        this.lodging = lodging;
        this.vacationStartDate = vacationStartDate;
        this.vacationEndDate = vacationEndDate;
        this.vacationDescription = vacationDescription;
    }

    public int getVacationID() {
        return vacationID;
    }

    public void setVacationID(int vacationID) {
        this.vacationID = vacationID;
    }


    public String getVacationTitle() {
        return vacationTitle;
    }

    public void setVacationTitle(String vacationTitle) {
        this.vacationTitle = vacationTitle;
    }

    public String getLodging() {
        return lodging;
    }

    public void setLodging(String lodging) {
        this.lodging = lodging;
    }

    public String getVacationStartDate() {
        return vacationStartDate;
    }

    public void setVacationStartDate(String vacationStartDate) {
        this.vacationStartDate = vacationStartDate;
    }

    public String getVacationEndDate() {
        return vacationEndDate;
    }

    public void setVacationEndDate(String vacationEndDate) {
        this.vacationEndDate = vacationEndDate;
    }

    public String getVacationDescription() {
        return vacationDescription;
    }

    public void setVacationDescription(String vacationDescription) {
        this.vacationDescription = vacationDescription;
    }

    public String toString(){
        return vacationTitle;
    }

}
