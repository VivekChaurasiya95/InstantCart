package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000298BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 JL\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u001aJ\u0010\u0010$\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010*\u0012\u0004\b,\u0010-\u001a\u0004\b+\u0010\u001aR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010*\u0012\u0004\b/\u0010-\u001a\u0004\b.\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00100\u0012\u0004\b2\u0010-\u001a\u0004\b1\u0010\u001dR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010*\u0012\u0004\b4\u0010-\u001a\u0004\b3\u0010\u001aR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00105\u0012\u0004\b7\u0010-\u001a\u0004\b6\u0010 ¨\u0006:"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/QuantityThresholdHalfCard;", "", "", "imageId", EntityTileTextContainer.TITLE, "", "quantityThreshold", "thresholdReachedMessage", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CtaText;", "cta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CtaText;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CtaText;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/QuantityThresholdHalfCard;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "component5", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CtaText;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CtaText;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/QuantityThresholdHalfCard;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImageId", "getImageId$annotations", "()V", "getTitle", "getTitle$annotations", "Ljava/lang/Integer;", "getQuantityThreshold", "getQuantityThreshold$annotations", "getThresholdReachedMessage", "getThresholdReachedMessage$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CtaText;", "getCta", "getCta$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class QuantityThresholdHalfCard {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("cta")
    private final CtaText cta;

    @SerializedName("image_id")
    private final String imageId;

    @SerializedName("quantity_threshold")
    private final Integer quantityThreshold;

    @SerializedName("threshold_reached_message")
    private final String thresholdReachedMessage;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/QuantityThresholdHalfCard$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/QuantityThresholdHalfCard;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return QuantityThresholdHalfCard$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ QuantityThresholdHalfCard(int i2, String str, String str2, Integer num, String str3, CtaText ctaText, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.imageId = null;
        } else {
            this.imageId = str;
        }
        if ((i2 & 2) == 0) {
            this.title = null;
        } else {
            this.title = str2;
        }
        if ((i2 & 4) == 0) {
            this.quantityThreshold = null;
        } else {
            this.quantityThreshold = num;
        }
        if ((i2 & 8) == 0) {
            this.thresholdReachedMessage = null;
        } else {
            this.thresholdReachedMessage = str3;
        }
        if ((i2 & 16) == 0) {
            this.cta = null;
        } else {
            this.cta = ctaText;
        }
    }

    public static /* synthetic */ QuantityThresholdHalfCard copy$default(QuantityThresholdHalfCard quantityThresholdHalfCard, String str, String str2, Integer num, String str3, CtaText ctaText, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = quantityThresholdHalfCard.imageId;
        }
        if ((i2 & 2) != 0) {
            str2 = quantityThresholdHalfCard.title;
        }
        if ((i2 & 4) != 0) {
            num = quantityThresholdHalfCard.quantityThreshold;
        }
        if ((i2 & 8) != 0) {
            str3 = quantityThresholdHalfCard.thresholdReachedMessage;
        }
        if ((i2 & 16) != 0) {
            ctaText = quantityThresholdHalfCard.cta;
        }
        CtaText ctaText2 = ctaText;
        Integer num2 = num;
        return quantityThresholdHalfCard.copy(str, str2, num2, str3, ctaText2);
    }

    public static /* synthetic */ void getCta$annotations() {
    }

    public static /* synthetic */ void getImageId$annotations() {
    }

    public static /* synthetic */ void getQuantityThreshold$annotations() {
    }

    public static /* synthetic */ void getThresholdReachedMessage$annotations() {
    }

    public static /* synthetic */ void getTitle$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(QuantityThresholdHalfCard self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.imageId != null) {
            output.i(serialDesc, 0, z1.f88597a, self.imageId);
        }
        if (output.o(serialDesc) || self.title != null) {
            output.i(serialDesc, 1, z1.f88597a, self.title);
        }
        if (output.o(serialDesc) || self.quantityThreshold != null) {
            output.i(serialDesc, 2, o0.f88561a, self.quantityThreshold);
        }
        if (output.o(serialDesc) || self.thresholdReachedMessage != null) {
            output.i(serialDesc, 3, z1.f88597a, self.thresholdReachedMessage);
        }
        if (!output.o(serialDesc) && self.cta == null) {
            return;
        }
        output.i(serialDesc, 4, CtaText$$serializer.INSTANCE, self.cta);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getQuantityThreshold() {
        return this.quantityThreshold;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThresholdReachedMessage() {
        return this.thresholdReachedMessage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CtaText getCta() {
        return this.cta;
    }

    @NotNull
    public final QuantityThresholdHalfCard copy(String imageId, String title, Integer quantityThreshold, String thresholdReachedMessage, CtaText cta) {
        return new QuantityThresholdHalfCard(imageId, title, quantityThreshold, thresholdReachedMessage, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuantityThresholdHalfCard)) {
            return false;
        }
        QuantityThresholdHalfCard quantityThresholdHalfCard = (QuantityThresholdHalfCard) other;
        return Intrinsics.e(this.imageId, quantityThresholdHalfCard.imageId) && Intrinsics.e(this.title, quantityThresholdHalfCard.title) && Intrinsics.e(this.quantityThreshold, quantityThresholdHalfCard.quantityThreshold) && Intrinsics.e(this.thresholdReachedMessage, quantityThresholdHalfCard.thresholdReachedMessage) && Intrinsics.e(this.cta, quantityThresholdHalfCard.cta);
    }

    public final CtaText getCta() {
        return this.cta;
    }

    public final String getImageId() {
        return this.imageId;
    }

    public final Integer getQuantityThreshold() {
        return this.quantityThreshold;
    }

    public final String getThresholdReachedMessage() {
        return this.thresholdReachedMessage;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.imageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.quantityThreshold;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.thresholdReachedMessage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CtaText ctaText = this.cta;
        return iHashCode4 + (ctaText != null ? ctaText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.imageId;
        String str2 = this.title;
        Integer num = this.quantityThreshold;
        String str3 = this.thresholdReachedMessage;
        CtaText ctaText = this.cta;
        StringBuilder sbW = w.w("QuantityThresholdHalfCard(imageId=", str, ", title=", str2, ", quantityThreshold=");
        a1.y(num, ", thresholdReachedMessage=", str3, ", cta=", sbW);
        sbW.append(ctaText);
        sbW.append(")");
        return sbW.toString();
    }

    public QuantityThresholdHalfCard() {
        this((String) null, (String) null, (Integer) null, (String) null, (CtaText) null, 31, (DefaultConstructorMarker) null);
    }

    public QuantityThresholdHalfCard(String str, String str2, Integer num, String str3, CtaText ctaText) {
        this.imageId = str;
        this.title = str2;
        this.quantityThreshold = num;
        this.thresholdReachedMessage = str3;
        this.cta = ctaText;
    }

    public /* synthetic */ QuantityThresholdHalfCard(String str, String str2, Integer num, String str3, CtaText ctaText, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : ctaText);
    }
}
