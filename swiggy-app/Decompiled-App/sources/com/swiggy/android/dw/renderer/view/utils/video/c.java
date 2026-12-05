package com.swiggy.android.dw.renderer.view.utils.video;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f25837a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25840e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f25837a == cVar.f25837a && Float.compare(this.b, cVar.b) == 0 && this.f25838c == cVar.f25838c && this.f25839d == cVar.f25839d && this.f25840e == cVar.f25840e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25840e) + w.c(w.c(a1.c(this.b, Long.hashCode(this.f25837a) * 31, 31), 31, this.f25838c), 31, this.f25839d);
    }

    public final String toString() {
        return "VideoState(currentPosition=" + this.f25837a + ", volume=" + this.b + ", playWhenReady=" + this.f25838c + ", isInitialisedWithVideoDataModel=" + this.f25839d + ", playCount=" + this.f25840e + ")";
    }
}
