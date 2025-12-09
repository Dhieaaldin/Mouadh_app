package com.mouadh.smarthabittracker.data.database;

import androidx.room.TypeConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class Converters {
    @TypeConverter
    public static Date fromTimestamp(Long value) {
        return value == null ? null : new Date(value);
    }

    @TypeConverter
    public static Long dateToTimestamp(Date date) {
        return date == null ? null : date.getTime();
    }

    @TypeConverter
    public static List<Boolean> fromString(String value) {
        if (value == null || value.isEmpty()) {
            return new ArrayList<>();
        }
        String[] split = value.split(",");
        List<Boolean> list = new ArrayList<>();
        for (String s : split) {
            list.add(Boolean.parseBoolean(s));
        }
        return list;
    }

    @TypeConverter
    public static String fromList(List<Boolean> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }
}
