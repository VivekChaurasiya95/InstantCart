package in.swiggy.android.tejas.feature.listing.splitcard.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.im.v1.NoItemWidget;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        NoItemWidget noItemWidget = (NoItemWidget) obj;
        noItemWidget.getClass();
        if (noItemWidget.equals(new NoItemWidget(null, null, null, null, null, 31, null))) {
            return null;
        }
        String title = noItemWidget.getTitle();
        String description = noItemWidget.getDescription();
        Cta cta = noItemWidget.getCta();
        String link = cta != null ? cta.getLink() : null;
        if (link == null) {
            link = "";
        }
        Cta cta2 = noItemWidget.getCta();
        String text = cta2 != null ? cta2.getText() : null;
        if (text == null) {
            text = "";
        }
        Cta cta3 = noItemWidget.getCta();
        String type = cta3 != null ? cta3.getType() : null;
        return new in.swiggy.android.tejas.feature.listing.splitcard.model.d(new in.swiggy.android.tejas.feature.listing.splitcard.model.c(title, description, noItemWidget.getImage_id(), new CTA(link, text, type != null ? type : "", null, null, null, null, null, null, null, null, null, 4088, null)));
    }
}
