package com.airbnb.lottie.compose;

import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14258a;

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f14258a.equals(((m) obj).f14258a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14258a.hashCode();
    }

    public final String toString() {
        return w.D("Asset(assetName=", this.f14258a, ")");
    }
}
