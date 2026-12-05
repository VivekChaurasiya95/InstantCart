package in.swiggy.android.overlays.trackCrouton;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonOrderStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlays.trackCrouton.TrackCroutonViewModel$processCroutonDataList$2", f = "TrackCroutonViewModel.kt", l = {151, 153}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackCroutonViewModel$processCroutonDataList$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61448a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f61449c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackCroutonViewModel$processCroutonDataList$2(e eVar, ArrayList arrayList, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f61449c = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackCroutonViewModel$processCroutonDataList$2(this.b, this.f61449c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackCroutonViewModel$processCroutonDataList$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fb, code lost:
    
        if (r9 == r0) goto L44;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61448a;
        try {
            if (i2 == 0) {
                l.b(obj);
                e eVar = this.b;
                ArrayList<in.swiggy.android.overlays.trackCrouton.dataSource.a> arrayList = this.f61449c;
                eVar.getClass();
                MapBuilder mapBuilder = new MapBuilder();
                for (in.swiggy.android.overlays.trackCrouton.dataSource.a aVar : arrayList) {
                    mapBuilder.put(aVar.f61458a, aVar);
                }
                eVar.o = mapBuilder.b();
                e eVar2 = this.b;
                eVar2.n = (in.swiggy.android.overlays.trackCrouton.dataSource.a) CollectionsKt.V(eVar2.o.values());
                e eVar3 = this.b;
                in.swiggy.android.overlays.trackCrouton.logs.e eVar4 = eVar3.f61480l;
                f fVar = eVar3.f61481m;
                List listE0 = CollectionsKt.E0(eVar3.o.values());
                eVar4.getClass();
                fVar.getClass();
                listE0.getClass();
                eVar4.f61500h = fVar;
                eVar4.f61499g = listE0;
                e eVar5 = this.b;
                eVar5.f61480l.f61501i = eVar5.n;
                this.b.b().d();
                ArrayList arrayList2 = this.f61449c;
                e eVar6 = this.b;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    e.a(eVar6, (in.swiggy.android.overlays.trackCrouton.dataSource.a) it.next());
                }
                ArrayList arrayList3 = this.f61449c;
                if (!arrayList3.isEmpty()) {
                    Iterator it2 = arrayList3.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((in.swiggy.android.overlays.trackCrouton.dataSource.a) it2.next()).f61462f == CroutonOrderStatus.ACTIVE) {
                                this.b.m(true);
                            }
                        }
                    }
                }
                boolean zIsEmpty = this.f61449c.isEmpty();
                e eVar7 = this.b;
                if (zIsEmpty) {
                    this.f61448a = 1;
                    eVar7.e("DISMISS_IMMEDIATE_EMPTY", false);
                    Object objL = n.l(1000L, this);
                    if (objL != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        objL = Unit.f87273a;
                    }
                    if (objL == obj2) {
                        return obj2;
                    }
                } else {
                    this.f61448a = 2;
                    Object objD = n.D(eVar7.f61474f, new TrackCroutonViewModel$triggerCroutonDismissWithDelay$2(eVar7, null), this);
                    if (objD != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        objD = Unit.f87273a;
                    }
                }
                return Unit.f87273a;
            }
            if (i2 != 1 && i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            this.b.b().a(this.f61449c);
        } catch (Throwable th) {
            try {
                if (!(th instanceof CancellationException)) {
                    w.l("TrackCroutonViewModel", th);
                }
            } finally {
                this.b.b().f();
            }
        }
        return Unit.f87273a;
    }
}
