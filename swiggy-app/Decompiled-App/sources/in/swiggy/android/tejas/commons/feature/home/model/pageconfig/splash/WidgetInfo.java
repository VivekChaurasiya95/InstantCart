package in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010)\u0012\u0004\b+\u0010(\u001a\u0004\b*\u0010\u0019¨\u0006."}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/WidgetInfo;", "", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "textInfo", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;", "ctaInfo", "<init>", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/WidgetInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "component2", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;", "copy", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;)Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/WidgetInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "getTextInfo", "getTextInfo$annotations", "()V", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;", "getCtaInfo", "getCtaInfo$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class WidgetInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final CTAInfo ctaInfo;
    private final TextInfo textInfo;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/WidgetInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/WidgetInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return WidgetInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ WidgetInfo(int i2, TextInfo textInfo, CTAInfo cTAInfo, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, WidgetInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.textInfo = textInfo;
        this.ctaInfo = cTAInfo;
    }

    public static /* synthetic */ WidgetInfo copy$default(WidgetInfo widgetInfo, TextInfo textInfo, CTAInfo cTAInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfo = widgetInfo.textInfo;
        }
        if ((i2 & 2) != 0) {
            cTAInfo = widgetInfo.ctaInfo;
        }
        return widgetInfo.copy(textInfo, cTAInfo);
    }

    public static /* synthetic */ void getCtaInfo$annotations() {
    }

    public static /* synthetic */ void getTextInfo$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(WidgetInfo self, b output, SerialDescriptor serialDesc) {
        output.i(serialDesc, 0, TextInfo$$serializer.INSTANCE, self.textInfo);
        output.i(serialDesc, 1, CTAInfo$$serializer.INSTANCE, self.ctaInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfo getTextInfo() {
        return this.textInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CTAInfo getCtaInfo() {
        return this.ctaInfo;
    }

    @NotNull
    public final WidgetInfo copy(TextInfo textInfo, CTAInfo ctaInfo) {
        return new WidgetInfo(textInfo, ctaInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetInfo)) {
            return false;
        }
        WidgetInfo widgetInfo = (WidgetInfo) other;
        return Intrinsics.e(this.textInfo, widgetInfo.textInfo) && Intrinsics.e(this.ctaInfo, widgetInfo.ctaInfo);
    }

    public final CTAInfo getCtaInfo() {
        return this.ctaInfo;
    }

    public final TextInfo getTextInfo() {
        return this.textInfo;
    }

    public int hashCode() {
        TextInfo textInfo = this.textInfo;
        int iHashCode = (textInfo == null ? 0 : textInfo.hashCode()) * 31;
        CTAInfo cTAInfo = this.ctaInfo;
        return iHashCode + (cTAInfo != null ? cTAInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WidgetInfo(textInfo=" + this.textInfo + ", ctaInfo=" + this.ctaInfo + ")";
    }

    public WidgetInfo(TextInfo textInfo, CTAInfo cTAInfo) {
        this.textInfo = textInfo;
        this.ctaInfo = cTAInfo;
    }
}
