package in.swiggy.android.tejas.im.retryfeedback.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class RetryFeedbackWidgetTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e itemTransformerProvider;

    private RetryFeedbackWidgetTransformer_Factory(e eVar, e eVar2) {
        this.analyticsTransformerProvider = eVar;
        this.itemTransformerProvider = eVar2;
    }

    public static RetryFeedbackWidgetTransformer_Factory create(e eVar, e eVar2) {
        return new RetryFeedbackWidgetTransformer_Factory(eVar, eVar2);
    }

    public static RetryFeedbackWidgetTransformer newInstance(c cVar, c cVar2) {
        return new RetryFeedbackWidgetTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public RetryFeedbackWidgetTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get(), (c) this.itemTransformerProvider.get());
    }
}
