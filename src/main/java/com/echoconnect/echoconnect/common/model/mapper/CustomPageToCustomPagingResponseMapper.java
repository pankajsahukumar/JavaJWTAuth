package com.echoconnect.echoconnect.common.model.mapper;

import com.echoconnect.echoconnect.common.model.CustomPage;
import com.echoconnect.echoconnect.common.model.dto.response.CustomPagingResponse;

import java.util.List;
import java.util.stream.Collectors;

import java.util.Objects;

/**
 * Generic mapper to convert CustomPage<T> to CustomPagingResponse<S>
 */
public interface CustomPageToCustomPagingResponseMapper {

    /**
     * Converts a CustomPage<T> object to CustomPagingResponse<S> using a provided mapper function.
     *
     * @param <T>          Source type
     * @param <S>          Target type
     * @param sourcePage   The CustomPage<T> object
     * @param mapper       Function to convert T -> S
     * @return CustomPagingResponse<S>
     */
    static <T, S> CustomPagingResponse<S> toPagingResponse(
            CustomPage<T> sourcePage,
            java.util.function.Function<? super T, ? extends S> mapper
    ) {
        if (sourcePage == null) {
            return null;
        }

        List<S> content = null;
        if (Objects.nonNull(sourcePage.getContent())) {
            content = sourcePage.getContent()
                    .stream()
                    .map(mapper)
                    .collect(Collectors.toList());
        }

        return CustomPagingResponse.<S>builder()
                .content(content)
                .totalElementCount(sourcePage.getTotalElementCount())
                .totalPageCount(sourcePage.getTotalPageCount())
                .pageNumber(sourcePage.getPageNumber())
                .pageSize(sourcePage.getPageSize())
                .build();
    }

}