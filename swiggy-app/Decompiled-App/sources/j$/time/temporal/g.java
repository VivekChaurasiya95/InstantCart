package j$.time.temporal;

import j$.time.DayOfWeek;
import j$.time.LocalDate;
import j$.time.format.b0;
import j$.time.format.c0;
import java.util.Map;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g implements TemporalField {
    public static final g DAY_OF_QUARTER;
    public static final g QUARTER_OF_YEAR;
    public static final g WEEK_BASED_YEAR;
    public static final g WEEK_OF_WEEK_BASED_YEAR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f87148a;
    public static final /* synthetic */ g[] b;

    static {
        g gVar = new g() { // from class: j$.time.temporal.c
            @Override // j$.time.temporal.TemporalField
            public final TemporalAccessor C(Map map, b0 b0Var, c0 c0Var) {
                LocalDate localDateOf;
                long jSubtractExact;
                ChronoField chronoField = ChronoField.YEAR;
                Long l2 = (Long) map.get(chronoField);
                TemporalField temporalField = g.QUARTER_OF_YEAR;
                Long l3 = (Long) map.get(temporalField);
                if (l2 != null && l3 != null) {
                    int iA = chronoField.b.a(l2.longValue(), chronoField);
                    long jLongValue = ((Long) map.get(g.DAY_OF_QUARTER)).longValue();
                    g gVar2 = i.f87150a;
                    if (j$.time.chrono.j.o(b0Var).equals(j$.time.chrono.q.f87023c)) {
                        if (c0Var == c0.LENIENT) {
                            localDateOf = LocalDate.of(iA, 1, 1).Y(Math.multiplyExact(Math.subtractExact(l3.longValue(), 1L), 3L));
                            jSubtractExact = Math.subtractExact(jLongValue, 1L);
                        } else {
                            localDateOf = LocalDate.of(iA, ((temporalField.range().a(l3.longValue(), temporalField) - 1) * 3) + 1, 1);
                            if (jLongValue < 1 || jLongValue > 90) {
                                if (c0Var == c0.STRICT) {
                                    y(localDateOf).b(jLongValue, this);
                                } else {
                                    range().b(jLongValue, this);
                                }
                            }
                            jSubtractExact = jLongValue - 1;
                        }
                        map.remove(this);
                        map.remove(chronoField);
                        map.remove(temporalField);
                        return localDateOf.X(jSubtractExact);
                    }
                    j$.time.g.a("Resolve requires IsoChronology");
                }
                return null;
            }

            @Override // j$.time.temporal.TemporalField
            public final long H(TemporalAccessor temporalAccessor) {
                if (!p(temporalAccessor)) {
                    throw new p("Unsupported field: DayOfQuarter");
                }
                return temporalAccessor.g(ChronoField.DAY_OF_YEAR) - g.f87148a[((temporalAccessor.g(ChronoField.MONTH_OF_YEAR) - 1) / 3) + (j$.time.chrono.q.f87023c.O(temporalAccessor.j(ChronoField.YEAR)) ? 4 : 0)];
            }

            @Override // j$.time.temporal.TemporalField
            public final Temporal N(Temporal temporal, long j2) {
                long jH = H(temporal);
                range().b(j2, this);
                ChronoField chronoField = ChronoField.DAY_OF_YEAR;
                return temporal.a((j2 - jH) + temporal.j(chronoField), chronoField);
            }

            @Override // j$.time.temporal.TemporalField
            public final boolean p(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.h(ChronoField.DAY_OF_YEAR) || !temporalAccessor.h(ChronoField.MONTH_OF_YEAR) || !temporalAccessor.h(ChronoField.YEAR)) {
                    return false;
                }
                g gVar2 = i.f87150a;
                return j$.time.chrono.j.o(temporalAccessor).equals(j$.time.chrono.q.f87023c);
            }

            @Override // j$.time.temporal.TemporalField
            public final q range() {
                return q.g(1L, 90L, 92L);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }

            @Override // j$.time.temporal.TemporalField
            public final q y(TemporalAccessor temporalAccessor) {
                if (!p(temporalAccessor)) {
                    throw new p("Unsupported field: DayOfQuarter");
                }
                long j2 = temporalAccessor.j(g.QUARTER_OF_YEAR);
                if (j2 == 1) {
                    return j$.time.chrono.q.f87023c.O(temporalAccessor.j(ChronoField.YEAR)) ? q.f(1L, 91L) : q.f(1L, 90L);
                }
                if (j2 == 2) {
                    return q.f(1L, 91L);
                }
                return (j2 == 3 || j2 == 4) ? q.f(1L, 92L) : range();
            }
        };
        DAY_OF_QUARTER = gVar;
        g gVar2 = new g() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.TemporalField
            public final long H(TemporalAccessor temporalAccessor) {
                if (p(temporalAccessor)) {
                    return (temporalAccessor.j(ChronoField.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new p("Unsupported field: QuarterOfYear");
            }

            @Override // j$.time.temporal.TemporalField
            public final Temporal N(Temporal temporal, long j2) {
                long jH = H(temporal);
                range().b(j2, this);
                ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
                return temporal.a(((j2 - jH) * 3) + temporal.j(chronoField), chronoField);
            }

            @Override // j$.time.temporal.TemporalField
            public final boolean p(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.h(ChronoField.MONTH_OF_YEAR)) {
                    return false;
                }
                g gVar3 = i.f87150a;
                return j$.time.chrono.j.o(temporalAccessor).equals(j$.time.chrono.q.f87023c);
            }

            @Override // j$.time.temporal.TemporalField
            public final q range() {
                return q.f(1L, 4L);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }

            @Override // j$.time.temporal.TemporalField
            public final q y(TemporalAccessor temporalAccessor) {
                if (p(temporalAccessor)) {
                    return range();
                }
                throw new p("Unsupported field: QuarterOfYear");
            }
        };
        QUARTER_OF_YEAR = gVar2;
        g gVar3 = new g() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.TemporalField
            public final TemporalAccessor C(Map map, b0 b0Var, c0 c0Var) {
                LocalDate localDateA;
                long j2;
                TemporalField temporalField = g.WEEK_BASED_YEAR;
                Long l2 = (Long) map.get(temporalField);
                ChronoField chronoField = ChronoField.DAY_OF_WEEK;
                Long l3 = (Long) map.get(chronoField);
                if (l2 != null && l3 != null) {
                    int iA = temporalField.range().a(l2.longValue(), temporalField);
                    long jLongValue = ((Long) map.get(g.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                    g gVar4 = i.f87150a;
                    if (j$.time.chrono.j.o(b0Var).equals(j$.time.chrono.q.f87023c)) {
                        LocalDate localDateOf = LocalDate.of(iA, 1, 4);
                        if (c0Var == c0.LENIENT) {
                            long jLongValue2 = l3.longValue();
                            if (jLongValue2 > 7) {
                                long j3 = jLongValue2 - 1;
                                localDateOf = localDateOf.Z(j3 / 7);
                                j2 = j3 % 7;
                            } else {
                                if (jLongValue2 < 1) {
                                    localDateOf = localDateOf.Z(Math.subtractExact(jLongValue2, 7L) / 7);
                                    j2 = (jLongValue2 + 6) % 7;
                                }
                                localDateA = localDateOf.Z(Math.subtractExact(jLongValue, 1L)).a(jLongValue2, chronoField);
                            }
                            jLongValue2 = j2 + 1;
                            localDateA = localDateOf.Z(Math.subtractExact(jLongValue, 1L)).a(jLongValue2, chronoField);
                        } else {
                            int iA2 = chronoField.b.a(l3.longValue(), chronoField);
                            if (jLongValue < 1 || jLongValue > 52) {
                                if (c0Var == c0.STRICT) {
                                    g.S(localDateOf).b(jLongValue, this);
                                } else {
                                    range().b(jLongValue, this);
                                }
                            }
                            localDateA = localDateOf.Z(jLongValue - 1).a(iA2, chronoField);
                        }
                        map.remove(this);
                        map.remove(temporalField);
                        map.remove(chronoField);
                        return localDateA;
                    }
                    j$.time.g.a("Resolve requires IsoChronology");
                }
                return null;
            }

            @Override // j$.time.temporal.TemporalField
            public final long H(TemporalAccessor temporalAccessor) {
                if (p(temporalAccessor)) {
                    return g.P(LocalDate.C(temporalAccessor));
                }
                throw new p("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.TemporalField
            public final Temporal N(Temporal temporal, long j2) {
                range().b(j2, this);
                return temporal.b(Math.subtractExact(j2, H(temporal)), a.WEEKS);
            }

            @Override // j$.time.temporal.TemporalField
            public final boolean p(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.h(ChronoField.EPOCH_DAY)) {
                    return false;
                }
                g gVar4 = i.f87150a;
                return j$.time.chrono.j.o(temporalAccessor).equals(j$.time.chrono.q.f87023c);
            }

            @Override // j$.time.temporal.TemporalField
            public final q range() {
                return q.g(1L, 52L, 53L);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }

            @Override // j$.time.temporal.TemporalField
            public final q y(TemporalAccessor temporalAccessor) {
                if (p(temporalAccessor)) {
                    return g.S(LocalDate.C(temporalAccessor));
                }
                throw new p("Unsupported field: WeekOfWeekBasedYear");
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = gVar3;
        g gVar4 = new g() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.TemporalField
            public final long H(TemporalAccessor temporalAccessor) {
                if (p(temporalAccessor)) {
                    return g.Q(LocalDate.C(temporalAccessor));
                }
                throw new p("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.TemporalField
            public final Temporal N(Temporal temporal, long j2) {
                if (!p(temporal)) {
                    throw new p("Unsupported field: WeekBasedYear");
                }
                int iA = ChronoField.YEAR.b.a(j2, g.WEEK_BASED_YEAR);
                LocalDate localDateC = LocalDate.C(temporal);
                ChronoField chronoField = ChronoField.DAY_OF_WEEK;
                int iG = localDateC.g(chronoField);
                int iP = g.P(localDateC);
                if (iP == 53 && g.R(iA) == 52) {
                    iP = 52;
                }
                LocalDate localDateOf = LocalDate.of(iA, 1, 4);
                return temporal.i(localDateOf.X(((iP - 1) * 7) + (iG - localDateOf.g(chronoField))));
            }

            @Override // j$.time.temporal.TemporalField
            public final boolean p(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.h(ChronoField.EPOCH_DAY)) {
                    return false;
                }
                g gVar5 = i.f87150a;
                return j$.time.chrono.j.o(temporalAccessor).equals(j$.time.chrono.q.f87023c);
            }

            @Override // j$.time.temporal.TemporalField
            public final q range() {
                return ChronoField.YEAR.b;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }

            @Override // j$.time.temporal.TemporalField
            public final q y(TemporalAccessor temporalAccessor) {
                if (p(temporalAccessor)) {
                    return ChronoField.YEAR.b;
                }
                throw new p("Unsupported field: WeekBasedYear");
            }
        };
        WEEK_BASED_YEAR = gVar4;
        b = new g[]{gVar, gVar2, gVar3, gVar4};
        f87148a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    public static int P(LocalDate localDate) {
        int iOrdinal = localDate.getDayOfWeek().ordinal();
        int iN = localDate.N() - 1;
        int i2 = (3 - iOrdinal) + iN;
        int i3 = i2 - ((i2 / 7) * 7);
        int i4 = i3 - 3;
        if (i4 < -3) {
            i4 = i3 + 4;
        }
        if (iN < i4) {
            if (localDate.N() != 180) {
                localDate = LocalDate.V(localDate.f86963a, 180);
            }
            return (int) S(localDate.a0(-1L)).f87166d;
        }
        int i5 = ((iN - i4) / 7) + 1;
        if (i5 != 53 || i4 == -3 || (i4 == -2 && localDate.v())) {
            return i5;
        }
        return 1;
    }

    public static int Q(LocalDate localDate) {
        int year = localDate.getYear();
        int iN = localDate.N();
        if (iN <= 3) {
            return iN - localDate.getDayOfWeek().ordinal() < -2 ? year - 1 : year;
        }
        if (iN >= 363) {
            return ((iN - 363) - (localDate.v() ? 1 : 0)) - localDate.getDayOfWeek().ordinal() >= 0 ? year + 1 : year;
        }
        return year;
    }

    public static int R(int i2) {
        LocalDate localDateOf = LocalDate.of(i2, 1, 1);
        if (localDateOf.getDayOfWeek() != DayOfWeek.THURSDAY) {
            return (localDateOf.getDayOfWeek() == DayOfWeek.WEDNESDAY && localDateOf.v()) ? 53 : 52;
        }
        return 53;
    }

    public static q S(LocalDate localDate) {
        return q.f(1L, R(Q(localDate)));
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) b.clone();
    }

    @Override // j$.time.temporal.TemporalField
    public final boolean isDateBased() {
        return true;
    }
}
