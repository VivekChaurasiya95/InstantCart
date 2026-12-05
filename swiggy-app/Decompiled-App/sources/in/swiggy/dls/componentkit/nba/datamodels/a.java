package in.swiggy.dls.componentkit.nba.datamodels;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.c;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81191a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f81192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f81194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f81195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.lottie.a f81196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f81197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y f81198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y f81199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f81200k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f81201l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f81202m;
    public final ThemeColorMode n;
    public final boolean o;

    public a(String str, String str2, TextColor textColor, String str3, TextColor textColor2, e eVar, in.swiggy.dls.componentkit.lottie.a aVar, ArrayList arrayList, y yVar, y yVar2, String str4, Integer num, c cVar, ThemeColorMode themeColorMode, boolean z) {
        str.getClass();
        str2.getClass();
        textColor.getClass();
        str3.getClass();
        textColor2.getClass();
        themeColorMode.getClass();
        this.f81191a = str;
        this.b = str2;
        this.f81192c = textColor;
        this.f81193d = str3;
        this.f81194e = textColor2;
        this.f81195f = eVar;
        this.f81196g = aVar;
        this.f81197h = arrayList;
        this.f81198i = yVar;
        this.f81199j = yVar2;
        this.f81200k = str4;
        this.f81201l = num;
        this.f81202m = cVar;
        this.n = themeColorMode;
        this.o = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f81191a, aVar.f81191a) && Intrinsics.e(this.b, aVar.b) && this.f81192c == aVar.f81192c && Intrinsics.e(this.f81193d, aVar.f81193d) && this.f81194e == aVar.f81194e && Intrinsics.e(this.f81195f, aVar.f81195f) && Intrinsics.e(this.f81196g, aVar.f81196g) && this.f81197h.equals(aVar.f81197h) && Intrinsics.e(this.f81198i, aVar.f81198i) && Intrinsics.e(this.f81199j, aVar.f81199j) && Intrinsics.e(this.f81200k, aVar.f81200k) && Intrinsics.e(this.f81201l, aVar.f81201l) && Intrinsics.e(this.f81202m, aVar.f81202m) && this.n == aVar.n && this.o == aVar.o;
    }

    public final int hashCode() {
        int iC = x0.c(this.f81194e, w.b(x0.c(this.f81192c, w.b(this.f81191a.hashCode() * 31, 31, this.b), 31), 31, this.f81193d), 31);
        e eVar = this.f81195f;
        int iHashCode = (iC + (eVar == null ? 0 : eVar.hashCode())) * 31;
        in.swiggy.dls.componentkit.lottie.a aVar = this.f81196g;
        int iC2 = androidx.activity.a.c(this.f81197h, (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31, 31);
        y yVar = this.f81198i;
        int iHashCode2 = (iC2 + (yVar == null ? 0 : yVar.hashCode())) * 31;
        y yVar2 = this.f81199j;
        int iHashCode3 = (iHashCode2 + (yVar2 == null ? 0 : yVar2.hashCode())) * 31;
        String str = this.f81200k;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f81201l;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        c cVar = this.f81202m;
        return Boolean.hashCode(this.o) + ((this.n.hashCode() + ((iHashCode5 + (cVar != null ? cVar.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("NBADataModel(backgroundColor=", this.f81191a, ", title=", this.b, ", titleColor=");
        sbW.append(this.f81192c);
        sbW.append(", subTitle=");
        sbW.append(this.f81193d);
        sbW.append(", subTitleColor=");
        sbW.append(this.f81194e);
        sbW.append(", logoImageData=");
        sbW.append(this.f81195f);
        sbW.append(", logoLottieDataModel=");
        sbW.append(this.f81196g);
        sbW.append(", dishItemList=");
        sbW.append(this.f81197h);
        sbW.append(", primaryCTA=");
        sbW.append(this.f81198i);
        sbW.append(", secondaryCTA=");
        sbW.append(this.f81199j);
        sbW.append(", otp=");
        androidx.activity.a.y(this.f81201l, this.f81200k, ", otpBgColor=", ", boxSpacing=", sbW);
        sbW.append(this.f81202m);
        sbW.append(", themeColorMode=");
        sbW.append(this.n);
        sbW.append(", shouldShake=");
        return w.q(sbW, this.o, ")");
    }
}
