package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.Tab;
import com.swiggy.presentation.food.v2.ChinHeader;
import com.swiggy.presentation.food.v2.TokenText;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gradientTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c tokenTransformer;

    public e(m0 m0Var, in.swiggy.android.tejas.feature.listing.media.a aVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.gradient.d dVar) {
        cVar.getClass();
        this.tokenTransformer = m0Var;
        this.mediaItemTransformer = aVar;
        this.ctaTransformer = cVar;
        this.gradientTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ChinHeader chinHeader = (ChinHeader) obj;
        chinHeader.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.tokenTransformer;
        TokenText token = chinHeader.getToken();
        if (token == null) {
            token = new TokenText(null, null, 3, null);
        }
        in.swiggy.android.tejas.feature.menu.header.model.h hVar = (in.swiggy.android.tejas.feature.menu.header.model.h) cVar.transform(token);
        if (hVar == null) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.mediaItemTransformer;
        Tab.MediaDetails badge_media = chinHeader.getBadge_media();
        if (badge_media == null) {
            badge_media = new Tab.MediaDetails(null, null, null, null, 15, null);
        }
        MediaItem mediaItem = (MediaItem) cVar2.transform(badge_media);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaTransformer;
        Cta cta = chinHeader.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar3.transform(cta);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.gradientTransformer;
        LinearGradient gradient = chinHeader.getGradient();
        if (gradient == null) {
            gradient = new LinearGradient(null, null, null, null, 15, null);
        }
        return new in.swiggy.android.tejas.feature.menu.header.model.a(hVar, mediaItem, cta2, (in.swiggy.android.tejas.commons.gradient.b) cVar4.transform(gradient));
    }
}
