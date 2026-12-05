package in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash;

import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.systemcheck.tools.c;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0002;:BG\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bBW\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017JX\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001c\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!J'\u0010*\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u0012R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010+\u0012\u0004\b0\u0010.\u001a\u0004\b/\u0010\u0012R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010+\u0012\u0004\b2\u0010.\u001a\u0004\b1\u0010\u0012R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010+\u0012\u0004\b4\u0010.\u001a\u0004\b3\u0010\u0012R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00105\u0012\u0004\b7\u0010.\u001a\u0004\b6\u0010\u0017R\"\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00105\u0012\u0004\b9\u0010.\u001a\u0004\b8\u0010\u0017¨\u0006<"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "", "", EntityTileTextContainer.TITLE, "subtitle", "titleColor", "subtitleColor", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "titleFont", "subtitleFont", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;)Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getTitle", "getTitle$annotations", "()V", "getSubtitle", "getSubtitle$annotations", "getTitleColor", "getTitleColor$annotations", "getSubtitleColor", "getSubtitleColor$annotations", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "getTitleFont", "getTitleFont$annotations", "getSubtitleFont", "getSubtitleFont$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class TextInfo {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String subtitle;
    private final String subtitleColor;
    private final LabelFont subtitleFont;
    private final String title;
    private final String titleColor;
    private final LabelFont titleFont;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return TextInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(6)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(7))};
    }

    public /* synthetic */ TextInfo(int i2, String str, String str2, String str3, String str4, LabelFont labelFont, LabelFont labelFont2, u1 u1Var) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, TextInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.title = str;
        this.subtitle = str2;
        this.titleColor = str3;
        this.subtitleColor = str4;
        if ((i2 & 16) == 0) {
            this.titleFont = null;
        } else {
            this.titleFont = labelFont;
        }
        if ((i2 & 32) == 0) {
            this.subtitleFont = null;
        } else {
            this.subtitleFont = labelFont2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return LabelFont.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return LabelFont.INSTANCE.serializer();
    }

    public static /* synthetic */ TextInfo copy$default(TextInfo textInfo, String str, String str2, String str3, String str4, LabelFont labelFont, LabelFont labelFont2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = textInfo.title;
        }
        if ((i2 & 2) != 0) {
            str2 = textInfo.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = textInfo.titleColor;
        }
        if ((i2 & 8) != 0) {
            str4 = textInfo.subtitleColor;
        }
        if ((i2 & 16) != 0) {
            labelFont = textInfo.titleFont;
        }
        if ((i2 & 32) != 0) {
            labelFont2 = textInfo.subtitleFont;
        }
        LabelFont labelFont3 = labelFont;
        LabelFont labelFont4 = labelFont2;
        return textInfo.copy(str, str2, str3, str4, labelFont3, labelFont4);
    }

    public static /* synthetic */ void getSubtitle$annotations() {
    }

    public static /* synthetic */ void getSubtitleColor$annotations() {
    }

    public static /* synthetic */ void getSubtitleFont$annotations() {
    }

    public static /* synthetic */ void getTitle$annotations() {
    }

    public static /* synthetic */ void getTitleColor$annotations() {
    }

    public static /* synthetic */ void getTitleFont$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(TextInfo self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        z1 z1Var = z1.f88597a;
        output.i(serialDesc, 0, z1Var, self.title);
        output.i(serialDesc, 1, z1Var, self.subtitle);
        output.i(serialDesc, 2, z1Var, self.titleColor);
        output.i(serialDesc, 3, z1Var, self.subtitleColor);
        if (output.o(serialDesc) || self.titleFont != null) {
            output.i(serialDesc, 4, lazyArr[4].getF87262a(), self.titleFont);
        }
        if (!output.o(serialDesc) && self.subtitleFont == null) {
            return;
        }
        output.i(serialDesc, 5, lazyArr[5].getF87262a(), self.subtitleFont);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleColor() {
        return this.titleColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitleColor() {
        return this.subtitleColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LabelFont getTitleFont() {
        return this.titleFont;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LabelFont getSubtitleFont() {
        return this.subtitleFont;
    }

    @NotNull
    public final TextInfo copy(String title, String subtitle, String titleColor, String subtitleColor, LabelFont titleFont, LabelFont subtitleFont) {
        return new TextInfo(title, subtitle, titleColor, subtitleColor, titleFont, subtitleFont);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextInfo)) {
            return false;
        }
        TextInfo textInfo = (TextInfo) other;
        return Intrinsics.e(this.title, textInfo.title) && Intrinsics.e(this.subtitle, textInfo.subtitle) && Intrinsics.e(this.titleColor, textInfo.titleColor) && Intrinsics.e(this.subtitleColor, textInfo.subtitleColor) && this.titleFont == textInfo.titleFont && this.subtitleFont == textInfo.subtitleFont;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getSubtitleColor() {
        return this.subtitleColor;
    }

    public final LabelFont getSubtitleFont() {
        return this.subtitleFont;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleColor() {
        return this.titleColor;
    }

    public final LabelFont getTitleFont() {
        return this.titleFont;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.titleColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitleColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LabelFont labelFont = this.titleFont;
        int iHashCode5 = (iHashCode4 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        LabelFont labelFont2 = this.subtitleFont;
        return iHashCode5 + (labelFont2 != null ? labelFont2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.titleColor;
        String str4 = this.subtitleColor;
        LabelFont labelFont = this.titleFont;
        LabelFont labelFont2 = this.subtitleFont;
        StringBuilder sbW = w.w("TextInfo(title=", str, ", subtitle=", str2, ", titleColor=");
        a.z(sbW, str3, ", subtitleColor=", str4, ", titleFont=");
        sbW.append(labelFont);
        sbW.append(", subtitleFont=");
        sbW.append(labelFont2);
        sbW.append(")");
        return sbW.toString();
    }

    public TextInfo(String str, String str2, String str3, String str4, LabelFont labelFont, LabelFont labelFont2) {
        this.title = str;
        this.subtitle = str2;
        this.titleColor = str3;
        this.subtitleColor = str4;
        this.titleFont = labelFont;
        this.subtitleFont = labelFont2;
    }

    public /* synthetic */ TextInfo(String str, String str2, String str3, String str4, LabelFont labelFont, LabelFont labelFont2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? null : labelFont, (i2 & 32) != 0 ? null : labelFont2);
    }
}
