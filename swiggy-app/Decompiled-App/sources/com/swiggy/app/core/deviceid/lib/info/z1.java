package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class z1 {

    @NotNull
    public static final y1 Companion = new y1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f26516a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f26517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f26518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f26519e;

    public /* synthetic */ z1(int i2, Float f2, Integer num, Integer num2, Integer num3, Integer num4) {
        if ((i2 & 1) == 0) {
            this.f26516a = null;
        } else {
            this.f26516a = f2;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i2 & 4) == 0) {
            this.f26517c = null;
        } else {
            this.f26517c = num2;
        }
        if ((i2 & 8) == 0) {
            this.f26518d = null;
        } else {
            this.f26518d = num3;
        }
        if ((i2 & 16) == 0) {
            this.f26519e = null;
        } else {
            this.f26519e = num4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return Intrinsics.e(this.f26516a, z1Var.f26516a) && Intrinsics.e(this.b, z1Var.b) && Intrinsics.e(this.f26517c, z1Var.f26517c) && Intrinsics.e(this.f26518d, z1Var.f26518d) && Intrinsics.e(this.f26519e, z1Var.f26519e);
    }

    public final int hashCode() {
        Float f2 = this.f26516a;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f26517c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f26518d;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f26519e;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenInfo(density=");
        sb.append(this.f26516a);
        sb.append(", screenCount=");
        sb.append(this.b);
        sb.append(", screenWidth=");
        androidx.appcompat.widget.a1.A(sb, this.f26517c, ", screenHeight=", this.f26518d, ", brightness=");
        return androidx.appcompat.widget.a1.l(sb, this.f26519e, ")");
    }

    public z1(Float f2, Integer num, Integer num2, Integer num3, Integer num4) {
        this.f26516a = f2;
        this.b = num;
        this.f26517c = num2;
        this.f26518d = num3;
        this.f26519e = num4;
    }
}
