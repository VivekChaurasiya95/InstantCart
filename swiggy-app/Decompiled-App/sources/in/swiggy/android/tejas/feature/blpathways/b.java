package in.swiggy.android.tejas.feature.blpathways;

import com.swiggy.gandalf.widgets.v2.RequestMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    @NotNull
    public static final RequestMode valueOf(@NotNull RequestMode.Companion companion, String str, @NotNull RequestMode requestMode) {
        companion.getClass();
        requestMode.getClass();
        RequestMode.REQUEST_MODE_TAB_CLICK request_mode_tab_click = RequestMode.REQUEST_MODE_TAB_CLICK.INSTANCE;
        request_mode_tab_click.getClass();
        if (Intrinsics.e(str, "REQUEST_MODE_TAB_CLICK")) {
            return request_mode_tab_click;
        }
        RequestMode.REQUEST_MODE_LOCATION_UPDATE request_mode_location_update = RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE;
        request_mode_location_update.getClass();
        if (Intrinsics.e(str, "REQUEST_MODE_LOCATION_UPDATE")) {
            return request_mode_location_update;
        }
        RequestMode.REQUEST_MODE_MANUAL_REFRESH request_mode_manual_refresh = RequestMode.REQUEST_MODE_MANUAL_REFRESH.INSTANCE;
        request_mode_manual_refresh.getClass();
        if (Intrinsics.e(str, "REQUEST_MODE_MANUAL_REFRESH")) {
            return request_mode_manual_refresh;
        }
        RequestMode.REQUEST_MODE_AUTO_REFRESH request_mode_auto_refresh = RequestMode.REQUEST_MODE_AUTO_REFRESH.INSTANCE;
        request_mode_auto_refresh.getClass();
        if (Intrinsics.e(str, "REQUEST_MODE_AUTO_REFRESH")) {
            return request_mode_auto_refresh;
        }
        RequestMode.REQUEST_MODE_VEG_MODE_UPDATE request_mode_veg_mode_update = RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE;
        request_mode_veg_mode_update.getClass();
        if (Intrinsics.e(str, "REQUEST_MODE_VEG_MODE_UPDATE")) {
            return request_mode_veg_mode_update;
        }
        RequestMode.REQUEST_MODE_INVALID request_mode_invalid = RequestMode.REQUEST_MODE_INVALID.INSTANCE;
        request_mode_invalid.getClass();
        return Intrinsics.e(str, "REQUEST_MODE_INVALID") ? request_mode_invalid : requestMode;
    }
}
