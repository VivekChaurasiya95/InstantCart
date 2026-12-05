package in.swiggy.android.tejas.feature.home.transformers;

import com.swiggy.gandalf.widgets.v2.Action;
import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final CtaTransformer ctaTransformer;

    public a(CtaTransformer ctaTransformer) {
        this.ctaTransformer = ctaTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Action action = (Action) obj;
        action.getClass();
        String title = action.getTitle();
        String cloudinary_image_id = action.getCloudinary_image_id();
        CtaTransformer ctaTransformer = this.ctaTransformer;
        Cta cta = action.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.tejas.feature.home.model.b(title, cloudinary_image_id, ctaTransformer.transform(cta), action.getScroll_threshold());
    }
}
