package in.swiggy.android.discovery.utils.cache;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f43177a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f43178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f43179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f43180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f43181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f43182g;

    public n(IFeatureFlags iFeatureFlags, dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4) {
        iFeatureFlags.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        this.f43177a = iFeatureFlags;
        this.b = aVar;
        this.f43178c = aVar2;
        this.f43179d = aVar3;
        this.f43180e = aVar4;
        final int i2 = 0;
        this.f43181f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.utils.cache.m
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                n nVar = this.b;
                switch (i3) {
                    case 0:
                        return ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) nVar.b.get())).i();
                    default:
                        IFeatureFlags iFeatureFlags2 = nVar.f43177a;
                        dagger.a aVar5 = nVar.f43178c;
                        dagger.a aVar6 = nVar.f43179d;
                        dagger.a aVar7 = nVar.f43180e;
                        Object obj = nVar.b.get();
                        obj.getClass();
                        return new in.swiggy.android.discovery.utils.i(iFeatureFlags2, aVar5, aVar6, aVar7, (in.swiggy.android.discovery.pageskeleton.datamanager.b) obj);
                }
            }
        });
        final int i3 = 1;
        this.f43182g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.utils.cache.m
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                n nVar = this.b;
                switch (i4) {
                    case 0:
                        return ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) nVar.b.get())).i();
                    default:
                        IFeatureFlags iFeatureFlags2 = nVar.f43177a;
                        dagger.a aVar5 = nVar.f43178c;
                        dagger.a aVar6 = nVar.f43179d;
                        dagger.a aVar7 = nVar.f43180e;
                        Object obj = nVar.b.get();
                        obj.getClass();
                        return new in.swiggy.android.discovery.utils.i(iFeatureFlags2, aVar5, aVar6, aVar7, (in.swiggy.android.discovery.pageskeleton.datamanager.b) obj);
                }
            }
        });
    }

    public final in.swiggy.android.discovery.utils.i a() {
        return (in.swiggy.android.discovery.utils.i) this.f43182g.getF87262a();
    }
}
