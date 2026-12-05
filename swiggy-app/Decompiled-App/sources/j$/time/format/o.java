package j$.time.format;

import j$.time.LocalDate;
import j$.time.chrono.ChronoLocalDate;
import j$.time.temporal.TemporalField;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final LocalDate f87099h = LocalDate.of(2000, 1, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ChronoLocalDate f87100g;

    public o(TemporalField temporalField, int i2, int i3, ChronoLocalDate chronoLocalDate, int i4) {
        super(temporalField, i2, i3, SignStyle.NOT_NEGATIVE, i4);
        this.f87100g = chronoLocalDate;
    }

    @Override // j$.time.format.i
    public final long a(w wVar, long j2) {
        long jAbs = Math.abs(j2);
        ChronoLocalDate chronoLocalDate = this.f87100g;
        long jG = chronoLocalDate != null ? j$.time.chrono.j.o(wVar.f87122a).D(chronoLocalDate).g(this.f87080a) : 0;
        long[] jArr = i.f87079f;
        if (j2 >= jG) {
            long j3 = jArr[this.b];
            if (j2 < jG + j3) {
                return jAbs % j3;
            }
        }
        return jAbs % jArr[this.f87081c];
    }

    @Override // j$.time.format.i
    public final boolean b(u uVar) {
        if (uVar.f87116c) {
            return super.b(uVar);
        }
        return false;
    }

    @Override // j$.time.format.i
    public final int c(final u uVar, long j2, final int i2, final int i3) {
        final o oVar;
        u uVar2;
        final long j3;
        int iG;
        long j4;
        ChronoLocalDate chronoLocalDate = this.f87100g;
        if (chronoLocalDate != null) {
            j$.time.chrono.j jVar = uVar.c().f87061c;
            if (jVar == null && (jVar = uVar.f87115a.f87046e) == null) {
                jVar = j$.time.chrono.q.f87023c;
            }
            iG = jVar.D(chronoLocalDate).g(this.f87080a);
            oVar = this;
            j3 = j2;
            Consumer consumer = new Consumer() { // from class: j$.time.format.n
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f87095a.c(uVar, j3, i2, i3);
                }
            };
            uVar2 = uVar;
            if (uVar2.f87118e == null) {
                uVar2.f87118e = new ArrayList();
            }
            uVar2.f87118e.add(consumer);
        } else {
            oVar = this;
            uVar2 = uVar;
            j3 = j2;
            iG = 0;
        }
        int i4 = i3 - i2;
        int i5 = oVar.b;
        if (i4 != i5 || j3 < 0) {
            j4 = j3;
        } else {
            long j5 = i.f87079f[i5];
            long j6 = iG;
            long j7 = j6 - (j6 % j5);
            long j8 = iG > 0 ? j7 + j3 : j7 - j3;
            j4 = j8 < j6 ? j5 + j8 : j8;
        }
        return uVar2.f(oVar.f87080a, j4, i2, i3);
    }

    @Override // j$.time.format.i
    public final i d() {
        if (this.f87083e == -1) {
            return this;
        }
        return new o(this.f87080a, this.b, this.f87081c, this.f87100g, -1);
    }

    @Override // j$.time.format.i
    public final i e(int i2) {
        return new o(this.f87080a, this.b, this.f87081c, this.f87100g, this.f87083e + i2);
    }

    @Override // j$.time.format.i
    public final String toString() {
        ChronoLocalDate chronoLocalDate = this.f87100g;
        return "ReducedValue(" + this.f87080a + "," + this.b + "," + this.f87081c + "," + (chronoLocalDate != null ? chronoLocalDate : 0) + ")";
    }
}
