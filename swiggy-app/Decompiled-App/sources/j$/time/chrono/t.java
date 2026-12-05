package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f87026c = new t();
    private static final long serialVersionUID = 459996390165777884L;

    private t() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.j
    public final int A(k kVar, int i2) {
        if (!(kVar instanceof w)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        w wVar = (w) kVar;
        int year = (wVar.b.getYear() + i2) - 1;
        if (i2 == 1 || (year >= -999999999 && year <= 999999999 && year >= wVar.b.getYear() && kVar == w.n(LocalDate.of(year, 1, 1)))) {
            return year;
        }
        j$.time.g.a("Invalid yearOfEra value");
        return 0;
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate D(TemporalAccessor temporalAccessor) {
        return temporalAccessor instanceof v ? (v) temporalAccessor : new v(LocalDate.C(temporalAccessor));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate E() {
        return new v(LocalDate.C(LocalDate.U(new j$.time.a(ZoneId.systemDefault()))));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate I(int i2, int i3, int i4) {
        return new v(LocalDate.of(i2, i3, i4));
    }

    @Override // j$.time.chrono.a, j$.time.chrono.j
    public final ChronoLocalDate K(Map map, j$.time.format.c0 c0Var) {
        return (v) super.K(map, c0Var);
    }

    @Override // j$.time.chrono.j
    public final ChronoZonedDateTime L(Instant instant, ZoneId zoneId) {
        return i.C(this, instant, zoneId);
    }

    @Override // j$.time.chrono.j
    public final boolean O(long j2) {
        return q.f87023c.O(j2);
    }

    @Override // j$.time.chrono.a
    public final ChronoLocalDate P(Map map, j$.time.format.c0 c0Var) {
        v vVarR;
        ChronoField chronoField = ChronoField.ERA;
        Long l2 = (Long) map.get(chronoField);
        w wVarP = l2 != null ? w.p(w(chronoField).a(l2.longValue(), chronoField)) : null;
        ChronoField chronoField2 = ChronoField.YEAR_OF_ERA;
        Long l3 = (Long) map.get(chronoField2);
        int iA = l3 != null ? w(chronoField2).a(l3.longValue(), chronoField2) : 0;
        if (wVarP == null && l3 != null && !map.containsKey(ChronoField.YEAR) && c0Var != j$.time.format.c0.STRICT) {
            w[] wVarArr = w.f87032e;
            wVarP = ((w[]) Arrays.copyOf(wVarArr, wVarArr.length))[((w[]) Arrays.copyOf(wVarArr, wVarArr.length)).length - 1];
        }
        if (l3 != null && wVarP != null) {
            ChronoField chronoField3 = ChronoField.MONTH_OF_YEAR;
            if (map.containsKey(chronoField3)) {
                ChronoField chronoField4 = ChronoField.DAY_OF_MONTH;
                if (map.containsKey(chronoField4)) {
                    map.remove(chronoField);
                    map.remove(chronoField2);
                    if (c0Var == j$.time.format.c0.LENIENT) {
                        return new v(LocalDate.of((wVarP.b.getYear() + iA) - 1, 1, 1)).P(Math.subtractExact(((Long) map.remove(chronoField3)).longValue(), 1L), j$.time.temporal.a.MONTHS).P(Math.subtractExact(((Long) map.remove(chronoField4)).longValue(), 1L), j$.time.temporal.a.DAYS);
                    }
                    int iA2 = w(chronoField3).a(((Long) map.remove(chronoField3)).longValue(), chronoField3);
                    int iA3 = w(chronoField4).a(((Long) map.remove(chronoField4)).longValue(), chronoField4);
                    if (c0Var != j$.time.format.c0.SMART) {
                        LocalDate localDate = v.f87028d;
                        LocalDate localDateOf = LocalDate.of((wVarP.b.getYear() + iA) - 1, iA2, iA3);
                        if (!localDateOf.Q(wVarP.b) && wVarP == w.n(localDateOf)) {
                            return new v(wVarP, iA, localDateOf);
                        }
                        j$.time.g.a("year, month, and day not valid for Era");
                        return null;
                    }
                    if (iA < 1) {
                        j$.time.g.b("Invalid YearOfEra: ", iA);
                        return null;
                    }
                    int year = (wVarP.b.getYear() + iA) - 1;
                    try {
                        vVarR = new v(LocalDate.of(year, iA2, iA3));
                    } catch (DateTimeException unused) {
                        vVarR = new v(LocalDate.of(year, iA2, 1)).R(new j$.time.e(5));
                    }
                    if (vVarR.b == wVarP || vVarR.g(ChronoField.YEAR_OF_ERA) <= 1 || iA <= 1) {
                        return vVarR;
                    }
                    throw new DateTimeException("Invalid YearOfEra for Era: " + wVarP + " " + iA);
                }
            }
            ChronoField chronoField5 = ChronoField.DAY_OF_YEAR;
            if (map.containsKey(chronoField5)) {
                map.remove(chronoField);
                map.remove(chronoField2);
                if (c0Var == j$.time.format.c0.LENIENT) {
                    return new v(LocalDate.V((wVarP.b.getYear() + iA) - 1, 1)).P(Math.subtractExact(((Long) map.remove(chronoField5)).longValue(), 1L), j$.time.temporal.a.DAYS);
                }
                int iA4 = w(chronoField5).a(((Long) map.remove(chronoField5)).longValue(), chronoField5);
                LocalDate localDate2 = v.f87028d;
                LocalDate localDate3 = wVarP.b;
                LocalDate localDateV = iA == 1 ? LocalDate.V(localDate3.getYear(), (wVarP.b.N() + iA4) - 1) : LocalDate.V((localDate3.getYear() + iA) - 1, iA4);
                if (!localDateV.Q(wVarP.b) && wVarP == w.n(localDateV)) {
                    return new v(wVarP, iA, localDateV);
                }
                j$.time.g.a("Invalid parameters");
            }
        }
        return null;
    }

    @Override // j$.time.chrono.j
    public final String getId() {
        return "Japanese";
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate n(long j2) {
        return new v(LocalDate.ofEpochDay(j2));
    }

    @Override // j$.time.chrono.j
    public final String r() {
        return "japanese";
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate t(int i2, int i3) {
        return new v(LocalDate.V(i2, i3));
    }

    @Override // j$.time.chrono.j
    public final j$.time.temporal.q w(ChronoField chronoField) {
        switch (s.f87025a[chronoField.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                j$.time.g.d("Unsupported field: ", chronoField);
                return null;
            case 5:
                w[] wVarArr = w.f87032e;
                int year = wVarArr[wVarArr.length - 1].b.getYear();
                int year2 = 1000000000 - wVarArr[wVarArr.length - 1].b.getYear();
                int year3 = wVarArr[0].b.getYear();
                int i2 = 1;
                while (true) {
                    w[] wVarArr2 = w.f87032e;
                    if (i2 >= wVarArr2.length) {
                        return j$.time.temporal.q.g(1L, year2, 999999999 - year);
                    }
                    w wVar = wVarArr2[i2];
                    year2 = Math.min(year2, (wVar.b.getYear() - year3) + 1);
                    year3 = wVar.b.getYear();
                    i2++;
                }
                break;
            case 6:
                w wVar2 = w.f87031d;
                long j2 = ChronoField.DAY_OF_YEAR.b.f87165c;
                long jMin = j2;
                for (w wVar3 : w.f87032e) {
                    long jMin2 = Math.min(jMin, (wVar3.b.M() - wVar3.b.N()) + 1);
                    jMin = wVar3.o() != null ? Math.min(jMin2, wVar3.o().b.N() - 1) : jMin2;
                }
                return j$.time.temporal.q.g(1L, jMin, ChronoField.DAY_OF_YEAR.b.f87166d);
            case 7:
                return j$.time.temporal.q.f(v.f87028d.getYear(), 999999999L);
            case 8:
                long j3 = w.f87031d.f87033a;
                w[] wVarArr3 = w.f87032e;
                return j$.time.temporal.q.f(j3, wVarArr3[wVarArr3.length - 1].f87033a);
            default:
                return chronoField.b;
        }
    }

    public Object writeReplace() {
        return new c0((byte) 1, this);
    }

    @Override // j$.time.chrono.j
    public final List x() {
        w[] wVarArr = w.f87032e;
        return j$.time.c.c((w[]) Arrays.copyOf(wVarArr, wVarArr.length));
    }

    @Override // j$.time.chrono.j
    public final k z(int i2) {
        return w.p(i2);
    }
}
