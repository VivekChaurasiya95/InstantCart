package in.swiggy.android.accounts.components.data.header;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29295a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f29298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f29300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f29301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f29302i;

    public a(String str, String str2, boolean z, boolean z2, String str3, int i2, Integer num, Function0 function0, boolean z3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        function0.getClass();
        this.f29295a = str;
        this.b = str2;
        this.f29296c = z;
        this.f29297d = z2;
        this.f29298e = str3;
        this.f29299f = i2;
        this.f29300g = num;
        this.f29301h = function0;
        this.f29302i = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f29295a, aVar.f29295a) && Intrinsics.e(this.b, aVar.b) && this.f29296c == aVar.f29296c && this.f29297d == aVar.f29297d && Intrinsics.e(this.f29298e, aVar.f29298e) && this.f29299f == aVar.f29299f && Intrinsics.e(this.f29300g, aVar.f29300g) && Intrinsics.e(this.f29301h, aVar.f29301h) && this.f29302i == aVar.f29302i;
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f29299f, defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.b(this.f29295a.hashCode() * 31, 31, this.b), 31, this.f29296c), 31, this.f29297d), 961, this.f29298e), 31);
        Integer num = this.f29300g;
        return Boolean.hashCode(this.f29302i) + androidx.activity.a.e(this.f29301h, (iB + (num == null ? 0 : num.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("BaseAccountRowUIState(title=", this.f29295a, ", testTag=", this.b, ", showNewTag=");
        com.airbnb.lottie.compose.a.A(sbW, this.f29296c, ", showDivider=", this.f29297d, ", subtitle=");
        androidx.compose.ui.unit.a.y(sbW, this.f29298e, ", icon=null, iconSize=", this.f29299f, ", iconDrawable=");
        sbW.append(this.f29300g);
        sbW.append(", clickAction=");
        sbW.append(this.f29301h);
        sbW.append(", isFirstItem=");
        return defpackage.w.q(sbW, this.f29302i, ")");
    }
}
