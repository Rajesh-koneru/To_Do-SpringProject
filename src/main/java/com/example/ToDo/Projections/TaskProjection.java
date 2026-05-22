package com.example.ToDo.Projections;

import javax.xml.crypto.Data;
import java.util.Date;

public interface TaskProjection {
    Integer getId();
    String getTitle();
    String getDescription();
    String getStatus();
    Date getCreatedAt();


}
