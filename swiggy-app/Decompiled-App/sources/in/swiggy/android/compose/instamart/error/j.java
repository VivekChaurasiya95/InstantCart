package in.swiggy.android.compose.instamart.error;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33171a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dlsutils.state.a f33175f;

    public /* synthetic */ j(String str, String str2, int i2) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, 0, (i2 & 8) != 0 ? "" : "InstamartAssets/Somethingwentwrong.png", "", null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f33171a, jVar.f33171a) && Intrinsics.e(this.b, jVar.b) && this.f33172c == jVar.f33172c && Intrinsics.e(this.f33173d, jVar.f33173d) && Intrinsics.e(this.f33174e, jVar.f33174e) && Intrinsics.e(this.f33175f, jVar.f33175f);
    }

    public final int hashCode() {
        int iB = w.b(w.b(l.b(this.f33172c, w.b(this.f33171a.hashCode() * 31, 31, this.b), 31), 31, this.f33173d), 31, this.f33174e);
        in.swiggy.android.dlsutils.state.a aVar = this.f33175f;
        return iB + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("InstamartErrorUiState(title=", this.f33171a, ", message=", this.b, ", localAssetResId=");
        androidx.compose.ui.unit.a.x(sbW, this.f33172c, ", remoteAssetId=", this.f33173d, ", commonCtaLabel=");
        sbW.append(this.f33174e);
        sbW.append(", superCtaState=");
        sbW.append(this.f33175f);
        sbW.append(")");
        return sbW.toString();
    }

    public j(String str, String str2, int i2, String str3, String str4, in.swiggy.android.dlsutils.state.a aVar) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f33171a = str;
        this.b = str2;
        this.f33172c = i2;
        this.f33173d = str3;
        this.f33174e = str4;
        this.f33175f = aVar;
    }
}
