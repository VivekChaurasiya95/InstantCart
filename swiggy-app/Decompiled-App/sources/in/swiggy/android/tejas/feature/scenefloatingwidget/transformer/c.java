package in.swiggy.android.tejas.feature.scenefloatingwidget.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FloatingActionWidget;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.scenefloatingwidget.model.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FloatingActionWidget.Item item = (FloatingActionWidget.Item) obj;
        item.getClass();
        String id = item.getId();
        String name = item.getName();
        String label = item.getLabel();
        FloatingActionWidget.Icon icon = item.getIcon();
        String id2 = icon != null ? icon.getId() : null;
        if (id2 == null) {
            id2 = "";
        }
        FloatingActionWidget.Icon icon2 = item.getIcon();
        String color = icon2 != null ? icon2.getColor() : null;
        if (color == null) {
            color = "";
        }
        FloatingActionWidget.Icon icon3 = item.getIcon();
        String lottie_url = icon3 != null ? icon3.getLottie_url() : null;
        if (lottie_url == null) {
            lottie_url = "";
        }
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.c cVar = new in.swiggy.android.tejas.feature.scenefloatingwidget.model.c(id2, color, lottie_url);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.ctaTransformer;
        Cta cta = item.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar2.transform(cta);
        TextInfo text = item.getText();
        String info = text != null ? text.getInfo() : null;
        return new in.swiggy.android.tejas.feature.scenefloatingwidget.model.d(id, name, label, cVar, cta2, new e(info != null ? info : ""));
    }
}
