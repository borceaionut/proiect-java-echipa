package model;

import java.util.function.Function;

public record ColumnSpec<T>(String header, Class<?> columnClass, Function<T, Object> extractor) {}