package in.swiggy.android.feature.featureFlags.v2.providers;

import in.swiggy.android.feature.featureFlags.v2.constants.c;
import in.swiggy.android.feature.featureFlags.v2.constants.e;
import in.swiggy.android.feature.featureFlags.v2.constants.g;
import in.swiggy.android.feature.featureFlags.v2.d;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {
    @Override // in.swiggy.android.feature.featureFlags.v2.d
    public final List a(ConfigSource configSource) {
        configSource.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(in.swiggy.android.feature.featureFlags.v2.constants.a.f48725a.b(configSource).h().keySet());
        arrayList.addAll(g.f48731a.b(configSource).h().keySet());
        arrayList.addAll(c.f48727a.b(configSource).h().keySet());
        arrayList.addAll(in.swiggy.android.feature.featureFlags.v2.constants.b.f48726a.b(configSource).h().keySet());
        return CollectionsKt.E0(CollectionsKt.H0(arrayList));
    }

    @Override // in.swiggy.android.feature.featureFlags.v2.d
    public final List b(ConfigSource configSource) {
        configSource.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(in.swiggy.android.feature.featureFlags.v2.constants.a.f48725a.b(configSource).g().keySet());
        arrayList.addAll(g.f48731a.b(configSource).g().keySet());
        arrayList.addAll(c.f48727a.b(configSource).g().keySet());
        arrayList.addAll(in.swiggy.android.feature.featureFlags.v2.constants.b.f48726a.b(configSource).g().keySet());
        arrayList.addAll(e.f48729a.b(configSource).g().keySet());
        arrayList.addAll(a(configSource));
        return CollectionsKt.E0(CollectionsKt.H0(arrayList));
    }
}
