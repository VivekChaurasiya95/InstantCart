package j$.time.format;

import j$.time.temporal.TemporalField;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f87057d;

    public a(y yVar) {
        this.f87057d = yVar;
    }

    @Override // j$.time.format.z
    public final String b(j$.time.chrono.j jVar, TemporalField temporalField, long j2, d0 d0Var, Locale locale) {
        return this.f87057d.a(j2, d0Var);
    }

    @Override // j$.time.format.z
    public final String c(TemporalField temporalField, long j2, d0 d0Var, Locale locale) {
        return this.f87057d.a(j2, d0Var);
    }

    @Override // j$.time.format.z
    public final Iterator d(j$.time.chrono.j jVar, TemporalField temporalField, d0 d0Var, Locale locale) {
        List list = (List) ((HashMap) this.f87057d.b).get(d0Var);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }

    @Override // j$.time.format.z
    public final Iterator e(TemporalField temporalField, d0 d0Var, Locale locale) {
        List list = (List) ((HashMap) this.f87057d.b).get(d0Var);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }
}
