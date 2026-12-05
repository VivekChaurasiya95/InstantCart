package in.swiggy.android.tejas.feature.search.suggestions.transformers;

import com.swiggy.gandalf.widgets.v2.InlineSuggestion;
import com.swiggy.gandalf.widgets.v2.InlineSuggestionContainer;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c inlineSuggestionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c layoutTransformer;

    public d(e eVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.inlineSuggestionTransformer = eVar;
        this.layoutTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        InlineSuggestionContainer inlineSuggestionContainer = (InlineSuggestionContainer) obj;
        inlineSuggestionContainer.getClass();
        if (inlineSuggestionContainer.equals(new InlineSuggestionContainer(null, null, null, null, null, 31, null))) {
            return null;
        }
        List<InlineSuggestion> suggestions = inlineSuggestionContainer.getSuggestions();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = suggestions.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.search.suggestions.model.c cVar = (in.swiggy.android.tejas.feature.search.suggestions.model.c) this.inlineSuggestionTransformer.transform((InlineSuggestion) it.next());
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.layoutTransformer;
        Layout layout = inlineSuggestionContainer.getLayout();
        if (layout == null) {
            layout = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
        }
        return new in.swiggy.android.tejas.feature.search.suggestions.model.d(arrayList, (GridLayout) cVar2.transform(layout));
    }
}
