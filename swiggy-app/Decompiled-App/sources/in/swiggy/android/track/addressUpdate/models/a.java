package in.swiggy.android.track.addressUpdate.models;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66222a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66223c;

    public a(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f66222a = str;
        this.b = str2;
        this.f66223c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f66222a, aVar.f66222a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f66223c, aVar.f66223c);
    }

    public final int hashCode() {
        return this.f66223c.hashCode() + w.b(this.f66222a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(w.w("AddressUpdateDeclineErrorModel(header=", this.f66222a, ", subHeader=", this.b, ", headerIcon="), this.f66223c, ")");
    }
}
