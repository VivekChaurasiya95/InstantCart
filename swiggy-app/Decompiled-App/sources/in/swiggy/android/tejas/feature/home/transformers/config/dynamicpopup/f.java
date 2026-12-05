package in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup;

import com.swiggy.gandalf.widgets.v2.PopUpWidget;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PopUpWidget.CrossButtonPosition crossButtonPosition = (PopUpWidget.CrossButtonPosition) obj;
        crossButtonPosition.getClass();
        if (Intrinsics.e(crossButtonPosition, PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_TOP_LEFT.INSTANCE)) {
            return PopUpWidgetCrossButtonPosition.TOP_LEFT;
        }
        if (Intrinsics.e(crossButtonPosition, PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_TOP_RIGHT.INSTANCE)) {
            return PopUpWidgetCrossButtonPosition.TOP_RIGHT;
        }
        return Intrinsics.e(crossButtonPosition, PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_NONE.INSTANCE) ? PopUpWidgetCrossButtonPosition.NONE : PopUpWidgetCrossButtonPosition.INVALID;
    }
}
