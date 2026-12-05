package com.swiggy.android.dw.schema.model.v2.properties;

import androidx.camera.camera2.internal.l;
import com.swiggy.android.dw.schema.model.v2.h1;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class d extends h {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f26085e = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new h1(7)), null};
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f26086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26087d;

    public /* synthetic */ d(float f2, int i2, int i3, List list) {
        if (2 != (i2 & 2)) {
            a2.b(i2, 2, b.f26084a.getDescriptor());
            throw null;
        }
        this.b = (i2 & 1) == 0 ? 1.0f : f2;
        this.f26086c = list;
        if ((i2 & 4) == 0) {
            this.f26087d = 0;
        } else {
            this.f26087d = i3;
        }
    }

    @Override // com.swiggy.android.dw.schema.model.v2.properties.h
    public final float a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.b, dVar.b) == 0 && Intrinsics.e(this.f26086c, dVar.f26086c) && this.f26087d == dVar.f26087d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26087d) + l.d(Float.hashCode(this.b) * 31, 31, this.f26086c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LinearGradient(width=");
        sb.append(this.b);
        sb.append(", colors=");
        sb.append(this.f26086c);
        sb.append(", angle=");
        return l.r(sb, this.f26087d, ")");
    }

    public d(float f2, int i2, List list) {
        list.getClass();
        this.b = f2;
        this.f26086c = list;
        this.f26087d = i2;
    }
}
