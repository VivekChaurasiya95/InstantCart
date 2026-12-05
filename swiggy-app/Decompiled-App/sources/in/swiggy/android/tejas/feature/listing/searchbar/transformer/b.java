package in.swiggy.android.tejas.feature.listing.searchbar.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.RenderType;
import com.swiggy.gandalf.widgets.v2.SearchBar;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final CtaTransformer ctaTransformer;

    public b(CtaTransformer ctaTransformer) {
        this.ctaTransformer = ctaTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final SearchBarItem transform(SearchBar searchBar) {
        searchBar.getClass();
        CtaTransformer ctaTransformer = this.ctaTransformer;
        Cta cta = searchBar.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA ctaTransform = ctaTransformer.transform(cta);
        String render_type = searchBar.getRender_type();
        RenderType.RENDER_TYPE_SEARCH_ICON render_type_search_icon = RenderType.RENDER_TYPE_SEARCH_ICON.INSTANCE;
        render_type_search_icon.getClass();
        return new SearchBarItem(searchBar.getPlaceholder(), searchBar.getCategory(), Float.valueOf(searchBar.getHeight()), ctaTransform, Intrinsics.e(render_type, render_type_search_icon.toString()) ? in.swiggy.android.tejas.commons.feature.listing.searchbar.model.RenderType.SEARCH_ICON : in.swiggy.android.tejas.commons.feature.listing.searchbar.model.RenderType.SEARCH_BAR, null, null, null, 224, null);
    }
}
