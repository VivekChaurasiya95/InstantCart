package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.BackgroundInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Layout.BackgroundInfo backgroundInfo = (Layout.BackgroundInfo) obj;
        backgroundInfo.getClass();
        if (Intrinsics.e(backgroundInfo, new Layout.BackgroundInfo(false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 31, null))) {
            return null;
        }
        MediaConfig media_config = backgroundInfo.getMedia_config();
        return new BackgroundInfo(backgroundInfo.getFetch_asset_from_child(), backgroundInfo.getEnable_blur(), backgroundInfo.getOpacity(), media_config != null ? new in.swiggy.android.tejas.commons.listing.grid.model.MediaConfig(media_config.getCreative_id(), media_config.getThumbnail_id(), media_config.getMedia_type()) : null);
    }
}
