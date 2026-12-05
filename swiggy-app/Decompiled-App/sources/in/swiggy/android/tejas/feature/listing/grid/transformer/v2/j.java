package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.VideoCardInfo;
import com.swiggy.presentation.food.v2.CreatorContent;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c videoCardTransformer;

    public j(in.swiggy.android.tejas.feature.home.transformers.multicreative.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar2.getClass();
        this.videoCardTransformer = cVar;
        this.ctaTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.commons.b transform(CreatorContent creatorContent) {
        AnyMessage card_info;
        creatorContent.getClass();
        CreatorContent.ContentCreative creative = creatorContent.getCreative();
        VideoCard videoCard = null;
        if (creative != null && (card_info = creative.getCard_info()) != null) {
            ProtoAdapter<VideoCardInfo> protoAdapter = VideoCardInfo.ADAPTER;
            if (card_info.unpackOrNull(protoAdapter) != null) {
                VideoCardInfo videoCardInfo = (VideoCardInfo) card_info.unpack(protoAdapter);
                VideoCard videoCard2 = (VideoCard) this.videoCardTransformer.transform(videoCardInfo);
                if (videoCard2 != null) {
                    in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
                    Cta cta = videoCardInfo.getCta();
                    if (cta == null) {
                        cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                    }
                    videoCard2.setCta((CTA) cVar.transform(cta));
                    videoCard = videoCard2;
                }
            }
        }
        return new in.swiggy.android.tejas.commons.b(new in.swiggy.android.tejas.commons.a(videoCard, 2));
    }
}
