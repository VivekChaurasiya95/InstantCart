package in.swiggy.android.tejas.feature.scenefloatingwidget.transformer;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.FloatingActionWidget;
import in.swiggy.android.tejas.feature.scenefloatingwidget.model.FABWidgetAlignment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FloatingActionWidget.FABWidgetAlignment fABWidgetAlignment = (FloatingActionWidget.FABWidgetAlignment) obj;
        fABWidgetAlignment.getClass();
        if (Intrinsics.e(fABWidgetAlignment, FloatingActionWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_LEFT.INSTANCE)) {
            return FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_LEFT;
        }
        if (Intrinsics.e(fABWidgetAlignment, FloatingActionWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE)) {
            return FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID;
        }
        if (fABWidgetAlignment instanceof FloatingActionWidget.FABWidgetAlignment.Unrecognized) {
            return FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID;
        }
        p.j();
        return null;
    }
}
