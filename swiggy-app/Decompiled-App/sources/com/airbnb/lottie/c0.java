package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f14140a;
    public final Throwable b;

    public c0(j jVar) {
        this.f14140a = jVar;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        j jVar = this.f14140a;
        if (jVar != null && jVar == c0Var.f14140a) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || c0Var.b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14140a, this.b});
    }

    public c0(Throwable th) {
        this.b = th;
        this.f14140a = null;
    }
}
