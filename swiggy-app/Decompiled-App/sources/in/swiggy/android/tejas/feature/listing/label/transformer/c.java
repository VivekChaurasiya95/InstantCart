package in.swiggy.android.tejas.feature.listing.label.transformer;

import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Padding padding = (Padding) obj;
        padding.getClass();
        return new LabelSpacing(padding.getLeft(), padding.getRight(), padding.getTop(), padding.getBottom());
    }
}
