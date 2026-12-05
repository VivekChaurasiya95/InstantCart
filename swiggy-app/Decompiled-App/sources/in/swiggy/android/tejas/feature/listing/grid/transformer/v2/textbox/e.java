package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox;

import com.swiggy.gandalf.widgets.v2.TextBoxV2;
import in.swiggy.android.tejas.commons.listing.grid.model.GridTextBox;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridTextBoxCardTransformer;

    public e(c cVar) {
        this.gridTextBoxCardTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GridTextBox gridTextBox;
        TextBoxV2 textBoxV2 = (TextBoxV2) obj;
        textBoxV2.getClass();
        if (textBoxV2.equals(new TextBoxV2(null, null, null, null, null, 31, null)) || StringsKt.T(textBoxV2.getText()) || Intrinsics.e(textBoxV2.getHeader_styling(), new TextBoxV2.TextStyle(0, null, null, 0, null, null, false, null, 255, null)) || textBoxV2.getHeader_styling() == null || (gridTextBox = (GridTextBox) this.gridTextBoxCardTransformer.transform(textBoxV2)) == null) {
            return null;
        }
        return new d(a0.l(new h(gridTextBox)));
    }
}
