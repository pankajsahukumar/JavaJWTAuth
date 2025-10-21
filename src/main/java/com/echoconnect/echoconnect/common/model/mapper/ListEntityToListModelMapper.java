package com.echoconnect.echoconnect.common.model.mapper;


import java.util.List;
import java.util.stream.Collectors;

public interface ListEntityToListModelMapper {
    static <T, S> List<S> toModelList(List<T> modelEntities,  java.util.function.Function<? super T, ? extends S> mapper) {

        if (modelEntities == null) {
            return null;
        }

        return modelEntities.stream()
                .map(mapper)
                .collect(Collectors.toList());

    }
}
