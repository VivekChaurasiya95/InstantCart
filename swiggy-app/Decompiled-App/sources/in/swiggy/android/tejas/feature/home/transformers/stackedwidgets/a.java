package in.swiggy.android.tejas.feature.home.transformers.stackedwidgets;

import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.presentation.food.v2.StackedWidget;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    public static in.swiggy.android.tejas.feature.home.model.stackedwidget.b a(StackedWidget.TabStyle.ProgressBarConfig progressBarConfig) {
        progressBarConfig.getClass();
        Layout.CornerRadius corner_radius = progressBarConfig.getCorner_radius();
        if (corner_radius == null) {
            corner_radius = new Layout.CornerRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        int timer = progressBarConfig.getTimer();
        int height = progressBarConfig.getHeight();
        String bar_color = progressBarConfig.getBar_color();
        if (bar_color == null) {
            bar_color = "";
        }
        String track_color = progressBarConfig.getTrack_color();
        return new in.swiggy.android.tejas.feature.home.model.stackedwidget.b(timer, height, bar_color, track_color != null ? track_color : "", new CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()));
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((StackedWidget.TabStyle.ProgressBarConfig) obj);
    }
}
