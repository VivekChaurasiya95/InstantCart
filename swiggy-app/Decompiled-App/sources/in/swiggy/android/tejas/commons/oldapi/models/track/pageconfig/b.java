package in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreative;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends HomePopup implements c {
    private final /* synthetic */ d $$delegate_0;

    @NotNull
    private final CTAInfo action;

    @NotNull
    private final a containerStyle;

    @NotNull
    private final MediaCreative creative;
    private final long delayTime;

    @NotNull
    private final CrossButton dismissButton;

    @NotNull
    private final List<DynamicInfoV2> dynamicInfoV2;

    @NotNull
    private final String id;
    private final boolean isAutoOpenAllowed;

    @NotNull
    private final LottieStyle lottieStyle;

    @NotNull
    private final String offerId;
    private final PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo;

    @NotNull
    private final FloatyWidgetPosition position;
    private String screenName;

    @NotNull
    private final String widgetId;

    public b(CrossButton crossButton, FloatyWidgetPosition floatyWidgetPosition, a aVar, CTAInfo cTAInfo, MediaCreative mediaCreative, LottieStyle lottieStyle, String str, String str2, String str3, long j2, PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo, ArrayList arrayList, boolean z) {
        floatyWidgetPosition.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.$$delegate_0 = new d();
        this.dismissButton = crossButton;
        this.position = floatyWidgetPosition;
        this.containerStyle = aVar;
        this.action = cTAInfo;
        this.creative = mediaCreative;
        this.lottieStyle = lottieStyle;
        this.widgetId = str;
        this.id = str2;
        this.offerId = str3;
        this.delayTime = j2;
        this.periodicFrequencyCappingInfo = periodicFrequencyCappingInfo;
        this.dynamicInfoV2 = arrayList;
        this.isAutoOpenAllowed = z;
    }

    public final CTAInfo b() {
        return this.action;
    }

    public final a c() {
        return this.containerStyle;
    }

    public final MediaCreative d() {
        return this.creative;
    }

    public final long e() {
        return this.delayTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.dismissButton, bVar.dismissButton) && this.position == bVar.position && Intrinsics.e(this.containerStyle, bVar.containerStyle) && Intrinsics.e(this.action, bVar.action) && Intrinsics.e(this.creative, bVar.creative) && Intrinsics.e(this.lottieStyle, bVar.lottieStyle) && Intrinsics.e(this.widgetId, bVar.widgetId) && Intrinsics.e(this.id, bVar.id) && Intrinsics.e(this.offerId, bVar.offerId) && this.delayTime == bVar.delayTime && Intrinsics.e(this.periodicFrequencyCappingInfo, bVar.periodicFrequencyCappingInfo) && Intrinsics.e(this.dynamicInfoV2, bVar.dynamicInfoV2) && this.isAutoOpenAllowed == bVar.isAutoOpenAllowed;
    }

    public final CrossButton f() {
        return this.dismissButton;
    }

    public final List g() {
        return this.dynamicInfoV2;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public final LottieStyle h() {
        return this.lottieStyle;
    }

    public final int hashCode() {
        int iC = l.c(w.b(w.b(w.b((this.lottieStyle.hashCode() + ((this.creative.hashCode() + ((this.action.hashCode() + ((this.containerStyle.hashCode() + ((this.position.hashCode() + (this.dismissButton.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.widgetId), 31, this.id), 31, this.offerId), 31, this.delayTime);
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = this.periodicFrequencyCappingInfo;
        return Boolean.hashCode(this.isAutoOpenAllowed) + l.d((iC + (periodicFrequencyCappingInfo == null ? 0 : periodicFrequencyCappingInfo.hashCode())) * 31, 31, this.dynamicInfoV2);
    }

    public final String i() {
        return this.offerId;
    }

    public final PeriodicFrequencyCappingInfo j() {
        return this.periodicFrequencyCappingInfo;
    }

    public final String k() {
        return this.screenName;
    }

    public final boolean l() {
        return this.isAutoOpenAllowed;
    }

    public final void m(String str) {
        this.screenName = str;
    }

    public final String toString() {
        CrossButton crossButton = this.dismissButton;
        FloatyWidgetPosition floatyWidgetPosition = this.position;
        a aVar = this.containerStyle;
        CTAInfo cTAInfo = this.action;
        MediaCreative mediaCreative = this.creative;
        LottieStyle lottieStyle = this.lottieStyle;
        String str = this.widgetId;
        String str2 = this.id;
        String str3 = this.offerId;
        long j2 = this.delayTime;
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = this.periodicFrequencyCappingInfo;
        List<DynamicInfoV2> list = this.dynamicInfoV2;
        boolean z = this.isAutoOpenAllowed;
        StringBuilder sb = new StringBuilder("FloatyWidgetModel(dismissButton=");
        sb.append(crossButton);
        sb.append(", position=");
        sb.append(floatyWidgetPosition);
        sb.append(", containerStyle=");
        sb.append(aVar);
        sb.append(", action=");
        sb.append(cTAInfo);
        sb.append(", creative=");
        sb.append(mediaCreative);
        sb.append(", lottieStyle=");
        sb.append(lottieStyle);
        sb.append(", widgetId=");
        androidx.compose.ui.unit.a.z(sb, str, ", id=", str2, ", offerId=");
        k.r(j2, str3, ", delayTime=", sb);
        sb.append(", periodicFrequencyCappingInfo=");
        sb.append(periodicFrequencyCappingInfo);
        sb.append(", dynamicInfoV2=");
        sb.append(list);
        return com.airbnb.lottie.compose.a.q(sb, ", isAutoOpenAllowed=", z, ")");
    }
}
