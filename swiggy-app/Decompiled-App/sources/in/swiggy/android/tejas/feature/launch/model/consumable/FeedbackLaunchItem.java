package in.swiggy.android.tejas.feature.launch.model.consumable;

import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.assure.v1.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/model/consumable/FeedbackLaunchItem;", "Lin/swiggy/android/tejas/feature/launch/model/consumable/c;", "Landroid/os/Parcelable;", "", "orderJobId", "J", "e", "()J", "", "feedbackTitle", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "feedbackSubtitle", "b", "", "Lin/swiggy/android/tejas/feature/launch/model/consumable/FeedbackItem;", "feedbackItems", "Ljava/util/List;", "a", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FeedbackLaunchItem extends c implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<FeedbackLaunchItem> CREATOR = new a();

    @NotNull
    private final List<FeedbackItem> feedbackItems;
    private final String feedbackSubtitle;
    private final String feedbackTitle;
    private final long orderJobId;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            long j2 = parcel.readLong();
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(parcel.readParcelable(FeedbackLaunchItem.class.getClassLoader()));
            }
            return new FeedbackLaunchItem(j2, string, string2, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new FeedbackLaunchItem[i2];
        }
    }

    public FeedbackLaunchItem(long j2, String str, String str2, ArrayList arrayList) {
        this.orderJobId = j2;
        this.feedbackTitle = str;
        this.feedbackSubtitle = str2;
        this.feedbackItems = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getFeedbackItems() {
        return this.feedbackItems;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFeedbackSubtitle() {
        return this.feedbackSubtitle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFeedbackTitle() {
        return this.feedbackTitle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getOrderJobId() {
        return this.orderJobId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedbackLaunchItem)) {
            return false;
        }
        FeedbackLaunchItem feedbackLaunchItem = (FeedbackLaunchItem) obj;
        return this.orderJobId == feedbackLaunchItem.orderJobId && Intrinsics.e(this.feedbackTitle, feedbackLaunchItem.feedbackTitle) && Intrinsics.e(this.feedbackSubtitle, feedbackLaunchItem.feedbackSubtitle) && Intrinsics.e(this.feedbackItems, feedbackLaunchItem.feedbackItems);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.orderJobId) * 31;
        String str = this.feedbackTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.feedbackSubtitle;
        return this.feedbackItems.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "FeedbackLaunchItem(orderJobId=" + this.orderJobId + ", feedbackTitle=" + this.feedbackTitle + ", feedbackSubtitle=" + this.feedbackSubtitle + ", feedbackItems=" + this.feedbackItems + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeLong(this.orderJobId);
        parcel.writeString(this.feedbackTitle);
        parcel.writeString(this.feedbackSubtitle);
        Iterator itR = x0.r(this.feedbackItems, parcel);
        while (itR.hasNext()) {
            parcel.writeParcelable((Parcelable) itR.next(), i2);
        }
    }
}
