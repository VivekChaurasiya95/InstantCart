package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j2 {

    @NotNull
    public static final i2 Companion = new i2();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f26192e = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.swiggy.android.dw.schema.model.v2.h1(22)), null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x2 f26193a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26195d;

    public /* synthetic */ j2(int i2, x2 x2Var, float f2, r6 r6Var, float f3) {
        int i3;
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, h2.f26175a.getDescriptor());
            throw null;
        }
        this.f26193a = x2Var;
        this.b = f2;
        if ((i2 & 4) == 0) {
            r6.Companion.getClass();
            i3 = 2;
        } else {
            i3 = r6Var.f26249a;
        }
        this.f26194c = i3;
        if ((i2 & 8) == 0) {
            this.f26195d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f26195d = f3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) obj;
        return Intrinsics.e(this.f26193a, j2Var.f26193a) && Float.compare(this.b, j2Var.b) == 0 && this.f26194c == j2Var.f26194c && Float.compare(this.f26195d, j2Var.f26195d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26195d) + androidx.camera.camera2.internal.l.b(this.f26194c, androidx.appcompat.widget.a1.c(this.b, this.f26193a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "ImageHighlightStyle(src=" + this.f26193a + ", height=" + this.b + ", verticalAlignment=" + r6.a(this.f26194c) + ", verticalOffset=" + this.f26195d + ")";
    }
}
