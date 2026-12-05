package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes.dex */
public final class s extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f16680a;

    public s(r rVar) {
        this.f16680a = rVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        c0 c0Var = this.f16680a;
        s sVar = (s) ((d0) obj);
        if (c0Var == null) {
            return sVar.f16680a == null;
        }
        return c0Var.equals(sVar.f16680a);
    }

    public final int hashCode() {
        c0 c0Var = this.f16680a;
        return (c0Var == null ? 0 : c0Var.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f16680a + "}";
    }
}
