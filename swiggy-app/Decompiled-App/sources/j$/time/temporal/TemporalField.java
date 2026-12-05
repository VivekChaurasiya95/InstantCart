package j$.time.temporal;

import j$.time.format.b0;
import j$.time.format.c0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public interface TemporalField {
    default TemporalAccessor C(Map map, b0 b0Var, c0 c0Var) {
        return null;
    }

    long H(TemporalAccessor temporalAccessor);

    Temporal N(Temporal temporal, long j2);

    boolean isDateBased();

    boolean p(TemporalAccessor temporalAccessor);

    q range();

    q y(TemporalAccessor temporalAccessor);
}
