package in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup;

import com.swiggy.gandalf.widgets.v2.CPPopupWidget;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.ActionScrollToWidgetType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CPPopupWidget.ActionScrollToWidget actionScrollToWidget = (CPPopupWidget.ActionScrollToWidget) obj;
        actionScrollToWidget.getClass();
        if (Intrinsics.e(actionScrollToWidget, CPPopupWidget.ActionScrollToWidget.ACTION_SCROLL_TO_WIDGET_INVALID.INSTANCE) || (actionScrollToWidget instanceof CPPopupWidget.ActionScrollToWidget.Unrecognized)) {
            return ActionScrollToWidgetType.INVALID;
        }
        return Intrinsics.e(actionScrollToWidget, CPPopupWidget.ActionScrollToWidget.ACTION_SCROLL_TO_WIDGET_HABIT_FORMING.INSTANCE) ? ActionScrollToWidgetType.HABIT_FORMING : ActionScrollToWidgetType.INVALID;
    }
}
