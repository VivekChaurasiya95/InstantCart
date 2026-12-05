package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.AdsVideo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsVideoData;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AdsVideo adsVideo = (AdsVideo) obj;
        adsVideo.getClass();
        return new AdsVideoData(adsVideo.getResource(), adsVideo.getThumbnail(), adsVideo.getMute(), adsVideo.getLoop());
    }
}
