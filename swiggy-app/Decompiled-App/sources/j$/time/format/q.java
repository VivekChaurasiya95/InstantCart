package j$.time.format;

import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalField;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TemporalField f87102a;
    public final d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f87103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile i f87104d;

    public q(TemporalField temporalField, d0 d0Var, z zVar) {
        this.f87102a = temporalField;
        this.b = d0Var;
        this.f87103c = zVar;
    }

    @Override // j$.time.format.e
    public final boolean p(w wVar, StringBuilder sb) {
        Long lA = wVar.a(this.f87102a);
        DateTimeFormatter dateTimeFormatter = wVar.b;
        if (lA == null) {
            return false;
        }
        j$.time.chrono.j jVar = (j$.time.chrono.j) wVar.f87122a.d(j$.time.temporal.n.b);
        String strC = (jVar == null || jVar == j$.time.chrono.q.f87023c) ? this.f87103c.c(this.f87102a, lA.longValue(), this.b, dateTimeFormatter.b) : this.f87103c.b(jVar, this.f87102a, lA.longValue(), this.b, dateTimeFormatter.b);
        if (strC != null) {
            sb.append(strC);
            return true;
        }
        if (this.f87104d == null) {
            this.f87104d = new i(this.f87102a, 1, 19, SignStyle.NORMAL);
        }
        return this.f87104d.p(wVar, sb);
    }

    public final String toString() {
        d0 d0Var = d0.FULL;
        d0 d0Var2 = this.b;
        TemporalField temporalField = this.f87102a;
        if (d0Var2 == d0Var) {
            return "Text(" + temporalField + ")";
        }
        return "Text(" + temporalField + "," + d0Var2 + ")";
    }

    @Override // j$.time.format.e
    public final int y(u uVar, CharSequence charSequence, int i2) {
        z zVar = this.f87103c;
        TemporalField temporalField = this.f87102a;
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            throw new IndexOutOfBoundsException();
        }
        boolean z = uVar.f87116c;
        DateTimeFormatter dateTimeFormatter = uVar.f87115a;
        d0 d0Var = z ? this.b : null;
        j$.time.chrono.j jVar = uVar.c().f87061c;
        if (jVar == null && (jVar = uVar.f87115a.f87046e) == null) {
            jVar = j$.time.chrono.q.f87023c;
        }
        j$.time.chrono.j jVar2 = jVar;
        Iterator itE = (jVar2 == null || jVar2 == j$.time.chrono.q.f87023c) ? zVar.e(temporalField, d0Var, dateTimeFormatter.b) : zVar.d(jVar2, temporalField, d0Var, dateTimeFormatter.b);
        if (itE != null) {
            while (itE.hasNext()) {
                Map.Entry entry = (Map.Entry) itE.next();
                String str = (String) entry.getKey();
                if (uVar.g(str, 0, charSequence, i2, str.length())) {
                    return uVar.f(this.f87102a, ((Long) entry.getValue()).longValue(), i2, str.length() + i2);
                }
            }
            if (temporalField == ChronoField.ERA && !uVar.f87116c) {
                for (j$.time.chrono.k kVar : jVar2.x()) {
                    String string = kVar.toString();
                    if (uVar.g(string, 0, charSequence, i2, string.length())) {
                        return uVar.f(this.f87102a, kVar.getValue(), i2, string.length() + i2);
                    }
                }
            }
            if (uVar.f87116c) {
                return ~i2;
            }
        }
        if (this.f87104d == null) {
            this.f87104d = new i(this.f87102a, 1, 19, SignStyle.NORMAL);
        }
        return this.f87104d.y(uVar, charSequence, i2);
    }
}
