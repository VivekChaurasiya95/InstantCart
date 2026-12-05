package com.mixpanel.android.sessionreplay.models;

import androidx.appcompat.widget.a1;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j0 {

    @NotNull
    public static final i0 Companion = new i0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f23681a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23683d;

    public /* synthetic */ j0(int i2, double d2, double d3, int i3, int i4) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, h0.f23677a.getDescriptor());
            throw null;
        }
        this.f23681a = d2;
        this.b = d3;
        this.f23682c = i3;
        this.f23683d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Double.compare(this.f23681a, j0Var.f23681a) == 0 && Double.compare(this.b, j0Var.b) == 0 && this.f23682c == j0Var.f23682c && this.f23683d == j0Var.f23683d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f23683d) + androidx.camera.camera2.internal.l.b(this.f23682c, a1.b(this.b, Double.hashCode(this.f23681a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = a1.p("SessionPosition(x=", ", y=", this.f23681a);
        sbP.append(this.b);
        sbP.append(", id=");
        sbP.append(this.f23682c);
        sbP.append(", timeOffset=");
        sbP.append(this.f23683d);
        sbP.append(")");
        return sbP.toString();
    }
}
