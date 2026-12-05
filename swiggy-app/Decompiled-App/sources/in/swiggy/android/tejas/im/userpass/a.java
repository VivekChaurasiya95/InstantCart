package in.swiggy.android.tejas.im.userpass;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analyticsData;
    private final BackgroundDetailsV2 background;
    private final CTA cta;

    @NotNull
    private final List<DynamicInfoV2> dynamicInfoV2;
    private final boolean isExhausted;
    private final IMProductWithAnalytics item;

    @NotNull
    private final String logoUrl;

    @NotNull
    private final String passId;

    @NotNull
    private final String progressBarColor;

    @NotNull
    private final String progressBarText;

    @NotNull
    private final String savedText;

    @NotNull
    private final ThemeType themeType;
    private final int totalUsage;
    private final int usageCount;

    @NotNull
    private final String validTillText;

    public a(String str, String str2, String str3, IMProductWithAnalytics iMProductWithAnalytics, int i2, int i3, String str4, String str5, ArrayList arrayList, ThemeType themeType, boolean z, BackgroundDetailsV2 backgroundDetailsV2, AnalyticsData analyticsData, String str6, CTA cta) {
        str5.getClass();
        themeType.getClass();
        this.passId = str;
        this.logoUrl = str2;
        this.savedText = str3;
        this.item = iMProductWithAnalytics;
        this.usageCount = i2;
        this.totalUsage = i3;
        this.validTillText = str4;
        this.progressBarColor = str5;
        this.dynamicInfoV2 = arrayList;
        this.themeType = themeType;
        this.isExhausted = z;
        this.background = backgroundDetailsV2;
        this.analyticsData = analyticsData;
        this.progressBarText = str6;
        this.cta = cta;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final BackgroundDetailsV2 b() {
        return this.background;
    }

    public final CTA c() {
        return this.cta;
    }

    public final List d() {
        return this.dynamicInfoV2;
    }

    public final IMProductWithAnalytics e() {
        return this.item;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.passId, aVar.passId) && Intrinsics.e(this.logoUrl, aVar.logoUrl) && Intrinsics.e(this.savedText, aVar.savedText) && Intrinsics.e(this.item, aVar.item) && this.usageCount == aVar.usageCount && this.totalUsage == aVar.totalUsage && Intrinsics.e(this.validTillText, aVar.validTillText) && Intrinsics.e(this.progressBarColor, aVar.progressBarColor) && Intrinsics.e(this.dynamicInfoV2, aVar.dynamicInfoV2) && this.themeType == aVar.themeType && this.isExhausted == aVar.isExhausted && Intrinsics.e(this.background, aVar.background) && Intrinsics.e(this.analyticsData, aVar.analyticsData) && Intrinsics.e(this.progressBarText, aVar.progressBarText) && Intrinsics.e(this.cta, aVar.cta);
    }

    public final String f() {
        return this.logoUrl;
    }

    public final String g() {
        return this.passId;
    }

    public final String h() {
        return this.progressBarColor;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.passId.hashCode() * 31, 31, this.logoUrl), 31, this.savedText);
        IMProductWithAnalytics iMProductWithAnalytics = this.item;
        int iC = w.c((this.themeType.hashCode() + l.d(w.b(w.b(l.b(this.totalUsage, l.b(this.usageCount, (iB + (iMProductWithAnalytics == null ? 0 : iMProductWithAnalytics.hashCode())) * 31, 31), 31), 31, this.validTillText), 31, this.progressBarColor), 31, this.dynamicInfoV2)) * 31, 31, this.isExhausted);
        BackgroundDetailsV2 backgroundDetailsV2 = this.background;
        int iHashCode = (iC + (backgroundDetailsV2 == null ? 0 : backgroundDetailsV2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iB2 = w.b((iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31, this.progressBarText);
        CTA cta = this.cta;
        return iB2 + (cta != null ? cta.hashCode() : 0);
    }

    public final String i() {
        return this.progressBarText;
    }

    public final String j() {
        return this.savedText;
    }

    public final ThemeType k() {
        return this.themeType;
    }

    public final int l() {
        return this.totalUsage;
    }

    public final int m() {
        return this.usageCount;
    }

    public final String n() {
        return this.validTillText;
    }

    public final boolean o() {
        return this.isExhausted;
    }

    public final String toString() {
        String str = this.passId;
        String str2 = this.logoUrl;
        String str3 = this.savedText;
        IMProductWithAnalytics iMProductWithAnalytics = this.item;
        int i2 = this.usageCount;
        int i3 = this.totalUsage;
        String str4 = this.validTillText;
        String str5 = this.progressBarColor;
        List<DynamicInfoV2> list = this.dynamicInfoV2;
        ThemeType themeType = this.themeType;
        boolean z = this.isExhausted;
        BackgroundDetailsV2 backgroundDetailsV2 = this.background;
        AnalyticsData analyticsData = this.analyticsData;
        String str6 = this.progressBarText;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("UserPassWidgetData(passId=", str, ", logoUrl=", str2, ", savedText=");
        sbW.append(str3);
        sbW.append(", item=");
        sbW.append(iMProductWithAnalytics);
        sbW.append(", usageCount=");
        l.B(i2, i3, ", totalUsage=", ", validTillText=", sbW);
        androidx.compose.ui.unit.a.z(sbW, str4, ", progressBarColor=", str5, ", dynamicInfoV2=");
        sbW.append(list);
        sbW.append(", themeType=");
        sbW.append(themeType);
        sbW.append(", isExhausted=");
        sbW.append(z);
        sbW.append(", background=");
        sbW.append(backgroundDetailsV2);
        sbW.append(", analyticsData=");
        sbW.append(analyticsData);
        sbW.append(", progressBarText=");
        sbW.append(str6);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }
}
