package in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping$$serializer;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002A@BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rB]\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001dJ\u0012\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b$\u0010%JR\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u001dJ\u0010\u0010)\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b)\u0010!J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b-\u0010.R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010/\u0012\u0004\b1\u00102\u001a\u0004\b0\u0010\u001dR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u00103\u0012\u0004\b5\u00102\u001a\u0004\b4\u0010\u001fR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00106\u0012\u0004\b8\u00102\u001a\u0004\b7\u0010!R \u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00106\u0012\u0004\b:\u00102\u001a\u0004\b9\u0010!R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010/\u0012\u0004\b<\u00102\u001a\u0004\b;\u0010\u001dR\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010=\u0012\u0004\b?\u00102\u001a\u0004\b>\u0010%¨\u0006B"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/SplashConfig;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/HomeConfig;", "", "widgetId", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/WidgetInfo;", "widgetInfo", "", "screenHoldTime", "maxViews", "entityType", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "frequencyCapping", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/WidgetInfo;IILjava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;)V", "seen0", "requestId", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/WidgetInfo;IILjava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/SplashConfig;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/WidgetInfo;", "component3", "()I", "component4", "component5", "component6", "()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "copy", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/WidgetInfo;IILjava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;)Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/SplashConfig;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getWidgetId", "getWidgetId$annotations", "()V", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/WidgetInfo;", "getWidgetInfo", "getWidgetInfo$annotations", "I", "getScreenHoldTime", "getScreenHoldTime$annotations", "getMaxViews", "getMaxViews$annotations", "getEntityType", "getEntityType$annotations", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "getFrequencyCapping", "getFrequencyCapping$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class SplashConfig extends HomeConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String entityType;
    private final FrequencyCapping frequencyCapping;
    private final int maxViews;
    private final int screenHoldTime;

    @NotNull
    private final String widgetId;
    private final WidgetInfo widgetInfo;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/SplashConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/SplashConfig;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return SplashConfig$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SplashConfig(int i2, String str, String str2, WidgetInfo widgetInfo, int i3, int i4, String str3, FrequencyCapping frequencyCapping, u1 u1Var) {
        super(i2, str, u1Var);
        if (30 != (i2 & 30)) {
            a2.b(i2, 30, SplashConfig$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.widgetId = str2;
        this.widgetInfo = widgetInfo;
        this.screenHoldTime = i3;
        this.maxViews = i4;
        if ((i2 & 32) == 0) {
            this.entityType = null;
        } else {
            this.entityType = str3;
        }
        if ((i2 & 64) == 0) {
            this.frequencyCapping = null;
        } else {
            this.frequencyCapping = frequencyCapping;
        }
    }

    public static /* synthetic */ SplashConfig copy$default(SplashConfig splashConfig, String str, WidgetInfo widgetInfo, int i2, int i3, String str2, FrequencyCapping frequencyCapping, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = splashConfig.widgetId;
        }
        if ((i4 & 2) != 0) {
            widgetInfo = splashConfig.widgetInfo;
        }
        if ((i4 & 4) != 0) {
            i2 = splashConfig.screenHoldTime;
        }
        if ((i4 & 8) != 0) {
            i3 = splashConfig.maxViews;
        }
        if ((i4 & 16) != 0) {
            str2 = splashConfig.entityType;
        }
        if ((i4 & 32) != 0) {
            frequencyCapping = splashConfig.frequencyCapping;
        }
        String str3 = str2;
        FrequencyCapping frequencyCapping2 = frequencyCapping;
        return splashConfig.copy(str, widgetInfo, i2, i3, str3, frequencyCapping2);
    }

    public static /* synthetic */ void getEntityType$annotations() {
    }

    public static /* synthetic */ void getFrequencyCapping$annotations() {
    }

    public static /* synthetic */ void getMaxViews$annotations() {
    }

    public static /* synthetic */ void getScreenHoldTime$annotations() {
    }

    public static /* synthetic */ void getWidgetId$annotations() {
    }

    public static /* synthetic */ void getWidgetInfo$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(SplashConfig self, b output, SerialDescriptor serialDesc) {
        HomeConfig.write$Self(self, output, serialDesc);
        output.z(serialDesc, 1, self.widgetId);
        output.i(serialDesc, 2, WidgetInfo$$serializer.INSTANCE, self.widgetInfo);
        output.u(3, self.screenHoldTime, serialDesc);
        output.u(4, self.maxViews, serialDesc);
        if (output.o(serialDesc) || self.entityType != null) {
            output.i(serialDesc, 5, z1.f88597a, self.entityType);
        }
        if (!output.o(serialDesc) && self.frequencyCapping == null) {
            return;
        }
        output.i(serialDesc, 6, FrequencyCapping$$serializer.INSTANCE, self.frequencyCapping);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WidgetInfo getWidgetInfo() {
        return this.widgetInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getScreenHoldTime() {
        return this.screenHoldTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMaxViews() {
        return this.maxViews;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    @NotNull
    public final SplashConfig copy(@NotNull String widgetId, WidgetInfo widgetInfo, int screenHoldTime, int maxViews, String entityType, FrequencyCapping frequencyCapping) {
        widgetId.getClass();
        return new SplashConfig(widgetId, widgetInfo, screenHoldTime, maxViews, entityType, frequencyCapping);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplashConfig)) {
            return false;
        }
        SplashConfig splashConfig = (SplashConfig) other;
        return Intrinsics.e(this.widgetId, splashConfig.widgetId) && Intrinsics.e(this.widgetInfo, splashConfig.widgetInfo) && this.screenHoldTime == splashConfig.screenHoldTime && this.maxViews == splashConfig.maxViews && Intrinsics.e(this.entityType, splashConfig.entityType) && Intrinsics.e(this.frequencyCapping, splashConfig.frequencyCapping);
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    public final int getMaxViews() {
        return this.maxViews;
    }

    public final int getScreenHoldTime() {
        return this.screenHoldTime;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public final WidgetInfo getWidgetInfo() {
        return this.widgetInfo;
    }

    public int hashCode() {
        int iHashCode = this.widgetId.hashCode() * 31;
        WidgetInfo widgetInfo = this.widgetInfo;
        int iB = l.b(this.maxViews, l.b(this.screenHoldTime, (iHashCode + (widgetInfo == null ? 0 : widgetInfo.hashCode())) * 31, 31), 31);
        String str = this.entityType;
        int iHashCode2 = (iB + (str == null ? 0 : str.hashCode())) * 31;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        return iHashCode2 + (frequencyCapping != null ? frequencyCapping.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.widgetId;
        WidgetInfo widgetInfo = this.widgetInfo;
        int i2 = this.screenHoldTime;
        int i3 = this.maxViews;
        String str2 = this.entityType;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        StringBuilder sb = new StringBuilder("SplashConfig(widgetId=");
        sb.append(str);
        sb.append(", widgetInfo=");
        sb.append(widgetInfo);
        sb.append(", screenHoldTime=");
        l.B(i2, i3, ", maxViews=", ", entityType=", sb);
        sb.append(str2);
        sb.append(", frequencyCapping=");
        sb.append(frequencyCapping);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashConfig(@NotNull String str, WidgetInfo widgetInfo, int i2, int i3, String str2, FrequencyCapping frequencyCapping) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        str.getClass();
        this.widgetId = str;
        this.widgetInfo = widgetInfo;
        this.screenHoldTime = i2;
        this.maxViews = i3;
        this.entityType = str2;
        this.frequencyCapping = frequencyCapping;
    }

    public /* synthetic */ SplashConfig(String str, WidgetInfo widgetInfo, int i2, int i3, String str2, FrequencyCapping frequencyCapping, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, widgetInfo, i2, i3, (i4 & 16) != 0 ? null : str2, (i4 & 32) != 0 ? null : frequencyCapping);
    }
}
