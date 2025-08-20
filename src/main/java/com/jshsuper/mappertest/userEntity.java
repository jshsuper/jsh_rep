package com.jshsuper.mappertest;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class userEntity {
    private final Long id;
    private final String name;

    @Override
    public String toString(){
        return "userEntity id="+id+" name="+name;
    }
}
