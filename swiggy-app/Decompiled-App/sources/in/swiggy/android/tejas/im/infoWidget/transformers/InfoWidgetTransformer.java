package in.swiggy.android.tejas.im.infoWidget.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient;
import com.swiggy.im.v1.OverviewCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.infoWidget.data.InfoWidgetEntity;
import in.swiggy.android.tejas.im.infoWidget.data.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/im/infoWidget/transformers/InfoWidgetTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/OverviewCard;", "Lin/swiggy/android/tejas/im/infoWidget/data/InfoWidgetEntity;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "Lin/swiggy/android/tejas/commons/home/model/multicreative/LeftToRightLinearGradient;", "gradientTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/OverviewCard;)Lin/swiggy/android/tejas/im/infoWidget/data/InfoWidgetEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InfoWidgetTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c gradientTransformer;

    public InfoWidgetTransformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.analyticsTransformer = cVar;
        this.gradientTransformer = cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public InfoWidgetEntity transform(@NotNull OverviewCard t) {
        t.getClass();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (Intrinsics.e(t, new OverviewCard(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        String title = t.getTitle();
        String description = t.getDescription();
        String footer_title = t.getFooter_title();
        Analytics analytics = t.getAnalytics();
        AnalyticsData analyticsData = analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null;
        String background_image = t.getBackground_image();
        LeftToRightLinearGradient title_gradient = t.getTitle_gradient();
        return new InfoWidgetEntity(objArr2 == true ? 1 : 0, new a(title, description, footer_title, analyticsData, background_image, title_gradient != null ? (in.swiggy.android.tejas.commons.home.model.multicreative.LeftToRightLinearGradient) this.gradientTransformer.transform(title_gradient) : null), 1, objArr == true ? 1 : 0);
    }
}
