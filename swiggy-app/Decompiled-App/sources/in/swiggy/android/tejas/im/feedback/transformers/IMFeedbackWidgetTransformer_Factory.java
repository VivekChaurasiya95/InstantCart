package in.swiggy.android.tejas.im.feedback.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class IMFeedbackWidgetTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e ctaTransformerProvider;

    private IMFeedbackWidgetTransformer_Factory(e eVar, e eVar2) {
        this.ctaTransformerProvider = eVar;
        this.analyticsTransformerProvider = eVar2;
    }

    public static IMFeedbackWidgetTransformer_Factory create(e eVar, e eVar2) {
        return new IMFeedbackWidgetTransformer_Factory(eVar, eVar2);
    }

    public static IMFeedbackWidgetTransformer newInstance(c cVar, c cVar2) {
        return new IMFeedbackWidgetTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public IMFeedbackWidgetTransformer get() {
        return newInstance((c) this.ctaTransformerProvider.get(), (c) this.analyticsTransformerProvider.get());
    }
}
