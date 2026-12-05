package com.bumptech.glide.load.engine.bitmap_recycle;

/* JADX INFO: loaded from: classes.dex */
public final class f implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f15155a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Class f15156c;

    public f(g gVar) {
        this.f15155a = gVar;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.j
    public final void a() {
        this.f15155a.Y(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.b == fVar.b && this.f15156c == fVar.f15156c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.b * 31;
        Class cls = this.f15156c;
        return i2 + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.b + "array=" + this.f15156c + '}';
    }
}
