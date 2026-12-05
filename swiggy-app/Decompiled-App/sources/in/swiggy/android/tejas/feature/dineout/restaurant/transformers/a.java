package in.swiggy.android.tejas.feature.dineout.restaurant.transformers;

import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.Timer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.OfferTimerContent;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c textInfoV2Transformer;

    public a(c cVar) {
        cVar.getClass();
        this.textInfoV2Transformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Timer.Content content = (Timer.Content) obj;
        content.getClass();
        if (Intrinsics.e(content, new Timer.Content(null, null, null, 7, null))) {
            return null;
        }
        c cVar = this.textInfoV2Transformer;
        TextInfo text = content.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        return new OfferTimerContent((TextInfoV2) cVar.transform(text), content.getLogo());
    }
}
