package in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert;

import com.swiggy.gandalf.widgets.v2.PopUpWidget;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    @NotNull
    public static final PopUpWidget.CrossButtonPosition valueOf(@NotNull PopUpWidget.CrossButtonPosition.Companion companion, @NotNull String str) {
        companion.getClass();
        str.getClass();
        for (PopUpWidget.CrossButtonPosition crossButtonPosition : a0.j(PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE, PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_TOP_LEFT.INSTANCE, PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_TOP_RIGHT.INSTANCE, PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_NONE.INSTANCE)) {
            if (Intrinsics.e(crossButtonPosition.toString(), str)) {
                return crossButtonPosition;
            }
        }
        return PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE;
    }
}
