package in.swiggy.android.tejas.feature.edm.model;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0010%\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\u001b\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R4\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020,0+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0013\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R$\u00100\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0004\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\b¨\u00063"}, d2 = {"Lin/swiggy/android/tejas/feature/edm/model/EdmPostableRating;", "Ljava/io/Serializable;", "", "comments", "Ljava/lang/String;", "getComments", "()Ljava/lang/String;", "setComments", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/feature/edm/model/EdmRatingType;", "ratingType", "Lin/swiggy/android/tejas/feature/edm/model/EdmRatingType;", "a", "()Lin/swiggy/android/tejas/feature/edm/model/EdmRatingType;", "setRatingType", "(Lin/swiggy/android/tejas/feature/edm/model/EdmRatingType;)V", "", "", "dispositions", "Ljava/util/List;", "getDispositions", "()Ljava/util/List;", "setDispositions", "(Ljava/util/List;)V", "orderedItems", "getOrderedItems", "setOrderedItems", "rating", "Ljava/lang/Integer;", "getRating", "()Ljava/lang/Integer;", "setRating", "(Ljava/lang/Integer;)V", "orderId", "getOrderId", "setOrderId", "", "toSkip", "Z", "getToSkip", "()Z", "setToSkip", "(Z)V", "", "", "feedbackQuestionsMapList", "getFeedbackQuestionsMapList", "setFeedbackQuestionsMapList", "businessLine", "getBusinessLine", "setBusinessLine", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EdmPostableRating implements Serializable {

    @SerializedName("businessLine")
    private String businessLine;

    @SerializedName("comments")
    private String comments;

    @SerializedName("dispositions")
    private List<Integer> dispositions;

    @SerializedName("feedback_questions")
    @NotNull
    private List<Map<String, String>> feedbackQuestionsMapList;

    @SerializedName("order_id")
    @NotNull
    private String orderId;

    @SerializedName("ordered_items")
    private List<Integer> orderedItems;

    @SerializedName("rating")
    private Integer rating;

    @SerializedName("rating_type")
    @NotNull
    private EdmRatingType ratingType;

    @SerializedName("to_skip")
    private boolean toSkip;

    public static final class a {
        private String businessLine;
        private String comments;
        private List<Integer> dispositions;
        private List<Integer> orderedItems;
        private Integer rating;
        private EdmRatingType ratingType;
        private boolean toSkip;

        @NotNull
        private String orderId = "";

        @NotNull
        private List<Map<String, String>> feedbackQuestionsMapList = a0.e(new HashMap());

        public final EdmPostableRating a() {
            String str = this.comments;
            EdmRatingType edmRatingType = this.ratingType;
            if (edmRatingType != null) {
                return new EdmPostableRating(str, edmRatingType, this.dispositions, this.orderedItems, this.rating, this.orderId, this.toSkip, this.feedbackQuestionsMapList, this.businessLine);
            }
            Intrinsics.l("ratingType");
            throw null;
        }

        public final void b() {
            this.businessLine = OrderInfo.JOB_TYPE_INSTAMART;
        }

        public final void c(String str) {
            str.getClass();
            this.orderId = str;
        }

        public final void d(EdmRatingType edmRatingType) {
            edmRatingType.getClass();
            this.ratingType = edmRatingType;
        }

        public final void e() {
            this.toSkip = true;
        }
    }

    public EdmPostableRating() {
        this(null, EdmRatingType.restaurant, null, null, 0, "", false, a0.e(new HashMap()), null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final EdmRatingType getRatingType() {
        return this.ratingType;
    }

    public EdmPostableRating(String str, EdmRatingType edmRatingType, List list, List list2, Integer num, String str2, boolean z, List list3, String str3) {
        edmRatingType.getClass();
        str2.getClass();
        list3.getClass();
        this.comments = str;
        this.ratingType = edmRatingType;
        this.dispositions = list;
        this.orderedItems = list2;
        this.rating = num;
        this.orderId = str2;
        this.toSkip = z;
        this.feedbackQuestionsMapList = list3;
        this.businessLine = str3;
    }
}
