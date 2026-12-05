package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.instamart_base.store.data.CTA;
import in.swiggy.android.instamart_base.store.data.a;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002CBB[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eBa\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJd\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%J'\u0010.\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010/\u0012\u0004\b1\u00102\u001a\u0004\b0\u0010\u0014R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010/\u0012\u0004\b4\u00102\u001a\u0004\b3\u0010\u0014R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010/\u0012\u0004\b6\u00102\u001a\u0004\b5\u0010\u0014R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010/\u0012\u0004\b8\u00102\u001a\u0004\b7\u0010\u0014R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00109\u0012\u0004\b;\u00102\u001a\u0004\b:\u0010\u0019R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010<\u0012\u0004\b>\u00102\u001a\u0004\b=\u0010\u001bR\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010?\u0012\u0004\bA\u00102\u001a\u0004\b@\u0010\u001d¨\u0006D"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessNudgeComms;", "", "", EntityTileTextContainer.TITLE, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "offerId", "", "timeout", "", "movCrossed", "Lin/swiggy/android/instamart_base/store/data/CTA;", "cta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Lin/swiggy/android/instamart_base/store/data/CTA;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Lin/swiggy/android/instamart_base/store/data/CTA;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6", "()Ljava/lang/Boolean;", "component7", "()Lin/swiggy/android/instamart_base/store/data/CTA;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Lin/swiggy/android/instamart_base/store/data/CTA;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessNudgeComms;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessNudgeComms;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getTitle", "getTitle$annotations", "()V", "getText", "getText$annotations", "getImage", "getImage$annotations", "getOfferId", "getOfferId$annotations", "Ljava/lang/Integer;", "getTimeout", "getTimeout$annotations", "Ljava/lang/Boolean;", "getMovCrossed", "getMovCrossed$annotations", "Lin/swiggy/android/instamart_base/store/data/CTA;", "getCta", "getCta$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CouponLessNudgeComms {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    private final String image;

    @SerializedName("movCrossed")
    private final Boolean movCrossed;

    @SerializedName("offerId")
    private final String offerId;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    @SerializedName("timeout")
    private final Integer timeout;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessNudgeComms$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessNudgeComms;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CouponLessNudgeComms$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ CouponLessNudgeComms(int i2, String str, String str2, String str3, String str4, Integer num, Boolean bool, CTA cta, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.title = null;
        } else {
            this.title = str;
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
            this.offerId = null;
        } else {
            this.offerId = str4;
        }
        if ((i2 & 16) == 0) {
            this.timeout = null;
        } else {
            this.timeout = num;
        }
        if ((i2 & 32) == 0) {
            this.movCrossed = null;
        } else {
            this.movCrossed = bool;
        }
        if ((i2 & 64) == 0) {
            this.cta = null;
        } else {
            this.cta = cta;
        }
    }

    public static /* synthetic */ CouponLessNudgeComms copy$default(CouponLessNudgeComms couponLessNudgeComms, String str, String str2, String str3, String str4, Integer num, Boolean bool, CTA cta, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = couponLessNudgeComms.title;
        }
        if ((i2 & 2) != 0) {
            str2 = couponLessNudgeComms.text;
        }
        if ((i2 & 4) != 0) {
            str3 = couponLessNudgeComms.image;
        }
        if ((i2 & 8) != 0) {
            str4 = couponLessNudgeComms.offerId;
        }
        if ((i2 & 16) != 0) {
            num = couponLessNudgeComms.timeout;
        }
        if ((i2 & 32) != 0) {
            bool = couponLessNudgeComms.movCrossed;
        }
        if ((i2 & 64) != 0) {
            cta = couponLessNudgeComms.cta;
        }
        Boolean bool2 = bool;
        CTA cta2 = cta;
        Integer num2 = num;
        String str5 = str3;
        return couponLessNudgeComms.copy(str, str2, str5, str4, num2, bool2, cta2);
    }

    public static /* synthetic */ void getCta$annotations() {
    }

    public static /* synthetic */ void getImage$annotations() {
    }

    public static /* synthetic */ void getMovCrossed$annotations() {
    }

    public static /* synthetic */ void getOfferId$annotations() {
    }

    public static /* synthetic */ void getText$annotations() {
    }

    public static /* synthetic */ void getTimeout$annotations() {
    }

    public static /* synthetic */ void getTitle$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(CouponLessNudgeComms self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.title != null) {
            output.i(serialDesc, 0, z1.f88597a, self.title);
        }
        if (output.o(serialDesc) || self.text != null) {
            output.i(serialDesc, 1, z1.f88597a, self.text);
        }
        if (output.o(serialDesc) || self.image != null) {
            output.i(serialDesc, 2, z1.f88597a, self.image);
        }
        if (output.o(serialDesc) || self.offerId != null) {
            output.i(serialDesc, 3, z1.f88597a, self.offerId);
        }
        if (output.o(serialDesc) || self.timeout != null) {
            output.i(serialDesc, 4, o0.f88561a, self.timeout);
        }
        if (output.o(serialDesc) || self.movCrossed != null) {
            output.i(serialDesc, 5, h.f88527a, self.movCrossed);
        }
        if (!output.o(serialDesc) && self.cta == null) {
            return;
        }
        output.i(serialDesc, 6, a.f54210a, self.cta);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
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
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTimeout() {
        return this.timeout;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getMovCrossed() {
        return this.movCrossed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final CouponLessNudgeComms copy(String title, String text, String image, String offerId, Integer timeout, Boolean movCrossed, CTA cta) {
        return new CouponLessNudgeComms(title, text, image, offerId, timeout, movCrossed, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponLessNudgeComms)) {
            return false;
        }
        CouponLessNudgeComms couponLessNudgeComms = (CouponLessNudgeComms) other;
        return Intrinsics.e(this.title, couponLessNudgeComms.title) && Intrinsics.e(this.text, couponLessNudgeComms.text) && Intrinsics.e(this.image, couponLessNudgeComms.image) && Intrinsics.e(this.offerId, couponLessNudgeComms.offerId) && Intrinsics.e(this.timeout, couponLessNudgeComms.timeout) && Intrinsics.e(this.movCrossed, couponLessNudgeComms.movCrossed) && Intrinsics.e(this.cta, couponLessNudgeComms.cta);
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final String getImage() {
        return this.image;
    }

    public final Boolean getMovCrossed() {
        return this.movCrossed;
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

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.image;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.offerId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.timeout;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.movCrossed;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        CTA cta = this.cta;
        return iHashCode6 + (cta != null ? cta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.text;
        String str3 = this.image;
        String str4 = this.offerId;
        Integer num = this.timeout;
        Boolean bool = this.movCrossed;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("CouponLessNudgeComms(title=", str, ", text=", str2, ", image=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", offerId=", str4, ", timeout=");
        sbW.append(num);
        sbW.append(", movCrossed=");
        sbW.append(bool);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }

    public CouponLessNudgeComms() {
        this((String) null, (String) null, (String) null, (String) null, (Integer) null, (Boolean) null, (CTA) null, 127, (DefaultConstructorMarker) null);
    }

    public CouponLessNudgeComms(String str, String str2, String str3, String str4, Integer num, Boolean bool, CTA cta) {
        this.title = str;
        this.text = str2;
        this.image = str3;
        this.offerId = str4;
        this.timeout = num;
        this.movCrossed = bool;
        this.cta = cta;
    }

    public /* synthetic */ CouponLessNudgeComms(String str, String str2, String str3, String str4, Integer num, Boolean bool, CTA cta, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : bool, (i2 & 64) != 0 ? null : cta);
    }
}
