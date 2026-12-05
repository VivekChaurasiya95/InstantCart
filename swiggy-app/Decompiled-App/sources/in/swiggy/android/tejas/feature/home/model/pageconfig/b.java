package in.swiggy.android.tejas.feature.home.model.pageconfig;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0013\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/pageconfig/b;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/HomeConfig;", "", "lottieUrl", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "fallbackAssetId", "getFallbackAssetId", "ctaAssetId", "c", "", "ftueMaxFrequency", "I", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()I", "backgroundColor", "b", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class b extends HomeConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private final String backgroundColor;

    @NotNull
    private final String ctaAssetId;

    @NotNull
    private final String fallbackAssetId;
    private final int ftueMaxFrequency;

    @NotNull
    private final String lottieUrl;

    public /* synthetic */ b(int i2, int i3, String str, String str2, String str3, String str4, String str5) {
        super(i2, str, (u1) null);
        if ((i2 & 2) == 0) {
            this.lottieUrl = "";
        } else {
            this.lottieUrl = str2;
        }
        if ((i2 & 4) == 0) {
            this.fallbackAssetId = "";
        } else {
            this.fallbackAssetId = str3;
        }
        if ((i2 & 8) == 0) {
            this.ctaAssetId = "";
        } else {
            this.ctaAssetId = str4;
        }
        this.ftueMaxFrequency = (i2 & 16) == 0 ? 0 : i3;
        if ((i2 & 32) == 0) {
            this.backgroundColor = "";
        } else {
            this.backgroundColor = str5;
        }
    }

    public static final /* synthetic */ void f(b bVar, kotlinx.serialization.encoding.b bVar2, SerialDescriptor serialDescriptor) {
        HomeConfig.write$Self(bVar, bVar2, serialDescriptor);
        if (bVar2.o(serialDescriptor) || !Intrinsics.e(bVar.lottieUrl, "")) {
            bVar2.z(serialDescriptor, 1, bVar.lottieUrl);
        }
        if (bVar2.o(serialDescriptor) || !Intrinsics.e(bVar.fallbackAssetId, "")) {
            bVar2.z(serialDescriptor, 2, bVar.fallbackAssetId);
        }
        if (bVar2.o(serialDescriptor) || !Intrinsics.e(bVar.ctaAssetId, "")) {
            bVar2.z(serialDescriptor, 3, bVar.ctaAssetId);
        }
        if (bVar2.o(serialDescriptor) || bVar.ftueMaxFrequency != 0) {
            bVar2.u(4, bVar.ftueMaxFrequency, serialDescriptor);
        }
        if (!bVar2.o(serialDescriptor) && Intrinsics.e(bVar.backgroundColor, "")) {
            return;
        }
        bVar2.z(serialDescriptor, 5, bVar.backgroundColor);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCtaAssetId() {
        return this.ctaAssetId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getFtueMaxFrequency() {
        return this.ftueMaxFrequency;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.lottieUrl, bVar.lottieUrl) && Intrinsics.e(this.fallbackAssetId, bVar.fallbackAssetId) && Intrinsics.e(this.ctaAssetId, bVar.ctaAssetId) && this.ftueMaxFrequency == bVar.ftueMaxFrequency && Intrinsics.e(this.backgroundColor, bVar.backgroundColor);
    }

    public final int hashCode() {
        return this.backgroundColor.hashCode() + androidx.camera.camera2.internal.l.b(this.ftueMaxFrequency, w.b(w.b(this.lottieUrl.hashCode() * 31, 31, this.fallbackAssetId), 31, this.ctaAssetId), 31);
    }

    public final String toString() {
        String str = this.lottieUrl;
        String str2 = this.fallbackAssetId;
        String str3 = this.ctaAssetId;
        int i2 = this.ftueMaxFrequency;
        String str4 = this.backgroundColor;
        StringBuilder sbW = w.w("FtuePageConfig(lottieUrl=", str, ", fallbackAssetId=", str2, ", ctaAssetId=");
        androidx.compose.ui.unit.a.y(sbW, str3, ", ftueMaxFrequency=", i2, ", backgroundColor=");
        return androidx.camera.camera2.internal.l.v(sbW, str4, ")");
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.home.model.pageconfig.b$b, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, String str2, String str3, int i2, String str4) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.lottieUrl = str;
        this.fallbackAssetId = str2;
        this.ctaAssetId = str3;
        this.ftueMaxFrequency = i2;
        this.backgroundColor = str4;
    }

    public b() {
        this("", "", "", 0, "");
    }
}
