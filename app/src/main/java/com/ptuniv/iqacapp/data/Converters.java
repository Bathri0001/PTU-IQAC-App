package com.ptuniv.iqacapp.data;

import androidx.room.TypeConverter;
import com.ptuniv.iqacapp.models.UserRole;

public class Converters {
    @TypeConverter
    public static UserRole fromString(String value) {
        return value == null ? null : UserRole.valueOf(value);
    }

    @TypeConverter
    public static String fromUserRole(UserRole role) {
        return role == null ? null : role.name();
    }
}
