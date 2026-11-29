package com.parkinglot.model;

import com.parkinglot.enums.GateType;

public class Gate {
    public String id;
    public GateType type;

    public Gate(String id, GateType type) {
        this.id = id;
        this.type = type;
    }
}
