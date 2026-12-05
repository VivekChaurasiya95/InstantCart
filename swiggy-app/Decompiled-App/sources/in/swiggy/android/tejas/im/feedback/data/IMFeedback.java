package in.swiggy.android.tejas.im.feedback.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/im/feedback/data/IMFeedback;", "Landroid/os/Parcelable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "i", "()Ljava/lang/String;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "e", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "c", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "header", "f", "Lin/swiggy/android/tejas/im/feedback/data/PostFeedbackCard;", "postFeedbackCard", "Lin/swiggy/android/tejas/im/feedback/data/PostFeedbackCard;", "h", "()Lin/swiggy/android/tejas/im/feedback/data/PostFeedbackCard;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "g", "Lin/swiggy/android/tejas/im/feedback/data/ViewType;", "type", "Lin/swiggy/android/tejas/im/feedback/data/ViewType;", "j", "()Lin/swiggy/android/tejas/im/feedback/data/ViewType;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "b", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class IMFeedback implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<IMFeedback> CREATOR = new a();

    @SerializedName("analytics")
    private final AnalyticsData analytics;

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    @SerializedName("header")
    private final String header;

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    private final String image;

    @SerializedName("postFeedbackCard")
    @NotNull
    private final PostFeedbackCard postFeedbackCard;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("type")
    @NotNull
    private final ViewType type;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new IMFeedback(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : CTA.CREATOR.createFromParcel(parcel), parcel.readString(), PostFeedbackCard.CREATOR.createFromParcel(parcel), parcel.readString(), ViewType.valueOf(parcel.readString()), parcel.readInt() != 0 ? AnalyticsData.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new IMFeedback[i2];
        }
    }

    public IMFeedback(String str, String str2, CTA cta, String str3, PostFeedbackCard postFeedbackCard, String str4, ViewType viewType, AnalyticsData analyticsData) {
        postFeedbackCard.getClass();
        viewType.getClass();
        this.title = str;
        this.description = str2;
        this.cta = cta;
        this.header = str3;
        this.postFeedbackCard = postFeedbackCard;
        this.image = str4;
        this.type = viewType;
        this.analytics = analyticsData;
    }

    public static IMFeedback a(IMFeedback iMFeedback, AnalyticsData analyticsData) {
        String str = iMFeedback.title;
        String str2 = iMFeedback.description;
        CTA cta = iMFeedback.cta;
        String str3 = iMFeedback.header;
        PostFeedbackCard postFeedbackCard = iMFeedback.postFeedbackCard;
        String str4 = iMFeedback.image;
        ViewType viewType = iMFeedback.type;
        iMFeedback.getClass();
        postFeedbackCard.getClass();
        viewType.getClass();
        return new IMFeedback(str, str2, cta, str3, postFeedbackCard, str4, viewType, analyticsData);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMFeedback)) {
            return false;
        }
        IMFeedback iMFeedback = (IMFeedback) obj;
        return Intrinsics.e(this.title, iMFeedback.title) && Intrinsics.e(this.description, iMFeedback.description) && Intrinsics.e(this.cta, iMFeedback.cta) && Intrinsics.e(this.header, iMFeedback.header) && Intrinsics.e(this.postFeedbackCard, iMFeedback.postFeedbackCard) && Intrinsics.e(this.image, iMFeedback.image) && this.type == iMFeedback.type && Intrinsics.e(this.analytics, iMFeedback.analytics);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final PostFeedbackCard getPostFeedbackCard() {
        return this.postFeedbackCard;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str3 = this.header;
        int iHashCode4 = (this.postFeedbackCard.hashCode() + ((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.image;
        int iHashCode5 = (this.type.hashCode() + ((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode5 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final ViewType getType() {
        return this.type;
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.description;
        CTA cta = this.cta;
        String str3 = this.header;
        PostFeedbackCard postFeedbackCard = this.postFeedbackCard;
        String str4 = this.image;
        ViewType viewType = this.type;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sbW = w.w("IMFeedback(title=", str, ", description=", str2, ", cta=");
        sbW.append(cta);
        sbW.append(", header=");
        sbW.append(str3);
        sbW.append(", postFeedbackCard=");
        sbW.append(postFeedbackCard);
        sbW.append(", image=");
        sbW.append(str4);
        sbW.append(", type=");
        sbW.append(viewType);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        CTA cta = this.cta;
        if (cta == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cta.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.header);
        this.postFeedbackCard.writeToParcel(parcel, i2);
        parcel.writeString(this.image);
        parcel.writeString(this.type.name());
        AnalyticsData analyticsData = this.analytics;
        if (analyticsData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            analyticsData.writeToParcel(parcel, i2);
        }
    }
}
