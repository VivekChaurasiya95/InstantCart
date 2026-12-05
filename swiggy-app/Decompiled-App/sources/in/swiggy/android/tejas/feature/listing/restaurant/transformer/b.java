package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.AdsDifferentiatedMediaDetails;
import com.swiggy.presentation.food.v2.AdsImageAnimationDetails;
import com.swiggy.presentation.food.v2.AdsLottie;
import com.swiggy.presentation.food.v2.AdsVideo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsDifferentiatedUiMediaDetails;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsLottieData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsMediaType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsVideoData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final c adsImageAnimationDetailsTransformer;

    @NotNull
    private final e lottieTransformer;

    @NotNull
    private final f mediaEnumTransformer;

    @NotNull
    private final i videoTransformer;

    public b(f fVar, e eVar, i iVar, c cVar) {
        this.mediaEnumTransformer = fVar;
        this.lottieTransformer = eVar;
        this.videoTransformer = iVar;
        this.adsImageAnimationDetailsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AdsDifferentiatedUiMediaDetails transform(AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetails) {
        adsDifferentiatedMediaDetails.getClass();
        Long lValueOf = Long.valueOf(adsDifferentiatedMediaDetails.getMax_duration());
        f fVar = this.mediaEnumTransformer;
        AdsDifferentiatedMediaDetails.AdsMediaEnum media_type = adsDifferentiatedMediaDetails.getMedia_type();
        fVar.getClass();
        AdsMediaType adsMediaTypeA = f.a(media_type);
        e eVar = this.lottieTransformer;
        AdsLottie lottie = adsDifferentiatedMediaDetails.getLottie();
        if (lottie == null) {
            lottie = new AdsLottie(null, null, null, 7, null);
        }
        AdsLottieData adsLottieDataTransform = eVar.transform(lottie);
        i iVar = this.videoTransformer;
        AdsVideo video = adsDifferentiatedMediaDetails.getVideo();
        if (video == null) {
            video = new AdsVideo(null, false, false, null, null, 31, null);
        }
        iVar.getClass();
        AdsVideoData adsVideoData = new AdsVideoData(video.getResource(), video.getThumbnail(), video.getMute(), video.getLoop());
        c cVar = this.adsImageAnimationDetailsTransformer;
        AdsImageAnimationDetails image_animation = adsDifferentiatedMediaDetails.getImage_animation();
        if (image_animation == null) {
            image_animation = new AdsImageAnimationDetails(0L, null, null, 7, null);
        }
        return new AdsDifferentiatedUiMediaDetails(lValueOf, adsMediaTypeA, adsLottieDataTransform, adsVideoData, cVar.transform(image_animation));
    }
}
