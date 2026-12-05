package in.swiggy.android.tejas.feature.listing.pageheader.transformer;

import com.swiggy.gandalf.widgets.v2.Header;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c gridHeaderTransformer;

    public a(c cVar) {
        cVar.getClass();
        this.gridHeaderTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GridHeaderData gridHeaderData;
        Header header = (Header) obj;
        header.getClass();
        if ((new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null).equals(header) && header.getImage_id().length() == 0) || (gridHeaderData = (GridHeaderData) this.gridHeaderTransformer.transform(header)) == null) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.listing.pageheader.model.a(gridHeaderData);
    }
}
