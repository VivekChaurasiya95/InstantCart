package in.swiggy.android.tejas.feature.home.transformers.config.splash;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.TextBanner;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.WidgetInfo;
import in.swiggy.android.tejas.commons.feature.home.transformers.config.splash.TextInfoTransformer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public c(TextInfoTransformer textInfoTransformer, a aVar) {
        this.textInfoTransformer = textInfoTransformer;
        this.ctaInfoTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TextBanner textBanner = (TextBanner) obj;
        textBanner.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textInfoTransformer;
        RichText text = textBanner.getText();
        if (text == null) {
            text = new RichText(null, null, null, null, null, null, null, 127, null);
        }
        TextInfo textInfo = (TextInfo) cVar.transform(text);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.ctaInfoTransformer;
        Cta action = textBanner.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new WidgetInfo(textInfo, (CTAInfo) cVar2.transform(action));
    }
}
