package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001a\u0010 \u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010&\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010+\u001a\u00020*8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/HalfCard;", "Landroid/os/Parcelable;", "", "imageTitle", "Ljava/lang/String;", "getImageTitle", "()Ljava/lang/String;", "imageId", "getImageId", "detailedMessage", "getDetailedMessage", "linkText", "getLinkText", "tipHeaderMessage", "getTipHeaderMessage", "tipFooterMessage", "getTipFooterMessage", "buttonName", "getButtonName", "", "showManualOptions", "Z", "getShowManualOptions", "()Z", "", "minValidTipAmount", "D", "getMinValidTipAmount", "()D", "maxValidTipAmount", "getMaxValidTipAmount", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/TipWarnMessage;", "tipWarnMessage", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/TipWarnMessage;", "getTipWarnMessage", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/TipWarnMessage;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/TipOption;", "tipOptions", "Ljava/util/List;", "getTipOptions", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/HowItWorksCard;", "howItWorksCard", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/HowItWorksCard;", "getHowItWorksCard", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/HowItWorksCard;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HalfCard implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HalfCard> CREATOR = new a();

    @SerializedName("buttonName")
    @NotNull
    private final String buttonName;

    @SerializedName("detailedMessage")
    @NotNull
    private final String detailedMessage;

    @SerializedName("howItWorksCard")
    @NotNull
    private final HowItWorksCard howItWorksCard;

    @SerializedName("imageId")
    @NotNull
    private final String imageId;

    @SerializedName("imageTitle")
    @NotNull
    private final String imageTitle;

    @SerializedName("linkText")
    @NotNull
    private final String linkText;

    @SerializedName("maxValidTipAmount")
    private final double maxValidTipAmount;

    @SerializedName("minValidTipAmount")
    private final double minValidTipAmount;

    @SerializedName("showManualOptions")
    private final boolean showManualOptions;

    @SerializedName("tipFooterMessage")
    @NotNull
    private final String tipFooterMessage;

    @SerializedName("tipHeaderMessage")
    @NotNull
    private final String tipHeaderMessage;

    @SerializedName("tipOptions")
    @NotNull
    private final List<TipOption> tipOptions;

    @SerializedName("tipWarnMessage")
    @NotNull
    private final TipWarnMessage tipWarnMessage;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            double d2 = parcel.readDouble();
            double d3 = parcel.readDouble();
            TipWarnMessage tipWarnMessageCreateFromParcel = TipWarnMessage.CREATOR.createFromParcel(parcel);
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iA = 0;
            while (true) {
                String str = string;
                if (iA == i2) {
                    return new HalfCard(str, string2, string3, string4, string5, string6, string7, z, d2, d3, tipWarnMessageCreateFromParcel, arrayList, HowItWorksCard.CREATOR.createFromParcel(parcel));
                }
                iA = com.swiggy.gandalf.widgets.v2.h.a(TipOption.CREATOR, parcel, arrayList, iA, 1);
                string = str;
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new HalfCard[i2];
        }
    }

    public HalfCard(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, double d2, double d3, TipWarnMessage tipWarnMessage, ArrayList arrayList, HowItWorksCard howItWorksCard) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        tipWarnMessage.getClass();
        howItWorksCard.getClass();
        this.imageTitle = str;
        this.imageId = str2;
        this.detailedMessage = str3;
        this.linkText = str4;
        this.tipHeaderMessage = str5;
        this.tipFooterMessage = str6;
        this.buttonName = str7;
        this.showManualOptions = z;
        this.minValidTipAmount = d2;
        this.maxValidTipAmount = d3;
        this.tipWarnMessage = tipWarnMessage;
        this.tipOptions = arrayList;
        this.howItWorksCard = howItWorksCard;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HalfCard)) {
            return false;
        }
        HalfCard halfCard = (HalfCard) obj;
        return Intrinsics.e(this.imageTitle, halfCard.imageTitle) && Intrinsics.e(this.imageId, halfCard.imageId) && Intrinsics.e(this.detailedMessage, halfCard.detailedMessage) && Intrinsics.e(this.linkText, halfCard.linkText) && Intrinsics.e(this.tipHeaderMessage, halfCard.tipHeaderMessage) && Intrinsics.e(this.tipFooterMessage, halfCard.tipFooterMessage) && Intrinsics.e(this.buttonName, halfCard.buttonName) && this.showManualOptions == halfCard.showManualOptions && Double.compare(this.minValidTipAmount, halfCard.minValidTipAmount) == 0 && Double.compare(this.maxValidTipAmount, halfCard.maxValidTipAmount) == 0 && Intrinsics.e(this.tipWarnMessage, halfCard.tipWarnMessage) && Intrinsics.e(this.tipOptions, halfCard.tipOptions) && Intrinsics.e(this.howItWorksCard, halfCard.howItWorksCard);
    }

    public final int hashCode() {
        return this.howItWorksCard.hashCode() + androidx.camera.camera2.internal.l.d((this.tipWarnMessage.hashCode() + a1.b(this.maxValidTipAmount, a1.b(this.minValidTipAmount, w.c(w.b(w.b(w.b(w.b(w.b(w.b(this.imageTitle.hashCode() * 31, 31, this.imageId), 31, this.detailedMessage), 31, this.linkText), 31, this.tipHeaderMessage), 31, this.tipFooterMessage), 31, this.buttonName), 31, this.showManualOptions), 31), 31)) * 31, 31, this.tipOptions);
    }

    public final String toString() {
        String str = this.imageTitle;
        String str2 = this.imageId;
        String str3 = this.detailedMessage;
        String str4 = this.linkText;
        String str5 = this.tipHeaderMessage;
        String str6 = this.tipFooterMessage;
        String str7 = this.buttonName;
        boolean z = this.showManualOptions;
        double d2 = this.minValidTipAmount;
        double d3 = this.maxValidTipAmount;
        TipWarnMessage tipWarnMessage = this.tipWarnMessage;
        List<TipOption> list = this.tipOptions;
        HowItWorksCard howItWorksCard = this.howItWorksCard;
        StringBuilder sbW = w.w("HalfCard(imageTitle=", str, ", imageId=", str2, ", detailedMessage=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", linkText=", str4, ", tipHeaderMessage=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", tipFooterMessage=", str6, ", buttonName=");
        androidx.compose.ui.unit.a.A(sbW, str7, ", showManualOptions=", z, ", minValidTipAmount=");
        sbW.append(d2);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbW, ", maxValidTipAmount=", d3, ", tipWarnMessage=");
        sbW.append(tipWarnMessage);
        sbW.append(", tipOptions=");
        sbW.append(list);
        sbW.append(", howItWorksCard=");
        sbW.append(howItWorksCard);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.imageTitle);
        parcel.writeString(this.imageId);
        parcel.writeString(this.detailedMessage);
        parcel.writeString(this.linkText);
        parcel.writeString(this.tipHeaderMessage);
        parcel.writeString(this.tipFooterMessage);
        parcel.writeString(this.buttonName);
        parcel.writeInt(this.showManualOptions ? 1 : 0);
        parcel.writeDouble(this.minValidTipAmount);
        parcel.writeDouble(this.maxValidTipAmount);
        this.tipWarnMessage.writeToParcel(parcel, i2);
        Iterator itR = x0.r(this.tipOptions, parcel);
        while (itR.hasNext()) {
            ((TipOption) itR.next()).writeToParcel(parcel, i2);
        }
        this.howItWorksCard.writeToParcel(parcel, i2);
    }
}
