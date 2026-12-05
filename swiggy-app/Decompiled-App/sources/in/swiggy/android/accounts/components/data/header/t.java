package in.swiggy.android.accounts.components.data.header;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29388a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f29390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f29391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f29392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f29393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f29395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f29396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f29397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f29398l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final swiggy.android.tejas.feature.referral.model.a f29399m;
    public final boolean n;
    public final ThemeColorMode o;
    public final String p;
    public final ReferAndEarnUiMode q;
    public final Lazy r;

    public t(String str, String str2, String str3, String str4, String str5, Function0 function0, boolean z, boolean z2, Function0 function1, String str6, int i2, Integer num, swiggy.android.tejas.feature.referral.model.a aVar, boolean z3, ThemeColorMode themeColorMode, String str7, ReferAndEarnUiMode referAndEarnUiMode, int i3) {
        str3 = (i3 & 4) != 0 ? null : str3;
        str4 = (i3 & 8) != 0 ? null : str4;
        boolean z4 = (i3 & 128) != 0 ? true : z2;
        String str8 = (i3 & 512) != 0 ? null : str6;
        Integer num2 = (i3 & Barcode.FORMAT_PDF417) != 0 ? null : num;
        swiggy.android.tejas.feature.referral.model.a aVar2 = (i3 & 4096) == 0 ? aVar : null;
        boolean z5 = (i3 & 8192) != 0 ? false : z3;
        String str9 = (32768 & i3) != 0 ? "" : str7;
        ReferAndEarnUiMode referAndEarnUiMode2 = (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ReferAndEarnUiMode.V1 : referAndEarnUiMode;
        str.getClass();
        str2.getClass();
        str5.getClass();
        function0.getClass();
        function1.getClass();
        str9.getClass();
        referAndEarnUiMode2.getClass();
        this.f29388a = str;
        this.b = str2;
        this.f29389c = str3;
        this.f29390d = str4;
        this.f29391e = str5;
        this.f29392f = function0;
        this.f29393g = z;
        this.f29394h = z4;
        this.f29395i = function1;
        this.f29396j = str8;
        this.f29397k = i2;
        this.f29398l = num2;
        this.f29399m = aVar2;
        this.n = z5;
        this.o = themeColorMode;
        this.p = str9;
        this.q = referAndEarnUiMode2;
        this.r = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 27));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.e(this.f29388a, tVar.f29388a) && Intrinsics.e(this.b, tVar.b) && Intrinsics.e(this.f29389c, tVar.f29389c) && Intrinsics.e(this.f29390d, tVar.f29390d) && Intrinsics.e(this.f29391e, tVar.f29391e) && Intrinsics.e(this.f29392f, tVar.f29392f) && this.f29393g == tVar.f29393g && this.f29394h == tVar.f29394h && Intrinsics.e(this.f29395i, tVar.f29395i) && Intrinsics.e(this.f29396j, tVar.f29396j) && this.f29397k == tVar.f29397k && Intrinsics.e(this.f29398l, tVar.f29398l) && Intrinsics.e(this.f29399m, tVar.f29399m) && this.n == tVar.n && this.o == tVar.o && Intrinsics.e(this.p, tVar.p) && this.q == tVar.q;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f29388a.hashCode() * 31, 31, this.b);
        String str = this.f29389c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f29390d;
        int iE = androidx.activity.a.e(this.f29395i, defpackage.w.c(defpackage.w.c(androidx.activity.a.e(this.f29392f, defpackage.w.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f29391e), 31), 31, this.f29393g), 31, this.f29394h), 31);
        String str3 = this.f29396j;
        int iB2 = androidx.camera.camera2.internal.l.b(this.f29397k, (iE + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        Integer num = this.f29398l;
        int iHashCode2 = (iB2 + (num == null ? 0 : num.hashCode())) * 31;
        swiggy.android.tejas.feature.referral.model.a aVar = this.f29399m;
        int iC = defpackage.w.c((iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31, 31, this.n);
        ThemeColorMode themeColorMode = this.o;
        return this.q.hashCode() + defpackage.w.b((iC + (themeColorMode != null ? themeColorMode.hashCode() : 0)) * 31, 31, this.p);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SwiggyReferralRowUIState(title=", this.f29388a, ", subtitle=", this.b, ", descriptionTitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f29389c, ", descriptionSubTitle=", this.f29390d, ", imageUrl=");
        sbW.append(this.f29391e);
        sbW.append(", logImpressionEvent=");
        sbW.append(this.f29392f);
        sbW.append(", isLastHeaderItem=");
        com.airbnb.lottie.compose.a.A(sbW, this.f29393g, ", shouldShowBanner=", this.f29394h, ", clickAction=");
        sbW.append(this.f29395i);
        sbW.append(", icon=");
        sbW.append(this.f29396j);
        sbW.append(", iconSize=");
        sbW.append(this.f29397k);
        sbW.append(", iconDrawable=");
        sbW.append(this.f29398l);
        sbW.append(", info=");
        sbW.append(this.f29399m);
        sbW.append(", showNewTag=");
        sbW.append(this.n);
        sbW.append(", themeColorMode=");
        sbW.append(this.o);
        sbW.append(", referLeadingIconUrl=");
        sbW.append(this.p);
        sbW.append(", referAndEarnUiMode=");
        sbW.append(this.q);
        sbW.append(")");
        return sbW.toString();
    }
}
