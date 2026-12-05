package com.bumptech.glide.util;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class f15615a;
    public Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Class f15616c;

    public l(Class cls, Class cls2, Class cls3) {
        this.f15615a = cls;
        this.b = cls2;
        this.f15616c = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return this.f15615a.equals(lVar.f15615a) && this.b.equals(lVar.b) && n.b(this.f15616c, lVar.f15616c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f15615a.hashCode() * 31)) * 31;
        Class cls = this.f15616c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f15615a + ", second=" + this.b + '}';
    }
}
