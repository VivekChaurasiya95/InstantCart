package in.swiggy.android.feature.collection;

import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48005a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f48005a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object b(in.swiggy.android.overlays.network.h hVar, kotlin.coroutines.d dVar) {
        CollectionActivityViewModel$initOverlayApiLogs$1$1$emit$1 collectionActivityViewModel$initOverlayApiLogs$1$1$emit$1;
        c cVar = (c) this.b;
        if (dVar instanceof CollectionActivityViewModel$initOverlayApiLogs$1$1$emit$1) {
            collectionActivityViewModel$initOverlayApiLogs$1$1$emit$1 = (CollectionActivityViewModel$initOverlayApiLogs$1$1$emit$1) dVar;
            int i2 = collectionActivityViewModel$initOverlayApiLogs$1$1$emit$1.f47970c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                collectionActivityViewModel$initOverlayApiLogs$1$1$emit$1.f47970c = i2 - Integer.MIN_VALUE;
            } else {
                collectionActivityViewModel$initOverlayApiLogs$1$1$emit$1 = new CollectionActivityViewModel$initOverlayApiLogs$1$1$emit$1(this, dVar);
            }
        } else {
            collectionActivityViewModel$initOverlayApiLogs$1$1$emit$1 = new CollectionActivityViewModel$initOverlayApiLogs$1$1$emit$1(this, dVar);
        }
        Object obj = collectionActivityViewModel$initOverlayApiLogs$1$1$emit$1.f47969a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = collectionActivityViewModel$initOverlayApiLogs$1$1$emit$1.f47970c;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                if (hVar instanceof in.swiggy.android.overlays.network.g) {
                    in.swiggy.android.overlays.network.i iVar = ((in.swiggy.android.overlays.network.g) hVar).b;
                    if ((iVar != null ? iVar.f61433a : null) == CroutonSource.OVERLAYS) {
                        cVar.a4().edit().putBoolean("fire_launch_api_after_order_placed", false).apply();
                    }
                }
                dagger.a aVar = cVar.E;
                if (aVar == null) {
                    Intrinsics.l("overlaysLogger");
                    throw null;
                }
                in.swiggy.android.utils.croutons.b bVar = (in.swiggy.android.utils.croutons.b) aVar.get();
                collectionActivityViewModel$initOverlayApiLogs$1$1$emit$1.f47970c = 1;
                if (bVar.a(hVar, collectionActivityViewModel$initOverlayApiLogs$1$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("g", e2);
        }
        return Unit.f87273a;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f48005a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return b((in.swiggy.android.overlays.network.h) obj, dVar);
            case 1:
                ((k) obj2).h();
                return Unit.f87273a;
            default:
                CollectionFragment collectionFragment = (CollectionFragment) obj2;
                if (((in.swiggy.android.apputils.network.d) obj) instanceof in.swiggy.android.apputils.network.a) {
                    k0 k0Var = (k0) collectionFragment.u1();
                    in.swiggy.android.searchresults.f fVar = collectionFragment.A1;
                    if (fVar == null) {
                        Intrinsics.l("networkStatusListener");
                        throw null;
                    }
                    k0Var.s4(fVar);
                }
                return Unit.f87273a;
        }
    }
}
