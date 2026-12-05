package in.swiggy.android.tejas.feature.listing.faq.transformer;

import com.swiggy.gandalf.widgets.v2.Faq;
import com.swiggy.gandalf.widgets.v2.FaqsWidget;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c faqItemTransformer;

    public b(a aVar) {
        this.faqItemTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FaqsWidget faqsWidget = (FaqsWidget) obj;
        faqsWidget.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = faqsWidget.getFaq().iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.listing.faq.model.b bVar = (in.swiggy.android.tejas.feature.listing.faq.model.b) this.faqItemTransformer.transform((Faq) it.next());
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.listing.faq.model.a(new in.swiggy.android.tejas.feature.listing.faq.model.c(faqsWidget.getTitle(), arrayList));
    }
}
