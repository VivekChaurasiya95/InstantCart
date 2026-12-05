package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public interface j extends Comparable {
    static j o(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        j jVar = (j) temporalAccessor.d(j$.time.temporal.n.b);
        q qVar = q.f87023c;
        if (jVar != null) {
            return jVar;
        }
        Objects.requireNonNull(qVar, "defaultObj");
        return qVar;
    }

    static j of(String str) {
        ConcurrentHashMap concurrentHashMap = a.f86987a;
        Objects.requireNonNull(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = a.f86987a;
            j jVar = (j) concurrentHashMap2.get(str);
            if (jVar == null) {
                jVar = (j) a.b.get(str);
            }
            if (jVar != null) {
                return jVar;
            }
            if (concurrentHashMap2.get("ISO") != null) {
                for (j jVar2 : ServiceLoader.load(j.class)) {
                    if (str.equals(jVar2.getId()) || str.equals(jVar2.r())) {
                        return jVar2;
                    }
                }
                j$.time.g.a("Unknown chronology: ".concat(str));
                return null;
            }
            m mVar = m.f87008l;
            mVar.getClass();
            a.y(mVar, "Hijrah-umalqura");
            t tVar = t.f87026c;
            tVar.getClass();
            a.y(tVar, "Japanese");
            y yVar = y.f87036c;
            yVar.getClass();
            a.y(yVar, "Minguo");
            e0 e0Var = e0.f86995c;
            e0Var.getClass();
            a.y(e0Var, "ThaiBuddhist");
            try {
                for (a aVar : Arrays.asList(new a[0])) {
                    if (!aVar.getId().equals("ISO")) {
                        a.y(aVar, aVar.getId());
                    }
                }
                q qVar = q.f87023c;
                qVar.getClass();
                a.y(qVar, "ISO");
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    int A(k kVar, int i2);

    ChronoLocalDate D(TemporalAccessor temporalAccessor);

    ChronoLocalDate E();

    default ChronoLocalDateTime F(TemporalAccessor temporalAccessor) {
        try {
            return D(temporalAccessor).atTime(LocalTime.y(temporalAccessor));
        } catch (DateTimeException e2) {
            throw new DateTimeException("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + temporalAccessor.getClass(), e2);
        }
    }

    ChronoLocalDate I(int i2, int i3, int i4);

    ChronoLocalDate K(Map map, j$.time.format.c0 c0Var);

    ChronoZonedDateTime L(Instant instant, ZoneId zoneId);

    boolean O(long j2);

    boolean equals(Object obj);

    String getId();

    int hashCode();

    ChronoLocalDate n(long j2);

    String r();

    default ChronoZonedDateTime s(TemporalAccessor temporalAccessor) {
        try {
            ZoneId zoneIdP = ZoneId.p(temporalAccessor);
            try {
                return L(Instant.from(temporalAccessor), zoneIdP);
            } catch (DateTimeException unused) {
                return i.y(zoneIdP, null, e.p(this, F(temporalAccessor)));
            }
        } catch (DateTimeException e2) {
            throw new DateTimeException("Unable to obtain ChronoZonedDateTime from TemporalAccessor: " + temporalAccessor.getClass(), e2);
        }
    }

    ChronoLocalDate t(int i2, int i3);

    String toString();

    j$.time.temporal.q w(ChronoField chronoField);

    List x();

    k z(int i2);
}
