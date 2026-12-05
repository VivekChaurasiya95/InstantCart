package in.swiggy.android.tejas.feature.feedback;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/feature/feedback/FeedbackRequestBody;", "Landroid/os/Parcelable;", "", "orderJobId", "Ljava/lang/Long;", "getOrderJobId", "()Ljava/lang/Long;", "b", "(Ljava/lang/Long;)V", "", "Lin/swiggy/android/tejas/feature/feedback/Rating;", "rating", "Ljava/util/List;", "getRating", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "", "comments", "Ljava/lang/String;", "getComments", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "CREATOR", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FeedbackRequestBody implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("comments")
    private String comments;

    @SerializedName("order_job_id")
    private Long orderJobId;

    @SerializedName("ratings")
    private List<Rating> rating;

    public FeedbackRequestBody(Long l2, ArrayList arrayList, String str) {
        this.orderJobId = l2;
        this.rating = arrayList;
        this.comments = str;
    }

    public final void a(String str) {
        this.comments = str;
    }

    public final void b(Long l2) {
        this.orderJobId = l2;
    }

    public final void c(ArrayList arrayList) {
        this.rating = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedbackRequestBody)) {
            return false;
        }
        FeedbackRequestBody feedbackRequestBody = (FeedbackRequestBody) obj;
        return Intrinsics.e(this.orderJobId, feedbackRequestBody.orderJobId) && Intrinsics.e(this.rating, feedbackRequestBody.rating) && Intrinsics.e(this.comments, feedbackRequestBody.comments);
    }

    public final int hashCode() {
        Long l2 = this.orderJobId;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        List<Rating> list = this.rating;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.comments;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        Long l2 = this.orderJobId;
        List<Rating> list = this.rating;
        String str = this.comments;
        StringBuilder sb = new StringBuilder("FeedbackRequestBody(orderJobId=");
        sb.append(l2);
        sb.append(", rating=");
        sb.append(list);
        sb.append(", comments=");
        return l.v(sb, str, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeValue(this.orderJobId);
        parcel.writeTypedList(this.rating);
        parcel.writeString(this.comments);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.feedback.FeedbackRequestBody$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            Object value = parcel.readValue(Long.TYPE.getClassLoader());
            return new FeedbackRequestBody(value instanceof Long ? (Long) value : null, parcel.createTypedArrayList(Rating.INSTANCE), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new FeedbackRequestBody[i2];
        }

        private Companion() {
        }
    }

    public FeedbackRequestBody() {
        this(null, null, null);
    }
}
