package j$.time.format;

import j$.time.ZoneId;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalField;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DateTimeFormatter f87115a;
    public boolean b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f87116c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f87117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f87118e;

    public u(DateTimeFormatter dateTimeFormatter) {
        ArrayList arrayList = new ArrayList();
        this.f87117d = arrayList;
        this.f87118e = null;
        this.f87115a = dateTimeFormatter;
        arrayList.add(new b0());
    }

    public static boolean b(char c2, char c3) {
        return c2 == c3 || Character.toUpperCase(c2) == Character.toUpperCase(c3) || Character.toLowerCase(c2) == Character.toLowerCase(c3);
    }

    public final boolean a(char c2, char c3) {
        if (this.b) {
            return c2 == c3;
        }
        return b(c2, c3);
    }

    public final b0 c() {
        ArrayList arrayList = this.f87117d;
        return (b0) arrayList.get(arrayList.size() - 1);
    }

    public final Long d(ChronoField chronoField) {
        return (Long) ((HashMap) c().f87060a).get(chronoField);
    }

    public final void e(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        c().b = zoneId;
    }

    public final int f(TemporalField temporalField, long j2, int i2, int i3) {
        Objects.requireNonNull(temporalField, "field");
        Long l2 = (Long) ((HashMap) c().f87060a).put(temporalField, Long.valueOf(j2));
        return (l2 == null || l2.longValue() == j2) ? i3 : ~i2;
    }

    public final boolean g(CharSequence charSequence, int i2, CharSequence charSequence2, int i3, int i4) {
        if (i2 + i4 <= charSequence.length() && i3 + i4 <= charSequence2.length()) {
            if (this.b) {
                for (int i5 = 0; i5 < i4; i5++) {
                    if (charSequence.charAt(i2 + i5) == charSequence2.charAt(i3 + i5)) {
                    }
                }
                return true;
            }
            for (int i6 = 0; i6 < i4; i6++) {
                char cCharAt = charSequence.charAt(i2 + i6);
                char cCharAt2 = charSequence2.charAt(i3 + i6);
                if (cCharAt == cCharAt2 || Character.toUpperCase(cCharAt) == Character.toUpperCase(cCharAt2) || Character.toLowerCase(cCharAt) == Character.toLowerCase(cCharAt2)) {
                }
            }
            return true;
        }
        return false;
    }

    public final String toString() {
        return c().toString();
    }
}
