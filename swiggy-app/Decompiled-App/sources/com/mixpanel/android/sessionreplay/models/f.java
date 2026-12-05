package com.mixpanel.android.sessionreplay.models;

import android.graphics.Point;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Point f23663a;
    public final Point b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23665d;

    public f(Point point, Point point2, boolean z, String str) {
        point.getClass();
        this.f23663a = point;
        this.b = point2;
        this.f23664c = z;
        this.f23665d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f23663a, fVar.f23663a) && this.b.equals(fVar.b) && this.f23664c == fVar.f23664c && Intrinsics.e(this.f23665d, fVar.f23665d);
    }

    public final int hashCode() {
        int iC = defpackage.w.c((this.b.hashCode() + (this.f23663a.hashCode() * 31)) * 31, 31, this.f23664c);
        String str = this.f23665d;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "RawTouchEvent(start=" + this.f23663a + ", end=" + this.b + ", isSwipe=" + this.f23664c + ", direction=" + this.f23665d + ")";
    }
}
