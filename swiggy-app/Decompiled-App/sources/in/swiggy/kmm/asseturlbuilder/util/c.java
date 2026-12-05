package in.swiggy.kmm.asseturlbuilder.util;

import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f84695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f84696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f84697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f84698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile String f84699i = "NOT CACHED";

    public c(String str, e eVar, f fVar, e eVar2, e eVar3) {
        this.f84694d = str;
        d dVar = e.f84700c;
        this.f84695e = eVar == null ? e.f84700c : eVar;
        this.f84696f = fVar == null ? f.f84702d : fVar;
        this.f84697g = eVar2 == null ? e.f84700c : eVar2;
        this.f84698h = eVar3 == null ? e.f84700c : eVar3;
    }

    @Override // in.swiggy.kmm.asseturlbuilder.util.a
    public final String a() {
        e eVar = this.f84695e;
        if (eVar.b != "NOT CACHED") {
            return eVar.b;
        }
        String strB = in.swiggy.dls.componentkit.view.recycler.c.b(eVar.f84693a);
        eVar.b = strB;
        return strB;
    }

    @Override // in.swiggy.kmm.asseturlbuilder.util.a
    public final String b() {
        if (this.f84699i != "NOT CACHED") {
            return this.f84699i;
        }
        e eVar = this.f84698h;
        StringBuilder sb = new StringBuilder();
        String str = this.f84694d;
        if (str != null) {
            sb.append(str);
            sb.append(':');
        }
        e eVar2 = this.f84697g;
        String strA = this.f84695e.a();
        if (strA != null) {
            sb.append("//");
            sb.append(strA);
        }
        String strA2 = this.f84696f.a();
        if (strA2 != null) {
            sb.append(strA2);
        }
        eVar2.getClass();
        if (eVar2.a() != null) {
            sb.append('?');
            sb.append(eVar2.a());
        }
        eVar.getClass();
        if (eVar.a() != null) {
            sb.append('#');
            sb.append(eVar.a());
        }
        String string = sb.toString();
        this.f84699i = string;
        return string;
    }

    @Override // in.swiggy.kmm.asseturlbuilder.util.a
    public final String c() {
        return this.f84695e.a();
    }

    @Override // in.swiggy.kmm.asseturlbuilder.util.a
    public final List d() {
        f fVar = this.f84696f;
        fVar.b();
        return fVar.b();
    }

    @Override // in.swiggy.kmm.asseturlbuilder.util.a
    public final String e() {
        return this.f84694d;
    }
}
