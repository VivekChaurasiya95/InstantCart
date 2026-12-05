package in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup;

import com.swiggy.gandalf.widgets.v2.PopUpWidget;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PopUpWidget.PopupSource popupSource = (PopUpWidget.PopupSource) obj;
        popupSource.getClass();
        if (Intrinsics.e(popupSource, PopUpWidget.PopupSource.POPUP_SOURCE_INVALID.INSTANCE)) {
            return PopUpSource.POPUP_SOURCE_INVALID;
        }
        if (Intrinsics.e(popupSource, PopUpWidget.PopupSource.POPUP_SOURCE_HABIT_FORMING.INSTANCE)) {
            return PopUpSource.POPUP_SOURCE_HABIT_FORMING;
        }
        if (Intrinsics.e(popupSource, PopUpWidget.PopupSource.POPUP_SOURCE_DEFAULT.INSTANCE)) {
            return PopUpSource.POPUP_SOURCE_DEFAULT;
        }
        return Intrinsics.e(popupSource, PopUpWidget.PopupSource.POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE.INSTANCE) ? PopUpSource.POPUP_SOURCE_MOVIEBEAM_UNSERVICEABLE : PopUpSource.UNRECOGNIZED;
    }
}
