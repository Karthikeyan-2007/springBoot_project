package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Module {

    @Id
    private Long moduleId;
    private String moduleName;

    public Module(){
        //
    }

    public void setModuleId(Long moduleId){
        this.moduleId=moduleId;
    }
    public Long getModuleId(){
        return moduleId;
    }
    
    public void setModuleName(String moduleName){
        this.moduleName=moduleName;
    }
    public String getModulename(){
        return moduleName;
    }
    



}
