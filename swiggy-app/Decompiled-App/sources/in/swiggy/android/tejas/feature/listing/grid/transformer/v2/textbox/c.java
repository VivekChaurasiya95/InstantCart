package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox;

import com.swiggy.gandalf.widgets.v2.TextBoxV2;
import in.swiggy.android.tejas.commons.listing.grid.model.GridTextBox;
import in.swiggy.android.tejas.commons.listing.grid.model.TextBoxHeaderStyling;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textBoxHeaderStylingTransformer;

    public c(j jVar) {
        this.textBoxHeaderStylingTransformer = jVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TextBoxV2 textBoxV2 = (TextBoxV2) obj;
        textBoxV2.getClass();
        if (Intrinsics.e(textBoxV2, new TextBoxV2(null, null, null, null, null, 31, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textBoxHeaderStylingTransformer;
        TextBoxV2.TextStyle header_styling = textBoxV2.getHeader_styling();
        if (header_styling == null) {
            header_styling = new TextBoxV2.TextStyle(0, null, null, 0, null, null, false, null, 255, null);
        }
        TextBoxHeaderStyling textBoxHeaderStyling = (TextBoxHeaderStyling) cVar.transform(header_styling);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textBoxHeaderStylingTransformer;
        TextBoxV2.TextStyle subtext_styling = textBoxV2.getSubtext_styling();
        if (subtext_styling == null) {
            subtext_styling = new TextBoxV2.TextStyle(0, null, null, 0, null, null, false, null, 255, null);
        }
        return new GridTextBox(textBoxV2.getText(), textBoxHeaderStyling, textBoxV2.getSubtext(), (TextBoxHeaderStyling) cVar2.transform(subtext_styling));
    }
}
