package in.swiggy.android.composer.feature.manageAddress.state;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37996a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f38000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f38001g;

    public g(String str, String str2, int i2, String str3, boolean z, String str4, String str5) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.f37996a = str;
        this.b = str2;
        this.f37997c = str3;
        this.f37998d = str4;
        this.f37999e = z;
        this.f38000f = i2;
        this.f38001g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f37996a, gVar.f37996a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f37997c, gVar.f37997c) && Intrinsics.e(this.f37998d, gVar.f37998d) && this.f37999e == gVar.f37999e && this.f38000f == gVar.f38000f && Intrinsics.e(this.f38001g, gVar.f38001g);
    }

    public final int hashCode() {
        return this.f38001g.hashCode() + l.b(this.f38000f, w.c(w.b(w.b(w.b(this.f37996a.hashCode() * 31, 31, this.b), 31, this.f37997c), 31, this.f37998d), 31, this.f37999e), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("OrderForOthersInfoUiState(ofoInfoCardTitle=", this.f37996a, ", ofoInfoCardLine1=", this.b, ", ofoInfoCardLine2=");
        androidx.compose.ui.unit.a.z(sbW, this.f37997c, ", additionalInfo=", this.f37998d, ", additionalInfoVisibility=");
        com.swiggy.gandalf.widgets.v2.h.C(sbW, this.f37999e, ", ofoInfoCardBgColor=", this.f38000f, ", titleContentDescription=");
        return l.v(sbW, this.f38001g, ")");
    }
}
