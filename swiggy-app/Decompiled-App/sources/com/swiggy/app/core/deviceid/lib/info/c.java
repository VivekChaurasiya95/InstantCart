package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26389a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f26391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f26392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f26393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f26394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f26395h;

    public /* synthetic */ c(int i2, String str, String str2, int i3, long j2, long j3, String str3, String str4, int i4) {
        if (255 != (i2 & 255)) {
            kotlinx.serialization.internal.a2.b(i2, 255, a.f26384a.getDescriptor());
            throw null;
        }
        this.f26389a = str;
        this.b = str2;
        this.f26390c = i3;
        this.f26391d = j2;
        this.f26392e = j3;
        this.f26393f = str3;
        this.f26394g = str4;
        this.f26395h = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f26389a, cVar.f26389a) && Intrinsics.e(this.b, cVar.b) && this.f26390c == cVar.f26390c && this.f26391d == cVar.f26391d && this.f26392e == cVar.f26392e && Intrinsics.e(this.f26393f, cVar.f26393f) && Intrinsics.e(this.f26394g, cVar.f26394g) && this.f26395h == cVar.f26395h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26395h) + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.f26390c, defpackage.w.b(this.f26389a.hashCode() * 31, 31, this.b), 31), 31, this.f26391d), 31, this.f26392e), 31, this.f26393f), 31, this.f26394g);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("Application(packageName=", this.f26389a, ", versionName=", this.b, ", versionCode=");
        sbW.append(this.f26390c);
        sbW.append(", firstInstallTime=");
        sbW.append(this.f26391d);
        androidx.camera.camera2.internal.l.C(this.f26392e, ", lastUpdateTime=", ", sourceDir=", sbW);
        androidx.compose.ui.unit.a.z(sbW, this.f26393f, ", dataDir=", this.f26394g, ", targetSdkVersion=");
        return androidx.camera.camera2.internal.l.r(sbW, this.f26395h, ")");
    }

    public c(String str, String str2, int i2, long j2, long j3, String str3, String str4, int i3) {
        this.f26389a = str;
        this.b = str2;
        this.f26390c = i2;
        this.f26391d = j2;
        this.f26392e = j3;
        this.f26393f = str3;
        this.f26394g = str4;
        this.f26395h = i3;
    }
}
