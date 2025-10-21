package com.echoconnect.echoconnect.common.util;


import org.mapstruct.factory.Mappers;

public class MapperFactory {
    private MapperFactory() {}

    public static <T> T get(Class<T> mapperClass) {
        return Mappers.getMapper(mapperClass);
    }
}
