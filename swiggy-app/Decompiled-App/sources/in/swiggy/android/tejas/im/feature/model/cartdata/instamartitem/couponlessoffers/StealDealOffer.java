package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b&\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0002;:BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJL\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u001bJ\u0010\u0010&\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010/\u0012\u0004\b1\u0010.\u001a\u0004\b0\u0010\u001dR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00102\u0012\u0004\b4\u0010.\u001a\u0004\b3\u0010\u001fR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00105\u0012\u0004\b7\u0010.\u001a\u0004\b6\u0010!R\"\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010+\u0012\u0004\b9\u0010.\u001a\u0004\b8\u0010\u001b¨\u0006<"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/StealDealOffer;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "progressiveBarPercentage", "", "timeout", "", "movCrossed", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/StealDealOffer;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Float;", "component3", "()Ljava/lang/Integer;", "component4", "()Ljava/lang/Boolean;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/StealDealOffer;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "getText$annotations", "()V", "Ljava/lang/Float;", "getProgressiveBarPercentage", "getProgressiveBarPercentage$annotations", "Ljava/lang/Integer;", "getTimeout", "getTimeout$annotations", "Ljava/lang/Boolean;", "getMovCrossed", "getMovCrossed$annotations", "getIcon", "getIcon$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class StealDealOffer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("icon")
    private final String icon;

    @SerializedName("movCrossed")
    private final Boolean movCrossed;

    @SerializedName("progressiveBarPercentage")
    private final Float progressiveBarPercentage;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    @SerializedName("timeout")
    private final Integer timeout;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/StealDealOffer$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/StealDealOffer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return StealDealOffer$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ StealDealOffer(int i2, String str, Float f2, Integer num, Boolean bool, String str2, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.text = null;
        } else {
            this.text = str;
        }
        if ((i2 & 2) == 0) {
            this.progressiveBarPercentage = null;
        } else {
            this.progressiveBarPercentage = f2;
        }
        if ((i2 & 4) == 0) {
            this.timeout = null;
        } else {
            this.timeout = num;
        }
        if ((i2 & 8) == 0) {
            this.movCrossed = null;
        } else {
            this.movCrossed = bool;
        }
        if ((i2 & 16) == 0) {
            this.icon = null;
        } else {
            this.icon = str2;
        }
    }

    public static /* synthetic */ StealDealOffer copy$default(StealDealOffer stealDealOffer, String str, Float f2, Integer num, Boolean bool, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stealDealOffer.text;
        }
        if ((i2 & 2) != 0) {
            f2 = stealDealOffer.progressiveBarPercentage;
        }
        if ((i2 & 4) != 0) {
            num = stealDealOffer.timeout;
        }
        if ((i2 & 8) != 0) {
            bool = stealDealOffer.movCrossed;
        }
        if ((i2 & 16) != 0) {
            str2 = stealDealOffer.icon;
        }
        String str3 = str2;
        Integer num2 = num;
        return stealDealOffer.copy(str, f2, num2, bool, str3);
    }

    public static /* synthetic */ void getIcon$annotations() {
    }

    public static /* synthetic */ void getMovCrossed$annotations() {
    }

    public static /* synthetic */ void getProgressiveBarPercentage$annotations() {
    }

    public static /* synthetic */ void getText$annotations() {
    }

    public static /* synthetic */ void getTimeout$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(StealDealOffer self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.text != null) {
            output.i(serialDesc, 0, z1.f88597a, self.text);
        }
        if (output.o(serialDesc) || self.progressiveBarPercentage != null) {
            output.i(serialDesc, 1, e0.f88518a, self.progressiveBarPercentage);
        }
        if (output.o(serialDesc) || self.timeout != null) {
            output.i(serialDesc, 2, o0.f88561a, self.timeout);
        }
        if (output.o(serialDesc) || self.movCrossed != null) {
            output.i(serialDesc, 3, h.f88527a, self.movCrossed);
        }
        if (!output.o(serialDesc) && self.icon == null) {
            return;
        }
        output.i(serialDesc, 4, z1.f88597a, self.icon);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getProgressiveBarPercentage() {
        return this.progressiveBarPercentage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTimeout() {
        return this.timeout;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getMovCrossed() {
        return this.movCrossed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final StealDealOffer copy(String text, Float progressiveBarPercentage, Integer timeout, Boolean movCrossed, String icon) {
        return new StealDealOffer(text, progressiveBarPercentage, timeout, movCrossed, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StealDealOffer)) {
            return false;
        }
        StealDealOffer stealDealOffer = (StealDealOffer) other;
        return Intrinsics.e(this.text, stealDealOffer.text) && Intrinsics.e(this.progressiveBarPercentage, stealDealOffer.progressiveBarPercentage) && Intrinsics.e(this.timeout, stealDealOffer.timeout) && Intrinsics.e(this.movCrossed, stealDealOffer.movCrossed) && Intrinsics.e(this.icon, stealDealOffer.icon);
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Boolean getMovCrossed() {
        return this.movCrossed;
    }

    public final Float getProgressiveBarPercentage() {
        return this.progressiveBarPercentage;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getTimeout() {
        return this.timeout;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f2 = this.progressiveBarPercentage;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.timeout;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.movCrossed;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.icon;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.text;
        Float f2 = this.progressiveBarPercentage;
        Integer num = this.timeout;
        Boolean bool = this.movCrossed;
        String str2 = this.icon;
        StringBuilder sb = new StringBuilder("StealDealOffer(text=");
        sb.append(str);
        sb.append(", progressiveBarPercentage=");
        sb.append(f2);
        sb.append(", timeout=");
        sb.append(num);
        sb.append(", movCrossed=");
        sb.append(bool);
        sb.append(", icon=");
        return l.v(sb, str2, ")");
    }

    public StealDealOffer() {
        this((String) null, (Float) null, (Integer) null, (Boolean) null, (String) null, 31, (DefaultConstructorMarker) null);
    }

    public StealDealOffer(String str, Float f2, Integer num, Boolean bool, String str2) {
        this.text = str;
        this.progressiveBarPercentage = f2;
        this.timeout = num;
        this.movCrossed = bool;
        this.icon = str2;
    }

    public /* synthetic */ StealDealOffer(String str, Float f2, Integer num, Boolean bool, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : f2, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : bool, (i2 & 16) != 0 ? null : str2);
    }
}
