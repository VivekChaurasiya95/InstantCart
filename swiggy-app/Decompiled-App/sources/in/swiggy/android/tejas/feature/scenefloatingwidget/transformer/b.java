package in.swiggy.android.tejas.feature.scenefloatingwidget.transformer;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.FloatingActionWidget;
import in.swiggy.android.tejas.feature.scenefloatingwidget.model.FABWidgetModeV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FloatingActionWidget.FABWidgetMode fABWidgetMode = (FloatingActionWidget.FABWidgetMode) obj;
        fABWidgetMode.getClass();
        if (Intrinsics.e(fABWidgetMode, FloatingActionWidget.FABWidgetMode.FAB_WIDGET_MODE_INVALID.INSTANCE)) {
            return FABWidgetModeV2.FAB_WIDGET_MODE_INVALID;
        }
        if (Intrinsics.e(fABWidgetMode, FloatingActionWidget.FABWidgetMode.FAB_WIDGET_MODE_SINGLE.INSTANCE)) {
            return FABWidgetModeV2.FAB_WIDGET_MODE_SINGLE;
        }
        if (Intrinsics.e(fABWidgetMode, FloatingActionWidget.FABWidgetMode.FAB_WIDGET_MODE_MULTIPLE.INSTANCE)) {
            return FABWidgetModeV2.FAB_WIDGET_MODE_MULTIPLE;
        }
        if (Intrinsics.e(fABWidgetMode, FloatingActionWidget.FABWidgetMode.FAB_WIDGET_MODE_MULTIPLE_RADIAL.INSTANCE)) {
            return FABWidgetModeV2.FAB_WIDGET_MODE_MULTIPLE_RADIAL;
        }
        if (fABWidgetMode instanceof FloatingActionWidget.FABWidgetMode.Unrecognized) {
            return FABWidgetModeV2.FAB_WIDGET_MODE_INVALID;
        }
        p.j();
        return null;
    }
}
