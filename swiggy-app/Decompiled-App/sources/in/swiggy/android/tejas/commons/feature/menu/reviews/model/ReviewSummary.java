package in.swiggy.android.tejas.commons.feature.menu.reviews.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J>\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/reviews/model/ReviewSummary;", "Ljava/io/Serializable;", "reviewCount", "", "reviewSummaryTitle", "", "reviewSummaryText", "disableRating", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getReviewCount", "()Ljava/lang/Integer;", "setReviewCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getReviewSummaryTitle", "()Ljava/lang/String;", "setReviewSummaryTitle", "(Ljava/lang/String;)V", "getReviewSummaryText", "setReviewSummaryText", "getDisableRating", "()Ljava/lang/Boolean;", "setDisableRating", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lin/swiggy/android/tejas/commons/feature/menu/reviews/model/ReviewSummary;", "equals", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ReviewSummary implements Serializable {
    private Boolean disableRating;
    private Integer reviewCount;
    private String reviewSummaryText;
    private String reviewSummaryTitle;

    public /* synthetic */ ReviewSummary(Integer num, String str, String str2, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : num, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? Boolean.FALSE : bool);
    }

    public static /* synthetic */ ReviewSummary copy$default(ReviewSummary reviewSummary, Integer num, String str, String str2, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = reviewSummary.reviewCount;
        }
        if ((i2 & 2) != 0) {
            str = reviewSummary.reviewSummaryTitle;
        }
        if ((i2 & 4) != 0) {
            str2 = reviewSummary.reviewSummaryText;
        }
        if ((i2 & 8) != 0) {
            bool = reviewSummary.disableRating;
        }
        return reviewSummary.copy(num, str, str2, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getReviewCount() {
        return this.reviewCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReviewSummaryTitle() {
        return this.reviewSummaryTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReviewSummaryText() {
        return this.reviewSummaryText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getDisableRating() {
        return this.disableRating;
    }

    @NotNull
    public final ReviewSummary copy(Integer reviewCount, String reviewSummaryTitle, String reviewSummaryText, Boolean disableRating) {
        return new ReviewSummary(reviewCount, reviewSummaryTitle, reviewSummaryText, disableRating);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewSummary)) {
            return false;
        }
        ReviewSummary reviewSummary = (ReviewSummary) other;
        return Intrinsics.e(this.reviewCount, reviewSummary.reviewCount) && Intrinsics.e(this.reviewSummaryTitle, reviewSummary.reviewSummaryTitle) && Intrinsics.e(this.reviewSummaryText, reviewSummary.reviewSummaryText) && Intrinsics.e(this.disableRating, reviewSummary.disableRating);
    }

    public final Boolean getDisableRating() {
        return this.disableRating;
    }

    public final Integer getReviewCount() {
        return this.reviewCount;
    }

    public final String getReviewSummaryText() {
        return this.reviewSummaryText;
    }

    public final String getReviewSummaryTitle() {
        return this.reviewSummaryTitle;
    }

    public int hashCode() {
        Integer num = this.reviewCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.reviewSummaryTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.reviewSummaryText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.disableRating;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setDisableRating(Boolean bool) {
        this.disableRating = bool;
    }

    public final void setReviewCount(Integer num) {
        this.reviewCount = num;
    }

    public final void setReviewSummaryText(String str) {
        this.reviewSummaryText = str;
    }

    public final void setReviewSummaryTitle(String str) {
        this.reviewSummaryTitle = str;
    }

    @NotNull
    public String toString() {
        return "ReviewSummary(reviewCount=" + this.reviewCount + ", reviewSummaryTitle=" + this.reviewSummaryTitle + ", reviewSummaryText=" + this.reviewSummaryText + ", disableRating=" + this.disableRating + ")";
    }

    public ReviewSummary(Integer num, String str, String str2, Boolean bool) {
        this.reviewCount = num;
        this.reviewSummaryTitle = str;
        this.reviewSummaryText = str2;
        this.disableRating = bool;
    }

    public ReviewSummary() {
        this(null, null, null, null, 15, null);
    }
}
