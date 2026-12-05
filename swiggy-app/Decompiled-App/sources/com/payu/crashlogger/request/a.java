package com.payu.crashlogger.request;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25106a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25107c;

    public a(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f25106a = str;
        this.b = str2;
        this.f25107c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f25106a, aVar.f25106a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f25107c, aVar.f25107c);
    }

    public final int hashCode() {
        return this.f25107c.hashCode() + w.b(this.f25106a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("App(app_build=");
        sb.append(this.f25106a);
        sb.append(", app_identifier=");
        sb.append(this.b);
        sb.append(", app_version=");
        return l.t(sb, this.f25107c, ')');
    }
}
