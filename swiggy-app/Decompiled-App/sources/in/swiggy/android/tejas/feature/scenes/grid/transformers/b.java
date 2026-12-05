package in.swiggy.android.tejas.feature.scenes.grid.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.CountdownTimer;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.feature.container.transformers.ContainerStyleTransformer;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.CountDownTimerStyleEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.CountdownTimerEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c containerStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c countDownTimerStyleEntityTransformer;

    public b(c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, ContainerStyleTransformer containerStyleTransformer) {
        cVar2.getClass();
        this.countDownTimerStyleEntityTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.containerStyleTransformer = containerStyleTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CountdownTimer countdownTimer = (CountdownTimer) obj;
        countdownTimer.getClass();
        if (Intrinsics.e(countdownTimer, new CountdownTimer(0L, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 0L, null, null, 255, null))) {
            return null;
        }
        long start_time = countdownTimer.getStart_time();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.countDownTimerStyleEntityTransformer;
        CountdownTimer.CountdownTimerStyle style = countdownTimer.getStyle();
        if (style == null) {
            style = new CountdownTimer.CountdownTimerStyle(null, null, null, null, null, 31, null);
        }
        CountDownTimerStyleEntity countDownTimerStyleEntity = (CountDownTimerStyleEntity) cVar.transform(style);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analyticsTransformer;
        Analytics analytics = countdownTimer.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
        float item_spacing = countdownTimer.getItem_spacing();
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.containerStyleTransformer;
        Layout.ContainerStyle container_style = countdownTimer.getContainer_style();
        if (container_style == null) {
            container_style = new Layout.ContainerStyle(null, null, null, null, null, null, null, 127, null);
        }
        return new CountdownTimerEntity(start_time, countDownTimerStyleEntity, analyticsData, item_spacing, (ContainerStyle) cVar3.transform(container_style));
    }
}
