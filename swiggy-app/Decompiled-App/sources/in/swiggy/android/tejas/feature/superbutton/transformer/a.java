package in.swiggy.android.tejas.feature.superbutton.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.SuperButton;
import com.swiggy.gandalf.widgets.v2.SuperButtonLoaderType;
import com.swiggy.gandalf.widgets.v2.SuperButtonState;
import com.swiggy.gandalf.widgets.v2.SuperButtonType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c ctaTransformer;

    public a(c cVar, c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.ctaTransformer = cVar;
        this.analyticsTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.superbutton.model.a transform(SuperButton superButton) {
        superButton.getClass();
        if (superButton.equals(new SuperButton(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        c cVar = this.ctaTransformer;
        Cta cta = superButton.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        if (cta2 == null) {
            return null;
        }
        SuperButtonState state = superButton.getState();
        SuperButtonType super_button_type = superButton.getSuper_button_type();
        SuperButtonLoaderType loader_type = superButton.getLoader_type();
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = superButton.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.feature.superbutton.model.a(cta2, super_button_type, state, loader_type, (AnalyticsData) cVar2.transform(analytics), superButton.getIcon_id());
    }
}
