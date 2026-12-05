package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.unit.a;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u0000 N2\u00020\u0001:\u0002ONB{\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011B{\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0010\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0017J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0017J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0017J\u0012\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0017J\u0084\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0017J\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+J'\u00104\u001a\u0002012\u0006\u0010,\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0001¢\u0006\u0004\b2\u00103R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00105\u0012\u0004\b7\u00108\u001a\u0004\b6\u0010\u0017R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00105\u0012\u0004\b:\u00108\u001a\u0004\b9\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u00105\u0012\u0004\b<\u00108\u001a\u0004\b;\u0010\u0017R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010=\u0012\u0004\b?\u00108\u001a\u0004\b>\u0010\u001bR \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010@\u0012\u0004\bB\u00108\u001a\u0004\bA\u0010\u001dR\"\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u00105\u0012\u0004\bD\u00108\u001a\u0004\bC\u0010\u0017R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u00105\u0012\u0004\bF\u00108\u001a\u0004\bE\u0010\u0017R\"\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u00105\u0012\u0004\bH\u00108\u001a\u0004\bG\u0010\u0017R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010I\u0012\u0004\bK\u00108\u001a\u0004\bJ\u0010\"R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u00105\u0012\u0004\bM\u00108\u001a\u0004\bL\u0010\u0017¨\u0006P"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/SuccessNudge;", "", "", "offerId", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "", "progressiveBarPercentage", "", "movCrossed", "textColor", "backgroundColor", "progressiveBarColor", "", "timeout", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;DZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()D", "component5", "()Z", "component6", "component7", "component8", "component9", "()Ljava/lang/Integer;", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/SuccessNudge;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/SuccessNudge;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getOfferId", "getOfferId$annotations", "()V", "getText", "getText$annotations", "getImage", "getImage$annotations", "D", "getProgressiveBarPercentage", "getProgressiveBarPercentage$annotations", "Z", "getMovCrossed", "getMovCrossed$annotations", "getTextColor", "getTextColor$annotations", "getBackgroundColor", "getBackgroundColor$annotations", "getProgressiveBarColor", "getProgressiveBarColor$annotations", "Ljava/lang/Integer;", "getTimeout", "getTimeout$annotations", "getType", "getType$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class SuccessNudge {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("backgroundColor")
    private final String backgroundColor;

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    private final String image;

    @SerializedName("movCrossed")
    private final boolean movCrossed;
    private final String offerId;

    @SerializedName("progressiveBarColor")
    private final String progressiveBarColor;

    @SerializedName("progressiveBarPercentage")
    private final double progressiveBarPercentage;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    @SerializedName("textColor")
    private final String textColor;

    @SerializedName("timeout")
    private final Integer timeout;

    @SerializedName("type")
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/SuccessNudge$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/SuccessNudge;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return SuccessNudge$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ SuccessNudge(int i2, String str, String str2, String str3, double d2, boolean z, String str4, String str5, String str6, Integer num, String str7, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.offerId = null;
        } else {
            this.offerId = str;
        }
        if ((i2 & 2) == 0) {
            this.text = null;
        } else {
            this.text = str2;
        }
        if ((i2 & 4) == 0) {
            this.image = null;
        } else {
            this.image = str3;
        }
        if ((i2 & 8) == 0) {
            this.progressiveBarPercentage = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.progressiveBarPercentage = d2;
        }
        if ((i2 & 16) == 0) {
            this.movCrossed = false;
        } else {
            this.movCrossed = z;
        }
        if ((i2 & 32) == 0) {
            this.textColor = null;
        } else {
            this.textColor = str4;
        }
        if ((i2 & 64) == 0) {
            this.backgroundColor = null;
        } else {
            this.backgroundColor = str5;
        }
        if ((i2 & 128) == 0) {
            this.progressiveBarColor = null;
        } else {
            this.progressiveBarColor = str6;
        }
        if ((i2 & 256) == 0) {
            this.timeout = null;
        } else {
            this.timeout = num;
        }
        if ((i2 & 512) == 0) {
            this.type = null;
        } else {
            this.type = str7;
        }
    }

    public static /* synthetic */ SuccessNudge copy$default(SuccessNudge successNudge, String str, String str2, String str3, double d2, boolean z, String str4, String str5, String str6, Integer num, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = successNudge.offerId;
        }
        if ((i2 & 2) != 0) {
            str2 = successNudge.text;
        }
        if ((i2 & 4) != 0) {
            str3 = successNudge.image;
        }
        if ((i2 & 8) != 0) {
            d2 = successNudge.progressiveBarPercentage;
        }
        if ((i2 & 16) != 0) {
            z = successNudge.movCrossed;
        }
        if ((i2 & 32) != 0) {
            str4 = successNudge.textColor;
        }
        if ((i2 & 64) != 0) {
            str5 = successNudge.backgroundColor;
        }
        if ((i2 & 128) != 0) {
            str6 = successNudge.progressiveBarColor;
        }
        if ((i2 & 256) != 0) {
            num = successNudge.timeout;
        }
        if ((i2 & 512) != 0) {
            str7 = successNudge.type;
        }
        Integer num2 = num;
        String str8 = str7;
        double d3 = d2;
        String str9 = str3;
        return successNudge.copy(str, str2, str9, d3, z, str4, str5, str6, num2, str8);
    }

    public static /* synthetic */ void getBackgroundColor$annotations() {
    }

    public static /* synthetic */ void getImage$annotations() {
    }

    public static /* synthetic */ void getMovCrossed$annotations() {
    }

    public static /* synthetic */ void getOfferId$annotations() {
    }

    public static /* synthetic */ void getProgressiveBarColor$annotations() {
    }

    public static /* synthetic */ void getProgressiveBarPercentage$annotations() {
    }

    public static /* synthetic */ void getText$annotations() {
    }

    public static /* synthetic */ void getTextColor$annotations() {
    }

    public static /* synthetic */ void getTimeout$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(SuccessNudge self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.offerId != null) {
            output.i(serialDesc, 0, z1.f88597a, self.offerId);
        }
        if (output.o(serialDesc) || self.text != null) {
            output.i(serialDesc, 1, z1.f88597a, self.text);
        }
        if (output.o(serialDesc) || self.image != null) {
            output.i(serialDesc, 2, z1.f88597a, self.image);
        }
        if (output.o(serialDesc) || Double.compare(self.progressiveBarPercentage, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            output.E(serialDesc, 3, self.progressiveBarPercentage);
        }
        if (output.o(serialDesc) || self.movCrossed) {
            output.y(serialDesc, 4, self.movCrossed);
        }
        if (output.o(serialDesc) || self.textColor != null) {
            output.i(serialDesc, 5, z1.f88597a, self.textColor);
        }
        if (output.o(serialDesc) || self.backgroundColor != null) {
            output.i(serialDesc, 6, z1.f88597a, self.backgroundColor);
        }
        if (output.o(serialDesc) || self.progressiveBarColor != null) {
            output.i(serialDesc, 7, z1.f88597a, self.progressiveBarColor);
        }
        if (output.o(serialDesc) || self.timeout != null) {
            output.i(serialDesc, 8, o0.f88561a, self.timeout);
        }
        if (!output.o(serialDesc) && self.type == null) {
            return;
        }
        output.i(serialDesc, 9, z1.f88597a, self.type);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getProgressiveBarPercentage() {
        return this.progressiveBarPercentage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getMovCrossed() {
        return this.movCrossed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProgressiveBarColor() {
        return this.progressiveBarColor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getTimeout() {
        return this.timeout;
    }

    @NotNull
    public final SuccessNudge copy(String offerId, String text, String image, double progressiveBarPercentage, boolean movCrossed, String textColor, String backgroundColor, String progressiveBarColor, Integer timeout, String type) {
        return new SuccessNudge(offerId, text, image, progressiveBarPercentage, movCrossed, textColor, backgroundColor, progressiveBarColor, timeout, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuccessNudge)) {
            return false;
        }
        SuccessNudge successNudge = (SuccessNudge) other;
        return Intrinsics.e(this.offerId, successNudge.offerId) && Intrinsics.e(this.text, successNudge.text) && Intrinsics.e(this.image, successNudge.image) && Double.compare(this.progressiveBarPercentage, successNudge.progressiveBarPercentage) == 0 && this.movCrossed == successNudge.movCrossed && Intrinsics.e(this.textColor, successNudge.textColor) && Intrinsics.e(this.backgroundColor, successNudge.backgroundColor) && Intrinsics.e(this.progressiveBarColor, successNudge.progressiveBarColor) && Intrinsics.e(this.timeout, successNudge.timeout) && Intrinsics.e(this.type, successNudge.type);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getImage() {
        return this.image;
    }

    public final boolean getMovCrossed() {
        return this.movCrossed;
    }

    public final String getOfferId() {
        return this.offerId;
    }

    public final String getProgressiveBarColor() {
        return this.progressiveBarColor;
    }

    public final double getProgressiveBarPercentage() {
        return this.progressiveBarPercentage;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Integer getTimeout() {
        return this.timeout;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.offerId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.image;
        int iC = w.c(a1.b(this.progressiveBarPercentage, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31, this.movCrossed);
        String str4 = this.textColor;
        int iHashCode3 = (iC + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.backgroundColor;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.progressiveBarColor;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.timeout;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.type;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.offerId;
        String str2 = this.text;
        String str3 = this.image;
        double d2 = this.progressiveBarPercentage;
        boolean z = this.movCrossed;
        String str4 = this.textColor;
        String str5 = this.backgroundColor;
        String str6 = this.progressiveBarColor;
        Integer num = this.timeout;
        String str7 = this.type;
        StringBuilder sbW = w.w("SuccessNudge(offerId=", str, ", text=", str2, ", image=");
        sbW.append(str3);
        sbW.append(", progressiveBarPercentage=");
        sbW.append(d2);
        sbW.append(", movCrossed=");
        sbW.append(z);
        sbW.append(", textColor=");
        sbW.append(str4);
        a.z(sbW, ", backgroundColor=", str5, ", progressiveBarColor=", str6);
        sbW.append(", timeout=");
        sbW.append(num);
        sbW.append(", type=");
        sbW.append(str7);
        sbW.append(")");
        return sbW.toString();
    }

    public SuccessNudge() {
        this((String) null, (String) null, (String) null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, false, (String) null, (String) null, (String) null, (Integer) null, (String) null, 1023, (DefaultConstructorMarker) null);
    }

    public SuccessNudge(String str, String str2, String str3, double d2, boolean z, String str4, String str5, String str6, Integer num, String str7) {
        this.offerId = str;
        this.text = str2;
        this.image = str3;
        this.progressiveBarPercentage = d2;
        this.movCrossed = z;
        this.textColor = str4;
        this.backgroundColor = str5;
        this.progressiveBarColor = str6;
        this.timeout = num;
        this.type = str7;
    }

    public /* synthetic */ SuccessNudge(String str, String str2, String str3, double d2, boolean z, String str4, String str5, String str6, Integer num, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? null : str6, (i2 & 256) != 0 ? null : num, (i2 & 512) != 0 ? null : str7);
    }
}
