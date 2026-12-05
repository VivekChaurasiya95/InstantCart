package in.swiggy.android.tejas.feature.listing.media;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Tab;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.LottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.multicreative.a itemStyleTransformer;

    public a(in.swiggy.android.tejas.feature.home.transformers.multicreative.a aVar) {
        this.itemStyleTransformer = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MediaItem lottieMediaItem;
        Tab.LottieItem.LottieRepeatMode repeat_mode;
        LottieRepeatMode lottieRepeatMode;
        ImageInfoLayoutCard.ItemStyle item_style;
        Tab.MediaDetails mediaDetails = (Tab.MediaDetails) obj;
        mediaDetails.getClass();
        MediaItem mediaItem = null;
        if (mediaDetails.getImage() == null) {
            if (mediaDetails.getLottie() != null) {
                Tab.LottieItem lottie = mediaDetails.getLottie();
                String resource = lottie != null ? lottie.getResource() : null;
                String str = resource != null ? resource : "";
                Tab.LottieItem lottie2 = mediaDetails.getLottie();
                int repeat_count = lottie2 != null ? (int) lottie2.getRepeat_count() : 0;
                Tab.LottieItem lottie3 = mediaDetails.getLottie();
                if (lottie3 == null || (repeat_mode = lottie3.getRepeat_mode()) == null) {
                    repeat_mode = Tab.LottieItem.LottieRepeatMode.LOTTIE_REPEAT_MODE_INVALID.INSTANCE;
                }
                if (Intrinsics.e(repeat_mode, Tab.LottieItem.LottieRepeatMode.LOTTIE_REPEAT_MODE_LOOP.INSTANCE)) {
                    lottieRepeatMode = LottieRepeatMode.LOTTIE_REPEAT_MODE_LOOP;
                } else if (Intrinsics.e(repeat_mode, Tab.LottieItem.LottieRepeatMode.LOTTIE_REPEAT_MODE_ONCE.INSTANCE)) {
                    lottieRepeatMode = LottieRepeatMode.LOTTIE_REPEAT_MODE_ONCE;
                } else {
                    lottieRepeatMode = Intrinsics.e(repeat_mode, Tab.LottieItem.LottieRepeatMode.LOTTIE_REPEAT_MODE_REVERSE_LOOP.INSTANCE) ? LottieRepeatMode.LOTTIE_REPEAT_MODE_REVERSE_LOOP : LottieRepeatMode.LOTTIE_REPEAT_MODE_INVALID;
                }
                lottieMediaItem = new MediaItem.LottieMediaItem(str, repeat_count, lottieRepeatMode);
            }
            if (mediaItem != null) {
                in.swiggy.android.tejas.feature.home.transformers.multicreative.a aVar = this.itemStyleTransformer;
                item_style = mediaDetails.getItem_style();
                if (item_style == null) {
                    item_style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
                }
                aVar.getClass();
                mediaItem.b(in.swiggy.android.tejas.feature.home.transformers.multicreative.a.a(item_style));
            }
            return mediaItem;
        }
        Tab.ImageItem image = mediaDetails.getImage();
        String resource2 = image != null ? image.getResource() : null;
        lottieMediaItem = new MediaItem.ImageMediaItem(resource2 != null ? resource2 : "");
        mediaItem = lottieMediaItem;
        if (mediaItem != null) {
            in.swiggy.android.tejas.feature.home.transformers.multicreative.a aVar2 = this.itemStyleTransformer;
            item_style = mediaDetails.getItem_style();
            if (item_style == null) {
                item_style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
            }
            aVar2.getClass();
            mediaItem.b(in.swiggy.android.tejas.feature.home.transformers.multicreative.a.a(item_style));
        }
        return mediaItem;
    }
}
