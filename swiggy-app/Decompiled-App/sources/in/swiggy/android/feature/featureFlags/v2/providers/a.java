package in.swiggy.android.feature.featureFlags.v2.providers;

import in.swiggy.android.feature.featureFlags.v2.constants.c;
import in.swiggy.android.feature.featureFlags.v2.constants.e;
import in.swiggy.android.feature.featureFlags.v2.constants.h;
import in.swiggy.android.feature.featureFlags.v2.d;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48736a;

    public /* synthetic */ a(int i2) {
        this.f48736a = i2;
    }

    @Override // in.swiggy.android.feature.featureFlags.v2.d
    public final List a(ConfigSource configSource) {
        int i2 = this.f48736a;
        configSource.getClass();
        switch (i2) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(in.swiggy.android.feature.featureFlags.v2.constants.a.f48725a.b(configSource).h().keySet());
                arrayList.addAll(in.swiggy.android.feature.featureFlags.v2.constants.b.f48726a.b(configSource).h().keySet());
                return CollectionsKt.E0(CollectionsKt.H0(arrayList));
            case 1:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(in.swiggy.android.feature.featureFlags.v2.constants.a.f48725a.b(configSource).h().keySet());
                arrayList2.addAll(c.f48727a.b(configSource).h().keySet());
                return CollectionsKt.E0(CollectionsKt.H0(arrayList2));
            default:
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(in.swiggy.android.feature.featureFlags.v2.constants.a.f48725a.b(configSource).h().keySet());
                arrayList3.addAll(h.f48732a.b(configSource).h().keySet());
                return CollectionsKt.E0(CollectionsKt.H0(arrayList3));
        }
    }

    @Override // in.swiggy.android.feature.featureFlags.v2.d
    public final List b(ConfigSource configSource) {
        int i2 = this.f48736a;
        configSource.getClass();
        switch (i2) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(in.swiggy.android.feature.featureFlags.v2.constants.a.f48725a.b(configSource).g().keySet());
                arrayList.addAll(in.swiggy.android.feature.featureFlags.v2.constants.b.f48726a.b(configSource).g().keySet());
                arrayList.addAll(e.f48729a.b(configSource).g().keySet());
                arrayList.addAll(a(configSource));
                return CollectionsKt.E0(CollectionsKt.H0(arrayList));
            case 1:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(in.swiggy.android.feature.featureFlags.v2.constants.a.f48725a.b(configSource).g().keySet());
                arrayList2.addAll(c.f48727a.b(configSource).g().keySet());
                arrayList2.addAll(e.f48729a.b(configSource).g().keySet());
                arrayList2.addAll(a(configSource));
                return CollectionsKt.E0(CollectionsKt.H0(arrayList2));
            default:
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(in.swiggy.android.feature.featureFlags.v2.constants.a.f48725a.b(configSource).g().keySet());
                arrayList3.addAll(h.f48732a.b(configSource).g().keySet());
                arrayList3.addAll(e.f48729a.b(configSource).g().keySet());
                arrayList3.addAll(a(configSource));
                return CollectionsKt.E0(CollectionsKt.H0(arrayList3));
        }
    }
}
