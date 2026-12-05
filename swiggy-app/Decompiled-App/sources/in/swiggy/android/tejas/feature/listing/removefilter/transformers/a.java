package in.swiggy.android.tejas.feature.listing.removefilter.transformers;

import com.swiggy.gandalf.widgets.v2.RemoveFilter;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.removefilter.model.i;
import in.swiggy.android.tejas.feature.listing.removefilter.model.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c transformer;

    public a(b bVar) {
        this.transformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RemoveFilter removeFilter = (RemoveFilter) obj;
        removeFilter.getClass();
        j jVar = (j) this.transformer.transform(removeFilter);
        if (jVar != null) {
            return new i(jVar, jVar.a());
        }
        return null;
    }
}
