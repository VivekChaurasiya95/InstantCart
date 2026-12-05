package in.swiggy.android.tejas.feature.listing.redirect.transformer;

import com.swiggy.gandalf.widgets.v2.Redirect;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c redirectItemTransformer;

    public a(b bVar) {
        this.redirectItemTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Redirect redirect = (Redirect) obj;
        redirect.getClass();
        in.swiggy.android.tejas.feature.listing.redirect.model.b bVar = (in.swiggy.android.tejas.feature.listing.redirect.model.b) this.redirectItemTransformer.transform(redirect);
        if (bVar != null) {
            return new in.swiggy.android.tejas.feature.listing.redirect.model.a(bVar);
        }
        return null;
    }
}
