package in.swiggy.android.tejas.feature.home.transformers.config.actionbutton;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.List;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.config.c floatingCtaConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.config.swiggyoneentrypoint.a oneEntryPointConfigTransformer;

    public a(in.swiggy.android.tejas.feature.home.transformers.config.swiggyoneentrypoint.a aVar, in.swiggy.android.tejas.feature.home.transformers.config.c cVar) {
        this.oneEntryPointConfigTransformer = aVar;
        this.floatingCtaConfigTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List transform(HomeConfigData homeConfigData) {
        homeConfigData.getClass();
        ListBuilder listBuilderB = z.b();
        listBuilderB.addAll(this.oneEntryPointConfigTransformer.transform(homeConfigData));
        listBuilderB.addAll(this.floatingCtaConfigTransformer.transform(homeConfigData));
        return z.a(listBuilderB);
    }
}
