package in.swiggy.android.tejas.oldapi.models.track.pageconfig;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton$$serializer;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo$$serializer;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo$$serializer;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo$$serializer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@g
public final class e extends HomePopup implements in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c {

    @NotNull
    public static final d Companion = new d(0);
    private final /* synthetic */ in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.d $$delegate_0;

    @NotNull
    private final CTAInfo action;

    @NotNull
    private final String backgroundImageId;

    @NotNull
    private final CrossButton dismissButton;
    private final in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b engagement;
    private final long expiresIn;
    private final FrequencyCappingInfo frequencyCappingInfo;

    @NotNull
    private final String productImageId;
    private String screenName;

    @NotNull
    private final TextInfo textInfo;

    @NotNull
    private final String timerTextColor;

    @NotNull
    private final String widgetId;

    public /* synthetic */ e(int i2, in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVar, CrossButton crossButton, CTAInfo cTAInfo, TextInfo textInfo, String str, String str2, String str3, long j2, String str4, FrequencyCappingInfo frequencyCappingInfo) {
        if (510 != (i2 & 510)) {
            a2.b(i2, 510, c.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.engagement = null;
        } else {
            this.engagement = bVar;
        }
        this.dismissButton = crossButton;
        this.action = cTAInfo;
        this.textInfo = textInfo;
        this.timerTextColor = str;
        this.productImageId = str2;
        this.backgroundImageId = str3;
        this.expiresIn = j2;
        this.widgetId = str4;
        if ((i2 & 512) == 0) {
            this.frequencyCappingInfo = null;
        } else {
            this.frequencyCappingInfo = frequencyCappingInfo;
        }
        this.screenName = null;
        this.$$delegate_0 = new in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.d();
    }

    public static final /* synthetic */ void n(e eVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || eVar.engagement != null) {
            bVar.i(serialDescriptor, 0, in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b.a.INSTANCE, eVar.engagement);
        }
        bVar.C(serialDescriptor, 1, CrossButton$$serializer.INSTANCE, eVar.dismissButton);
        bVar.C(serialDescriptor, 2, CTAInfo$$serializer.INSTANCE, eVar.action);
        bVar.C(serialDescriptor, 3, TextInfo$$serializer.INSTANCE, eVar.textInfo);
        bVar.z(serialDescriptor, 4, eVar.timerTextColor);
        bVar.z(serialDescriptor, 5, eVar.productImageId);
        bVar.z(serialDescriptor, 6, eVar.backgroundImageId);
        bVar.F(serialDescriptor, 7, eVar.expiresIn);
        bVar.z(serialDescriptor, 8, eVar.widgetId);
        if (!bVar.o(serialDescriptor) && eVar.frequencyCappingInfo == null) {
            return;
        }
        bVar.i(serialDescriptor, 9, FrequencyCappingInfo$$serializer.INSTANCE, eVar.frequencyCappingInfo);
    }

    public final CTAInfo b() {
        return this.action;
    }

    public final String c() {
        return this.backgroundImageId;
    }

    public final CrossButton d() {
        return this.dismissButton;
    }

    public final in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b e() {
        return this.engagement;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.engagement, eVar.engagement) && Intrinsics.e(this.dismissButton, eVar.dismissButton) && Intrinsics.e(this.action, eVar.action) && Intrinsics.e(this.textInfo, eVar.textInfo) && Intrinsics.e(this.timerTextColor, eVar.timerTextColor) && Intrinsics.e(this.productImageId, eVar.productImageId) && Intrinsics.e(this.backgroundImageId, eVar.backgroundImageId) && this.expiresIn == eVar.expiresIn && Intrinsics.e(this.widgetId, eVar.widgetId) && Intrinsics.e(this.frequencyCappingInfo, eVar.frequencyCappingInfo);
    }

    public final long f() {
        return this.expiresIn;
    }

    public final FrequencyCappingInfo g() {
        return this.frequencyCappingInfo;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public final String h() {
        return this.productImageId;
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVar = this.engagement;
        int iB = w.b(l.c(w.b(w.b(w.b((this.textInfo.hashCode() + ((this.action.hashCode() + ((this.dismissButton.hashCode() + ((bVar == null ? 0 : bVar.hashCode()) * 31)) * 31)) * 31)) * 31, 31, this.timerTextColor), 31, this.productImageId), 31, this.backgroundImageId), 31, this.expiresIn), 31, this.widgetId);
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCappingInfo;
        return iB + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0);
    }

    public final String i() {
        return this.$$delegate_0.a();
    }

    public final String j() {
        return this.screenName;
    }

    public final TextInfo k() {
        return this.textInfo;
    }

    public final String l() {
        return this.timerTextColor;
    }

    public final void m(String str) {
        this.screenName = str;
    }

    public final String toString() {
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVar = this.engagement;
        CrossButton crossButton = this.dismissButton;
        CTAInfo cTAInfo = this.action;
        TextInfo textInfo = this.textInfo;
        String str = this.timerTextColor;
        String str2 = this.productImageId;
        String str3 = this.backgroundImageId;
        long j2 = this.expiresIn;
        String str4 = this.widgetId;
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCappingInfo;
        StringBuilder sb = new StringBuilder("ProductExpiryAlert(engagement=");
        sb.append(bVar);
        sb.append(", dismissButton=");
        sb.append(crossButton);
        sb.append(", action=");
        sb.append(cTAInfo);
        sb.append(", textInfo=");
        sb.append(textInfo);
        sb.append(", timerTextColor=");
        androidx.compose.ui.unit.a.z(sb, str, ", productImageId=", str2, ", backgroundImageId=");
        k.r(j2, str3, ", expiresIn=", sb);
        sb.append(", widgetId=");
        sb.append(str4);
        sb.append(", frequencyCappingInfo=");
        sb.append(frequencyCappingInfo);
        sb.append(")");
        return sb.toString();
    }

    public e(in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVar, CrossButton crossButton, CTAInfo cTAInfo, TextInfo textInfo, String str, String str2, String str3, long j2, String str4, FrequencyCappingInfo frequencyCappingInfo) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.$$delegate_0 = new in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.d();
        this.engagement = bVar;
        this.dismissButton = crossButton;
        this.action = cTAInfo;
        this.textInfo = textInfo;
        this.timerTextColor = str;
        this.productImageId = str2;
        this.backgroundImageId = str3;
        this.expiresIn = j2;
        this.widgetId = str4;
        this.frequencyCappingInfo = frequencyCappingInfo;
    }
}
