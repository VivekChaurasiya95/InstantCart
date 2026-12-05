package in.swiggy.android.tejas.feature.events.ticketPurchase.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Label;
import com.swiggy.gandalf.widgets.v2.PageHeader;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c labelTransformer;

    public g(in.swiggy.android.tejas.feature.listing.label.transformer.d dVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.labelTransformer = dVar;
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PageHeader pageHeader = (PageHeader) obj;
        pageHeader.getClass();
        if (Intrinsics.e(pageHeader, new PageHeader(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.labelTransformer;
        Label title = pageHeader.getTitle();
        if (title == null) {
            title = new Label(null, null, 0, null, null, 0, null, 0, 0, null, null, null, null, null, 0, null, null, null, null, false, null, null, false, null, null, false, null, false, null, 536870911, null);
        }
        LabelEntity labelEntity = (LabelEntity) cVar.transform(title);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.labelTransformer;
        Label subtitle = pageHeader.getSubtitle();
        if (subtitle == null) {
            subtitle = new Label(null, null, 0, null, null, 0, null, 0, 0, null, null, null, null, null, 0, null, null, null, null, false, null, null, false, null, null, false, null, false, null, 536870911, null);
        }
        LabelEntity labelEntity2 = (LabelEntity) cVar2.transform(subtitle);
        String image_id = pageHeader.getImage_id();
        List<String> description = pageHeader.getDescription();
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaTransformer;
        Cta cta = pageHeader.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.tejas.feature.events.ticketPurchase.model.h(labelEntity, labelEntity2, image_id, (CTA) cVar3.transform(cta), description);
    }
}
