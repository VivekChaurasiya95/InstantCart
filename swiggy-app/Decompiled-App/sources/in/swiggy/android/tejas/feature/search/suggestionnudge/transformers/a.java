package in.swiggy.android.tejas.feature.search.suggestionnudge.transformers;

import com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestNudge;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c searchSuggestionNudgeTransformer;

    public a(b bVar) {
        this.searchSuggestionNudgeTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GlobalAutoSuggestNudge globalAutoSuggestNudge = (GlobalAutoSuggestNudge) obj;
        globalAutoSuggestNudge.getClass();
        in.swiggy.android.tejas.feature.search.suggestionnudge.model.a aVar = (in.swiggy.android.tejas.feature.search.suggestionnudge.model.a) this.searchSuggestionNudgeTransformer.transform(globalAutoSuggestNudge);
        if (aVar != null) {
            return new in.swiggy.android.tejas.feature.search.suggestionnudge.model.b(aVar);
        }
        return null;
    }
}
