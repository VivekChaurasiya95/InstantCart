package in.swiggy.android.tejas.feature.home.model.pageconfig;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.home.model.DynamicData;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010&\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u001bR\u0017\u0010(\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010\u0005\u001a\u0004\b)\u0010\u0007R\u0019\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010/\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b0\u0010%R\u0017\u00101\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b1\u0010#\u001a\u0004\b2\u0010%R\u0017\u00103\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b3\u0010\u0005\u001a\u0004\b3\u0010\u0007R\u0017\u00104\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b4\u0010\u0019\u001a\u0004\b5\u0010\u001bR\u0017\u00106\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b6\u0010\u0005\u001a\u0004\b7\u0010\u0007R \u0010:\u001a\b\u0012\u0004\u0012\u000209088\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010?\u001a\u0004\u0018\u00010>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010C\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bC\u0010\u0005\u001a\u0004\bD\u0010\u0007R\u0019\u0010F\u001a\u0004\u0018\u00010E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010K\u001a\u0004\u0018\u00010J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020O088\u0006¢\u0006\f\n\u0004\bP\u0010;\u001a\u0004\bQ\u0010=R\u0017\u0010S\u001a\u00020R8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010W\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\bW\u0010#\u001a\u0004\bX\u0010%R\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010`\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010#\u001a\u0004\ba\u0010%\"\u0004\bb\u0010cR$\u0010e\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010j¨\u0006k"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/pageconfig/f;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/HomePopup;", "Lin/swiggy/android/tejas/commons/oldapi/models/track/pageconfig/c;", "", "backgroundTransparency", "Z", "f", "()Z", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpWidgetCrossButtonPosition;", "position", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpWidgetCrossButtonPosition;", "t", "()Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpWidgetCrossButtonPosition;", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/CardType;", "cardType", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/CardType;", "j", "()Lin/swiggy/android/tejas/feature/home/model/pageconfig/CardType;", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/BannerType;", "bannerType", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/BannerType;", "g", "()Lin/swiggy/android/tejas/feature/home/model/pageconfig/BannerType;", "", "horizontalMargin", "I", "o", "()I", "", "aspectRatio", "F", "b", "()F", "", PaymentConstants.URL, "Ljava/lang/String;", "w", "()Ljava/lang/String;", "maxCount", "q", "dismissible", "k", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "entityId", "n", "entityType", "getEntityType", "isFrequencyCappingEnabled", "autoCloseTime", "c", "autoDismiss", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "", "Lin/swiggy/android/tejas/commons/feature/home/model/DynamicData;", "dynamicDataList", "Ljava/util/List;", "l", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "frequencyCapping", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "getFrequencyCapping", "()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "cardTransparency", "i", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/LottieStyle;", "lottieStyle", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/LottieStyle;", "p", "()Lin/swiggy/android/tejas/feature/home/model/pageconfig/LottieStyle;", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpPeriodicFrequencyCap;", "popUpPeriodicFrequencyCap", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpPeriodicFrequencyCap;", "s", "()Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpPeriodicFrequencyCap;", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicInfoV2;", "dynamicInfoV2", "m", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpSource;", "source", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpSource;", "v", "()Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpSource;", "backgroundImageUrl", "e", "Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "businessLine", "Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "h", "()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "(Lin/swiggy/android/commons/utils/imageutil/BusinessLine;)V", "page", "r", "y", "(Ljava/lang/String;)V", "", "serverTimeStamp", "Ljava/lang/Long;", "u", "()Ljava/lang/Long;", "z", "(Ljava/lang/Long;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f extends HomePopup implements in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c {
    private final float aspectRatio;
    private final int autoCloseTime;
    private final boolean autoDismiss;
    private final String backgroundImageUrl;
    private final boolean backgroundTransparency;

    @NotNull
    private final BannerType bannerType;

    @NotNull
    private BusinessLine businessLine;
    private final boolean cardTransparency;

    @NotNull
    private final CardType cardType;
    private final CTA cta;
    private final boolean dismissible;

    @SerializedName("dynamicInfo")
    @NotNull
    private final List<DynamicData> dynamicDataList;

    @NotNull
    private final List<DynamicInfoV2> dynamicInfoV2;

    @NotNull
    private final String entityId;

    @NotNull
    private final String entityType;
    private final FrequencyCapping frequencyCapping;
    private final int horizontalMargin;
    private final boolean isFrequencyCappingEnabled;
    private final LottieStyle lottieStyle;
    private final int maxCount;

    @NotNull
    private String page;
    private final PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap;

    @NotNull
    private final PopUpWidgetCrossButtonPosition position;
    private Long serverTimeStamp;

    @NotNull
    private final PopUpSource source;

    @NotNull
    private final String url;

    public f(boolean z, PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition, CardType cardType, BannerType bannerType, int i2, float f2, String str, int i3, boolean z2, CTA cta, String str2, String str3, boolean z3, int i4, boolean z4, ArrayList arrayList, FrequencyCapping frequencyCapping, boolean z5, LottieStyle lottieStyle, PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap, ArrayList arrayList2, PopUpSource popUpSource, String str4) {
        popUpWidgetCrossButtonPosition.getClass();
        cardType.getClass();
        bannerType.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        popUpSource.getClass();
        this.backgroundTransparency = z;
        this.position = popUpWidgetCrossButtonPosition;
        this.cardType = cardType;
        this.bannerType = bannerType;
        this.horizontalMargin = i2;
        this.aspectRatio = f2;
        this.url = str;
        this.maxCount = i3;
        this.dismissible = z2;
        this.cta = cta;
        this.entityId = str2;
        this.entityType = str3;
        this.isFrequencyCappingEnabled = z3;
        this.autoCloseTime = i4;
        this.autoDismiss = z4;
        this.dynamicDataList = arrayList;
        this.frequencyCapping = frequencyCapping;
        this.cardTransparency = z5;
        this.lottieStyle = lottieStyle;
        this.popUpPeriodicFrequencyCap = popUpPeriodicFrequencyCap;
        this.dynamicInfoV2 = arrayList2;
        this.source = popUpSource;
        this.backgroundImageUrl = str4;
        this.businessLine = BusinessLine.Food;
        this.page = "";
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getAutoCloseTime() {
        return this.autoCloseTime;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getAutoDismiss() {
        return this.autoDismiss;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.backgroundTransparency == fVar.backgroundTransparency && this.position == fVar.position && this.cardType == fVar.cardType && this.bannerType == fVar.bannerType && this.horizontalMargin == fVar.horizontalMargin && Float.compare(this.aspectRatio, fVar.aspectRatio) == 0 && Intrinsics.e(this.url, fVar.url) && this.maxCount == fVar.maxCount && this.dismissible == fVar.dismissible && Intrinsics.e(this.cta, fVar.cta) && Intrinsics.e(this.entityId, fVar.entityId) && Intrinsics.e(this.entityType, fVar.entityType) && this.isFrequencyCappingEnabled == fVar.isFrequencyCappingEnabled && this.autoCloseTime == fVar.autoCloseTime && this.autoDismiss == fVar.autoDismiss && Intrinsics.e(this.dynamicDataList, fVar.dynamicDataList) && Intrinsics.e(this.frequencyCapping, fVar.frequencyCapping) && this.cardTransparency == fVar.cardTransparency && Intrinsics.e(this.lottieStyle, fVar.lottieStyle) && Intrinsics.e(this.popUpPeriodicFrequencyCap, fVar.popUpPeriodicFrequencyCap) && Intrinsics.e(this.dynamicInfoV2, fVar.dynamicInfoV2) && this.source == fVar.source && Intrinsics.e(this.backgroundImageUrl, fVar.backgroundImageUrl);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getBackgroundTransparency() {
        return this.backgroundTransparency;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final BannerType getBannerType() {
        return this.bannerType;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final BusinessLine getBusinessLine() {
        return this.businessLine;
    }

    public final int hashCode() {
        int iC = w.c(androidx.camera.camera2.internal.l.b(this.maxCount, w.b(a1.c(this.aspectRatio, androidx.camera.camera2.internal.l.b(this.horizontalMargin, (this.bannerType.hashCode() + ((this.cardType.hashCode() + ((this.position.hashCode() + (Boolean.hashCode(this.backgroundTransparency) * 31)) * 31)) * 31)) * 31, 31), 31), 31, this.url), 31), 31, this.dismissible);
        CTA cta = this.cta;
        int iD = androidx.camera.camera2.internal.l.d(w.c(androidx.camera.camera2.internal.l.b(this.autoCloseTime, w.c(w.b(w.b((iC + (cta == null ? 0 : cta.hashCode())) * 31, 31, this.entityId), 31, this.entityType), 31, this.isFrequencyCappingEnabled), 31), 31, this.autoDismiss), 31, this.dynamicDataList);
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        int iC2 = w.c((iD + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31, 31, this.cardTransparency);
        LottieStyle lottieStyle = this.lottieStyle;
        int iHashCode = (iC2 + (lottieStyle == null ? 0 : lottieStyle.hashCode())) * 31;
        PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap = this.popUpPeriodicFrequencyCap;
        int iHashCode2 = (this.source.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode + (popUpPeriodicFrequencyCap == null ? 0 : popUpPeriodicFrequencyCap.hashCode())) * 31, 31, this.dynamicInfoV2)) * 31;
        String str = this.backgroundImageUrl;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getCardTransparency() {
        return this.cardTransparency;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final CardType getCardType() {
        return this.cardType;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getDismissible() {
        return this.dismissible;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final List getDynamicDataList() {
        return this.dynamicDataList;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final List getDynamicInfoV2() {
        return this.dynamicInfoV2;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getHorizontalMargin() {
        return this.horizontalMargin;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final LottieStyle getLottieStyle() {
        return this.lottieStyle;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getMaxCount() {
        return this.maxCount;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final PopUpPeriodicFrequencyCap getPopUpPeriodicFrequencyCap() {
        return this.popUpPeriodicFrequencyCap;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final PopUpWidgetCrossButtonPosition getPosition() {
        return this.position;
    }

    public final String toString() {
        boolean z = this.backgroundTransparency;
        PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition = this.position;
        CardType cardType = this.cardType;
        BannerType bannerType = this.bannerType;
        int i2 = this.horizontalMargin;
        float f2 = this.aspectRatio;
        String str = this.url;
        int i3 = this.maxCount;
        boolean z2 = this.dismissible;
        CTA cta = this.cta;
        String str2 = this.entityId;
        String str3 = this.entityType;
        boolean z3 = this.isFrequencyCappingEnabled;
        int i4 = this.autoCloseTime;
        boolean z4 = this.autoDismiss;
        List<DynamicData> list = this.dynamicDataList;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        boolean z5 = this.cardTransparency;
        LottieStyle lottieStyle = this.lottieStyle;
        PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap = this.popUpPeriodicFrequencyCap;
        List<DynamicInfoV2> list2 = this.dynamicInfoV2;
        PopUpSource popUpSource = this.source;
        String str4 = this.backgroundImageUrl;
        StringBuilder sb = new StringBuilder("HomePopUpWidget(backgroundTransparency=");
        sb.append(z);
        sb.append(", position=");
        sb.append(popUpWidgetCrossButtonPosition);
        sb.append(", cardType=");
        sb.append(cardType);
        sb.append(", bannerType=");
        sb.append(bannerType);
        sb.append(", horizontalMargin=");
        sb.append(i2);
        sb.append(", aspectRatio=");
        sb.append(f2);
        sb.append(", url=");
        androidx.compose.ui.unit.a.y(sb, str, ", maxCount=", i3, ", dismissible=");
        sb.append(z2);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", entityId=");
        androidx.compose.ui.unit.a.z(sb, str2, ", entityType=", str3, ", isFrequencyCappingEnabled=");
        com.swiggy.gandalf.widgets.v2.h.C(sb, z3, ", autoCloseTime=", i4, ", autoDismiss=");
        com.airbnb.lottie.compose.a.z(sb, z4, ", dynamicDataList=", list, ", frequencyCapping=");
        sb.append(frequencyCapping);
        sb.append(", cardTransparency=");
        sb.append(z5);
        sb.append(", lottieStyle=");
        sb.append(lottieStyle);
        sb.append(", popUpPeriodicFrequencyCap=");
        sb.append(popUpPeriodicFrequencyCap);
        sb.append(", dynamicInfoV2=");
        sb.append(list2);
        sb.append(", source=");
        sb.append(popUpSource);
        sb.append(", backgroundImageUrl=");
        return androidx.camera.camera2.internal.l.v(sb, str4, ")");
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Long getServerTimeStamp() {
        return this.serverTimeStamp;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final PopUpSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final void x(BusinessLine businessLine) {
        businessLine.getClass();
        this.businessLine = businessLine;
    }

    public final void y(String str) {
        str.getClass();
        this.page = str;
    }

    public final void z(Long l2) {
        this.serverTimeStamp = l2;
    }
}
