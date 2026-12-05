package in.swiggy.android.tejas.feature.offers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001R$\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/offers/PostableOfferRequest;", "Landroid/os/Parcelable;", "", "", "offerIds", "Ljava/util/List;", "getOfferIds", "()Ljava/util/List;", "offerType", "Ljava/lang/String;", "getOfferType", "()Ljava/lang/String;", "couponCode", "getCouponCode", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getRestaurantId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PostableOfferRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PostableOfferRequest> CREATOR = new a();

    @SerializedName("couponCode")
    private final String couponCode;

    @SerializedName("offerIds")
    private final List<String> offerIds;

    @SerializedName("offerType")
    private final String offerType;

    @SerializedName(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID)
    private final String restaurantId;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PostableOfferRequest(parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new PostableOfferRequest[i2];
        }
    }

    public /* synthetic */ PostableOfferRequest(String str, int i2, List list) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? null : "offers", null, (i2 & 8) != 0 ? null : str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeStringList(this.offerIds);
        parcel.writeString(this.offerType);
        parcel.writeString(this.couponCode);
        parcel.writeString(this.restaurantId);
    }

    public PostableOfferRequest(List list, String str, String str2, String str3) {
        this.offerIds = list;
        this.offerType = str;
        this.couponCode = str2;
        this.restaurantId = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PostableOfferRequest() {
        this(null, 15, 0 == true ? 1 : 0);
    }
}
