package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.o0;
import com.google.common.collect.ImmutableMap;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18750a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0 f18751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImmutableMap f18752d;

    public k(o0 o0Var, int i2, int i3, ImmutableMap immutableMap) {
        this.f18750a = i2;
        this.b = i3;
        this.f18751c = o0Var;
        this.f18752d = ImmutableMap.c(immutableMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f18750a == kVar.f18750a && this.b == kVar.b && this.f18751c.equals(kVar.f18751c) && this.f18752d.equals(kVar.f18752d);
    }

    public final int hashCode() {
        return this.f18752d.hashCode() + ((this.f18751c.hashCode() + ((((217 + this.f18750a) * 31) + this.b) * 31)) * 31);
    }
}
