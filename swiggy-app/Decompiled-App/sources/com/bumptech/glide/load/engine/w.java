package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class w implements com.bumptech.glide.load.d {
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f15304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class f15305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.bumptech.glide.load.d f15306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f15307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.bumptech.glide.load.g f15308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f15309j;

    public w(Object obj, com.bumptech.glide.load.d dVar, int i2, int i3, Map map, Class cls, Class cls2, com.bumptech.glide.load.g gVar) {
        com.bumptech.glide.e.h(obj, "Argument must not be null");
        this.b = obj;
        com.bumptech.glide.e.h(dVar, "Signature must not be null");
        this.f15306g = dVar;
        this.f15302c = i2;
        this.f15303d = i3;
        com.bumptech.glide.e.h(map, "Argument must not be null");
        this.f15307h = map;
        com.bumptech.glide.e.h(cls, "Resource class must not be null");
        this.f15304e = cls;
        com.bumptech.glide.e.h(cls2, "Transcode class must not be null");
        this.f15305f = cls2;
        com.bumptech.glide.e.h(gVar, "Argument must not be null");
        this.f15308i = gVar;
    }

    @Override // com.bumptech.glide.load.d
    public final void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.d
    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.b.equals(wVar.b) && this.f15306g.equals(wVar.f15306g) && this.f15303d == wVar.f15303d && this.f15302c == wVar.f15302c && this.f15307h.equals(wVar.f15307h) && this.f15304e.equals(wVar.f15304e) && this.f15305f.equals(wVar.f15305f) && this.f15308i.equals(wVar.f15308i)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.d
    public final int hashCode() {
        if (this.f15309j == 0) {
            int iHashCode = this.b.hashCode();
            this.f15309j = iHashCode;
            int iHashCode2 = ((((this.f15306g.hashCode() + (iHashCode * 31)) * 31) + this.f15302c) * 31) + this.f15303d;
            this.f15309j = iHashCode2;
            int iHashCode3 = this.f15307h.hashCode() + (iHashCode2 * 31);
            this.f15309j = iHashCode3;
            int iHashCode4 = this.f15304e.hashCode() + (iHashCode3 * 31);
            this.f15309j = iHashCode4;
            int iHashCode5 = this.f15305f.hashCode() + (iHashCode4 * 31);
            this.f15309j = iHashCode5;
            this.f15309j = this.f15308i.b.hashCode() + (iHashCode5 * 31);
        }
        return this.f15309j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.f15302c + ", height=" + this.f15303d + ", resourceClass=" + this.f15304e + ", transcodeClass=" + this.f15305f + ", signature=" + this.f15306g + ", hashCode=" + this.f15309j + ", transformations=" + this.f15307h + ", options=" + this.f15308i + '}';
    }
}
