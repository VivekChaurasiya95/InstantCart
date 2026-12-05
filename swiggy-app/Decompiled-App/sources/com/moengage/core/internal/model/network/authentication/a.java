package com.moengage.core.internal.model.network.authentication;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24360a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24362d;

    public a(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f24360a = str;
        this.b = str2;
        this.f24361c = str3;
        this.f24362d = str4;
    }

    public final String a() {
        return this.f24360a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f24360a, aVar.f24360a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f24361c, aVar.f24361c) && Intrinsics.e(this.f24362d, aVar.f24362d);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f24360a.hashCode() * 31, 31, this.b), 31, this.f24361c);
        String str = this.f24362d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AuthenticationErrorResponse(code=");
        sb.append(this.f24360a);
        sb.append(", token=");
        sb.append(this.b);
        sb.append(", userIdentifier=");
        sb.append(this.f24361c);
        sb.append(", message=");
        return l.t(sb, this.f24362d, ')');
    }
}
