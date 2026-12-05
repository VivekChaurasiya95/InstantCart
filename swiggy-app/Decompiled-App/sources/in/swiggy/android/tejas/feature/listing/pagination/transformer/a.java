package in.swiggy.android.tejas.feature.listing.pagination.transformer;

import com.swiggy.gandalf.widgets.v2.PageOffset;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {
    public static in.swiggy.android.tejas.feature.listing.pagination.model.a a(PageOffset pageOffset) {
        pageOffset.getClass();
        if (pageOffset.equals(new PageOffset(null, null, null, null, 15, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.listing.pagination.model.a(pageOffset.getNext_offset(), pageOffset.getNext_end_point(), pageOffset.getWidget_offset());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((PageOffset) obj);
    }
}
