package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.ImageItem;
import com.swiggy.presentation.food.v2.MediaDetails;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MediaDetails mediaDetails = (MediaDetails) obj;
        mediaDetails.getClass();
        if (mediaDetails.getImage() == null) {
            return new MediaItem.ImageMediaItem("");
        }
        ImageItem image = mediaDetails.getImage();
        image.getClass();
        return new MediaItem.ImageMediaItem(image.getResource());
    }
}
