package j$.time.temporal;

import j$.time.DateTimeException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public interface TemporalAccessor {
    default Object d(TemporalQuery temporalQuery) {
        if (temporalQuery == n.f87158a || temporalQuery == n.b || temporalQuery == n.f87159c) {
            return null;
        }
        return temporalQuery.queryFrom(this);
    }

    default int g(TemporalField temporalField) {
        q qVarK = k(temporalField);
        if (!qVarK.d()) {
            throw new p("Invalid field " + temporalField + " for get() method, use getLong() instead");
        }
        long j2 = j(temporalField);
        if (qVarK.e(j2)) {
            return (int) j2;
        }
        throw new DateTimeException("Invalid value for " + temporalField + " (valid values " + qVarK + "): " + j2);
    }

    boolean h(TemporalField temporalField);

    long j(TemporalField temporalField);

    default q k(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            Objects.requireNonNull(temporalField, "field");
            return temporalField.y(this);
        }
        if (h(temporalField)) {
            return ((ChronoField) temporalField).b;
        }
        throw new p(j$.time.b.a("Unsupported field: ", temporalField));
    }
}
