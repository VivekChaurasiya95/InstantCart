package com.airbnb.lottie.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14260a;

    public /* synthetic */ r(String str) {
        this.f14260a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return Intrinsics.e(this.f14260a, ((r) obj).f14260a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14260a.hashCode();
    }

    public final String toString() {
        return w.D("Url(url=", this.f14260a, ")");
    }
}
