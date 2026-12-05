package in.swiggy.android.tejas.feature.listing.instamartheader.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.SearchTabHeader;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.instamartheader.model.HeaderType;
import in.swiggy.android.tejas.feature.listing.instamartheader.model.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final CtaTransformer ctaTransformer;

    public a(CtaTransformer ctaTransformer) {
        this.ctaTransformer = ctaTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SearchTabHeader searchTabHeader = (SearchTabHeader) obj;
        searchTabHeader.getClass();
        String image_id = searchTabHeader.getImage_id();
        String description = searchTabHeader.getDescription();
        HeaderType headerType = Intrinsics.e(searchTabHeader.getHeader_type(), com.swiggy.gandalf.widgets.v2.HeaderType.HEADER_TYPE_INSTAMART.INSTANCE) ? HeaderType.INSTAMART : HeaderType.INVALID;
        CtaTransformer ctaTransformer = this.ctaTransformer;
        Cta cta = searchTabHeader.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new b(new in.swiggy.android.tejas.feature.listing.instamartheader.model.a(image_id, description, headerType, ctaTransformer.transform(cta)));
    }
}
