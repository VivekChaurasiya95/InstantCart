package in.swiggy.android.tejas.im.feedback.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/im/feedback/data/PostFeedbackCard;", "Landroid/os/Parcelable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "titleIcon", "e", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "a", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PostFeedbackCard implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PostFeedbackCard> CREATOR = new a();

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    private final String image;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("titleIcon")
    private final String titleIcon;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PostFeedbackCard(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new PostFeedbackCard[i2];
        }
    }

    public PostFeedbackCard(String str, String str2, String str3, String str4) {
        this.title = str;
        this.titleIcon = str2;
        this.description = str3;
        this.image = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitleIcon() {
        return this.titleIcon;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostFeedbackCard)) {
            return false;
        }
        PostFeedbackCard postFeedbackCard = (PostFeedbackCard) obj;
        return Intrinsics.e(this.title, postFeedbackCard.title) && Intrinsics.e(this.titleIcon, postFeedbackCard.titleIcon) && Intrinsics.e(this.description, postFeedbackCard.description) && Intrinsics.e(this.image, postFeedbackCard.image);
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.image;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.titleIcon;
        return l.w(w.w("PostFeedbackCard(title=", str, ", titleIcon=", str2, ", description="), this.description, ", image=", this.image, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.title);
        parcel.writeString(this.titleIcon);
        parcel.writeString(this.description);
        parcel.writeString(this.image);
    }
}
