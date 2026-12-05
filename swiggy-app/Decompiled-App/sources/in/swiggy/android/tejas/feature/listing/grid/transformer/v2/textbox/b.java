package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox;

import com.swiggy.gandalf.widgets.v2.Header;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridHeaderCardTransformer;

    public b(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.gridHeaderCardTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GridHeaderData gridHeaderData;
        Header header = (Header) obj;
        header.getClass();
        boolean zEquals = header.equals(new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null));
        boolean zT = StringsKt.T(header.getTitle());
        boolean z = Intrinsics.e(header.getHeader_styling(), new Header.HeaderStyle(null, 0, 0, null, null, null, 0, null, false, null, null, null, null, null, 16383, null)) || header.getHeader_styling() == null;
        if (zEquals || zT || z || (gridHeaderData = (GridHeaderData) this.gridHeaderCardTransformer.transform(header)) == null) {
            return null;
        }
        return new a(a0.l(new f(gridHeaderData)));
    }
}
