package in.swiggy.android.referral.xml.models;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62691a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f62692c;

    public e(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f62691a = str;
        this.b = str2;
        this.f62692c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f62691a, eVar.f62691a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f62692c, eVar.f62692c);
    }

    public final int hashCode() {
        return this.f62692c.hashCode() + w.b(this.f62691a.hashCode() * 31, 31, this.b);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
    }

    public final String toString() {
        return l.v(w.w("ReferralTextInfoDataModel(imageId=", this.f62691a, ", title=", this.b, ", subtitle="), this.f62692c, ")");
    }
}
