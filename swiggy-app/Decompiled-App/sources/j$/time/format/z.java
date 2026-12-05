package j$.time.format;

import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalField;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentMap f87125a = new ConcurrentHashMap(16, 0.75f, 2);
    public static final x b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f87126c = new z();

    public static Object a(TemporalField temporalField, Locale locale) {
        Object yVar;
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(temporalField, locale);
        Object obj = ((ConcurrentHashMap) f87125a).get(simpleImmutableEntry);
        if (obj != null) {
            return obj;
        }
        HashMap map = new HashMap();
        if (temporalField == ChronoField.ERA) {
            DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            String[] eras = dateFormatSymbols.getEras();
            for (int i2 = 0; i2 < eras.length; i2++) {
                if (!eras[i2].isEmpty()) {
                    long j2 = i2;
                    map2.put(Long.valueOf(j2), eras[i2]);
                    Long lValueOf = Long.valueOf(j2);
                    String str = eras[i2];
                    map3.put(lValueOf, str.substring(0, Character.charCount(str.codePointAt(0))));
                }
            }
            if (!map2.isEmpty()) {
                map.put(d0.FULL, map2);
                map.put(d0.SHORT, map2);
                map.put(d0.NARROW, map3);
            }
            yVar = new y(map);
        } else if (temporalField == ChronoField.MONTH_OF_YEAR) {
            int length = DateFormatSymbols.getInstance(locale).getMonths().length;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (long j3 = 1; j3 <= length; j3++) {
                String strB = j$.time.c.b(j3, "LLLL", locale);
                linkedHashMap.put(Long.valueOf(j3), strB);
                linkedHashMap2.put(Long.valueOf(j3), strB.substring(0, Character.charCount(strB.codePointAt(0))));
                linkedHashMap3.put(Long.valueOf(j3), j$.time.c.b(j3, "LLL", locale));
            }
            if (length > 0) {
                map.put(d0.FULL_STANDALONE, linkedHashMap);
                map.put(d0.NARROW_STANDALONE, linkedHashMap2);
                map.put(d0.SHORT_STANDALONE, linkedHashMap3);
                map.put(d0.FULL, linkedHashMap);
                map.put(d0.NARROW, linkedHashMap2);
                map.put(d0.SHORT, linkedHashMap3);
            }
            yVar = new y(map);
        } else if (temporalField == ChronoField.DAY_OF_WEEK) {
            int length2 = DateFormatSymbols.getInstance(locale).getWeekdays().length;
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            boolean z = locale == Locale.SIMPLIFIED_CHINESE || locale == Locale.TRADITIONAL_CHINESE;
            for (long j4 = 1; j4 <= length2; j4++) {
                String strA = j$.time.c.a(j4, "cccc", locale);
                linkedHashMap4.put(Long.valueOf(j4), strA);
                linkedHashMap5.put(Long.valueOf(j4), z ? new StringBuilder().appendCodePoint(strA.codePointBefore(strA.length())).toString() : strA.substring(0, Character.charCount(strA.codePointAt(0))));
                linkedHashMap6.put(Long.valueOf(j4), j$.time.c.a(j4, "ccc", locale));
            }
            if (length2 > 0) {
                map.put(d0.FULL_STANDALONE, linkedHashMap4);
                map.put(d0.NARROW_STANDALONE, linkedHashMap5);
                map.put(d0.SHORT_STANDALONE, linkedHashMap6);
                map.put(d0.FULL, linkedHashMap4);
                map.put(d0.NARROW, linkedHashMap5);
                map.put(d0.SHORT, linkedHashMap6);
            }
            yVar = new y(map);
        } else if (temporalField == ChronoField.AMPM_OF_DAY) {
            DateFormatSymbols dateFormatSymbols2 = DateFormatSymbols.getInstance(locale);
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            String[] amPmStrings = dateFormatSymbols2.getAmPmStrings();
            for (int i3 = 0; i3 < amPmStrings.length; i3++) {
                if (!amPmStrings[i3].isEmpty()) {
                    long j5 = i3;
                    map4.put(Long.valueOf(j5), amPmStrings[i3]);
                    Long lValueOf2 = Long.valueOf(j5);
                    String str2 = amPmStrings[i3];
                    map5.put(lValueOf2, str2.substring(0, Character.charCount(str2.codePointAt(0))));
                }
            }
            if (!map4.isEmpty()) {
                map.put(d0.FULL, map4);
                map.put(d0.SHORT, map4);
                map.put(d0.NARROW, map5);
            }
            yVar = new y(map);
        } else {
            yVar = "";
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f87125a;
        concurrentHashMap.putIfAbsent(simpleImmutableEntry, yVar);
        return concurrentHashMap.get(simpleImmutableEntry);
    }

    public String b(j$.time.chrono.j jVar, TemporalField temporalField, long j2, d0 d0Var, Locale locale) {
        if (jVar == j$.time.chrono.q.f87023c || !(temporalField instanceof ChronoField)) {
            return c(temporalField, j2, d0Var, locale);
        }
        return null;
    }

    public String c(TemporalField temporalField, long j2, d0 d0Var, Locale locale) {
        Object objA = a(temporalField, locale);
        if (objA instanceof y) {
            return ((y) objA).a(j2, d0Var);
        }
        return null;
    }

    public Iterator d(j$.time.chrono.j jVar, TemporalField temporalField, d0 d0Var, Locale locale) {
        if (jVar == j$.time.chrono.q.f87023c || !(temporalField instanceof ChronoField)) {
            return e(temporalField, d0Var, locale);
        }
        return null;
    }

    public Iterator e(TemporalField temporalField, d0 d0Var, Locale locale) {
        List list;
        Object objA = a(temporalField, locale);
        if (!(objA instanceof y) || (list = (List) ((HashMap) ((y) objA).b).get(d0Var)) == null) {
            return null;
        }
        return list.iterator();
    }
}
