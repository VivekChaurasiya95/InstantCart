package j$.time.zone;

import j$.time.DayOfWeek;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.Month;
import j$.time.ZoneOffset;
import j$.time.chrono.q;
import j$.time.temporal.ChronoField;
import j$.time.temporal.m;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class ZoneRules implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long[] f87183i = new long[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e[] f87184j = new e[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final LocalDateTime[] f87185k = new LocalDateTime[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b[] f87186l = new b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f87187a;
    public final ZoneOffset[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f87188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LocalDateTime[] f87189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ZoneOffset[] f87190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e[] f87191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeZone f87192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient ConcurrentMap f87193h = new ConcurrentHashMap();

    public ZoneRules(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, e[] eVarArr) {
        this.f87187a = jArr;
        this.b = zoneOffsetArr;
        this.f87188c = jArr2;
        this.f87190e = zoneOffsetArr2;
        this.f87191f = eVarArr;
        if (jArr2.length == 0) {
            this.f87189d = f87185k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (i2 < jArr2.length) {
                int i3 = i2 + 1;
                b bVar = new b(jArr2[i2], zoneOffsetArr2[i2], zoneOffsetArr2[i3]);
                boolean zP = bVar.p();
                LocalDateTime localDateTime = bVar.b;
                if (zP) {
                    arrayList.add(localDateTime);
                    arrayList.add(bVar.b.Q(bVar.f87198d.getTotalSeconds() - bVar.f87197c.getTotalSeconds()));
                } else {
                    arrayList.add(localDateTime.Q(bVar.f87198d.getTotalSeconds() - bVar.f87197c.getTotalSeconds()));
                    arrayList.add(bVar.b);
                }
                i2 = i3;
            }
            this.f87189d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.f87192g = null;
    }

    public static Object a(LocalDateTime localDateTime, b bVar) {
        LocalDateTime localDateTime2 = bVar.b;
        if (bVar.p()) {
            if (localDateTime.C(localDateTime2)) {
                return bVar.f87197c;
            }
            if (!localDateTime.C(bVar.b.Q(bVar.f87198d.getTotalSeconds() - bVar.f87197c.getTotalSeconds()))) {
                return bVar.f87198d;
            }
        } else {
            if (!localDateTime.C(localDateTime2)) {
                return bVar.f87198d;
            }
            if (localDateTime.C(bVar.b.Q(bVar.f87198d.getTotalSeconds() - bVar.f87197c.getTotalSeconds()))) {
                return bVar.f87197c;
            }
        }
        return bVar;
    }

    public static int c(long j2, ZoneOffset zoneOffset) {
        return LocalDate.ofEpochDay(Math.floorDiv(j2 + ((long) zoneOffset.getTotalSeconds()), 86400L)).getYear();
    }

    public static ZoneOffset h(int i2) {
        return ZoneOffset.ofTotalSeconds(i2 / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a(this.f87192g != null ? (byte) 100 : (byte) 1, this);
    }

    public final b[] b(int i2) {
        LocalDate localDateY;
        b[] bVarArr = f87186l;
        Integer numValueOf = Integer.valueOf(i2);
        b[] bVarArr2 = (b[]) ((ConcurrentHashMap) this.f87193h).get(numValueOf);
        if (bVarArr2 != null) {
            return bVarArr2;
        }
        long j2 = 1;
        int i3 = 0;
        int i4 = 1;
        if (this.f87192g != null) {
            if (i2 < 1800) {
                return bVarArr;
            }
            LocalDateTime localDateTime = LocalDateTime.MIN;
            LocalDate localDateOf = LocalDate.of(i2 - 1, 12, 31);
            ChronoField.HOUR_OF_DAY.P(0L);
            long jU = new LocalDateTime(localDateOf, LocalTime.f86967f[0]).u(this.b[0]);
            long j3 = 1000;
            int offset = this.f87192g.getOffset(jU * 1000);
            long j4 = 31968000 + jU;
            while (jU < j4) {
                long j5 = jU + 7776000;
                long j6 = j3;
                if (offset != this.f87192g.getOffset(j5 * j6)) {
                    while (j5 - jU > j2) {
                        long jFloorDiv = Math.floorDiv(j5 + jU, 2L);
                        if (this.f87192g.getOffset(jFloorDiv * j6) == offset) {
                            jU = jFloorDiv;
                        } else {
                            j5 = jFloorDiv;
                        }
                        j2 = 1;
                    }
                    if (this.f87192g.getOffset(jU * j6) == offset) {
                        jU = j5;
                    }
                    ZoneOffset zoneOffsetH = h(offset);
                    int offset2 = this.f87192g.getOffset(jU * j6);
                    ZoneOffset zoneOffsetH2 = h(offset2);
                    if (c(jU, zoneOffsetH2) == i2) {
                        bVarArr = (b[]) Arrays.copyOf(bVarArr, bVarArr.length + 1);
                        bVarArr[bVarArr.length - 1] = new b(jU, zoneOffsetH, zoneOffsetH2);
                    }
                    offset = offset2;
                } else {
                    jU = j5;
                }
                j3 = j6;
                j2 = 1;
            }
            if (1916 <= i2 && i2 < 2100) {
                ((ConcurrentHashMap) this.f87193h).putIfAbsent(numValueOf, bVarArr);
            }
            return bVarArr;
        }
        e[] eVarArr = this.f87191f;
        b[] bVarArr3 = new b[eVarArr.length];
        int i5 = 0;
        while (i5 < eVarArr.length) {
            e eVar = eVarArr[i5];
            byte b = eVar.b;
            Month month = eVar.f87201a;
            if (b < 0) {
                long j7 = i2;
                int iY = month.y(q.f87023c.O(j7)) + 1 + eVar.b;
                LocalDate localDate = LocalDate.MIN;
                ChronoField.YEAR.P(j7);
                ChronoField.DAY_OF_MONTH.P(iY);
                localDateY = LocalDate.y(i2, month.getValue(), iY);
                DayOfWeek dayOfWeek = eVar.f87202c;
                if (dayOfWeek != null) {
                    localDateY = localDateY.e(new m(dayOfWeek.getValue(), i4));
                }
            } else {
                LocalDate localDate2 = LocalDate.MIN;
                ChronoField.YEAR.P(i2);
                ChronoField.DAY_OF_MONTH.P(b);
                localDateY = LocalDate.y(i2, month.getValue(), b);
                DayOfWeek dayOfWeek2 = eVar.f87202c;
                if (dayOfWeek2 != null) {
                    localDateY = localDateY.e(new m(dayOfWeek2.getValue(), i3));
                }
            }
            if (eVar.f87204e) {
                localDateY = localDateY.X(1L);
            }
            LocalDateTime localDateTimeOf = LocalDateTime.of(localDateY, eVar.f87203d);
            d dVar = eVar.f87205f;
            ZoneOffset zoneOffset = eVar.f87206g;
            ZoneOffset zoneOffset2 = eVar.f87207h;
            int i6 = c.f87199a[dVar.ordinal()];
            if (i6 == 1) {
                localDateTimeOf = localDateTimeOf.Q(zoneOffset2.getTotalSeconds() - ZoneOffset.UTC.getTotalSeconds());
            } else if (i6 == 2) {
                localDateTimeOf = localDateTimeOf.Q(zoneOffset2.getTotalSeconds() - zoneOffset.getTotalSeconds());
            }
            bVarArr3[i5] = new b(localDateTimeOf, eVar.f87207h, eVar.f87208i);
            i5++;
            i3 = 0;
        }
        if (i2 < 2100) {
            ((ConcurrentHashMap) this.f87193h).putIfAbsent(numValueOf, bVarArr3);
        }
        return bVarArr3;
    }

    public final ZoneOffset d(Instant instant) {
        TimeZone timeZone = this.f87192g;
        if (timeZone != null) {
            return h(timeZone.getOffset(instant.toEpochMilli()));
        }
        if (this.f87188c.length == 0) {
            return this.b[0];
        }
        long epochSecond = instant.getEpochSecond();
        if (this.f87191f.length > 0) {
            long[] jArr = this.f87188c;
            if (epochSecond > jArr[jArr.length - 1]) {
                ZoneOffset[] zoneOffsetArr = this.f87190e;
                b[] bVarArrB = b(c(epochSecond, zoneOffsetArr[zoneOffsetArr.length - 1]));
                b bVar = null;
                for (int i2 = 0; i2 < bVarArrB.length; i2++) {
                    bVar = bVarArrB[i2];
                    if (epochSecond < bVar.f87196a) {
                        return bVar.f87197c;
                    }
                }
                return bVar.f87198d;
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.f87188c, epochSecond);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        }
        return this.f87190e[iBinarySearch + 1];
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    public final Object e(LocalDateTime localDateTime) {
        boolean z;
        Object obj = null;
        int i2 = 0;
        if (this.f87192g != null) {
            b[] bVarArrB = b(localDateTime.f86965a.getYear());
            if (bVarArrB.length == 0) {
                return h(this.f87192g.getOffset(localDateTime.u(this.b[0]) * 1000));
            }
            int length = bVarArrB.length;
            while (i2 < length) {
                b bVar = bVarArrB[i2];
                Object objA = a(localDateTime, bVar);
                if ((objA instanceof b) || objA.equals(bVar.f87197c)) {
                    return objA;
                }
                i2++;
                obj = objA;
            }
            return obj;
        }
        if (this.f87188c.length == 0) {
            return this.b[0];
        }
        if (this.f87191f.length > 0) {
            LocalDateTime[] localDateTimeArr = this.f87189d;
            LocalDateTime localDateTime2 = localDateTimeArr[localDateTimeArr.length - 1];
            if (localDateTime2 != null) {
                localDateTime.getClass();
                if (localDateTime.p(localDateTime2) > 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                long epochDay = localDateTime.toLocalDate().toEpochDay();
                long epochDay2 = localDateTime2.toLocalDate().toEpochDay();
                if (epochDay > epochDay2 || (epochDay == epochDay2 && localDateTime.toLocalTime().toNanoOfDay() > localDateTime2.toLocalTime().toNanoOfDay())) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                b[] bVarArrB2 = b(localDateTime.f86965a.getYear());
                int length2 = bVarArrB2.length;
                while (i2 < length2) {
                    b bVar2 = bVarArrB2[i2];
                    Object objA2 = a(localDateTime, bVar2);
                    if ((objA2 instanceof b) || objA2.equals(bVar2.f87197c)) {
                        return objA2;
                    }
                    i2++;
                    obj = objA2;
                }
                return obj;
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.f87189d, localDateTime);
        if (iBinarySearch == -1) {
            return this.f87190e[0];
        }
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        } else {
            Object[] objArr = this.f87189d;
            if (iBinarySearch < objArr.length - 1) {
                int i3 = iBinarySearch + 1;
                if (objArr[iBinarySearch].equals(objArr[i3])) {
                    iBinarySearch = i3;
                }
            }
        }
        if ((iBinarySearch & 1) != 0) {
            return this.f87190e[(iBinarySearch / 2) + 1];
        }
        LocalDateTime[] localDateTimeArr2 = this.f87189d;
        LocalDateTime localDateTime3 = localDateTimeArr2[iBinarySearch];
        LocalDateTime localDateTime4 = localDateTimeArr2[iBinarySearch + 1];
        ZoneOffset[] zoneOffsetArr = this.f87190e;
        int i4 = iBinarySearch / 2;
        ZoneOffset zoneOffset = zoneOffsetArr[i4];
        ZoneOffset zoneOffset2 = zoneOffsetArr[i4 + 1];
        return zoneOffset2.getTotalSeconds() > zoneOffset.getTotalSeconds() ? new b(localDateTime3, zoneOffset, zoneOffset2) : new b(localDateTime4, zoneOffset, zoneOffset2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZoneRules) {
            ZoneRules zoneRules = (ZoneRules) obj;
            if (Objects.equals(this.f87192g, zoneRules.f87192g) && Arrays.equals(this.f87187a, zoneRules.f87187a) && Arrays.equals(this.b, zoneRules.b) && Arrays.equals(this.f87188c, zoneRules.f87188c) && Arrays.equals(this.f87190e, zoneRules.f87190e) && Arrays.equals(this.f87191f, zoneRules.f87191f)) {
                return true;
            }
        }
        return false;
    }

    public final List f(LocalDateTime localDateTime) {
        Object objE = e(localDateTime);
        if (!(objE instanceof b)) {
            return Collections.singletonList((ZoneOffset) objE);
        }
        b bVar = (b) objE;
        return bVar.p() ? Collections.EMPTY_LIST : j$.time.c.c(new Object[]{bVar.f87197c, bVar.f87198d});
    }

    public final boolean g(Instant instant) {
        ZoneOffset zoneOffsetH;
        TimeZone timeZone = this.f87192g;
        if (timeZone != null) {
            zoneOffsetH = h(timeZone.getRawOffset());
        } else if (this.f87188c.length == 0) {
            zoneOffsetH = this.b[0];
        } else {
            int iBinarySearch = Arrays.binarySearch(this.f87187a, instant.getEpochSecond());
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            zoneOffsetH = this.b[iBinarySearch + 1];
        }
        return !zoneOffsetH.equals(d(instant));
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f87191f) ^ ((((Objects.hashCode(this.f87192g) ^ Arrays.hashCode(this.f87187a)) ^ Arrays.hashCode(this.b)) ^ Arrays.hashCode(this.f87188c)) ^ Arrays.hashCode(this.f87190e));
    }

    /* JADX WARN: Code duplicated, block: B:64:0x012c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    /* JADX WARN: Code duplicated, block: B:69:0x0139  */
    public boolean isFixedOffset() {
        int iBinarySearch;
        b bVar;
        TimeZone timeZone = this.f87192g;
        if (timeZone != null) {
            if (timeZone.useDaylightTime() || this.f87192g.getDSTSavings() != 0) {
                return false;
            }
            Instant instantNow = Instant.now();
            b bVar2 = null;
            if (this.f87192g != null) {
                long epochSecond = instantNow.getEpochSecond();
                if (instantNow.getNano() > 0 && epochSecond < Long.MAX_VALUE) {
                    epochSecond++;
                }
                int iC = c(epochSecond, d(instantNow));
                b[] bVarArrB = b(iC);
                int length = bVarArrB.length - 1;
                while (true) {
                    if (length >= 0) {
                        bVar = bVarArrB[length];
                        if (epochSecond > bVar.f87196a) {
                            break;
                        }
                        length--;
                    } else if (iC > 1800) {
                        b[] bVarArrB2 = b(iC - 1);
                        int length2 = bVarArrB2.length - 1;
                        while (true) {
                            if (length2 < 0) {
                                j$.time.a.b.getClass();
                                int offset = this.f87192g.getOffset((epochSecond - 1) * 1000);
                                long epochDay = LocalDate.of(1800, 1, 1).toEpochDay() * 86400;
                                for (long jMin = Math.min(epochSecond - 31104000, (System.currentTimeMillis() / 1000) + 31968000); epochDay <= jMin; jMin -= 7776000) {
                                    int offset2 = this.f87192g.getOffset(jMin * 1000);
                                    if (offset != offset2) {
                                        int iC2 = c(jMin, h(offset2));
                                        b[] bVarArrB3 = b(iC2 + 1);
                                        for (int length3 = bVarArrB3.length - 1; length3 >= 0; length3--) {
                                            bVar2 = bVarArrB3[length3];
                                            if (epochSecond > bVar2.f87196a) {
                                                break;
                                            }
                                        }
                                        b[] bVarArrB4 = b(iC2);
                                        bVar2 = bVarArrB4[bVarArrB4.length - 1];
                                        break;
                                    }
                                }
                                break;
                            }
                            bVar = bVarArrB2[length2];
                            if (epochSecond > bVar.f87196a) {
                                break;
                            }
                            length2--;
                        }
                    }
                }
                bVar2 = bVar;
            } else if (this.f87188c.length != 0) {
                long epochSecond2 = instantNow.getEpochSecond();
                if (instantNow.getNano() > 0 && epochSecond2 < Long.MAX_VALUE) {
                    epochSecond2++;
                }
                long[] jArr = this.f87188c;
                long j2 = jArr[jArr.length - 1];
                if (this.f87191f.length <= 0 || epochSecond2 <= j2) {
                    iBinarySearch = Arrays.binarySearch(this.f87188c, epochSecond2);
                    if (iBinarySearch < 0) {
                        iBinarySearch = (-iBinarySearch) - 1;
                    }
                    if (iBinarySearch > 0) {
                        int i2 = iBinarySearch - 1;
                        long j3 = this.f87188c[i2];
                        ZoneOffset[] zoneOffsetArr = this.f87190e;
                        bVar2 = new b(j3, zoneOffsetArr[i2], zoneOffsetArr[iBinarySearch]);
                    }
                } else {
                    ZoneOffset[] zoneOffsetArr2 = this.f87190e;
                    ZoneOffset zoneOffset = zoneOffsetArr2[zoneOffsetArr2.length - 1];
                    int iC3 = c(epochSecond2, zoneOffset);
                    b[] bVarArrB5 = b(iC3);
                    for (int length4 = bVarArrB5.length - 1; length4 >= 0; length4--) {
                        b bVar3 = bVarArrB5[length4];
                        if (epochSecond2 > bVar3.f87196a) {
                            bVar2 = bVar3;
                        }
                    }
                    int i3 = iC3 - 1;
                    if (i3 > c(j2, zoneOffset)) {
                        b[] bVarArrB6 = b(i3);
                        bVar2 = bVarArrB6[bVarArrB6.length - 1];
                    } else {
                        iBinarySearch = Arrays.binarySearch(this.f87188c, epochSecond2);
                        if (iBinarySearch < 0) {
                            iBinarySearch = (-iBinarySearch) - 1;
                        }
                        if (iBinarySearch > 0) {
                            int i4 = iBinarySearch - 1;
                            long j4 = this.f87188c[i4];
                            ZoneOffset[] zoneOffsetArr3 = this.f87190e;
                            bVar2 = new b(j4, zoneOffsetArr3[i4], zoneOffsetArr3[iBinarySearch]);
                        }
                    }
                }
            }
            if (bVar2 != null) {
                return false;
            }
        } else if (this.f87188c.length != 0) {
            return false;
        }
        return true;
    }

    public final String toString() {
        TimeZone timeZone = this.f87192g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + "]";
        }
        ZoneOffset[] zoneOffsetArr = this.b;
        return "ZoneRules[currentStandardOffset=" + zoneOffsetArr[zoneOffsetArr.length - 1] + "]";
    }

    public ZoneRules(ZoneOffset zoneOffset) {
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        this.b = zoneOffsetArr;
        long[] jArr = f87183i;
        this.f87187a = jArr;
        this.f87188c = jArr;
        this.f87189d = f87185k;
        this.f87190e = zoneOffsetArr;
        this.f87191f = f87184j;
        this.f87192g = null;
    }

    public ZoneRules(TimeZone timeZone) {
        ZoneOffset[] zoneOffsetArr = {h(timeZone.getRawOffset())};
        this.b = zoneOffsetArr;
        long[] jArr = f87183i;
        this.f87187a = jArr;
        this.f87188c = jArr;
        this.f87189d = f87185k;
        this.f87190e = zoneOffsetArr;
        this.f87191f = f87184j;
        this.f87192g = timeZone;
    }
}
