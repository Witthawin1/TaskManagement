package org.example.taskmanagement.utils;

import java.util.List;

public class ListMapper {
    private static final ListMapper listMapper = new ListMapper();
    private ListMapper() {}

    public <S,T>List<T> mapList(List<S> source, Class<T> target) {
        return source.stream().map(entity -> )
    }
}
