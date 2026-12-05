package in.swiggy.android.composer.feature.manageAddress.state;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37987a;
    public final y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y2 f37988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f37991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f37992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f37993h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f37994i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y2 f37995j;

    public f(int i2, h1 h1Var, h1 h1Var2, String str, String str2, Function0 function0, String str3, Function0 function1, String str4, h1 h1Var3) {
        h1Var.getClass();
        h1Var2.getClass();
        str.getClass();
        str2.getClass();
        function0.getClass();
        function1.getClass();
        h1Var3.getClass();
        this.f37987a = i2;
        this.b = h1Var;
        this.f37988c = h1Var2;
        this.f37989d = str;
        this.f37990e = str2;
        this.f37991f = function0;
        this.f37992g = str3;
        this.f37993h = function1;
        this.f37994i = str4;
        this.f37995j = h1Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f37987a == fVar.f37987a && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f37988c, fVar.f37988c) && Intrinsics.e(this.f37989d, fVar.f37989d) && Intrinsics.e(this.f37990e, fVar.f37990e) && Intrinsics.e(this.f37991f, fVar.f37991f) && Intrinsics.e(this.f37992g, fVar.f37992g) && Intrinsics.e(this.f37993h, fVar.f37993h) && Intrinsics.e(this.f37994i, fVar.f37994i) && Intrinsics.e(this.f37995j, fVar.f37995j);
    }

    public final int hashCode() {
        int iE = androidx.activity.a.e(this.f37991f, w.b(w.b((this.f37988c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.f37987a) * 31)) * 31)) * 31, 31, this.f37989d), 31, this.f37990e), 31);
        String str = this.f37992g;
        int iE2 = androidx.activity.a.e(this.f37993h, (iE + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.f37994i;
        return this.f37995j.hashCode() + ((iE2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ItemIllustrationDetailsState(drawableResId=" + this.f37987a + ", imageWidth=" + this.b + ", imageHeight=" + this.f37988c + ", title=" + this.f37989d + ", description=" + this.f37990e + ", actionButtonClickListenerLeft=" + this.f37991f + ", actionButtonText=" + this.f37992g + ", actionButtonClickListenerRight=" + this.f37993h + ", actionButtonTextRight=" + this.f37994i + ", showProgressBar=" + this.f37995j + ")";
    }
}
