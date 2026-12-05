package com.nimbusds.jose.shaded.json;

import com.google.android.gms.measurement.internal.x;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f25037e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25038a;
    public g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f25039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f25040d;

    static {
        e eVar = new e();
        eVar.f25038a = false;
        x xVar = i.f25042a;
        eVar.f25039c = xVar;
        eVar.b = xVar;
        eVar.f25040d = i.b;
        f25037e = eVar;
    }

    public final void a(StringBuilder sb, String str) {
        if (!this.f25039c.e(str)) {
            sb.append((CharSequence) str);
            return;
        }
        sb.append('\"');
        e eVar = f.f25041a;
        if (str != null) {
            this.f25040d.i(sb, str);
        }
        sb.append('\"');
    }
}
