package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\nR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/PaymentDetailUnit;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", "e", "()Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", "setText", "(Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;)V", "amount", "a", "setAmount", "originalAmount", "c", "setOriginalAmount", "", "icon", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "type", "f", "setType", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PaymentDetailUnit implements Parcelable {

    @NotNull
    public static final String BILL_TYPE = "BILL_TYPE";

    @NotNull
    public static final String LINE_TYPE = "LINE";

    @SerializedName("amount")
    private TextSpan amount;

    @SerializedName("iconUrl")
    private String icon;

    @SerializedName("originalAmount")
    private TextSpan originalAmount;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private TextSpan text;

    @SerializedName("type")
    private String type;

    @NotNull
    public static final Parcelable.Creator<PaymentDetailUnit> CREATOR = new b();

    public static final class b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PaymentDetailUnit(parcel.readInt() == 0 ? null : TextSpan.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : TextSpan.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? TextSpan.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new PaymentDetailUnit[i2];
        }
    }

    public PaymentDetailUnit(TextSpan textSpan, TextSpan textSpan2, TextSpan textSpan3, String str, String str2) {
        this.text = textSpan;
        this.amount = textSpan2;
        this.originalAmount = textSpan3;
        this.icon = str;
        this.type = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextSpan getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextSpan getOriginalAmount() {
        return this.originalAmount;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextSpan getText() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentDetailUnit)) {
            return false;
        }
        PaymentDetailUnit paymentDetailUnit = (PaymentDetailUnit) obj;
        return Intrinsics.e(this.text, paymentDetailUnit.text) && Intrinsics.e(this.amount, paymentDetailUnit.amount) && Intrinsics.e(this.originalAmount, paymentDetailUnit.originalAmount) && Intrinsics.e(this.icon, paymentDetailUnit.icon) && Intrinsics.e(this.type, paymentDetailUnit.type);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        TextSpan textSpan = this.text;
        int iHashCode = (textSpan == null ? 0 : textSpan.hashCode()) * 31;
        TextSpan textSpan2 = this.amount;
        int iHashCode2 = (iHashCode + (textSpan2 == null ? 0 : textSpan2.hashCode())) * 31;
        TextSpan textSpan3 = this.originalAmount;
        int iHashCode3 = (iHashCode2 + (textSpan3 == null ? 0 : textSpan3.hashCode())) * 31;
        String str = this.icon;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.type;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        TextSpan textSpan = this.text;
        TextSpan textSpan2 = this.amount;
        TextSpan textSpan3 = this.originalAmount;
        String str = this.icon;
        String str2 = this.type;
        StringBuilder sb = new StringBuilder("PaymentDetailUnit(text=");
        sb.append(textSpan);
        sb.append(", amount=");
        sb.append(textSpan2);
        sb.append(", originalAmount=");
        sb.append(textSpan3);
        sb.append(", icon=");
        sb.append(str);
        sb.append(", type=");
        return l.v(sb, str2, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        TextSpan textSpan = this.text;
        if (textSpan == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textSpan.writeToParcel(parcel, i2);
        }
        TextSpan textSpan2 = this.amount;
        if (textSpan2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textSpan2.writeToParcel(parcel, i2);
        }
        TextSpan textSpan3 = this.originalAmount;
        if (textSpan3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textSpan3.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.icon);
        parcel.writeString(this.type);
    }

    public PaymentDetailUnit() {
        this(null, null, null, null, null);
    }
}
