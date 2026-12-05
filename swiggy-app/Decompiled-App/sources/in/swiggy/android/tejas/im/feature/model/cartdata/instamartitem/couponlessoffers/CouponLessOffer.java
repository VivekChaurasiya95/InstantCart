package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b!\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ@\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b(\u0010\u0019R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010+\u0012\u0004\b-\u0010*\u001a\u0004\b,\u0010\u001bR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010+\u0012\u0004\b/\u0010*\u001a\u0004\b.\u0010\u001bR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00100\u0012\u0004\b2\u0010*\u001a\u0004\b1\u0010\u001e¨\u00065"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessOffer;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "progressiveBarPercentage", "timeout", "", "movCrossed", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessOffer;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessOffer;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "getText$annotations", "()V", "Ljava/lang/Integer;", "getProgressiveBarPercentage", "getProgressiveBarPercentage$annotations", "getTimeout", "getTimeout$annotations", "Ljava/lang/Boolean;", "getMovCrossed", "getMovCrossed$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CouponLessOffer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("movCrossed")
    private final Boolean movCrossed;

    @SerializedName("improgressiveBarPercentage")
    private final Integer progressiveBarPercentage;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    @SerializedName("timeout")
    private final Integer timeout;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessOffer$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessOffer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CouponLessOffer$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ CouponLessOffer(int i2, String str, Integer num, Integer num2, Boolean bool, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.text = null;
        } else {
            this.text = str;
        }
        if ((i2 & 2) == 0) {
            this.progressiveBarPercentage = null;
        } else {
            this.progressiveBarPercentage = num;
        }
        if ((i2 & 4) == 0) {
            this.timeout = null;
        } else {
            this.timeout = num2;
        }
        if ((i2 & 8) == 0) {
            this.movCrossed = null;
        } else {
            this.movCrossed = bool;
        }
    }

    public static /* synthetic */ CouponLessOffer copy$default(CouponLessOffer couponLessOffer, String str, Integer num, Integer num2, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = couponLessOffer.text;
        }
        if ((i2 & 2) != 0) {
            num = couponLessOffer.progressiveBarPercentage;
        }
        if ((i2 & 4) != 0) {
            num2 = couponLessOffer.timeout;
        }
        if ((i2 & 8) != 0) {
            bool = couponLessOffer.movCrossed;
        }
        return couponLessOffer.copy(str, num, num2, bool);
    }

    public static /* synthetic */ void getMovCrossed$annotations() {
    }

    public static /* synthetic */ void getProgressiveBarPercentage$annotations() {
    }

    public static /* synthetic */ void getText$annotations() {
    }

    public static /* synthetic */ void getTimeout$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(CouponLessOffer self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.text != null) {
            output.i(serialDesc, 0, z1.f88597a, self.text);
        }
        if (output.o(serialDesc) || self.progressiveBarPercentage != null) {
            output.i(serialDesc, 1, o0.f88561a, self.progressiveBarPercentage);
        }
        if (output.o(serialDesc) || self.timeout != null) {
            output.i(serialDesc, 2, o0.f88561a, self.timeout);
        }
        if (!output.o(serialDesc) && self.movCrossed == null) {
            return;
        }
        output.i(serialDesc, 3, h.f88527a, self.movCrossed);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getProgressiveBarPercentage() {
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

    @NotNull
    public final CouponLessOffer copy(String text, Integer progressiveBarPercentage, Integer timeout, Boolean movCrossed) {
        return new CouponLessOffer(text, progressiveBarPercentage, timeout, movCrossed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponLessOffer)) {
            return false;
        }
        CouponLessOffer couponLessOffer = (CouponLessOffer) other;
        return Intrinsics.e(this.text, couponLessOffer.text) && Intrinsics.e(this.progressiveBarPercentage, couponLessOffer.progressiveBarPercentage) && Intrinsics.e(this.timeout, couponLessOffer.timeout) && Intrinsics.e(this.movCrossed, couponLessOffer.movCrossed);
    }

    public final Boolean getMovCrossed() {
        return this.movCrossed;
    }

    public final Integer getProgressiveBarPercentage() {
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
        Integer num = this.progressiveBarPercentage;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.timeout;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.movCrossed;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.text;
        Integer num = this.progressiveBarPercentage;
        Integer num2 = this.timeout;
        Boolean bool = this.movCrossed;
        StringBuilder sbM = k.m("CouponLessOffer(text=", str, ", progressiveBarPercentage=", ", timeout=", num);
        sbM.append(num2);
        sbM.append(", movCrossed=");
        sbM.append(bool);
        sbM.append(")");
        return sbM.toString();
    }

    public CouponLessOffer() {
        this((String) null, (Integer) null, (Integer) null, (Boolean) null, 15, (DefaultConstructorMarker) null);
    }

    public CouponLessOffer(String str, Integer num, Integer num2, Boolean bool) {
        this.text = str;
        this.progressiveBarPercentage = num;
        this.timeout = num2;
        this.movCrossed = bool;
    }

    public /* synthetic */ CouponLessOffer(String str, Integer num, Integer num2, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : num2, (i2 & 8) != 0 ? null : bool);
    }
}
