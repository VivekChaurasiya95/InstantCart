package com.swiggy.android.dw.renderer.compose.utils;

import androidx.camera.camera2.internal.l;
import com.swiggy.android.dw.schema.properties.a2;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25552a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a2 f25553c;

    public b(int i2, int i3, a2 a2Var) {
        a2Var.getClass();
        this.f25552a = i2;
        this.b = i3;
        this.f25553c = a2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f25552a == bVar.f25552a && this.b == bVar.b && Intrinsics.e(this.f25553c, bVar.f25553c);
    }

    public final int hashCode() {
        return this.f25553c.hashCode() + l.b(this.b, Integer.hashCode(this.f25552a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("ProcessedHighlight(startIndex=", ", endIndex=", this.f25552a, this.b, ", highlight=");
        sbU.append(this.f25553c);
        sbU.append(")");
        return sbU.toString();
    }
}
