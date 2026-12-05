package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class NBAWidgetV2ItemTransformer_Factory implements e {
    private final e ctaTransformerProvider;
    private final e headerTransformerProvider;
    private final e liteMediaTransformerProvider;
    private final e superButtonTransformerProvider;
    private final e textInfoTransformerProvider;

    private NBAWidgetV2ItemTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        this.headerTransformerProvider = eVar;
        this.textInfoTransformerProvider = eVar2;
        this.ctaTransformerProvider = eVar3;
        this.liteMediaTransformerProvider = eVar4;
        this.superButtonTransformerProvider = eVar5;
    }

    public static NBAWidgetV2ItemTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        return new NBAWidgetV2ItemTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5);
    }

    public static NBAWidgetV2ItemTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4, c cVar5) {
        return new NBAWidgetV2ItemTransformer(cVar, cVar2, cVar3, cVar4, cVar5);
    }

    @Override // javax.inject.a
    public NBAWidgetV2ItemTransformer get() {
        return newInstance((c) this.headerTransformerProvider.get(), (c) this.textInfoTransformerProvider.get(), (c) this.ctaTransformerProvider.get(), (c) this.liteMediaTransformerProvider.get(), (c) this.superButtonTransformerProvider.get());
    }
}
