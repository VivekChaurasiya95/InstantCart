package com.moengage.campaigns.core.internal.model.ulink;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class p {

    @NotNull
    public static final o Companion = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23876a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f23880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f23881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f23882h;

    public /* synthetic */ p(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (251 != (i2 & 251)) {
            a2.b(i2, 251, n.f23875a.getDescriptor());
            throw null;
        }
        this.f23876a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.f23877c = null;
        } else {
            this.f23877c = str3;
        }
        this.f23878d = str4;
        this.f23879e = str5;
        this.f23880f = str6;
        this.f23881g = str7;
        this.f23882h = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f23876a, pVar.f23876a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f23877c, pVar.f23877c) && Intrinsics.e(this.f23878d, pVar.f23878d) && Intrinsics.e(this.f23879e, pVar.f23879e) && Intrinsics.e(this.f23880f, pVar.f23880f) && Intrinsics.e(this.f23881g, pVar.f23881g) && Intrinsics.e(this.f23882h, pVar.f23882h);
    }

    public final int hashCode() {
        int iB = w.b(this.f23876a.hashCode() * 31, 31, this.b);
        String str = this.f23877c;
        return this.f23882h.hashCode() + w.b(w.b(w.b(w.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f23878d), 31, this.f23879e), 31, this.f23880f), 31, this.f23881g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UniversalLinkClickTrackMetaData(appId=");
        sb.append(this.f23876a);
        sb.append(", requestId=");
        sb.append(this.b);
        sb.append(", projectCode=");
        sb.append(this.f23877c);
        sb.append(", sdkVersion=");
        sb.append(this.f23878d);
        sb.append(", appVersion=");
        sb.append(this.f23879e);
        sb.append(", os=");
        sb.append(this.f23880f);
        sb.append(", uniqueId=");
        sb.append(this.f23881g);
        sb.append(", deviceUniqueId=");
        return androidx.camera.camera2.internal.l.t(sb, this.f23882h, ')');
    }

    public p(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        androidx.compose.ui.unit.a.w(str, str2, str4, str5, str6);
        str7.getClass();
        this.f23876a = str;
        this.b = str2;
        this.f23877c = str3;
        this.f23878d = str4;
        this.f23879e = str5;
        this.f23880f = "ANDROID";
        this.f23881g = str6;
        this.f23882h = str7;
    }
}
