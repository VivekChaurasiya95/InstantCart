package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/TrackDeTippingCardData;", "Landroid/os/Parcelable;", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/HalfCard;", "halfCard", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/HalfCard;", "getHalfCard", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/HalfCard;", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/UnToldStoriesCardData;", "unToldStoriesCardData", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/UnToldStoriesCardData;", "getUnToldStoriesCardData", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/UnToldStoriesCardData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TrackDeTippingCardData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TrackDeTippingCardData> CREATOR = new a();

    @SerializedName("halfCard")
    @NotNull
    private final HalfCard halfCard;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("untoldStoriesCardData")
    @NotNull
    private final UnToldStoriesCardData unToldStoriesCardData;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TrackDeTippingCardData(parcel.readString(), HalfCard.CREATOR.createFromParcel(parcel), UnToldStoriesCardData.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TrackDeTippingCardData[i2];
        }
    }

    public TrackDeTippingCardData(String str, HalfCard halfCard, UnToldStoriesCardData unToldStoriesCardData) {
        str.getClass();
        halfCard.getClass();
        unToldStoriesCardData.getClass();
        this.id = str;
        this.halfCard = halfCard;
        this.unToldStoriesCardData = unToldStoriesCardData;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackDeTippingCardData)) {
            return false;
        }
        TrackDeTippingCardData trackDeTippingCardData = (TrackDeTippingCardData) obj;
        return Intrinsics.e(this.id, trackDeTippingCardData.id) && Intrinsics.e(this.halfCard, trackDeTippingCardData.halfCard) && Intrinsics.e(this.unToldStoriesCardData, trackDeTippingCardData.unToldStoriesCardData);
    }

    public final int hashCode() {
        return this.unToldStoriesCardData.hashCode() + ((this.halfCard.hashCode() + (this.id.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TrackDeTippingCardData(id=" + this.id + ", halfCard=" + this.halfCard + ", unToldStoriesCardData=" + this.unToldStoriesCardData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.id);
        this.halfCard.writeToParcel(parcel, i2);
        this.unToldStoriesCardData.writeToParcel(parcel, i2);
    }
}
