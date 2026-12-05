package in.swiggy.android.tejas.oldapi.models.track.pageconfig;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo$$serializer;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo$$serializer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002\u0012!R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\b\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u0012\u0004\b\u001d\u0010\b\u001a\u0004\b\u001c\u0010\u0019R\"\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b#\u0010\b\u001a\u0004\b!\u0010\"R\"\u0010%\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010\b\u001a\u0004\b'\u0010(R\"\u0010*\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010\u0017\u0012\u0004\b,\u0010\b\u001a\u0004\b+\u0010\u0019¨\u0006."}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/track/pageconfig/a;", "", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/bottommediasheet/b;", "engagement", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/bottommediasheet/b;", "f", "()Lin/swiggy/android/tejas/feature/home/model/pageconfig/bottommediasheet/b;", "getEngagement$annotations", "()V", "Lin/swiggy/android/tejas/oldapi/models/track/pageconfig/b;", "dismissButton", "Lin/swiggy/android/tejas/oldapi/models/track/pageconfig/b;", "e", "()Lin/swiggy/android/tejas/oldapi/models/track/pageconfig/b;", "getDismissButton$annotations", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;", "action", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;", "a", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;", "getAction$annotations", "", "creativeId", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getCreativeId$annotations", "creativeType", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getCreativeType$annotations", "", "aspectRatio", "Ljava/lang/Float;", "b", "()Ljava/lang/Float;", "getAspectRatio$annotations", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "frequencyCappingInfo", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "g", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "getFrequencyCappingInfo$annotations", "widgetId", "h", "getWidgetId$annotations", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private final CTAInfo action;
    private final Float aspectRatio;
    private final String creativeId;
    private final String creativeType;
    private final b dismissButton;
    private final in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b engagement;
    private final FrequencyCappingInfo frequencyCappingInfo;
    private final String widgetId;

    public /* synthetic */ a(int i2, in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVar, b bVar2, CTAInfo cTAInfo, String str, String str2, Float f2, FrequencyCappingInfo frequencyCappingInfo, String str3) {
        if ((i2 & 1) == 0) {
            this.engagement = null;
        } else {
            this.engagement = bVar;
        }
        if ((i2 & 2) == 0) {
            this.dismissButton = null;
        } else {
            this.dismissButton = bVar2;
        }
        if ((i2 & 4) == 0) {
            this.action = null;
        } else {
            this.action = cTAInfo;
        }
        if ((i2 & 8) == 0) {
            this.creativeId = null;
        } else {
            this.creativeId = str;
        }
        if ((i2 & 16) == 0) {
            this.creativeType = null;
        } else {
            this.creativeType = str2;
        }
        if ((i2 & 32) == 0) {
            this.aspectRatio = null;
        } else {
            this.aspectRatio = f2;
        }
        if ((i2 & 64) == 0) {
            this.frequencyCappingInfo = null;
        } else {
            this.frequencyCappingInfo = frequencyCappingInfo;
        }
        if ((i2 & 128) == 0) {
            this.widgetId = null;
        } else {
            this.widgetId = str3;
        }
    }

    public static final /* synthetic */ void i(a aVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || aVar.engagement != null) {
            bVar.i(serialDescriptor, 0, in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b.a.INSTANCE, aVar.engagement);
        }
        if (bVar.o(serialDescriptor) || aVar.dismissButton != null) {
            bVar.i(serialDescriptor, 1, b.a.INSTANCE, aVar.dismissButton);
        }
        if (bVar.o(serialDescriptor) || aVar.action != null) {
            bVar.i(serialDescriptor, 2, CTAInfo$$serializer.INSTANCE, aVar.action);
        }
        if (bVar.o(serialDescriptor) || aVar.creativeId != null) {
            bVar.i(serialDescriptor, 3, z1.f88597a, aVar.creativeId);
        }
        if (bVar.o(serialDescriptor) || aVar.creativeType != null) {
            bVar.i(serialDescriptor, 4, z1.f88597a, aVar.creativeType);
        }
        if (bVar.o(serialDescriptor) || aVar.aspectRatio != null) {
            bVar.i(serialDescriptor, 5, e0.f88518a, aVar.aspectRatio);
        }
        if (bVar.o(serialDescriptor) || aVar.frequencyCappingInfo != null) {
            bVar.i(serialDescriptor, 6, FrequencyCappingInfo$$serializer.INSTANCE, aVar.frequencyCappingInfo);
        }
        if (!bVar.o(serialDescriptor) && aVar.widgetId == null) {
            return;
        }
        bVar.i(serialDescriptor, 7, z1.f88597a, aVar.widgetId);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CTAInfo getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCreativeId() {
        return this.creativeId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCreativeType() {
        return this.creativeType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final b getDismissButton() {
        return this.dismissButton;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.engagement, aVar.engagement) && Intrinsics.e(this.dismissButton, aVar.dismissButton) && Intrinsics.e(this.action, aVar.action) && Intrinsics.e(this.creativeId, aVar.creativeId) && Intrinsics.e(this.creativeType, aVar.creativeType) && Intrinsics.e(this.aspectRatio, aVar.aspectRatio) && Intrinsics.e(this.frequencyCappingInfo, aVar.frequencyCappingInfo) && Intrinsics.e(this.widgetId, aVar.widgetId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b getEngagement() {
        return this.engagement;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final FrequencyCappingInfo getFrequencyCappingInfo() {
        return this.frequencyCappingInfo;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVar = this.engagement;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        b bVar2 = this.dismissButton;
        int iHashCode2 = (iHashCode + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        CTAInfo cTAInfo = this.action;
        int iHashCode3 = (iHashCode2 + (cTAInfo == null ? 0 : cTAInfo.hashCode())) * 31;
        String str = this.creativeId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.creativeType;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f2 = this.aspectRatio;
        int iHashCode6 = (iHashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31;
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCappingInfo;
        int iHashCode7 = (iHashCode6 + (frequencyCappingInfo == null ? 0 : frequencyCappingInfo.hashCode())) * 31;
        String str3 = this.widgetId;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "BottomMediaSheet(engagement=" + this.engagement + ", dismissButton=" + this.dismissButton + ", action=" + this.action + ", creativeId=" + this.creativeId + ", creativeType=" + this.creativeType + ", aspectRatio=" + this.aspectRatio + ", frequencyCappingInfo=" + this.frequencyCappingInfo + ", widgetId=" + this.widgetId + ")";
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.oldapi.models.track.pageconfig.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return C0131a.INSTANCE;
        }

        private Companion() {
        }
    }

    public a() {
        this.engagement = null;
        this.dismissButton = null;
        this.action = null;
        this.creativeId = null;
        this.creativeType = null;
        this.aspectRatio = null;
        this.frequencyCappingInfo = null;
        this.widgetId = null;
    }
}
