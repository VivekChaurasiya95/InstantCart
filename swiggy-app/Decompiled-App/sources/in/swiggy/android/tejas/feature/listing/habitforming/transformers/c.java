package in.swiggy.android.tejas.feature.listing.habitforming.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.Callout;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Callout callout = (Callout) obj;
        callout.getClass();
        if (Intrinsics.e(callout, new Callout(null, null, null, null, null, 31, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = callout.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        return new in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout(callout.getIcon(), callout.getHeading(), callout.getDescription(), cta2);
    }
}
