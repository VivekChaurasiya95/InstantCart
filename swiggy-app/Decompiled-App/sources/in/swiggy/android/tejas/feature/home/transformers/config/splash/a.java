package in.swiggy.android.tejas.feature.home.transformers.config.splash;

import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.MetaInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c metaInfoTransformer;

    public a(b bVar) {
        this.metaInfoTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Cta cta = (Cta) obj;
        cta.getClass();
        String link = cta.getLink();
        String text = cta.getText();
        String type = cta.getType();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.metaInfoTransformer;
        Cta.CtaMeta meta_info = cta.getMeta_info();
        if (meta_info == null) {
            meta_info = new Cta.CtaMeta(null, null, null, false, false, null, null, 0L, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, false, null, Integer.MAX_VALUE, null);
        }
        return new CTAInfo(link, text, type, (MetaInfo) cVar.transform(meta_info));
    }
}
