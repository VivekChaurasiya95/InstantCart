package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0002EDBg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eBk\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0014J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJp\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u0010\u0010!\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&J'\u0010/\u001a\u00020,2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0001¢\u0006\u0004\b-\u0010.R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00100\u0012\u0004\b2\u00103\u001a\u0004\b1\u0010\u0014R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00100\u0012\u0004\b5\u00103\u001a\u0004\b4\u0010\u0014R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u00100\u0012\u0004\b7\u00103\u001a\u0004\b6\u0010\u0014R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00108\u0012\u0004\b:\u00103\u001a\u0004\b9\u0010\u0018R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010;\u0012\u0004\b=\u00103\u001a\u0004\b<\u0010\u001aR\"\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u00100\u0012\u0004\b?\u00103\u001a\u0004\b>\u0010\u0014R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u00100\u0012\u0004\bA\u00103\u001a\u0004\b@\u0010\u0014R\"\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010;\u0012\u0004\bC\u00103\u001a\u0004\bB\u0010\u001a¨\u0006F"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ToastComm;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "type", "icon", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/OfferToastCta;", "cta", "", "timeout", "offerId", "lottie", "mov", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/OfferToastCta;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/OfferToastCta;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/OfferToastCta;", "component5", "()Ljava/lang/Integer;", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/OfferToastCta;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ToastComm;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ToastComm;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getText", "getText$annotations", "()V", "getType", "getType$annotations", "getIcon", "getIcon$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/OfferToastCta;", "getCta", "getCta$annotations", "Ljava/lang/Integer;", "getTimeout", "getTimeout$annotations", "getOfferId", "getOfferId$annotations", "getLottie", "getLottie$annotations", "getMov", "getMov$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class ToastComm {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("cta")
    private final OfferToastCta cta;

    @SerializedName("icon")
    private final String icon;

    @SerializedName("lottie")
    private final String lottie;

    @SerializedName("mov")
    private final Integer mov;

    @SerializedName("offerId")
    private final String offerId;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    @SerializedName("timeout")
    private final Integer timeout;

    @SerializedName("type")
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ToastComm$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ToastComm;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return ToastComm$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ToastComm(int i2, String str, String str2, String str3, OfferToastCta offerToastCta, Integer num, String str4, String str5, Integer num2, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.text = null;
        } else {
            this.text = str;
        }
        if ((i2 & 2) == 0) {
            this.type = null;
        } else {
            this.type = str2;
        }
        if ((i2 & 4) == 0) {
            this.icon = null;
        } else {
            this.icon = str3;
        }
        if ((i2 & 8) == 0) {
            this.cta = null;
        } else {
            this.cta = offerToastCta;
        }
        if ((i2 & 16) == 0) {
            this.timeout = null;
        } else {
            this.timeout = num;
        }
        if ((i2 & 32) == 0) {
            this.offerId = null;
        } else {
            this.offerId = str4;
        }
        if ((i2 & 64) == 0) {
            this.lottie = null;
        } else {
            this.lottie = str5;
        }
        if ((i2 & 128) == 0) {
            this.mov = null;
        } else {
            this.mov = num2;
        }
    }

    public static /* synthetic */ ToastComm copy$default(ToastComm toastComm, String str, String str2, String str3, OfferToastCta offerToastCta, Integer num, String str4, String str5, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = toastComm.text;
        }
        if ((i2 & 2) != 0) {
            str2 = toastComm.type;
        }
        if ((i2 & 4) != 0) {
            str3 = toastComm.icon;
        }
        if ((i2 & 8) != 0) {
            offerToastCta = toastComm.cta;
        }
        if ((i2 & 16) != 0) {
            num = toastComm.timeout;
        }
        if ((i2 & 32) != 0) {
            str4 = toastComm.offerId;
        }
        if ((i2 & 64) != 0) {
            str5 = toastComm.lottie;
        }
        if ((i2 & 128) != 0) {
            num2 = toastComm.mov;
        }
        String str6 = str5;
        Integer num3 = num2;
        Integer num4 = num;
        String str7 = str4;
        return toastComm.copy(str, str2, str3, offerToastCta, num4, str7, str6, num3);
    }

    public static /* synthetic */ void getCta$annotations() {
    }

    public static /* synthetic */ void getIcon$annotations() {
    }

    public static /* synthetic */ void getLottie$annotations() {
    }

    public static /* synthetic */ void getMov$annotations() {
    }

    public static /* synthetic */ void getOfferId$annotations() {
    }

    public static /* synthetic */ void getText$annotations() {
    }

    public static /* synthetic */ void getTimeout$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(ToastComm self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.text != null) {
            output.i(serialDesc, 0, z1.f88597a, self.text);
        }
        if (output.o(serialDesc) || self.type != null) {
            output.i(serialDesc, 1, z1.f88597a, self.type);
        }
        if (output.o(serialDesc) || self.icon != null) {
            output.i(serialDesc, 2, z1.f88597a, self.icon);
        }
        if (output.o(serialDesc) || self.cta != null) {
            output.i(serialDesc, 3, OfferToastCta$$serializer.INSTANCE, self.cta);
        }
        if (output.o(serialDesc) || self.timeout != null) {
            output.i(serialDesc, 4, o0.f88561a, self.timeout);
        }
        if (output.o(serialDesc) || self.offerId != null) {
            output.i(serialDesc, 5, z1.f88597a, self.offerId);
        }
        if (output.o(serialDesc) || self.lottie != null) {
            output.i(serialDesc, 6, z1.f88597a, self.lottie);
        }
        if (!output.o(serialDesc) && self.mov == null) {
            return;
        }
        output.i(serialDesc, 7, o0.f88561a, self.mov);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OfferToastCta getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTimeout() {
        return this.timeout;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLottie() {
        return this.lottie;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getMov() {
        return this.mov;
    }

    @NotNull
    public final ToastComm copy(String text, String type, String icon, OfferToastCta cta, Integer timeout, String offerId, String lottie, Integer mov) {
        return new ToastComm(text, type, icon, cta, timeout, offerId, lottie, mov);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToastComm)) {
            return false;
        }
        ToastComm toastComm = (ToastComm) other;
        return Intrinsics.e(this.text, toastComm.text) && Intrinsics.e(this.type, toastComm.type) && Intrinsics.e(this.icon, toastComm.icon) && Intrinsics.e(this.cta, toastComm.cta) && Intrinsics.e(this.timeout, toastComm.timeout) && Intrinsics.e(this.offerId, toastComm.offerId) && Intrinsics.e(this.lottie, toastComm.lottie) && Intrinsics.e(this.mov, toastComm.mov);
    }

    public final OfferToastCta getCta() {
        return this.cta;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getLottie() {
        return this.lottie;
    }

    public final Integer getMov() {
        return this.mov;
    }

    public final String getOfferId() {
        return this.offerId;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getTimeout() {
        return this.timeout;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        OfferToastCta offerToastCta = this.cta;
        int iHashCode4 = (iHashCode3 + (offerToastCta == null ? 0 : offerToastCta.hashCode())) * 31;
        Integer num = this.timeout;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.offerId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lottie;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.mov;
        return iHashCode7 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.text;
        String str2 = this.type;
        String str3 = this.icon;
        OfferToastCta offerToastCta = this.cta;
        Integer num = this.timeout;
        String str4 = this.offerId;
        String str5 = this.lottie;
        Integer num2 = this.mov;
        StringBuilder sbW = w.w("ToastComm(text=", str, ", type=", str2, ", icon=");
        sbW.append(str3);
        sbW.append(", cta=");
        sbW.append(offerToastCta);
        sbW.append(", timeout=");
        a1.y(num, ", offerId=", str4, ", lottie=", sbW);
        sbW.append(str5);
        sbW.append(", mov=");
        sbW.append(num2);
        sbW.append(")");
        return sbW.toString();
    }

    public ToastComm() {
        this((String) null, (String) null, (String) null, (OfferToastCta) null, (Integer) null, (String) null, (String) null, (Integer) null, 255, (DefaultConstructorMarker) null);
    }

    public ToastComm(String str, String str2, String str3, OfferToastCta offerToastCta, Integer num, String str4, String str5, Integer num2) {
        this.text = str;
        this.type = str2;
        this.icon = str3;
        this.cta = offerToastCta;
        this.timeout = num;
        this.offerId = str4;
        this.lottie = str5;
        this.mov = num2;
    }

    public /* synthetic */ ToastComm(String str, String str2, String str3, OfferToastCta offerToastCta, Integer num, String str4, String str5, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : offerToastCta, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? null : num2);
    }
}
