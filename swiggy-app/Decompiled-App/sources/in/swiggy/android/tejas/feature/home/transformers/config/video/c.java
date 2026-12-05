package in.swiggy.android.tejas.feature.home.transformers.config.video;

import com.swiggy.gandalf.widgets.v2.VideoPopup;
import com.swiggy.gandalf.widgets.v2.Videos;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopupPosition;
import in.swiggy.android.tejas.feature.home.model.pageconfig.VideoPopupType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.g;
import in.swiggy.android.tejas.feature.home.model.pageconfig.h;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c popupTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c positionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c videosTransformer;

    public c(a aVar, e eVar, d dVar) {
        this.positionTransformer = aVar;
        this.videosTransformer = eVar;
        this.popupTypeTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        VideoPopup videoPopup = (VideoPopup) obj;
        videoPopup.getClass();
        PopupPosition popupPosition = (PopupPosition) this.positionTransformer.transform(videoPopup.getPosition());
        if (popupPosition == null) {
            popupPosition = PopupPosition.BOTTOM_LEFT;
        }
        PopupPosition popupPosition2 = popupPosition;
        VideoPopupType videoPopupType = (VideoPopupType) this.popupTypeTransformer.transform(videoPopup.getVideo_popup_type());
        if (videoPopupType == null) {
            videoPopupType = VideoPopupType.VIDEO_POPUP_TYPE_STORY;
        }
        VideoPopupType videoPopupType2 = videoPopupType;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = videoPopup.getVideos().iterator();
        while (it.hasNext()) {
            g gVar = (g) this.videosTransformer.transform((Videos) it.next());
            if (gVar != null) {
                arrayList.add(gVar);
            }
        }
        return new h(popupPosition2, arrayList, videoPopup.getShould_loop(), videoPopup.getMax_count_per_day(), videoPopup.getWidget_id(), videoPopupType2);
    }
}
