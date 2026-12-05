package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.instamart.config.s;
import java.io.Serializable;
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
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0002EDBQ\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fBk\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b'\u0010&J\u0010\u0010(\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b(\u0010&J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010&J\u0012\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b,\u0010&J\u0010\u0010-\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b/\u0010&Jj\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b2\u0010&J\u0010\u00103\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b3\u0010\u001fJ\u001a\u00107\u001a\u0002062\b\u00105\u001a\u0004\u0018\u000104HÖ\u0003¢\u0006\u0004\b7\u00108R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00109\u001a\u0004\b:\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b;\u0010&R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u00109\u001a\u0004\b<\u0010&R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b=\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010>\u001a\u0004\b?\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b@\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010A\u001a\u0004\bB\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\bC\u0010&¨\u0006F"}, d2 = {"Lin/swiggy/android/instamart_base/product/OfferCallout;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "subText", "textColor", "subTextColor", "Lin/swiggy/android/instamart_base/product/Cta;", "cta", "backgroundImageId", "Lin/swiggy/android/instamart_base/product/OfferCalloutType;", "type", "offerId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/Cta;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/OfferCalloutType;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/Cta;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/OfferCalloutType;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/OfferCallout;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lin/swiggy/android/instamart_base/product/Cta;", "component6", "component7", "()Lin/swiggy/android/instamart_base/product/OfferCalloutType;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/Cta;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/OfferCalloutType;Ljava/lang/String;)Lin/swiggy/android/instamart_base/product/OfferCallout;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "getSubText", "getTextColor", "getSubTextColor", "Lin/swiggy/android/instamart_base/product/Cta;", "getCta", "getBackgroundImageId", "Lin/swiggy/android/instamart_base/product/OfferCalloutType;", "getType", "getOfferId", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class OfferCallout implements Serializable, Parcelable {
    private final String backgroundImageId;
    private final Cta cta;
    private final String offerId;
    private final String subText;
    private final String subTextColor;

    @NotNull
    private final String text;

    @NotNull
    private final String textColor;

    @NotNull
    private final OfferCalloutType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<OfferCallout> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(28)), null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/OfferCallout$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/OfferCallout;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return OfferCallout$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<OfferCallout> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfferCallout createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OfferCallout(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Cta.CREATOR.createFromParcel(parcel), parcel.readString(), OfferCalloutType.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfferCallout[] newArray(int i2) {
            return new OfferCallout[i2];
        }
    }

    public /* synthetic */ OfferCallout(int i2, String str, String str2, String str3, String str4, Cta cta, String str5, OfferCalloutType offerCalloutType, String str6, u1 u1Var) {
        if (255 != (i2 & 255)) {
            a2.b(i2, 255, OfferCallout$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.text = str;
        this.subText = str2;
        this.textColor = str3;
        this.subTextColor = str4;
        this.cta = cta;
        this.backgroundImageId = str5;
        this.type = offerCalloutType;
        this.offerId = str6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_() {
        OfferCalloutType[] offerCalloutTypeArrValues = OfferCalloutType.values();
        offerCalloutTypeArrValues.getClass();
        return new b0("in.swiggy.android.instamart_base.product.OfferCalloutType", offerCalloutTypeArrValues);
    }

    public static /* synthetic */ OfferCallout copy$default(OfferCallout offerCallout, String str, String str2, String str3, String str4, Cta cta, String str5, OfferCalloutType offerCalloutType, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = offerCallout.text;
        }
        if ((i2 & 2) != 0) {
            str2 = offerCallout.subText;
        }
        if ((i2 & 4) != 0) {
            str3 = offerCallout.textColor;
        }
        if ((i2 & 8) != 0) {
            str4 = offerCallout.subTextColor;
        }
        if ((i2 & 16) != 0) {
            cta = offerCallout.cta;
        }
        if ((i2 & 32) != 0) {
            str5 = offerCallout.backgroundImageId;
        }
        if ((i2 & 64) != 0) {
            offerCalloutType = offerCallout.type;
        }
        if ((i2 & 128) != 0) {
            str6 = offerCallout.offerId;
        }
        OfferCalloutType offerCalloutType2 = offerCalloutType;
        String str7 = str6;
        Cta cta2 = cta;
        String str8 = str5;
        return offerCallout.copy(str, str2, str3, str4, cta2, str8, offerCalloutType2, str7);
    }

    public static final /* synthetic */ void write$Self$instamart_base(OfferCallout self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.text);
        z1 z1Var = z1.f88597a;
        output.i(serialDesc, 1, z1Var, self.subText);
        output.z(serialDesc, 2, self.textColor);
        output.i(serialDesc, 3, z1Var, self.subTextColor);
        output.i(serialDesc, 4, Cta$$serializer.INSTANCE, self.cta);
        output.i(serialDesc, 5, z1Var, self.backgroundImageId);
        output.C(serialDesc, 6, lazyArr[6].getF87262a(), self.type);
        output.i(serialDesc, 7, z1Var, self.offerId);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubTextColor() {
        return this.subTextColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Cta getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBackgroundImageId() {
        return this.backgroundImageId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OfferCalloutType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    public final OfferCallout copy(@NotNull String text, String subText, @NotNull String textColor, String subTextColor, Cta cta, String backgroundImageId, @NotNull OfferCalloutType type, String offerId) {
        text.getClass();
        textColor.getClass();
        type.getClass();
        return new OfferCallout(text, subText, textColor, subTextColor, cta, backgroundImageId, type, offerId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferCallout)) {
            return false;
        }
        OfferCallout offerCallout = (OfferCallout) other;
        return Intrinsics.e(this.text, offerCallout.text) && Intrinsics.e(this.subText, offerCallout.subText) && Intrinsics.e(this.textColor, offerCallout.textColor) && Intrinsics.e(this.subTextColor, offerCallout.subTextColor) && Intrinsics.e(this.cta, offerCallout.cta) && Intrinsics.e(this.backgroundImageId, offerCallout.backgroundImageId) && this.type == offerCallout.type && Intrinsics.e(this.offerId, offerCallout.offerId);
    }

    public final String getBackgroundImageId() {
        return this.backgroundImageId;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final String getOfferId() {
        return this.offerId;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getSubTextColor() {
        return this.subTextColor;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final OfferCalloutType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.subText;
        int iB = w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.textColor);
        String str2 = this.subTextColor;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        Cta cta = this.cta;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str3 = this.backgroundImageId;
        int iHashCode4 = (this.type.hashCode() + ((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.offerId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.text;
        String str2 = this.subText;
        String str3 = this.textColor;
        String str4 = this.subTextColor;
        Cta cta = this.cta;
        String str5 = this.backgroundImageId;
        OfferCalloutType offerCalloutType = this.type;
        String str6 = this.offerId;
        StringBuilder sbW = w.w("OfferCallout(text=", str, ", subText=", str2, ", textColor=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", subTextColor=", str4, ", cta=");
        sbW.append(cta);
        sbW.append(", backgroundImageId=");
        sbW.append(str5);
        sbW.append(", type=");
        sbW.append(offerCalloutType);
        sbW.append(", offerId=");
        sbW.append(str6);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.text);
        dest.writeString(this.subText);
        dest.writeString(this.textColor);
        dest.writeString(this.subTextColor);
        Cta cta = this.cta;
        if (cta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cta.writeToParcel(dest, flags);
        }
        dest.writeString(this.backgroundImageId);
        this.type.writeToParcel(dest, flags);
        dest.writeString(this.offerId);
    }

    public OfferCallout(@NotNull String str, String str2, @NotNull String str3, String str4, Cta cta, String str5, @NotNull OfferCalloutType offerCalloutType, String str6) {
        str.getClass();
        str3.getClass();
        offerCalloutType.getClass();
        this.text = str;
        this.subText = str2;
        this.textColor = str3;
        this.subTextColor = str4;
        this.cta = cta;
        this.backgroundImageId = str5;
        this.type = offerCalloutType;
        this.offerId = str6;
    }
}
