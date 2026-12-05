package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class LogoCtxTransformer_Factory implements e {
    private final e fontTransformerProvider;
    private final e timerTransformerProvider;

    private LogoCtxTransformer_Factory(e eVar, e eVar2) {
        this.fontTransformerProvider = eVar;
        this.timerTransformerProvider = eVar2;
    }

    public static LogoCtxTransformer_Factory create(e eVar, e eVar2) {
        return new LogoCtxTransformer_Factory(eVar, eVar2);
    }

    public static LogoCtxTransformer newInstance(c cVar, c cVar2) {
        return new LogoCtxTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public LogoCtxTransformer get() {
        return newInstance((c) this.fontTransformerProvider.get(), (c) this.timerTransformerProvider.get());
    }
}
