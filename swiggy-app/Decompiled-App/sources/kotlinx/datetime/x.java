package kotlinx.datetime;

import j$.time.DateTimeException;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f88428a = LazyKt.lazy(new v(0));
    public static final Lazy b = LazyKt.lazy(new v(1));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f88429c = LazyKt.lazy(new v(2));

    public static final UtcOffset a(Integer num, Integer num2, Integer num3) {
        try {
            if (num != null) {
                ZoneOffset zoneOffsetOfHoursMinutesSeconds = ZoneOffset.ofHoursMinutesSeconds(num.intValue(), num2 != null ? num2.intValue() : 0, num3 != null ? num3.intValue() : 0);
                zoneOffsetOfHoursMinutesSeconds.getClass();
                return new UtcOffset(zoneOffsetOfHoursMinutesSeconds);
            }
            if (num2 != null) {
                ZoneOffset zoneOffsetOfHoursMinutesSeconds2 = ZoneOffset.ofHoursMinutesSeconds(num2.intValue() / 60, num2.intValue() % 60, num3 != null ? num3.intValue() : 0);
                zoneOffsetOfHoursMinutesSeconds2.getClass();
                return new UtcOffset(zoneOffsetOfHoursMinutesSeconds2);
            }
            ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(num3 != null ? num3.intValue() : 0);
            zoneOffsetOfTotalSeconds.getClass();
            return new UtcOffset(zoneOffsetOfTotalSeconds);
        } catch (DateTimeException e2) {
            com.google.gson.internal.c.q(e2);
            return null;
        }
    }

    public static final UtcOffset b(String str, DateTimeFormatter dateTimeFormatter) {
        try {
            return new UtcOffset((ZoneOffset) dateTimeFormatter.parse(str, new w()));
        } catch (DateTimeException e2) {
            throw new DateTimeFormatException(e2);
        }
    }
}
