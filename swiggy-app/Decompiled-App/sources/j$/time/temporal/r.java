package j$.time.temporal;

import j$.time.chrono.ChronoLocalDate;
import j$.time.format.b0;
import j$.time.format.c0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements TemporalField {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q f87167f = q.f(1, 7);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final q f87168g = q.g(0, 4, 6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final q f87169h = q.g(0, 52, 54);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final q f87170i = q.g(1, 52, 53);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f87171a;
    public final s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f87172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f87173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f87174e;

    public r(String str, s sVar, o oVar, o oVar2, q qVar) {
        this.f87171a = str;
        this.b = sVar;
        this.f87172c = oVar;
        this.f87173d = oVar2;
        this.f87174e = qVar;
    }

    public static int a(int i2, int i3) {
        return ((i3 - 1) + (i2 + 7)) / 7;
    }

    @Override // j$.time.temporal.TemporalField
    public final TemporalAccessor C(Map map, b0 b0Var, c0 c0Var) {
        ChronoLocalDate chronoLocalDateB;
        ChronoLocalDate chronoLocalDateB2;
        ChronoLocalDate chronoLocalDateB3;
        long jLongValue = ((Long) map.get(this)).longValue();
        int intExact = Math.toIntExact(jLongValue);
        a aVar = a.WEEKS;
        q qVar = this.f87174e;
        s sVar = this.b;
        o oVar = this.f87173d;
        if (oVar == aVar) {
            long jFloorMod = Math.floorMod((qVar.a(jLongValue, this) - 1) + (sVar.f87177a.getValue() - 1), 7) + 1;
            map.remove(this);
            map.put(ChronoField.DAY_OF_WEEK, Long.valueOf(jFloorMod));
            return null;
        }
        ChronoField chronoField = ChronoField.DAY_OF_WEEK;
        if (!map.containsKey(chronoField)) {
            return null;
        }
        int iFloorMod = Math.floorMod(chronoField.b.a(((Long) map.get(chronoField)).longValue(), chronoField) - sVar.f87177a.getValue(), 7) + 1;
        j$.time.chrono.j jVarO = j$.time.chrono.j.o(b0Var);
        ChronoField chronoField2 = ChronoField.YEAR;
        if (!map.containsKey(chronoField2)) {
            if ((oVar != s.f87176h && oVar != a.FOREVER) || !map.containsKey(sVar.f87181f) || !map.containsKey(sVar.f87180e)) {
                return null;
            }
            r rVar = sVar.f87181f;
            int iA = rVar.f87174e.a(((Long) map.get(rVar)).longValue(), sVar.f87181f);
            if (c0Var == c0.LENIENT) {
                chronoLocalDateB = e(jVarO, iA, 1, iFloorMod).b(Math.subtractExact(((Long) map.get(sVar.f87180e)).longValue(), 1L), (o) aVar);
            } else {
                r rVar2 = sVar.f87180e;
                ChronoLocalDate chronoLocalDateE = e(jVarO, iA, rVar2.f87174e.a(((Long) map.get(rVar2)).longValue(), sVar.f87180e), iFloorMod);
                if (c0Var == c0.STRICT && c(chronoLocalDateE) != iA) {
                    j$.time.g.a("Strict mode rejected resolved date as it is in a different week-based-year");
                    return null;
                }
                chronoLocalDateB = chronoLocalDateE;
            }
            map.remove(this);
            map.remove(sVar.f87181f);
            map.remove(sVar.f87180e);
            map.remove(chronoField);
            return chronoLocalDateB;
        }
        int iA2 = chronoField2.b.a(((Long) map.get(chronoField2)).longValue(), chronoField2);
        a aVar2 = a.MONTHS;
        if (oVar == aVar2) {
            ChronoField chronoField3 = ChronoField.MONTH_OF_YEAR;
            if (map.containsKey(chronoField3)) {
                long jLongValue2 = ((Long) map.get(chronoField3)).longValue();
                long j2 = intExact;
                if (c0Var == c0.LENIENT) {
                    ChronoLocalDate chronoLocalDateB4 = jVarO.I(iA2, 1, 1).b(Math.subtractExact(jLongValue2, 1L), (o) aVar2);
                    int iB = b(chronoLocalDateB4);
                    int iG = chronoLocalDateB4.g(ChronoField.DAY_OF_MONTH);
                    chronoLocalDateB3 = chronoLocalDateB4.b(Math.addExact(Math.multiplyExact(Math.subtractExact(j2, a(h(iG, iB), iG)), 7L), iFloorMod - b(chronoLocalDateB4)), (o) a.DAYS);
                } else {
                    ChronoLocalDate chronoLocalDateI = jVarO.I(iA2, chronoField3.b.a(jLongValue2, chronoField3), 1);
                    long jA = qVar.a(j2, this);
                    int iB2 = b(chronoLocalDateI);
                    int iG2 = chronoLocalDateI.g(ChronoField.DAY_OF_MONTH);
                    ChronoLocalDate chronoLocalDateB5 = chronoLocalDateI.b((((int) (jA - ((long) a(h(iG2, iB2), iG2)))) * 7) + (iFloorMod - b(chronoLocalDateI)), (o) a.DAYS);
                    if (c0Var == c0.STRICT && chronoLocalDateB5.j(chronoField3) != jLongValue2) {
                        j$.time.g.a("Strict mode rejected resolved date as it is in a different month");
                        return null;
                    }
                    chronoLocalDateB3 = chronoLocalDateB5;
                }
                map.remove(this);
                map.remove(chronoField2);
                map.remove(chronoField3);
                map.remove(chronoField);
                return chronoLocalDateB3;
            }
        }
        if (oVar != a.YEARS) {
            return null;
        }
        long j3 = intExact;
        ChronoLocalDate chronoLocalDateI2 = jVarO.I(iA2, 1, 1);
        if (c0Var == c0.LENIENT) {
            int iB3 = b(chronoLocalDateI2);
            int iG3 = chronoLocalDateI2.g(ChronoField.DAY_OF_YEAR);
            chronoLocalDateB2 = chronoLocalDateI2.b(Math.addExact(Math.multiplyExact(Math.subtractExact(j3, a(h(iG3, iB3), iG3)), 7L), iFloorMod - b(chronoLocalDateI2)), (o) a.DAYS);
        } else {
            long jA2 = qVar.a(j3, this);
            int iB4 = b(chronoLocalDateI2);
            int iG4 = chronoLocalDateI2.g(ChronoField.DAY_OF_YEAR);
            ChronoLocalDate chronoLocalDateB6 = chronoLocalDateI2.b((((int) (jA2 - ((long) a(h(iG4, iB4), iG4)))) * 7) + (iFloorMod - b(chronoLocalDateI2)), (o) a.DAYS);
            if (c0Var == c0.STRICT && chronoLocalDateB6.j(chronoField2) != iA2) {
                j$.time.g.a("Strict mode rejected resolved date as it is in a different year");
                return null;
            }
            chronoLocalDateB2 = chronoLocalDateB6;
        }
        map.remove(this);
        map.remove(chronoField2);
        map.remove(chronoField);
        return chronoLocalDateB2;
    }

    @Override // j$.time.temporal.TemporalField
    public final long H(TemporalAccessor temporalAccessor) {
        int iC;
        a aVar = a.WEEKS;
        o oVar = this.f87173d;
        if (oVar == aVar) {
            iC = b(temporalAccessor);
        } else if (oVar == a.MONTHS) {
            int iB = b(temporalAccessor);
            int iG = temporalAccessor.g(ChronoField.DAY_OF_MONTH);
            iC = a(h(iG, iB), iG);
        } else if (oVar == a.YEARS) {
            int iB2 = b(temporalAccessor);
            int iG2 = temporalAccessor.g(ChronoField.DAY_OF_YEAR);
            iC = a(h(iG2, iB2), iG2);
        } else if (oVar == s.f87176h) {
            iC = d(temporalAccessor);
        } else {
            if (oVar != a.FOREVER) {
                throw new IllegalStateException("unreachable, rangeUnit: " + oVar + ", this: " + this);
            }
            iC = c(temporalAccessor);
        }
        return iC;
    }

    @Override // j$.time.temporal.TemporalField
    public final Temporal N(Temporal temporal, long j2) {
        int iA = this.f87174e.a(j2, this);
        int iG = temporal.g(this);
        if (iA == iG) {
            return temporal;
        }
        if (this.f87173d != a.FOREVER) {
            return temporal.b(iA - iG, this.f87172c);
        }
        s sVar = this.b;
        return e(j$.time.chrono.j.o(temporal), (int) j2, temporal.g(sVar.f87180e), temporal.g(sVar.f87178c));
    }

    public final int b(TemporalAccessor temporalAccessor) {
        return Math.floorMod(temporalAccessor.g(ChronoField.DAY_OF_WEEK) - this.b.f87177a.getValue(), 7) + 1;
    }

    public final int c(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        int iG = temporalAccessor.g(ChronoField.YEAR);
        ChronoField chronoField = ChronoField.DAY_OF_YEAR;
        int iG2 = temporalAccessor.g(chronoField);
        int iH = h(iG2, iB);
        int iA = a(iH, iG2);
        if (iA == 0) {
            return iG - 1;
        }
        return iA >= a(iH, ((int) temporalAccessor.k(chronoField).f87166d) + this.b.b) ? iG + 1 : iG;
    }

    public final int d(TemporalAccessor temporalAccessor) {
        int iA;
        int iB = b(temporalAccessor);
        ChronoField chronoField = ChronoField.DAY_OF_YEAR;
        int iG = temporalAccessor.g(chronoField);
        int iH = h(iG, iB);
        int iA2 = a(iH, iG);
        if (iA2 == 0) {
            return d(j$.time.chrono.j.o(temporalAccessor).D(temporalAccessor).c(iG, (o) a.DAYS));
        }
        return (iA2 <= 50 || iA2 < (iA = a(iH, ((int) temporalAccessor.k(chronoField).f87166d) + this.b.b))) ? iA2 : (iA2 - iA) + 1;
    }

    public final ChronoLocalDate e(j$.time.chrono.j jVar, int i2, int i3, int i4) {
        ChronoLocalDate chronoLocalDateI = jVar.I(i2, 1, 1);
        int iH = h(1, b(chronoLocalDateI));
        return chronoLocalDateI.b(((Math.min(i3, a(iH, chronoLocalDateI.M() + this.b.b) - 1) - 1) * 7) + (i4 - 1) + (-iH), (o) a.DAYS);
    }

    public final q f(TemporalAccessor temporalAccessor, ChronoField chronoField) {
        int iH = h(temporalAccessor.g(chronoField), b(temporalAccessor));
        q qVarK = temporalAccessor.k(chronoField);
        return q.f(a(iH, (int) qVarK.f87164a), a(iH, (int) qVarK.f87166d));
    }

    public final q g(TemporalAccessor temporalAccessor) {
        ChronoField chronoField = ChronoField.DAY_OF_YEAR;
        if (!temporalAccessor.h(chronoField)) {
            return f87169h;
        }
        int iB = b(temporalAccessor);
        int iG = temporalAccessor.g(chronoField);
        int iH = h(iG, iB);
        int iA = a(iH, iG);
        if (iA == 0) {
            return g(j$.time.chrono.j.o(temporalAccessor).D(temporalAccessor).c(iG + 7, (o) a.DAYS));
        }
        int i2 = (int) temporalAccessor.k(chronoField).f87166d;
        int iA2 = a(iH, this.b.b + i2);
        return iA >= iA2 ? g(j$.time.chrono.j.o(temporalAccessor).D(temporalAccessor).b((i2 - iG) + 8, (o) a.DAYS)) : q.f(1L, iA2 - 1);
    }

    public final int h(int i2, int i3) {
        int iFloorMod = Math.floorMod(i2 - i3, 7);
        return iFloorMod + 1 > this.b.b ? 7 - iFloorMod : -iFloorMod;
    }

    @Override // j$.time.temporal.TemporalField
    public final boolean isDateBased() {
        return true;
    }

    @Override // j$.time.temporal.TemporalField
    public final boolean p(TemporalAccessor temporalAccessor) {
        if (!temporalAccessor.h(ChronoField.DAY_OF_WEEK)) {
            return false;
        }
        a aVar = a.WEEKS;
        o oVar = this.f87173d;
        if (oVar == aVar) {
            return true;
        }
        if (oVar == a.MONTHS) {
            return temporalAccessor.h(ChronoField.DAY_OF_MONTH);
        }
        if (oVar == a.YEARS) {
            return temporalAccessor.h(ChronoField.DAY_OF_YEAR);
        }
        if (oVar == s.f87176h) {
            return temporalAccessor.h(ChronoField.DAY_OF_YEAR);
        }
        if (oVar == a.FOREVER) {
            return temporalAccessor.h(ChronoField.YEAR);
        }
        return false;
    }

    @Override // j$.time.temporal.TemporalField
    public final q range() {
        return this.f87174e;
    }

    public final String toString() {
        return this.f87171a + "[" + this.b.toString() + "]";
    }

    @Override // j$.time.temporal.TemporalField
    public final q y(TemporalAccessor temporalAccessor) {
        a aVar = a.WEEKS;
        o oVar = this.f87173d;
        if (oVar == aVar) {
            return this.f87174e;
        }
        if (oVar == a.MONTHS) {
            return f(temporalAccessor, ChronoField.DAY_OF_MONTH);
        }
        if (oVar == a.YEARS) {
            return f(temporalAccessor, ChronoField.DAY_OF_YEAR);
        }
        if (oVar == s.f87176h) {
            return g(temporalAccessor);
        }
        if (oVar == a.FOREVER) {
            return ChronoField.YEAR.b;
        }
        throw new IllegalStateException("unreachable, rangeUnit: " + oVar + ", this: " + this);
    }
}
