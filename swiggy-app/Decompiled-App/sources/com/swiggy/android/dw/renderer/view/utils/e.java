package com.swiggy.android.dw.renderer.view.utils;

import androidx.camera.camera2.internal.l;
import com.swiggy.android.dw.schema.properties.a2;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25825a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a2 f25826c;

    public e(int i2, int i3, a2 a2Var) {
        a2Var.getClass();
        this.f25825a = i2;
        this.b = i3;
        this.f25826c = a2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f25825a == eVar.f25825a && this.b == eVar.b && Intrinsics.e(this.f25826c, eVar.f25826c);
    }

    public final int hashCode() {
        return this.f25826c.hashCode() + l.b(this.b, Integer.hashCode(this.f25825a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("ProcessedHighLight(startIndex=", ", endIndex=", this.f25825a, this.b, ", highlight=");
        sbU.append(this.f25826c);
        sbU.append(")");
        return sbU.toString();
    }
}
