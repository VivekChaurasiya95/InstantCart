package in.swiggy.android.tejas.feature.home.transformers.staggeredgrid;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.DynamicCreativeInfoCard;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.StaggeredMediaLayoutCard;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicCreativeConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imageCardInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c remoteLottieEntityTransformer;

    public c(a aVar, in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.d dVar, in.swiggy.android.tejas.feature.dynamicwidget.transformer.a aVar2) {
        this.imageCardInfoTransformer = aVar;
        this.remoteLottieEntityTransformer = dVar;
        this.dynamicCreativeConfigTransformer = aVar2;
    }

    public final Object a(StaggeredMediaLayoutCard staggeredMediaLayoutCard) {
        staggeredMediaLayoutCard.getClass();
        if (staggeredMediaLayoutCard.getImage_card_info() != null) {
            ImageInfoLayoutCard.ImageCardInfo image_card_info = staggeredMediaLayoutCard.getImage_card_info();
            if (image_card_info != null) {
                return (GridImageItem) this.imageCardInfoTransformer.transform(image_card_info);
            }
            return null;
        }
        if (staggeredMediaLayoutCard.getLottie_card_info() != null) {
            LotteInfoLayoutCard.LotteCardInfo lottie_card_info = staggeredMediaLayoutCard.getLottie_card_info();
            lottie_card_info.getClass();
            RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) this.remoteLottieEntityTransformer.transform(lottie_card_info);
            if (remoteLottieEntity != null) {
                return remoteLottieEntity.getData();
            }
            return null;
        }
        if (staggeredMediaLayoutCard.getMedia_info_layout_card() != null) {
            MediaInfoLayoutCard media_info_layout_card = staggeredMediaLayoutCard.getMedia_info_layout_card();
            media_info_layout_card.getClass();
            Iterator<T> it = media_info_layout_card.getInfo().iterator();
            while (it.hasNext()) {
                DynamicCreativeInfoCard dynamicCreativeInfoCard = (DynamicCreativeInfoCard) ((AnyMessage) it.next()).unpackOrNull(DynamicCreativeInfoCard.ADAPTER);
                DynamicCreativeConfig dynamicCreativeConfig = dynamicCreativeInfoCard != null ? (DynamicCreativeConfig) this.dynamicCreativeConfigTransformer.transform(dynamicCreativeInfoCard) : null;
                if (dynamicCreativeConfig != null) {
                    return dynamicCreativeConfig;
                }
            }
        }
        return null;
    }
}
