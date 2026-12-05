package in.swiggy.android.tejas.feature.feedback;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/feature/feedback/Rating;", "Landroid/os/Parcelable;", "", "typeId", "Ljava/lang/Integer;", "getTypeId", "()Ljava/lang/Integer;", "e", "(Ljava/lang/Integer;)V", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "rating", "getRating", "b", "", "dispositionIds", "[I", "getDispositionIds", "()[I", "a", "([I)V", "CREATOR", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Rating implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("disposition_ids")
    private int[] dispositionIds;

    @SerializedName("rating")
    private Integer rating;

    @SerializedName("type")
    private String type;

    @SerializedName("type_id")
    private Integer typeId;

    public Rating(Integer num, String str, Integer num2, int[] iArr) {
        this.typeId = num;
        this.type = str;
        this.rating = num2;
        this.dispositionIds = iArr;
    }

    public final void a(int[] iArr) {
        this.dispositionIds = iArr;
    }

    public final void b(Integer num) {
        this.rating = num;
    }

    public final void c(String str) {
        this.type = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(Integer num) {
        this.typeId = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rating)) {
            return false;
        }
        Rating rating = (Rating) obj;
        return Intrinsics.e(this.typeId, rating.typeId) && Intrinsics.e(this.type, rating.type) && Intrinsics.e(this.rating, rating.rating) && Intrinsics.e(this.dispositionIds, rating.dispositionIds);
    }

    public final int hashCode() {
        Integer num = this.typeId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.rating;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        int[] iArr = this.dispositionIds;
        return iHashCode3 + (iArr != null ? Arrays.hashCode(iArr) : 0);
    }

    public final String toString() {
        return "Rating(typeId=" + this.typeId + ", type=" + this.type + ", rating=" + this.rating + ", dispositionIds=" + Arrays.toString(this.dispositionIds) + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeValue(this.typeId);
        parcel.writeString(this.type);
        parcel.writeValue(this.rating);
        parcel.writeIntArray(this.dispositionIds);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.feedback.Rating$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            Class cls = Integer.TYPE;
            Object value = parcel.readValue(cls.getClassLoader());
            Integer num = value instanceof Integer ? (Integer) value : null;
            String string = parcel.readString();
            Object value2 = parcel.readValue(cls.getClassLoader());
            return new Rating(num, string, value2 instanceof Integer ? (Integer) value2 : null, parcel.createIntArray());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Rating[i2];
        }

        private Companion() {
        }
    }

    public Rating() {
        this(null, null, null, null);
    }
}
