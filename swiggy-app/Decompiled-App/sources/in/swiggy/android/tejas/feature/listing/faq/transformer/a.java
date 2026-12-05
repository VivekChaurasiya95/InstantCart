package in.swiggy.android.tejas.feature.listing.faq.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Faq;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c ctaTransformer;

    public a(c cVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Faq faq = (Faq) obj;
        faq.getClass();
        if (faq.getText().length() == 0 || faq.getSub_text().length() == 0) {
            return null;
        }
        String text = faq.getText();
        String sub_text = faq.getSub_text();
        c cVar = this.ctaTransformer;
        Cta hyper_link = faq.getHyper_link();
        if (hyper_link == null) {
            hyper_link = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.tejas.feature.listing.faq.model.b(text, sub_text, (CTA) cVar.transform(hyper_link));
    }
}
