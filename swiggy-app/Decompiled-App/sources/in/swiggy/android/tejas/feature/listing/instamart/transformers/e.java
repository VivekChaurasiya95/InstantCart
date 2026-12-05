package in.swiggy.android.tejas.feature.listing.instamart.transformers;

import com.swiggy.gandalf.widgets.v2.Meta;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuMeta;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Meta meta = (Meta) obj;
        meta.getClass();
        return new MartMenuMeta(meta.getShort_description(), meta.getLong_description(), meta.getDisclaimer());
    }
}
