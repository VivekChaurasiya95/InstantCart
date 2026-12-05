package in.swiggy.android.tejas.im.feedback.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.im.v1.FeedbackWidget;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.feedback.data.IMFeedback;
import in.swiggy.android.tejas.im.feedback.data.IMFeedbackEntity;
import in.swiggy.android.tejas.im.feedback.data.PostFeedbackCard;
import in.swiggy.android.tejas.im.feedback.data.ViewType;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/im/feedback/transformers/IMFeedbackWidgetTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/FeedbackWidget;", "Lin/swiggy/android/tejas/im/feedback/data/IMFeedbackEntity;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "input", "transform", "(Lcom/swiggy/im/v1/FeedbackWidget;)Lin/swiggy/android/tejas/im/feedback/data/IMFeedbackEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IMFeedbackWidgetTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    public IMFeedbackWidgetTransformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.ctaTransformer = cVar;
        this.analyticsTransformer = cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public IMFeedbackEntity transform(@NotNull FeedbackWidget input) {
        input.getClass();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (input.equals(new FeedbackWidget(null, null, null, null, null, null, null, null, null, 511, null))) {
            return null;
        }
        String title = input.getTitle();
        String description = input.getDescription();
        c cVar = this.ctaTransformer;
        Cta cta = input.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        String header_ = input.getHeader_();
        FeedbackWidget.PostFeedbackCard post_feedback_card = input.getPost_feedback_card();
        String title2 = post_feedback_card != null ? post_feedback_card.getTitle() : null;
        if (title2 == null) {
            title2 = "";
        }
        FeedbackWidget.PostFeedbackCard post_feedback_card2 = input.getPost_feedback_card();
        String title_icon = post_feedback_card2 != null ? post_feedback_card2.getTitle_icon() : null;
        if (title_icon == null) {
            title_icon = "";
        }
        FeedbackWidget.PostFeedbackCard post_feedback_card3 = input.getPost_feedback_card();
        String description2 = post_feedback_card3 != null ? post_feedback_card3.getDescription() : null;
        if (description2 == null) {
            description2 = "";
        }
        FeedbackWidget.PostFeedbackCard post_feedback_card4 = input.getPost_feedback_card();
        String image = post_feedback_card4 != null ? post_feedback_card4.getImage() : null;
        PostFeedbackCard postFeedbackCard = new PostFeedbackCard(title2, title_icon, description2, image != null ? image : "");
        String image2 = input.getImage();
        ViewType viewType = input.getView_type().getF26849a() == FeedbackWidget.ViewType.VIEW_TYPE_SUGGEST_PRODUCT.INSTANCE.f26849a ? ViewType.VIEW_TYPE_SUGGEST_PRODUCT : ViewType.VIEW_TYPE_NO_RESULT;
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = input.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new IMFeedbackEntity(objArr2 == true ? 1 : 0, new IMFeedback(title, description, cta2, header_, postFeedbackCard, image2, viewType, (AnalyticsData) cVar2.transform(analytics)), 1, objArr == true ? 1 : 0);
    }
}
