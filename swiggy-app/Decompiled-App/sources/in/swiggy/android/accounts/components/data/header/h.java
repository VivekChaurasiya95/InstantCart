package in.swiggy.android.accounts.components.data.header;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29325a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f29327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f29330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f29331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f29332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f29333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f29334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f29335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f29336m;

    public h(String str, String str2, String str3, String str4, boolean z, boolean z2, int i2, c cVar, Function0 function0, Function0 function1, boolean z3, boolean z4, int i3) {
        str2.getClass();
        str3.getClass();
        function0.getClass();
        function1.getClass();
        this.f29325a = str;
        this.b = str2;
        this.f29326c = str3;
        this.f29327d = str4;
        this.f29328e = z;
        this.f29329f = z2;
        this.f29330g = i2;
        this.f29331h = cVar;
        this.f29332i = function0;
        this.f29333j = function1;
        this.f29334k = z3;
        this.f29335l = z4;
        this.f29336m = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f29325a, hVar.f29325a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f29326c, hVar.f29326c) && Intrinsics.e(this.f29327d, hVar.f29327d) && this.f29328e == hVar.f29328e && this.f29329f == hVar.f29329f && this.f29330g == hVar.f29330g && Intrinsics.e(this.f29331h, hVar.f29331h) && Intrinsics.e(this.f29332i, hVar.f29332i) && Intrinsics.e(this.f29333j, hVar.f29333j) && this.f29334k == hVar.f29334k && this.f29335l == hVar.f29335l && this.f29336m == hVar.f29336m;
    }

    public final int hashCode() {
        String str = this.f29325a;
        int iB = defpackage.w.b(defpackage.w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.f29326c);
        String str2 = this.f29327d;
        int iB2 = androidx.camera.camera2.internal.l.b(this.f29330g, defpackage.w.c(defpackage.w.c((iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f29328e), 31, this.f29329f), 31);
        c cVar = this.f29331h;
        return Integer.hashCode(this.f29336m) + defpackage.w.c(defpackage.w.c(androidx.activity.a.e(this.f29333j, androidx.activity.a.e(this.f29332i, (iB2 + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31), 31, this.f29334k), 31, this.f29335l);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("NameHeaderV2UIState(userName=", this.f29325a, ", phone=", this.b, ", email=");
        androidx.compose.ui.unit.a.z(sbW, this.f29326c, ", userType=", this.f29327d, ", isSuperV3User=");
        com.airbnb.lottie.compose.a.A(sbW, this.f29328e, ", unboxingUiPresent=", this.f29329f, ", bgRes=");
        sbW.append(this.f29330g);
        sbW.append(", helpPillUIState=");
        sbW.append(this.f29331h);
        sbW.append(", onEditClicked=");
        x0.C(sbW, this.f29332i, ", onBackPress=", this.f29333j, ", shouldShowEditProfile=");
        com.airbnb.lottie.compose.a.A(sbW, this.f29334k, ", shouldShowMasthead=", this.f29335l, ", statusBarColor=");
        return androidx.camera.camera2.internal.l.r(sbW, this.f29336m, ")");
    }
}
