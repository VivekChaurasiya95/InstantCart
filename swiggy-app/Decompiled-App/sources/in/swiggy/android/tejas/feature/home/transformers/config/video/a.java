package in.swiggy.android.tejas.feature.home.transformers.config.video;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.VideoPopup;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopupPosition;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        VideoPopup.Position position = (VideoPopup.Position) obj;
        position.getClass();
        if ((position instanceof VideoPopup.Position.Unrecognized) || Intrinsics.e(position, VideoPopup.Position.POSITION_INVALID.INSTANCE) || Intrinsics.e(position, VideoPopup.Position.POSITION_BOTTOM_LEFT.INSTANCE)) {
            return PopupPosition.BOTTOM_LEFT;
        }
        if (Intrinsics.e(position, VideoPopup.Position.POSITION_TOP_LEFT.INSTANCE)) {
            return PopupPosition.TOP_LEFT;
        }
        if (Intrinsics.e(position, VideoPopup.Position.POSITION_TOP_RIGHT.INSTANCE)) {
            return PopupPosition.TOP_RIGHT;
        }
        if (Intrinsics.e(position, VideoPopup.Position.POSITION_BOTTOM_RIGHT.INSTANCE)) {
            return PopupPosition.BOTTOM_RIGHT;
        }
        if (Intrinsics.e(position, VideoPopup.Position.POSITION_FULL_SCREEN.INSTANCE)) {
            return PopupPosition.FULL_SCREEN;
        }
        p.j();
        return null;
    }
}
