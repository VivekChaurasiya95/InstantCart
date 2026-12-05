package in.swiggy.android.tejas.feature.offers.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/feature/offers/model/CouponSectionTitleFlashMessage;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "textColor", "getTextColor", "borderColor", "getBorderColor", "", "bgColors", "Ljava/util/List;", "getBgColors", "()Ljava/util/List;", EntityTileTextContainer.TITLE, "getTitle", "titleColor", "getTitleColor", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CouponSectionTitleFlashMessage implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CouponSectionTitleFlashMessage> CREATOR = new a();
    private final List<String> bgColors;
    private final String borderColor;
    private final String text;
    private final String textColor;
    private final String title;
    private final String titleColor;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CouponSectionTitleFlashMessage(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CouponSectionTitleFlashMessage[i2];
        }
    }

    public CouponSectionTitleFlashMessage(String str, String str2, String str3, String str4, String str5, ArrayList arrayList) {
        this.text = str;
        this.textColor = str2;
        this.borderColor = str3;
        this.bgColors = arrayList;
        this.title = str4;
        this.titleColor = str5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponSectionTitleFlashMessage)) {
            return false;
        }
        CouponSectionTitleFlashMessage couponSectionTitleFlashMessage = (CouponSectionTitleFlashMessage) obj;
        return Intrinsics.e(this.text, couponSectionTitleFlashMessage.text) && Intrinsics.e(this.textColor, couponSectionTitleFlashMessage.textColor) && Intrinsics.e(this.borderColor, couponSectionTitleFlashMessage.borderColor) && Intrinsics.e(this.bgColors, couponSectionTitleFlashMessage.bgColors) && Intrinsics.e(this.title, couponSectionTitleFlashMessage.title) && Intrinsics.e(this.titleColor, couponSectionTitleFlashMessage.titleColor);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.borderColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.bgColors;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.titleColor;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.textColor;
        String str3 = this.borderColor;
        List<String> list = this.bgColors;
        String str4 = this.title;
        String str5 = this.titleColor;
        StringBuilder sbW = w.w("CouponSectionTitleFlashMessage(text=", str, ", textColor=", str2, ", borderColor=");
        androidx.activity.a.A(sbW, str3, ", bgColors=", list, ", title=");
        return l.w(sbW, str4, ", titleColor=", str5, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.text);
        parcel.writeString(this.textColor);
        parcel.writeString(this.borderColor);
        parcel.writeStringList(this.bgColors);
        parcel.writeString(this.title);
        parcel.writeString(this.titleColor);
    }

    public CouponSectionTitleFlashMessage() {
        this(null, null, null, null, null, null);
    }
}
