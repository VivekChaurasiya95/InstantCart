package in.swiggy.android.tejas.feature.menu.reviews.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.tejas.commons.feature.menu.reviews.model.ReadReviewsCta;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Cta cta = (Cta) obj;
        cta.getClass();
        if (Intrinsics.e(cta, new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null))) {
            return null;
        }
        return new ReadReviewsCta(cta.getType(), cta.getLink());
    }
}
