package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.LocalDate;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAmount;
import j$.time.temporal.TemporalField;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends c {
    private static final long serialVersionUID = -5207853542612002020L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient m f87019a;
    public final transient int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f87020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f87021d;

    public o(m mVar, long j2) {
        int i2 = (int) j2;
        mVar.Q();
        if (i2 < mVar.f87011e || i2 >= mVar.f87012f) {
            j$.time.g.a("Hijrah date out of range");
            throw null;
        }
        int iBinarySearch = Arrays.binarySearch(mVar.f87010d, i2);
        iBinarySearch = iBinarySearch < 0 ? (-iBinarySearch) - 2 : iBinarySearch;
        int[] iArr = {mVar.S(iBinarySearch), ((mVar.f87013g + iBinarySearch) % 12) + 1, (i2 - mVar.f87010d[iBinarySearch]) + 1};
        this.f87019a = mVar;
        this.b = iArr[0];
        this.f87020c = iArr[1];
        this.f87021d = iArr[2];
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new c0((byte) 6, this);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final k G() {
        return p.AH;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate J(TemporalAmount temporalAmount) {
        return (o) super.J(temporalAmount);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final int M() {
        return this.f87019a.W(this.b, 12);
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate N(long j2) {
        return j2 == 0 ? this : S(Math.addExact(this.b, (int) j2), this.f87020c, this.f87021d);
    }

    public final int P() {
        return this.f87019a.W(this.b, this.f87020c - 1) + this.f87021d;
    }

    @Override // j$.time.chrono.c
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final o C(long j2) {
        return new o(this.f87019a, toEpochDay() + j2);
    }

    @Override // j$.time.chrono.c
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final o H(long j2) {
        if (j2 == 0) {
            return this;
        }
        long j3 = (((long) this.b) * 12) + ((long) (this.f87020c - 1)) + j2;
        m mVar = this.f87019a;
        long jFloorDiv = Math.floorDiv(j3, 12L);
        if (jFloorDiv >= mVar.S(0) && jFloorDiv <= mVar.S(mVar.f87010d.length - 1) - 1) {
            return S((int) jFloorDiv, ((int) Math.floorMod(j3, 12L)) + 1, this.f87021d);
        }
        throw new DateTimeException("Invalid Hijrah year: " + jFloorDiv);
    }

    public final o S(int i2, int i3, int i4) {
        int iU = this.f87019a.U(i2, i3);
        if (i4 > iU) {
            i4 = iU;
        }
        return new o(this.f87019a, i2, i3, i4);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public final o a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return (o) super.a(j2, temporalField);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        this.f87019a.w(chronoField).b(j2, chronoField);
        int i2 = (int) j2;
        switch (n.f87018a[chronoField.ordinal()]) {
            case 1:
                return S(this.b, this.f87020c, i2);
            case 2:
                return C(Math.min(i2, M()) - P());
            case 3:
                return C((j2 - j(ChronoField.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return C(j2 - ((long) (((int) Math.floorMod(toEpochDay() + 3, 7L)) + 1)));
            case 5:
                return C(j2 - j(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return C(j2 - j(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new o(this.f87019a, j2);
            case 8:
                return C((j2 - j(ChronoField.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return S(this.b, i2, this.f87021d);
            case 10:
                return H(j2 - (((((long) this.b) * 12) + ((long) this.f87020c)) - 1));
            case 11:
                if (this.b < 1) {
                    i2 = 1 - i2;
                }
                return S(i2, this.f87020c, this.f87021d);
            case 12:
                return S(i2, this.f87020c, this.f87021d);
            case 13:
                return S(1 - this.b, this.f87020c, this.f87021d);
            default:
                throw new j$.time.temporal.p(j$.time.b.a("Unsupported field: ", temporalField));
        }
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate b(long j2, j$.time.temporal.o oVar) {
        return (o) super.b(j2, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate c(long j2, j$.time.temporal.o oVar) {
        return (o) super.c(j2, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal i(LocalDate localDate) {
        return (o) super.i(localDate);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.b == oVar.b && this.f87020c == oVar.f87020c && this.f87021d == oVar.f87021d && this.f87019a.equals(oVar.f87019a)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j getChronology() {
        return this.f87019a;
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        int i2 = this.b;
        int i3 = this.f87020c;
        int i4 = this.f87021d;
        this.f87019a.getClass();
        return ((i2 & (-2048)) ^ 2100100019) ^ (((i2 << 11) + (i3 << 6)) + i4);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate i(j$.time.temporal.l lVar) {
        return (o) super.i(lVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        int iP;
        int iFloorMod;
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.H(this);
        }
        switch (n.f87018a[((ChronoField) temporalField).ordinal()]) {
            case 1:
                iP = this.f87021d;
                return iP;
            case 2:
                iP = P();
                return iP;
            case 3:
                iFloorMod = (this.f87021d - 1) / 7;
                iP = iFloorMod + 1;
                return iP;
            case 4:
                iFloorMod = (int) Math.floorMod(toEpochDay() + 3, 7L);
                iP = iFloorMod + 1;
                return iP;
            case 5:
                iFloorMod = (this.f87021d - 1) % 7;
                iP = iFloorMod + 1;
                return iP;
            case 6:
                iFloorMod = (P() - 1) % 7;
                iP = iFloorMod + 1;
                return iP;
            case 7:
                return toEpochDay();
            case 8:
                iFloorMod = (P() - 1) / 7;
                iP = iFloorMod + 1;
                return iP;
            case 9:
                iP = this.f87020c;
                return iP;
            case 10:
                return ((((long) this.b) * 12) + ((long) this.f87020c)) - 1;
            case 11:
                iP = this.b;
                return iP;
            case 12:
                iP = this.b;
                return iP;
            case 13:
                return this.b <= 1 ? 0 : 1;
            default:
                throw new j$.time.temporal.p(j$.time.b.a("Unsupported field: ", temporalField));
        }
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.q k(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.y(this);
        }
        if (!h(temporalField)) {
            throw new j$.time.temporal.p(j$.time.b.a("Unsupported field: ", temporalField));
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i2 = n.f87018a[chronoField.ordinal()];
        if (i2 == 1) {
            return j$.time.temporal.q.f(1L, this.f87019a.U(this.b, this.f87020c));
        }
        if (i2 != 2) {
            return i2 != 3 ? this.f87019a.w(chronoField) : j$.time.temporal.q.f(1L, 5L);
        }
        return j$.time.temporal.q.f(1L, M());
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final long toEpochDay() {
        return this.f87019a.T(this.b, this.f87020c, this.f87021d);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final boolean v() {
        return this.f87019a.O(this.b);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal b(long j2, j$.time.temporal.o oVar) {
        return (o) super.b(j2, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal c(long j2, j$.time.temporal.o oVar) {
        return (o) super.c(j2, oVar);
    }

    public o(m mVar, int i2, int i3, int i4) {
        mVar.T(i2, i3, i4);
        this.f87019a = mVar;
        this.b = i2;
        this.f87020c = i3;
        this.f87021d = i4;
    }
}
