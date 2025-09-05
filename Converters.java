package com.example.trabajoenclase.data.util;

import androidx.room.TypeConverter;
import android.util.Base64;

public class Converters {
    @TypeConverter
    public static String fromByteArray(byte[] value) {
        return value == null ? null : Base64.encodeToString(value, Base64.DEFAULT);
    }

    @TypeConverter
    public static byte[] toByteArray(String value) {
        return value == null ? null : Base64.decode(value, Base64.DEFAULT);
    }
}

