package org.bouncycastle.asn1.x9;

import androidx.core.view.d2;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.n0;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f89468a;

    public f(h hVar) {
        this.f89468a = null;
        this.f89468a = hVar.c();
    }

    public static f h(Object obj) {
        if (obj == null || (obj instanceof f)) {
            return (f) obj;
        }
        if (obj instanceof n) {
            return new f((n) obj);
        }
        if (!(obj instanceof byte[])) {
            com.google.gson.internal.c.t("unknown object in getInstance()");
            return null;
        }
        try {
            return new f(n.l((byte[]) obj));
        } catch (Exception e2) {
            d2.q(e2.getMessage(), "unable to parse encoded data: ");
            return null;
        }
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        return this.f89468a;
    }

    public f(org.bouncycastle.asn1.k kVar) {
        this.f89468a = kVar;
    }

    public f(n nVar) {
        this.f89468a = nVar;
    }

    public f() {
        this.f89468a = n0.f89329a;
    }
}
