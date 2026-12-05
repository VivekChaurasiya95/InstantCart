package in.swiggy.android.tejas.im.topPicks;

import com.swiggy.gandalf.widgets.v2.MediaConfig;
import com.swiggy.gandalf.widgets.v2.MediaType;
import in.swiggy.android.tejas.im.topPicks.data.TopPickMediaType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TopPickMediaType topPickMediaType;
        MediaConfig mediaConfig = (MediaConfig) obj;
        mediaConfig.getClass();
        String creative_id = mediaConfig.getCreative_id();
        String thumbnail_id = mediaConfig.getThumbnail_id();
        MediaType media_type = mediaConfig.getMedia_type();
        if (Intrinsics.e(media_type, MediaType.MEDIA_TYPE_IMAGE.INSTANCE)) {
            topPickMediaType = TopPickMediaType.MEDIA_TYPE_IMAGE;
        } else if (Intrinsics.e(media_type, MediaType.MEDIA_TYPE_LOTTIE.INSTANCE)) {
            topPickMediaType = TopPickMediaType.MEDIA_TYPE_LOTTIE;
        } else {
            topPickMediaType = Intrinsics.e(media_type, MediaType.MEDIA_TYPE_VIDEO.INSTANCE) ? TopPickMediaType.MEDIA_TYPE_VIDEO : TopPickMediaType.MEDIA_TYPE_INVALID;
        }
        return new in.swiggy.android.tejas.im.topPicks.data.a(creative_id, thumbnail_id, topPickMediaType);
    }
}
