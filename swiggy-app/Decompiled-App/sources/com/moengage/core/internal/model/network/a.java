package com.moengage.core.internal.model.network;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24357a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.core.internal.model.network.authentication.a f24359d;

    public /* synthetic */ a(boolean z, int i2) {
        this(z, (i2 & 2) != 0 ? 200 : 1000, (i2 & 4) != 0 ? "" : "Account/SDK disabled.", null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f24357a == aVar.f24357a && this.b == aVar.b && Intrinsics.e(this.f24358c, aVar.f24358c) && Intrinsics.e(this.f24359d, aVar.f24359d);
    }

    public final int hashCode() {
        int iB = l.b(this.b, Boolean.hashCode(this.f24357a) * 31, 31);
        String str = this.f24358c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        com.moengage.core.internal.model.network.authentication.a aVar = this.f24359d;
        return iHashCode + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "ReportAddResponse(isSuccess=" + this.f24357a + ", responseCode=" + this.b + ", message=" + this.f24358c + ", authenticationErrorResponse=" + this.f24359d + ')';
    }

    public a(boolean z, int i2, String str, com.moengage.core.internal.model.network.authentication.a aVar) {
        this.f24357a = z;
        this.b = i2;
        this.f24358c = str;
        this.f24359d = aVar;
    }
}
