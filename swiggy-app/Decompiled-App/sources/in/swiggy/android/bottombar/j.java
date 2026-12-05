package in.swiggy.android.bottombar;

import android.graphics.drawable.Drawable;
import androidx.navigation.p0;
import com.swiggy.gandalf.widgets.v2.Layout;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public final List A;
    public final AnalyticsData B;
    public final Layout.Theme.ThemeInfo.ThemeType C;
    public final Function0 D;
    public final Layout.Theme.ThemeInfo.ThemeVariant E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30804a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f30808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f30809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f30810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dls.a f30811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f30812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f30813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CreativeType f30814l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f30815m;
    public final String n;
    public final Function1 o;
    public final LottieStyle p;
    public final LottieStyle q;
    public final String r;
    public final BottomBarType s;
    public final String t;
    public final BottomBarItemThemeConfig u;
    public final BottomBarItemThemeConfig v;
    public final ItemStyle w;
    public final LabelFont x;
    public final LabelFont y;
    public final String z;

    public j(String str, String str2, String str3, String str4, String str5, Drawable drawable, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, in.swiggy.android.dls.a aVar, boolean z, boolean z2, CreativeType creativeType, String str6, String str7, Function1 function1, LottieStyle lottieStyle, LottieStyle lottieStyle2, String str8, BottomBarType bottomBarType, String str9, BottomBarItemThemeConfig bottomBarItemThemeConfig, BottomBarItemThemeConfig bottomBarItemThemeConfig2, ItemStyle itemStyle, LabelFont labelFont, LabelFont labelFont2, String str10, List list, AnalyticsData analyticsData, Layout.Theme.ThemeInfo.ThemeType themeType, Function0 function0, Layout.Theme.ThemeInfo.ThemeVariant themeVariant) {
        creativeType.getClass();
        this.f30804a = str;
        this.b = str2;
        this.f30805c = str3;
        this.f30806d = str4;
        this.f30807e = str5;
        this.f30808f = drawable;
        this.f30809g = hVar;
        this.f30810h = gVar;
        this.f30811i = aVar;
        this.f30812j = z;
        this.f30813k = z2;
        this.f30814l = creativeType;
        this.f30815m = str6;
        this.n = str7;
        this.o = function1;
        this.p = lottieStyle;
        this.q = lottieStyle2;
        this.r = str8;
        this.s = bottomBarType;
        this.t = str9;
        this.u = bottomBarItemThemeConfig;
        this.v = bottomBarItemThemeConfig2;
        this.w = itemStyle;
        this.x = labelFont;
        this.y = labelFont2;
        this.z = str10;
        this.A = list;
        this.B = analyticsData;
        this.C = themeType;
        this.D = function0;
        this.E = themeVariant;
    }

    public static j a(j jVar, ArrayList arrayList) {
        String str = jVar.f30804a;
        String str2 = jVar.b;
        String str3 = jVar.f30805c;
        String str4 = jVar.f30806d;
        String str5 = jVar.f30807e;
        Drawable drawable = jVar.f30808f;
        in.swiggy.android.dls.imageloading.h hVar = jVar.f30809g;
        in.swiggy.android.dls.imageloading.g gVar = jVar.f30810h;
        in.swiggy.android.dls.a aVar = jVar.f30811i;
        boolean z = jVar.f30812j;
        boolean z2 = jVar.f30813k;
        CreativeType creativeType = jVar.f30814l;
        String str6 = jVar.f30815m;
        String str7 = jVar.n;
        Function1 function1 = jVar.o;
        LottieStyle lottieStyle = jVar.p;
        LottieStyle lottieStyle2 = jVar.q;
        String str8 = jVar.r;
        BottomBarType bottomBarType = jVar.s;
        String str9 = jVar.t;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = jVar.u;
        BottomBarItemThemeConfig bottomBarItemThemeConfig2 = jVar.v;
        ItemStyle itemStyle = jVar.w;
        LabelFont labelFont = jVar.x;
        LabelFont labelFont2 = jVar.y;
        String str10 = jVar.z;
        AnalyticsData analyticsData = jVar.B;
        Layout.Theme.ThemeInfo.ThemeType themeType = jVar.C;
        Function0 function0 = jVar.D;
        Layout.Theme.ThemeInfo.ThemeVariant themeVariant = jVar.E;
        str.getClass();
        str2.getClass();
        str3.getClass();
        hVar.getClass();
        gVar.getClass();
        creativeType.getClass();
        str6.getClass();
        str7.getClass();
        function1.getClass();
        return new j(str, str2, str3, str4, str5, drawable, hVar, gVar, aVar, z, z2, creativeType, str6, str7, function1, lottieStyle, lottieStyle2, str8, bottomBarType, str9, bottomBarItemThemeConfig, bottomBarItemThemeConfig2, itemStyle, labelFont, labelFont2, str10, arrayList, analyticsData, themeType, function0, themeVariant);
    }

    public final String b() {
        return this.r;
    }

    public final String c() {
        return this.t;
    }

    public final List d() {
        return this.A;
    }

    public final boolean e() {
        return this.f30813k;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        LottieStyle lottieStyle = jVar.q;
        LottieStyle lottieStyle2 = jVar.p;
        boolean zE = Intrinsics.e(jVar.f30804a, this.f30804a);
        LottieStyle lottieStyle3 = this.q;
        LottieStyle lottieStyle4 = this.p;
        if (zE && Intrinsics.e(jVar.f30806d, this.f30806d) && Intrinsics.e(jVar.f30807e, this.f30807e) && Intrinsics.e(jVar.f30805c, this.f30805c) && Intrinsics.e(jVar.b, this.b) && jVar.f30812j == this.f30812j && jVar.f30813k == this.f30813k && jVar.f30814l == this.f30814l && Intrinsics.e(jVar.f30815m, this.f30815m) && Intrinsics.e(jVar.n, this.n) && Intrinsics.e(lottieStyle2, lottieStyle4) && Intrinsics.e(lottieStyle, lottieStyle3) && Intrinsics.e(jVar.u, this.u) && Intrinsics.e(jVar.v, this.v) && Intrinsics.e(jVar.w, this.w) && jVar.x == this.x && jVar.y == this.y && Intrinsics.e(jVar.z, this.z) && Intrinsics.e(jVar.A, this.A) && jVar.s == this.s) {
            Intrinsics.e(jVar.t, this.t);
        }
        return Intrinsics.e(lottieStyle2, lottieStyle4) && Intrinsics.e(lottieStyle, lottieStyle3) && Intrinsics.e(jVar.B, this.B) && Intrinsics.e(jVar.r, this.r) && Intrinsics.e(jVar.C, this.C);
    }

    public final String f() {
        return this.f30804a;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f30804a.hashCode() * 31, 31, this.b), 31, this.f30805c);
        String str = this.f30806d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f30807e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Drawable drawable = this.f30808f;
        int iC = w.c((this.f30810h.hashCode() + ((this.f30809g.hashCode() + ((iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31)) * 31)) * 31, 961, false);
        in.swiggy.android.dls.a aVar = this.f30811i;
        int iB2 = androidx.activity.a.b(w.b(w.b((this.f30814l.hashCode() + w.c(w.c((iC + (aVar == null ? 0 : aVar.hashCode())) * 31, 31, this.f30812j), 31, this.f30813k)) * 31, 31, this.f30815m), 31, this.n), 31, this.o);
        LottieStyle lottieStyle = this.p;
        int iHashCode3 = (iB2 + (lottieStyle == null ? 0 : lottieStyle.hashCode())) * 31;
        LottieStyle lottieStyle2 = this.q;
        int iHashCode4 = (iHashCode3 + (lottieStyle2 == null ? 0 : lottieStyle2.hashCode())) * 31;
        String str3 = this.r;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        BottomBarType bottomBarType = this.s;
        int iHashCode6 = (iHashCode5 + (bottomBarType == null ? 0 : bottomBarType.hashCode())) * 31;
        String str4 = this.t;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.u;
        int iHashCode8 = (iHashCode7 + (bottomBarItemThemeConfig == null ? 0 : bottomBarItemThemeConfig.hashCode())) * 31;
        BottomBarItemThemeConfig bottomBarItemThemeConfig2 = this.v;
        int iHashCode9 = (iHashCode8 + (bottomBarItemThemeConfig2 == null ? 0 : bottomBarItemThemeConfig2.hashCode())) * 31;
        ItemStyle itemStyle = this.w;
        int iHashCode10 = (iHashCode9 + (itemStyle == null ? 0 : itemStyle.hashCode())) * 31;
        LabelFont labelFont = this.x;
        int iHashCode11 = (iHashCode10 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        LabelFont labelFont2 = this.y;
        int iHashCode12 = (iHashCode11 + (labelFont2 == null ? 0 : labelFont2.hashCode())) * 31;
        String str5 = this.z;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List list = this.A;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        AnalyticsData analyticsData = this.B;
        int iHashCode15 = (iHashCode14 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 961;
        Layout.Theme.ThemeInfo.ThemeType themeType = this.C;
        int iHashCode16 = (iHashCode15 + (themeType == null ? 0 : themeType.hashCode())) * 31;
        Function0 function0 = this.D;
        int iHashCode17 = (iHashCode16 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Layout.Theme.ThemeInfo.ThemeVariant themeVariant = this.E;
        return iHashCode17 + (themeVariant != null ? themeVariant.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BottomBarItem(title=", this.f30804a, ", unSelectedTextColor=", this.b, ", selectedTextColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f30805c, ", unSelectedAssetID=", this.f30806d, ", selectedAssetID=");
        sbW.append(this.f30807e);
        sbW.append(", placeHolder=");
        sbW.append(this.f30808f);
        sbW.append(", imageUrlBuilder=");
        sbW.append(this.f30809g);
        sbW.append(", imageLoader=");
        sbW.append(this.f30810h);
        sbW.append(", isLottie=false, isNewFeature=null, componentAccessibilityInfo=");
        sbW.append(this.f30811i);
        sbW.append(", defaultL1Tab=");
        sbW.append(this.f30812j);
        sbW.append(", preSelectedTab=");
        sbW.append(this.f30813k);
        sbW.append(", assetType=");
        sbW.append(this.f30814l);
        sbW.append(", selectedPlaceholderImageId=");
        androidx.compose.ui.unit.a.z(sbW, this.f30815m, ", unselectedPlaceholderImageId=", this.n, ", onItemClicked=");
        sbW.append(this.o);
        sbW.append(", selectedLottieStyle=");
        sbW.append(this.p);
        sbW.append(", unselectedLottieStyle=");
        sbW.append(this.q);
        sbW.append(", brandOfTheDayImageId=");
        sbW.append(this.r);
        sbW.append(", type=");
        sbW.append(this.s);
        sbW.append(", ctaLink=");
        sbW.append(this.t);
        sbW.append(", darkThemeConfig=");
        sbW.append(this.u);
        sbW.append(", lightThemeConfig=");
        sbW.append(this.v);
        sbW.append(", itemStyle=");
        sbW.append(this.w);
        sbW.append(", selectedTextStyle=");
        sbW.append(this.x);
        sbW.append(", unselectedTextStyle=");
        sbW.append(this.y);
        sbW.append(", blIdentifier=");
        sbW.append(this.z);
        sbW.append(", dynamicInfoV2=");
        sbW.append(this.A);
        sbW.append(", analyticsData=");
        sbW.append(this.B);
        sbW.append(", id=null, bottomBarTheme=");
        sbW.append(this.C);
        sbW.append(", onSameTabClicked=");
        sbW.append(this.D);
        sbW.append(", themeVariant=");
        sbW.append(this.E);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ j(String str, String str2, String str3, String str4, String str5, Drawable drawable, h hVar, g gVar, in.swiggy.android.dls.a aVar, boolean z, boolean z2, CreativeType creativeType, String str6, String str7, p0 p0Var, LottieStyle lottieStyle, LottieStyle lottieStyle2, String str8, BottomBarType bottomBarType, String str9, BottomBarItemThemeConfig bottomBarItemThemeConfig, BottomBarItemThemeConfig bottomBarItemThemeConfig2, ItemStyle itemStyle, LabelFont labelFont, LabelFont labelFont2, String str10, List list, AnalyticsData analyticsData, Layout.Theme.ThemeInfo.ThemeType themeType, Function0 function0, Layout.Theme.ThemeInfo.ThemeVariant themeVariant) {
        this(str, str2, str3, str4, str5, drawable, (in.swiggy.android.dls.imageloading.h) hVar, (in.swiggy.android.dls.imageloading.g) gVar, aVar, z, z2, creativeType, str6, str7, (Function1) p0Var, lottieStyle, lottieStyle2, str8, bottomBarType, str9, bottomBarItemThemeConfig, bottomBarItemThemeConfig2, itemStyle, labelFont, labelFont2, str10, list, analyticsData, themeType, function0, themeVariant);
    }
}
