package in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.PopUpWidget;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButtonPosition;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PopUpWidget.CrossButtonPosition crossButtonPosition = (PopUpWidget.CrossButtonPosition) obj;
        crossButtonPosition.getClass();
        if (Intrinsics.e(crossButtonPosition, PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_NONE.INSTANCE)) {
            return CrossButtonPosition.None;
        }
        if (Intrinsics.e(crossButtonPosition, PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_TOP_LEFT.INSTANCE)) {
            return CrossButtonPosition.TopLeft;
        }
        if (Intrinsics.e(crossButtonPosition, PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_TOP_RIGHT.INSTANCE)) {
            return CrossButtonPosition.TopRight;
        }
        if ((crossButtonPosition instanceof PopUpWidget.CrossButtonPosition.Unrecognized) || Intrinsics.e(crossButtonPosition, PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            return CrossButtonPosition.Invalid;
        }
        p.j();
        return null;
    }
}
