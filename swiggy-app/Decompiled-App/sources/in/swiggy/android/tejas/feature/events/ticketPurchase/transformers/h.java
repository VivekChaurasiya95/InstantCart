package in.swiggy.android.tejas.feature.events.ticketPurchase.transformers;

import com.swiggy.gandalf.widgets.v2.Tags;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public h(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.textInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Tags tags = (Tags) obj;
        tags.getClass();
        if (tags.equals(new Tags(null, null, null, null, null, 31, null))) {
            return null;
        }
        String category = tags.getCategory();
        String title = tags.getTitle();
        String img_url = tags.getImg_url();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textInfoTransformer;
        TextInfo text = tags.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        return new in.swiggy.android.tejas.feature.events.ticketPurchase.model.j((TextInfoV2) cVar.transform(text), category, title, img_url);
    }
}
