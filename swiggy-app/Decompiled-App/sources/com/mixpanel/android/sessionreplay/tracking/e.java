package com.mixpanel.android.sessionreplay.tracking;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f23805a;
    public final d b;

    public e(Bitmap bitmap, d dVar) {
        dVar.getClass();
        this.f23805a = bitmap;
        this.b = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f23805a.equals(eVar.f23805a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f23805a.hashCode() * 31);
    }

    public final String toString() {
        return "BitmapWithScale(bitmap=" + this.f23805a + ", scale=" + this.b + ")";
    }
}
