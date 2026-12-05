package in.swiggy.android.tejas.im.stackedDiscovery;

import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.im.v1.CreativeAsset;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import in.swiggy.android.tejas.feature.egregiouscart.transformer.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c creativeTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c lottieStyleTransformer;

    public a(h hVar, in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b bVar) {
        this.lottieStyleTransformer = hVar;
        this.creativeTypeTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CreativeAsset creativeAsset = (CreativeAsset) obj;
        creativeAsset.getClass();
        if (creativeAsset.equals(new CreativeAsset(null, null, null, null, 15, null))) {
            return null;
        }
        String asset_id = creativeAsset.getAsset_id();
        MediaCreativeType mediaCreativeType = (MediaCreativeType) this.creativeTypeTransformer.transform(creativeAsset.getAsset_media_type());
        in.swiggy.android.tejas.commons.transformers.c cVar = this.lottieStyleTransformer;
        LotteInfoLayoutCard.LotteStyle lotte_style = creativeAsset.getLotte_style();
        if (lotte_style == null) {
            lotte_style = new LotteInfoLayoutCard.LotteStyle(0L, null, null, 7, null);
        }
        return new in.swiggy.android.tejas.im.stackedDiscovery.data.a(asset_id, mediaCreativeType, (LottieStyle) cVar.transform(lotte_style));
    }
}
