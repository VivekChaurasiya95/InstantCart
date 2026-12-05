package in.swiggy.android.tejas.feature.listing.label.transformer;

import com.swiggy.gandalf.widgets.v2.Label;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Label.Alignment alignment = (Label.Alignment) obj;
        alignment.getClass();
        return Intrinsics.e(alignment, Label.Alignment.ALIGNMENT_CENTER.INSTANCE) ? LabelAlignment.CenterAlignment : LabelAlignment.LeftAlignment;
    }
}
