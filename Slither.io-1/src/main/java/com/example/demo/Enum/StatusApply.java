package com.example.demo.Enum;

public enum StatusApply {
    pending, accepted, rejected;

    @Override
    public String toString() {
        return this.name().toLowerCase();
    }
}
