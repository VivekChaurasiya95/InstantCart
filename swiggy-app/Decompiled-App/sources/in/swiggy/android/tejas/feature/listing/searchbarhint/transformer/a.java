package in.swiggy.android.tejas.feature.listing.searchbarhint.transformer;

import com.swiggy.gandalf.widgets.v2.SearchBarSuggestions;
import com.swiggy.gandalf.widgets.v2.Suggestion;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c searchBarHintTransformer;

    public a(c cVar) {
        this.searchBarHintTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SearchBarSuggestions searchBarSuggestions = (SearchBarSuggestions) obj;
        searchBarSuggestions.getClass();
        if (Intrinsics.e(searchBarSuggestions, new SearchBarSuggestions(null, null, null, 7, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = searchBarSuggestions.getSuggestions().iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.listing.searchbarhint.model.a aVar = (in.swiggy.android.tejas.feature.listing.searchbarhint.model.a) this.searchBarHintTransformer.transform((Suggestion) it.next());
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return new in.swiggy.android.tejas.feature.listing.searchbarhint.model.b(searchBarSuggestions.getSearch_bar_pre_text(), arrayList);
    }
}
