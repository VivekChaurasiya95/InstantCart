package in.swiggy.android.tejas.feature.search.suggestions.transformers;

import com.swiggy.gandalf.widgets.v2.LogoCtx;
import com.swiggy.gandalf.widgets.v2.Offer;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.model.LabelFont;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    public i(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.fontTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Offer offer = (Offer) obj;
        offer.getClass();
        String text = offer.getText();
        String one_exclusive = offer.getOne_exclusive();
        LogoCtx logo_ctx = offer.getLogo_ctx();
        String text2 = logo_ctx != null ? logo_ctx.getText() : null;
        if (text2 == null) {
            text2 = "";
        }
        LogoCtx logo_ctx2 = offer.getLogo_ctx();
        String logo = logo_ctx2 != null ? logo_ctx2.getLogo() : null;
        return new in.swiggy.android.tejas.feature.search.suggestions.model.h(text, one_exclusive, offer.getText_colour(), new SwiggyOneLogo(text2, logo != null ? logo : ""), (LabelFont) this.fontTransformer.transform(offer.getFont()));
    }
}
