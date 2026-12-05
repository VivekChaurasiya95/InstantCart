package in.swiggy.android.tejas.feature.listing.sharebutton.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ShareButton;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final CtaTransformer ctaTransformer;

    public c(CtaTransformer ctaTransformer) {
        this.ctaTransformer = ctaTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.listing.sharebutton.model.b transform(ShareButton shareButton) {
        shareButton.getClass();
        CtaTransformer ctaTransformer = this.ctaTransformer;
        Cta cta = shareButton.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.tejas.feature.listing.sharebutton.model.b(ctaTransformer.transform(cta), shareButton.getCreative_id());
    }
}
