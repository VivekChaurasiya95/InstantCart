package in.swiggy.android.tejas.feature.listing.recentsearch.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.RecentSearchesItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public a(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RecentSearchesItem recentSearchesItem = (RecentSearchesItem) obj;
        recentSearchesItem.getClass();
        if (StringsKt.T(recentSearchesItem.getText())) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = recentSearchesItem.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        if (cta2 != null) {
            return new in.swiggy.android.tejas.feature.listing.recentsearch.model.b(recentSearchesItem.getText(), cta2, 2);
        }
        return null;
    }
}
