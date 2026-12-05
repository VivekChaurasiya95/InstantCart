package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.DayOfWeek;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalField;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f86987a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    static {
        new Locale("ja", "JP", "JP");
    }

    public static ChronoLocalDate C(ChronoLocalDate chronoLocalDate, long j2, long j3, long j4) {
        long j5;
        ChronoLocalDate chronoLocalDateB = chronoLocalDate.b(j2, (j$.time.temporal.o) j$.time.temporal.a.MONTHS);
        j$.time.temporal.a aVar = j$.time.temporal.a.WEEKS;
        ChronoLocalDate chronoLocalDateB2 = chronoLocalDateB.b(j3, (j$.time.temporal.o) aVar);
        if (j4 <= 7) {
            if (j4 < 1) {
                chronoLocalDateB2 = chronoLocalDateB2.b(Math.subtractExact(j4, 7L) / 7, (j$.time.temporal.o) aVar);
                j5 = (j4 + 6) % 7;
            }
            return chronoLocalDateB2.i(new j$.time.temporal.m(DayOfWeek.p((int) j4).getValue(), 0));
        }
        long j6 = j4 - 1;
        chronoLocalDateB2 = chronoLocalDateB2.b(j6 / 7, (j$.time.temporal.o) aVar);
        j5 = j6 % 7;
        j4 = j5 + 1;
        return chronoLocalDateB2.i(new j$.time.temporal.m(DayOfWeek.p((int) j4).getValue(), 0));
    }

    public static void p(Map map, ChronoField chronoField, long j2) {
        Long l2 = (Long) map.get(chronoField);
        if (l2 == null || l2.longValue() == j2) {
            map.put(chronoField, Long.valueOf(j2));
            return;
        }
        throw new DateTimeException("Conflict found: " + chronoField + " " + l2 + " differs from " + chronoField + " " + j2);
    }

    public static j y(j jVar, String str) {
        String strR;
        j jVar2 = (j) f86987a.putIfAbsent(str, jVar);
        if (jVar2 == null && (strR = jVar.r()) != null) {
            b.putIfAbsent(strR, jVar);
        }
        return jVar2;
    }

    public void H(Map map, j$.time.format.c0 c0Var) {
        ChronoField chronoField = ChronoField.PROLEPTIC_MONTH;
        Long l2 = (Long) map.remove(chronoField);
        if (l2 != null) {
            if (c0Var != j$.time.format.c0.LENIENT) {
                chronoField.P(l2.longValue());
            }
            ChronoLocalDate chronoLocalDateA = E().a(1L, (TemporalField) ChronoField.DAY_OF_MONTH).a(l2.longValue(), (TemporalField) chronoField);
            ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
            p(map, chronoField2, chronoLocalDateA.g(chronoField2));
            ChronoField chronoField3 = ChronoField.YEAR;
            p(map, chronoField3, chronoLocalDateA.g(chronoField3));
        }
    }

    @Override // j$.time.chrono.j
    public ChronoLocalDate K(Map map, j$.time.format.c0 c0Var) {
        ChronoField chronoField = ChronoField.EPOCH_DAY;
        if (map.containsKey(chronoField)) {
            return n(((Long) map.remove(chronoField)).longValue());
        }
        H(map, c0Var);
        ChronoLocalDate chronoLocalDateP = P(map, c0Var);
        if (chronoLocalDateP != null) {
            return chronoLocalDateP;
        }
        ChronoField chronoField2 = ChronoField.YEAR;
        if (map.containsKey(chronoField2)) {
            ChronoField chronoField3 = ChronoField.MONTH_OF_YEAR;
            if (map.containsKey(chronoField3)) {
                if (map.containsKey(ChronoField.DAY_OF_MONTH)) {
                    return N(map, c0Var);
                }
                ChronoField chronoField4 = ChronoField.ALIGNED_WEEK_OF_MONTH;
                if (map.containsKey(chronoField4)) {
                    ChronoField chronoField5 = ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                    if (map.containsKey(chronoField5)) {
                        int iA = w(chronoField2).a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
                        if (c0Var == j$.time.format.c0.LENIENT) {
                            long jSubtractExact = Math.subtractExact(((Long) map.remove(chronoField3)).longValue(), 1L);
                            return I(iA, 1, 1).b(jSubtractExact, (j$.time.temporal.o) j$.time.temporal.a.MONTHS).b(Math.subtractExact(((Long) map.remove(chronoField4)).longValue(), 1L), (j$.time.temporal.o) j$.time.temporal.a.WEEKS).b(Math.subtractExact(((Long) map.remove(chronoField5)).longValue(), 1L), (j$.time.temporal.o) j$.time.temporal.a.DAYS);
                        }
                        int iA2 = w(chronoField3).a(((Long) map.remove(chronoField3)).longValue(), chronoField3);
                        ChronoLocalDate chronoLocalDateB = I(iA, iA2, 1).b((w(chronoField5).a(((Long) map.remove(chronoField5)).longValue(), chronoField5) - 1) + ((w(chronoField4).a(((Long) map.remove(chronoField4)).longValue(), chronoField4) - 1) * 7), (j$.time.temporal.o) j$.time.temporal.a.DAYS);
                        if (c0Var != j$.time.format.c0.STRICT || chronoLocalDateB.g(chronoField3) == iA2) {
                            return chronoLocalDateB;
                        }
                        j$.time.g.a("Strict mode rejected resolved date as it is in a different month");
                        return null;
                    }
                    ChronoField chronoField6 = ChronoField.DAY_OF_WEEK;
                    if (map.containsKey(chronoField6)) {
                        int iA3 = w(chronoField2).a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
                        if (c0Var == j$.time.format.c0.LENIENT) {
                            return C(I(iA3, 1, 1), Math.subtractExact(((Long) map.remove(chronoField3)).longValue(), 1L), Math.subtractExact(((Long) map.remove(chronoField4)).longValue(), 1L), Math.subtractExact(((Long) map.remove(chronoField6)).longValue(), 1L));
                        }
                        int iA4 = w(chronoField3).a(((Long) map.remove(chronoField3)).longValue(), chronoField3);
                        ChronoLocalDate chronoLocalDateI = I(iA3, iA4, 1).b((w(chronoField4).a(((Long) map.remove(chronoField4)).longValue(), chronoField4) - 1) * 7, (j$.time.temporal.o) j$.time.temporal.a.DAYS).i(new j$.time.temporal.m(DayOfWeek.p(w(chronoField6).a(((Long) map.remove(chronoField6)).longValue(), chronoField6)).getValue(), 0));
                        if (c0Var != j$.time.format.c0.STRICT || chronoLocalDateI.g(chronoField3) == iA4) {
                            return chronoLocalDateI;
                        }
                        j$.time.g.a("Strict mode rejected resolved date as it is in a different month");
                        return null;
                    }
                }
            }
            ChronoField chronoField7 = ChronoField.DAY_OF_YEAR;
            if (map.containsKey(chronoField7)) {
                int iA5 = w(chronoField2).a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
                if (c0Var != j$.time.format.c0.LENIENT) {
                    return t(iA5, w(chronoField7).a(((Long) map.remove(chronoField7)).longValue(), chronoField7));
                }
                return t(iA5, 1).b(Math.subtractExact(((Long) map.remove(chronoField7)).longValue(), 1L), (j$.time.temporal.o) j$.time.temporal.a.DAYS);
            }
            ChronoField chronoField8 = ChronoField.ALIGNED_WEEK_OF_YEAR;
            if (map.containsKey(chronoField8)) {
                ChronoField chronoField9 = ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR;
                if (map.containsKey(chronoField9)) {
                    int iA6 = w(chronoField2).a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
                    if (c0Var == j$.time.format.c0.LENIENT) {
                        return t(iA6, 1).b(Math.subtractExact(((Long) map.remove(chronoField8)).longValue(), 1L), (j$.time.temporal.o) j$.time.temporal.a.WEEKS).b(Math.subtractExact(((Long) map.remove(chronoField9)).longValue(), 1L), (j$.time.temporal.o) j$.time.temporal.a.DAYS);
                    }
                    ChronoLocalDate chronoLocalDateB2 = t(iA6, 1).b((w(chronoField9).a(((Long) map.remove(chronoField9)).longValue(), chronoField9) - 1) + ((w(chronoField8).a(((Long) map.remove(chronoField8)).longValue(), chronoField8) - 1) * 7), (j$.time.temporal.o) j$.time.temporal.a.DAYS);
                    if (c0Var != j$.time.format.c0.STRICT || chronoLocalDateB2.g(chronoField2) == iA6) {
                        return chronoLocalDateB2;
                    }
                    j$.time.g.a("Strict mode rejected resolved date as it is in a different year");
                    return null;
                }
                ChronoField chronoField10 = ChronoField.DAY_OF_WEEK;
                if (map.containsKey(chronoField10)) {
                    int iA7 = w(chronoField2).a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
                    if (c0Var == j$.time.format.c0.LENIENT) {
                        return C(t(iA7, 1), 0L, Math.subtractExact(((Long) map.remove(chronoField8)).longValue(), 1L), Math.subtractExact(((Long) map.remove(chronoField10)).longValue(), 1L));
                    }
                    ChronoLocalDate chronoLocalDateI2 = t(iA7, 1).b((w(chronoField8).a(((Long) map.remove(chronoField8)).longValue(), chronoField8) - 1) * 7, (j$.time.temporal.o) j$.time.temporal.a.DAYS).i(new j$.time.temporal.m(DayOfWeek.p(w(chronoField10).a(((Long) map.remove(chronoField10)).longValue(), chronoField10)).getValue(), 0));
                    if (c0Var != j$.time.format.c0.STRICT || chronoLocalDateI2.g(chronoField2) == iA7) {
                        return chronoLocalDateI2;
                    }
                    j$.time.g.a("Strict mode rejected resolved date as it is in a different year");
                    return null;
                }
            }
        }
        return null;
    }

    public ChronoLocalDate N(Map map, j$.time.format.c0 c0Var) {
        ChronoField chronoField = ChronoField.YEAR;
        int iA = w(chronoField).a(((Long) map.remove(chronoField)).longValue(), chronoField);
        if (c0Var == j$.time.format.c0.LENIENT) {
            long jSubtractExact = Math.subtractExact(((Long) map.remove(ChronoField.MONTH_OF_YEAR)).longValue(), 1L);
            return I(iA, 1, 1).b(jSubtractExact, (j$.time.temporal.o) j$.time.temporal.a.MONTHS).b(Math.subtractExact(((Long) map.remove(ChronoField.DAY_OF_MONTH)).longValue(), 1L), (j$.time.temporal.o) j$.time.temporal.a.DAYS);
        }
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        int iA2 = w(chronoField2).a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        int iA3 = w(chronoField3).a(((Long) map.remove(chronoField3)).longValue(), chronoField3);
        if (c0Var != j$.time.format.c0.SMART) {
            return I(iA, iA2, iA3);
        }
        try {
            return I(iA, iA2, iA3);
        } catch (DateTimeException unused) {
            return I(iA, iA2, 1).i(new j$.time.e(5));
        }
    }

    public ChronoLocalDate P(Map map, j$.time.format.c0 c0Var) {
        ChronoField chronoField = ChronoField.YEAR_OF_ERA;
        Long l2 = (Long) map.remove(chronoField);
        if (l2 == null) {
            ChronoField chronoField2 = ChronoField.ERA;
            if (!map.containsKey(chronoField2)) {
                return null;
            }
            w(chronoField2).b(((Long) map.get(chronoField2)).longValue(), chronoField2);
            return null;
        }
        ChronoField chronoField3 = ChronoField.ERA;
        Long l3 = (Long) map.remove(chronoField3);
        int iA = c0Var != j$.time.format.c0.LENIENT ? w(chronoField).a(l2.longValue(), chronoField) : Math.toIntExact(l2.longValue());
        if (l3 != null) {
            p(map, ChronoField.YEAR, A(z(w(chronoField3).a(l3.longValue(), chronoField3)), iA));
            return null;
        }
        ChronoField chronoField4 = ChronoField.YEAR;
        if (map.containsKey(chronoField4)) {
            p(map, chronoField4, A(t(w(chronoField4).a(((Long) map.get(chronoField4)).longValue(), chronoField4), 1).G(), iA));
            return null;
        }
        if (c0Var == j$.time.format.c0.STRICT) {
            map.put(chronoField, l2);
            return null;
        }
        List listX = x();
        if (listX.isEmpty()) {
            p(map, chronoField4, iA);
            return null;
        }
        p(map, chronoField4, A((k) listX.get(listX.size() - 1), iA));
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return getId().compareTo(((j) obj).getId());
    }

    @Override // j$.time.chrono.j
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && getId().compareTo(((a) obj).getId()) == 0;
    }

    @Override // j$.time.chrono.j
    public final int hashCode() {
        return getId().hashCode() ^ getClass().hashCode();
    }

    @Override // j$.time.chrono.j
    public final String toString() {
        return getId();
    }
}
