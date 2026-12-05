package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox;

import com.swiggy.gandalf.widgets.v2.TextBoxV2;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TextBoxV2.TextStyle.Alignment alignment = (TextBoxV2.TextStyle.Alignment) obj;
        alignment.getClass();
        return Intrinsics.e(alignment, TextBoxV2.TextStyle.Alignment.ALIGNMENT_CENTER.INSTANCE) ? LabelAlignment.CenterAlignment : LabelAlignment.LeftAlignment;
    }
}
