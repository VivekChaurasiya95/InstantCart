package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.Month;
import j$.time.ZoneId;
import j$.time.ZonedDateTime;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f87023c = new q();
    private static final long serialVersionUID = -1440403870442975015L;

    private q() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.j
    public final int A(k kVar, int i2) {
        if (kVar instanceof r) {
            return kVar == r.CE ? i2 : 1 - i2;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate D(TemporalAccessor temporalAccessor) {
        return LocalDate.C(temporalAccessor);
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate E() {
        return LocalDate.C(LocalDate.U(new j$.time.a(ZoneId.systemDefault())));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDateTime F(TemporalAccessor temporalAccessor) {
        return LocalDateTime.y(temporalAccessor);
    }

    @Override // j$.time.chrono.a
    public final void H(Map map, j$.time.format.c0 c0Var) {
        ChronoField chronoField = ChronoField.PROLEPTIC_MONTH;
        Long l2 = (Long) map.remove(chronoField);
        if (l2 != null) {
            if (c0Var != j$.time.format.c0.LENIENT) {
                chronoField.P(l2.longValue());
            }
            a.p(map, ChronoField.MONTH_OF_YEAR, ((int) Math.floorMod(l2.longValue(), 12L)) + 1);
            a.p(map, ChronoField.YEAR, Math.floorDiv(l2.longValue(), 12L));
        }
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate I(int i2, int i3, int i4) {
        return LocalDate.of(i2, i3, i4);
    }

    @Override // j$.time.chrono.a, j$.time.chrono.j
    public final ChronoLocalDate K(Map map, j$.time.format.c0 c0Var) {
        return (LocalDate) super.K(map, c0Var);
    }

    @Override // j$.time.chrono.j
    public final ChronoZonedDateTime L(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return ZonedDateTime.p(instant.getEpochSecond(), instant.getNano(), zoneId);
    }

    @Override // j$.time.chrono.a
    public final ChronoLocalDate N(Map map, j$.time.format.c0 c0Var) {
        ChronoField chronoField = ChronoField.YEAR;
        int iA = chronoField.b.a(((Long) map.remove(chronoField)).longValue(), chronoField);
        boolean z = true;
        if (c0Var == j$.time.format.c0.LENIENT) {
            return LocalDate.of(iA, 1, 1).Y(Math.subtractExact(((Long) map.remove(ChronoField.MONTH_OF_YEAR)).longValue(), 1L)).X(Math.subtractExact(((Long) map.remove(ChronoField.DAY_OF_MONTH)).longValue(), 1L));
        }
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        int iA2 = chronoField2.b.a(((Long) map.remove(chronoField2)).longValue(), chronoField2);
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        int iA3 = chronoField3.b.a(((Long) map.remove(chronoField3)).longValue(), chronoField3);
        if (c0Var == j$.time.format.c0.SMART) {
            if (iA2 == 4 || iA2 == 6 || iA2 == 9 || iA2 == 11) {
                iA3 = Math.min(iA3, 30);
            } else if (iA2 == 2) {
                Month month = Month.FEBRUARY;
                long j2 = iA;
                int i2 = j$.time.r.b;
                if ((3 & j2) != 0 || (j2 % 100 == 0 && j2 % 400 != 0)) {
                    z = false;
                }
                iA3 = Math.min(iA3, month.y(z));
            }
        }
        return LocalDate.of(iA, iA2, iA3);
    }

    @Override // j$.time.chrono.j
    public final boolean O(long j2) {
        if ((3 & j2) == 0) {
            return j2 % 100 != 0 || j2 % 400 == 0;
        }
        return false;
    }

    @Override // j$.time.chrono.a
    public final ChronoLocalDate P(Map map, j$.time.format.c0 c0Var) {
        ChronoField chronoField = ChronoField.YEAR_OF_ERA;
        Long l2 = (Long) map.remove(chronoField);
        if (l2 != null) {
            if (c0Var != j$.time.format.c0.LENIENT) {
                chronoField.P(l2.longValue());
            }
            Long l3 = (Long) map.remove(ChronoField.ERA);
            if (l3 == null) {
                ChronoField chronoField2 = ChronoField.YEAR;
                Long l4 = (Long) map.get(chronoField2);
                if (c0Var != j$.time.format.c0.STRICT) {
                    a.p(map, chronoField2, (l4 == null || l4.longValue() > 0) ? l2.longValue() : Math.subtractExact(1L, l2.longValue()));
                } else if (l4 != null) {
                    long jLongValue = l4.longValue();
                    long jLongValue2 = l2.longValue();
                    if (jLongValue <= 0) {
                        jLongValue2 = Math.subtractExact(1L, jLongValue2);
                    }
                    a.p(map, chronoField2, jLongValue2);
                } else {
                    map.put(chronoField, l2);
                }
            } else if (l3.longValue() == 1) {
                a.p(map, ChronoField.YEAR, l2.longValue());
            } else {
                if (l3.longValue() != 0) {
                    j$.time.g.i("Invalid value for era: ", l3);
                    return null;
                }
                a.p(map, ChronoField.YEAR, Math.subtractExact(1L, l2.longValue()));
            }
        } else {
            ChronoField chronoField3 = ChronoField.ERA;
            if (map.containsKey(chronoField3)) {
                chronoField3.P(((Long) map.get(chronoField3)).longValue());
            }
        }
        return null;
    }

    @Override // j$.time.chrono.j
    public final String getId() {
        return "ISO";
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate n(long j2) {
        return LocalDate.ofEpochDay(j2);
    }

    @Override // j$.time.chrono.j
    public final String r() {
        return "iso8601";
    }

    @Override // j$.time.chrono.j
    public final ChronoZonedDateTime s(TemporalAccessor temporalAccessor) {
        return ZonedDateTime.y(temporalAccessor);
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate t(int i2, int i3) {
        return LocalDate.V(i2, i3);
    }

    @Override // j$.time.chrono.j
    public final j$.time.temporal.q w(ChronoField chronoField) {
        return chronoField.b;
    }

    public Object writeReplace() {
        return new c0((byte) 1, this);
    }

    @Override // j$.time.chrono.j
    public final List x() {
        return j$.time.c.c(r.values());
    }

    @Override // j$.time.chrono.j
    public final k z(int i2) {
        if (i2 == 0) {
            return r.BCE;
        }
        if (i2 == 1) {
            return r.CE;
        }
        j$.time.g.b("Invalid era: ", i2);
        return null;
    }
}
