package com.mixpanel.android.sessionreplay.models;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class s extends c0 {

    @NotNull
    public static final r Companion = new r();
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f23698g;

    public /* synthetic */ s(int i2, int i3, int i4, int i5, int i6, int i7, String str) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, q.f23693a.getDescriptor());
            throw null;
        }
        this.b = i3;
        this.f23694c = i4;
        this.f23695d = i5;
        this.f23696e = i6;
        this.f23697f = i7;
        if ((i2 & 32) == 0) {
            this.f23698g = "detailed";
        } else {
            this.f23698g = str;
        }
    }

    @Override // com.mixpanel.android.sessionreplay.models.c0
    public final String a() {
        return this.f23698g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.b == sVar.b && this.f23694c == sVar.f23694c && this.f23695d == sVar.f23695d && this.f23696e == sVar.f23696e && this.f23697f == sVar.f23697f && Intrinsics.e(this.f23698g, sVar.f23698g);
    }

    public final int hashCode() {
        return this.f23698g.hashCode() + androidx.camera.camera2.internal.l.b(this.f23697f, androidx.camera.camera2.internal.l.b(this.f23696e, androidx.camera.camera2.internal.l.b(this.f23695d, androidx.camera.camera2.internal.l.b(this.f23694c, Integer.hashCode(this.b) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("DetailedData(source=", ", type=", this.b, this.f23694c, ", id=");
        androidx.camera.camera2.internal.l.B(this.f23695d, this.f23696e, ", x=", ", y=", sbU);
        return com.google.android.gms.internal.ads.a.h(sbU, this.f23697f, ", discriminator=", this.f23698g, ")");
    }

    public s(int i2, int i3) {
        this.b = 2;
        this.f23694c = 7;
        this.f23695d = 28;
        this.f23696e = i2;
        this.f23697f = i3;
        this.f23698g = "detailed";
    }
}
