package in.swiggy.android.cappingsdk.periodic.data.models;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30977a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30981f;

    public d(String str, String str2, String str3, int i2, int i3, int i4) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f30977a = str;
        this.b = str2;
        this.f30978c = str3;
        this.f30979d = i2;
        this.f30980e = i3;
        this.f30981f = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f30977a, dVar.f30977a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f30978c, dVar.f30978c) && this.f30979d == dVar.f30979d && this.f30980e == dVar.f30980e && this.f30981f == dVar.f30981f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30981f) + l.b(this.f30980e, l.b(this.f30979d, w.b(w.b(this.f30977a.hashCode() * 31, 31, this.b), 31, this.f30978c), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PeriodicCappingRequest(widgetId=", this.f30977a, ", entityId=", this.b, ", jid=");
        androidx.compose.ui.unit.a.y(sbW, this.f30978c, ", bannerFrequency=", this.f30979d, ", widgetFrequency=");
        return androidx.compose.ui.unit.a.h(this.f30980e, this.f30981f, ", durationInDays=", ")", sbW);
    }
}
