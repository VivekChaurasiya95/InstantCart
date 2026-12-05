package com.swiggy.android.dw.renderer.view;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.swiggy.android.dw.schema.properties.e5;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f25684a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f25686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f25687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e5 f25688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e5 f25689g;

    public a(float f2, float f3, int i2, Boolean bool, boolean z, e5 e5Var, e5 e5Var2) {
        e5Var.getClass();
        e5Var2.getClass();
        this.f25684a = f2;
        this.b = f3;
        this.f25685c = i2;
        this.f25686d = bool;
        this.f25687e = z;
        this.f25688f = e5Var;
        this.f25689g = e5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f25684a, aVar.f25684a) == 0 && Float.compare(this.b, aVar.b) == 0 && this.f25685c == aVar.f25685c && Intrinsics.e(this.f25686d, aVar.f25686d) && this.f25687e == aVar.f25687e && Intrinsics.e(this.f25688f, aVar.f25688f) && Intrinsics.e(this.f25689g, aVar.f25689g);
    }

    public final int hashCode() {
        int iB = l.b(this.f25685c, a1.c(this.b, Float.hashCode(this.f25684a) * 31, 31), 31);
        Boolean bool = this.f25686d;
        return this.f25689g.hashCode() + k.c(this.f25688f, w.c((iB + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.f25687e), 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("DebugNode(translationX=", this.f25684a, ", translationY=", this.b, ", depth=");
        sbT.append(this.f25685c);
        sbT.append(", clipChildren=");
        sbT.append(this.f25686d);
        sbT.append(", clipToOutline=");
        sbT.append(this.f25687e);
        sbT.append(", margin=");
        sbT.append(this.f25688f);
        sbT.append(", padding=");
        sbT.append(this.f25689g);
        sbT.append(")");
        return sbT.toString();
    }
}
