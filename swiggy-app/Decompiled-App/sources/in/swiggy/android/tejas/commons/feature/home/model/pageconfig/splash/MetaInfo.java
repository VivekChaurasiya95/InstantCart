package in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash;

import androidx.camera.camera2.internal.l;
import defpackage.w;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J4\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u0017R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010#\u0012\u0004\b(\u0010&\u001a\u0004\b'\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010#\u0012\u0004\b*\u0010&\u001a\u0004\b)\u0010\u0017¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/MetaInfo;", "", "", "ctaTextColor", "ctaBgColor", "ctaImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/MetaInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/MetaInfo;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCtaTextColor", "getCtaTextColor$annotations", "()V", "getCtaBgColor", "getCtaBgColor$annotations", "getCtaImage", "getCtaImage$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MetaInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String ctaBgColor;
    private final String ctaImage;
    private final String ctaTextColor;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/MetaInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/MetaInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MetaInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MetaInfo(int i2, String str, String str2, String str3, u1 u1Var) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, MetaInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.ctaTextColor = str;
        this.ctaBgColor = str2;
        this.ctaImage = str3;
    }

    public static /* synthetic */ MetaInfo copy$default(MetaInfo metaInfo, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = metaInfo.ctaTextColor;
        }
        if ((i2 & 2) != 0) {
            str2 = metaInfo.ctaBgColor;
        }
        if ((i2 & 4) != 0) {
            str3 = metaInfo.ctaImage;
        }
        return metaInfo.copy(str, str2, str3);
    }

    public static /* synthetic */ void getCtaBgColor$annotations() {
    }

    public static /* synthetic */ void getCtaImage$annotations() {
    }

    public static /* synthetic */ void getCtaTextColor$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(MetaInfo self, b output, SerialDescriptor serialDesc) {
        z1 z1Var = z1.f88597a;
        output.i(serialDesc, 0, z1Var, self.ctaTextColor);
        output.i(serialDesc, 1, z1Var, self.ctaBgColor);
        output.i(serialDesc, 2, z1Var, self.ctaImage);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtaTextColor() {
        return this.ctaTextColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCtaBgColor() {
        return this.ctaBgColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCtaImage() {
        return this.ctaImage;
    }

    @NotNull
    public final MetaInfo copy(String ctaTextColor, String ctaBgColor, String ctaImage) {
        return new MetaInfo(ctaTextColor, ctaBgColor, ctaImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaInfo)) {
            return false;
        }
        MetaInfo metaInfo = (MetaInfo) other;
        return Intrinsics.e(this.ctaTextColor, metaInfo.ctaTextColor) && Intrinsics.e(this.ctaBgColor, metaInfo.ctaBgColor) && Intrinsics.e(this.ctaImage, metaInfo.ctaImage);
    }

    public final String getCtaBgColor() {
        return this.ctaBgColor;
    }

    public final String getCtaImage() {
        return this.ctaImage;
    }

    public final String getCtaTextColor() {
        return this.ctaTextColor;
    }

    public int hashCode() {
        String str = this.ctaTextColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ctaBgColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctaImage;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.ctaTextColor;
        String str2 = this.ctaBgColor;
        return l.v(w.w("MetaInfo(ctaTextColor=", str, ", ctaBgColor=", str2, ", ctaImage="), this.ctaImage, ")");
    }

    public MetaInfo(String str, String str2, String str3) {
        this.ctaTextColor = str;
        this.ctaBgColor = str2;
        this.ctaImage = str3;
    }
}
