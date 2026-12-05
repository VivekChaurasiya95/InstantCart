package com.google.android.material.shape;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f22326a;

    public k(float f2) {
        this.f22326a = f2;
    }

    @Override // com.google.android.material.shape.c
    public final float a(RectF rectF) {
        return rectF.height() * this.f22326a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.f22326a == ((k) obj).f22326a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f22326a)});
    }
}
