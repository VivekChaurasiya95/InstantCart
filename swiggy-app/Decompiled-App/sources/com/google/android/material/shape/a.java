package com.google.android.material.shape;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f22297a;

    public a(float f2) {
        this.f22297a = f2;
    }

    @Override // com.google.android.material.shape.c
    public final float a(RectF rectF) {
        return this.f22297a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f22297a == ((a) obj).f22297a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f22297a)});
    }
}
