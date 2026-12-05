package com.bumptech.glide.load.model;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15357a;

    public p(String str) {
        this.f15357a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f15357a.equals(((p) obj).f15357a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15357a.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(new StringBuilder("StringHeaderFactory{value='"), this.f15357a, "'}");
    }
}
