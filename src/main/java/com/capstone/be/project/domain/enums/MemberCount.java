package com.capstone.be.project.domain.enums;

public record MemberCount (

        long max,
        long current

){
    public static MemberCount of(long max, long current) {
        return new MemberCount(max, current);
    }
}
