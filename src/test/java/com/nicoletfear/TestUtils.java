package com.nicoletfear;

import java.lang.reflect.Field;

public class TestUtils {
    @SuppressWarnings({"unchecked", "TypeParameterUnusedInFormals"
    }) // An unchecked cast is necessary to convert to a parameterized type
    public static <C, F> F getPrivateField(Class<C> declaringClass, Object target, String fieldName)
            throws NoSuchFieldException, IllegalAccessException {
        Field field = declaringClass.getDeclaredField(fieldName);
        field.setAccessible(true);
        return (F) field.get(target);
    }
}
