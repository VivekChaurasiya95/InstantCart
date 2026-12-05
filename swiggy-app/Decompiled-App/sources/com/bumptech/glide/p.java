package com.bumptech.glide;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.bumptech.glide.request.transition.e f15532a = com.bumptech.glide.request.transition.c.b;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final p clone() {
        try {
            return (p) super.clone();
        } catch (CloneNotSupportedException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        com.bumptech.glide.request.transition.e eVar = this.f15532a;
        com.bumptech.glide.request.transition.e eVar2 = ((p) obj).f15532a;
        char[] cArr = com.bumptech.glide.util.n.f15618a;
        return eVar.equals(eVar2);
    }
}
