package j$.time.format;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDate;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TemporalAccessor f87122a;
    public final DateTimeFormatter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87123c;

    /* JADX WARN: Code duplicated, block: B:36:0x0085  */
    /* JADX WARN: Code duplicated, block: B:38:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ba A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x009b, please report this as an issue */
    public w(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        int i2;
        j$.time.chrono.j jVar = dateTimeFormatter.f87046e;
        ZoneId zoneId = dateTimeFormatter.f87047f;
        if (jVar != null || zoneId != null) {
            j$.time.chrono.j jVar2 = (j$.time.chrono.j) temporalAccessor.d(j$.time.temporal.n.b);
            ZoneId zoneId2 = (ZoneId) temporalAccessor.d(j$.time.temporal.n.f87158a);
            ChronoLocalDate chronoLocalDateD = null;
            jVar = Objects.equals(jVar, jVar2) ? null : jVar;
            zoneId = Objects.equals(zoneId, zoneId2) ? null : zoneId;
            if (jVar != null || zoneId != null) {
                j$.time.chrono.j jVar3 = jVar != null ? jVar : jVar2;
                if (zoneId == null) {
                    zoneId2 = zoneId != null ? zoneId : zoneId2;
                    if (jVar != null) {
                        if (temporalAccessor.h(ChronoField.EPOCH_DAY)) {
                            chronoLocalDateD = jVar3.D(temporalAccessor);
                        } else if (jVar == j$.time.chrono.q.f87023c || jVar2 != null) {
                            for (ChronoField chronoField : ChronoField.values()) {
                                if (!chronoField.isDateBased() && temporalAccessor.h(chronoField)) {
                                    j$.time.g.j("Unable to apply override chronology '", jVar, "' because the temporal object being formatted contains date fields but does not represent a whole date: ", temporalAccessor);
                                    throw null;
                                }
                            }
                        }
                    }
                    temporalAccessor = new v(chronoLocalDateD, temporalAccessor, jVar3, zoneId2);
                } else if (temporalAccessor.h(ChronoField.INSTANT_SECONDS)) {
                    j$.time.chrono.q qVar = j$.time.chrono.q.f87023c;
                    if (jVar3 == null) {
                        Objects.requireNonNull(qVar, "defaultObj");
                        jVar3 = qVar;
                    }
                    temporalAccessor = jVar3.L(Instant.from(temporalAccessor), zoneId);
                } else {
                    if (zoneId.normalized() instanceof ZoneOffset) {
                        ChronoField chronoField2 = ChronoField.OFFSET_SECONDS;
                        if (temporalAccessor.h(chronoField2) && temporalAccessor.g(chronoField2) != zoneId.getRules().d(Instant.EPOCH).getTotalSeconds()) {
                            j$.time.g.j("Unable to apply override zone '", zoneId, "' because the temporal object being formatted has a different offset but does not represent an instant: ", temporalAccessor);
                            throw null;
                        }
                    }
                    if (zoneId != null) {
                    }
                    if (jVar != null) {
                        if (temporalAccessor.h(ChronoField.EPOCH_DAY)) {
                            chronoLocalDateD = jVar3.D(temporalAccessor);
                        } else if (jVar == j$.time.chrono.q.f87023c) {
                            while (i2 < r2) {
                                if (!chronoField.isDateBased()) {
                                }
                            }
                        } else {
                            while (i2 < r2) {
                                if (!chronoField.isDateBased()) {
                                }
                            }
                        }
                    }
                    temporalAccessor = new v(chronoLocalDateD, temporalAccessor, jVar3, zoneId2);
                }
            }
        }
        this.f87122a = temporalAccessor;
        this.b = dateTimeFormatter;
    }

    public final Long a(TemporalField temporalField) {
        int i2 = this.f87123c;
        TemporalAccessor temporalAccessor = this.f87122a;
        if (i2 <= 0 || temporalAccessor.h(temporalField)) {
            return Long.valueOf(temporalAccessor.j(temporalField));
        }
        return null;
    }

    public final Object b(TemporalQuery temporalQuery) {
        TemporalAccessor temporalAccessor = this.f87122a;
        Object objD = temporalAccessor.d(temporalQuery);
        if (objD != null || this.f87123c != 0) {
            return objD;
        }
        j$.time.g.j("Unable to extract ", temporalQuery, " from temporal ", temporalAccessor);
        return null;
    }

    public final String toString() {
        return this.f87122a.toString();
    }
}
