package in.swiggy.android.tejas.feature.home.transformers.config.video;

import com.swiggy.gandalf.widgets.v2.VideoPopup;
import in.swiggy.android.tejas.feature.home.model.pageconfig.VideoPopupType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        VideoPopup.VideoPopupType videoPopupType = (VideoPopup.VideoPopupType) obj;
        videoPopupType.getClass();
        return Intrinsics.e(videoPopupType, VideoPopup.VideoPopupType.VIDEO_POPUP_TYPE_AD.INSTANCE) ? VideoPopupType.VIDEO_POPUP_TYPE_AD : VideoPopupType.VIDEO_POPUP_TYPE_STORY;
    }
}
