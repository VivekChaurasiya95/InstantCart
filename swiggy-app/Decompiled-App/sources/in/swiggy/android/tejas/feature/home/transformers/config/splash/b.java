package in.swiggy.android.tejas.feature.home.transformers.config.splash;

import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.MetaInfo;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Cta.CtaMeta ctaMeta = (Cta.CtaMeta) obj;
        ctaMeta.getClass();
        String cta_text_color = ctaMeta.getCta_text_color();
        String cta_bg_color = ctaMeta.getCta_bg_color();
        String cta_image = ctaMeta.getCta_image();
        if (cta_image == null) {
            cta_image = "";
        }
        return new MetaInfo(cta_text_color, cta_bg_color, cta_image);
    }
}
