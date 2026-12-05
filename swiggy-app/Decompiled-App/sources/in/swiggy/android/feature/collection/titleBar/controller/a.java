package in.swiggy.android.feature.collection.titleBar.controller;

import in.swiggy.android.dls.titleBar.state.m;
import in.swiggy.android.dls.titleBar.state.n;
import in.swiggy.android.dls.titleBar.state.t;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.l;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48212a;
    public final /* synthetic */ kotlinx.coroutines.flow.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f48213c;

    public /* synthetic */ a(kotlinx.coroutines.flow.h hVar, b bVar, int i2) {
        this.f48212a = i2;
        this.b = hVar;
        this.f48213c = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0081, code lost:
    
        if (r4.emit(r5, r2) == r1) goto L22;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        CollectionTitleBarController$special$$inlined$map$1$2$1 collectionTitleBarController$special$$inlined$map$1$2$1;
        CollectionTitleBarController$special$$inlined$transform$1$1$1 collectionTitleBarController$special$$inlined$transform$1$1$1;
        int i2;
        int i3 = this.f48212a;
        b bVar = this.f48213c;
        kotlinx.coroutines.flow.h hVar = this.b;
        switch (i3) {
            case 0:
                if (dVar instanceof CollectionTitleBarController$special$$inlined$map$1$2$1) {
                    collectionTitleBarController$special$$inlined$map$1$2$1 = (CollectionTitleBarController$special$$inlined$map$1$2$1) dVar;
                    int i4 = collectionTitleBarController$special$$inlined$map$1$2$1.b;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        collectionTitleBarController$special$$inlined$map$1$2$1.b = i4 - Integer.MIN_VALUE;
                    } else {
                        collectionTitleBarController$special$$inlined$map$1$2$1 = new CollectionTitleBarController$special$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    collectionTitleBarController$special$$inlined$map$1$2$1 = new CollectionTitleBarController$special$$inlined$map$1$2$1(this, dVar);
                }
                Object obj2 = collectionTitleBarController$special$$inlined$map$1$2$1.f48201a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i5 = collectionTitleBarController$special$$inlined$map$1$2$1.b;
                if (i5 == 0) {
                    l.b(obj2);
                    in.swiggy.android.feature.collection.titleBar.models.e eVar = (in.swiggy.android.feature.collection.titleBar.models.e) obj;
                    t tVarN = bVar.f48218f.n(eVar, bVar.f48214a, bVar.b, bVar.f48216d, bVar.f48217e, eVar.a().f48230g ? new n() : new m());
                    collectionTitleBarController$special$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(tVarN, collectionTitleBarController$special$$inlined$map$1$2$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i5 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj2);
                }
                return Unit.f87273a;
            default:
                if (dVar instanceof CollectionTitleBarController$special$$inlined$transform$1$1$1) {
                    collectionTitleBarController$special$$inlined$transform$1$1$1 = (CollectionTitleBarController$special$$inlined$transform$1$1$1) dVar;
                    int i6 = collectionTitleBarController$special$$inlined$transform$1$1$1.b;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        collectionTitleBarController$special$$inlined$transform$1$1$1.b = i6 - Integer.MIN_VALUE;
                    } else {
                        collectionTitleBarController$special$$inlined$transform$1$1$1 = new CollectionTitleBarController$special$$inlined$transform$1$1$1(this, dVar);
                    }
                } else {
                    collectionTitleBarController$special$$inlined$transform$1$1$1 = new CollectionTitleBarController$special$$inlined$transform$1$1$1(this, dVar);
                }
                Object obj3 = collectionTitleBarController$special$$inlined$transform$1$1$1.f48208a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i7 = collectionTitleBarController$special$$inlined$transform$1$1$1.b;
                if (i7 == 0) {
                    l.b(obj3);
                    e eVar2 = new e((t) obj);
                    collectionTitleBarController$special$$inlined$transform$1$1$1.f48210d = hVar;
                    i2 = 0;
                    collectionTitleBarController$special$$inlined$transform$1$1$1.f48211e = 0;
                    collectionTitleBarController$special$$inlined$transform$1$1$1.b = 1;
                    if (hVar.emit(eVar2, collectionTitleBarController$special$$inlined$transform$1$1$1) != coroutineSingletons2) {
                    }
                    return coroutineSingletons2;
                }
                if (i7 == 1) {
                    int i8 = collectionTitleBarController$special$$inlined$transform$1$1$1.f48211e;
                    kotlinx.coroutines.flow.h hVar2 = collectionTitleBarController$special$$inlined$transform$1$1$1.f48210d;
                    l.b(obj3);
                    i2 = i8;
                    hVar = hVar2;
                } else {
                    if (i7 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj3);
                }
                return Unit.f87273a;
                c cVar = new c(((Number) ((q0) bVar.f48220h.f1977c).getValue()).floatValue());
                collectionTitleBarController$special$$inlined$transform$1$1$1.f48210d = null;
                collectionTitleBarController$special$$inlined$transform$1$1$1.f48211e = i2;
                collectionTitleBarController$special$$inlined$transform$1$1$1.b = 2;
                break;
        }
    }
}
