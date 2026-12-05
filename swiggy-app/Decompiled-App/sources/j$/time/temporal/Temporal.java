package j$.time.temporal;

import j$.time.LocalDate;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public interface Temporal extends TemporalAccessor {
    Temporal a(long j2, TemporalField temporalField);

    Temporal b(long j2, o oVar);

    default Temporal c(long j2, o oVar) {
        long j3;
        if (j2 == Long.MIN_VALUE) {
            this = b(Long.MAX_VALUE, oVar);
            j3 = 1;
        } else {
            j3 = -j2;
        }
        return this.b(j3, oVar);
    }

    /* JADX INFO: renamed from: e */
    default Temporal i(LocalDate localDate) {
        return localDate.f(this);
    }

    long l(Temporal temporal, o oVar);
}
