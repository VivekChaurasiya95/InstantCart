package in.swiggy.address.v5.ui.map;

import in.swiggy.android.tejas.feature.address.model.TowerInfo;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.map.AddressMapManager$makeRGCallForEditAddress$1", f = "AddressMapManager.kt", l = {382, 384}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressMapManager$makeRGCallForEditAddress$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29091a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.v5.c f29092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f29093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f29094e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressMapManager$makeRGCallForEditAddress$1(b bVar, in.swiggy.address.v5.c cVar, Function1 function1, in.swiggy.koordinates.core.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f29092c = cVar;
        this.f29093d = function1;
        this.f29094e = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressMapManager$makeRGCallForEditAddress$1(this.b, this.f29092c, this.f29093d, this.f29094e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressMapManager$makeRGCallForEditAddress$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        if (r2 == r1) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objD;
        Object next;
        String str;
        String str2;
        TowerInfo towerInfo;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29091a;
        in.swiggy.address.v5.c cVar = this.f29092c;
        in.swiggy.address.ui.map.data.c cVar2 = null;
        in.swiggy.koordinates.core.e eVar = this.f29094e;
        b bVar = this.b;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.f29091a = 1;
                if (kotlinx.coroutines.n.l(300L, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
                objD = obj;
            }
            List list = (List) objD;
            if (CollectionsKt.firstOrNull(list) == null) {
                cVar.invoke();
                return Unit.f87273a;
            }
            in.swiggy.android.compass.reverseGeocode.p pVar = (in.swiggy.android.compass.reverseGeocode.p) CollectionsKt.firstOrNull(list);
            bVar.o = pVar != null ? pVar.f33098e : null;
            if (pVar != null) {
                in.swiggy.address.ui.map.data.b bVarT = com.google.common.util.concurrent.c.t(eVar, pVar, bVar.p);
                List listW = com.google.common.util.concurrent.c.w(bVarT);
                Iterator it = listW.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    str2 = ((in.swiggy.address.ui.map.data.c) next).f28924a;
                    towerInfo = bVar.f29146g.getTowerInfo();
                } while (!Intrinsics.e(str2, towerInfo != null ? towerInfo.getId() : null));
                in.swiggy.address.ui.map.data.c cVar3 = (in.swiggy.address.ui.map.data.c) next;
                if (cVar3 == null) {
                    Pair pairT = in.swiggy.android.widget.grid.rxcards.view.di.b.T(eVar, listW);
                    if (pairT != null) {
                        cVar2 = (in.swiggy.address.ui.map.data.c) pairT.b;
                    }
                } else {
                    cVar2 = cVar3;
                }
                in.swiggy.koordinates.core.e eVar2 = cVar2 != null ? cVar2.f28925c : eVar;
                in.swiggy.address.v5.ui.k kVar = bVar.w.f29074g;
                String area = bVar.f29146g.getArea();
                String str3 = area == null ? "" : area;
                String strConcat = (cVar2 == null || (str = cVar2.b) == null) ? "" : str.concat(", ");
                String addressString = bVar.f29146g.getAddressString();
                bVar.w = in.swiggy.address.v5.ui.m.a(bVar.w, null, bVarT, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.address.v5.ui.k.a(kVar, str3, strConcat.concat(addressString != null ? addressString : ""), false, false, null, new in.swiggy.address.v5.ui.g(true), null, null, false, false, false, 2000), false, in.swiggy.address.v5.ui.o.f29200a, 3771);
                if (!eVar2.equals(eVar)) {
                    bVar.s(eVar2);
                }
                in.swiggy.address.v5.ui.m mVarK = bVar.k(eVar2, true);
                bVar.w = mVarK;
                if (cVar2 != null) {
                    bVar.w = in.swiggy.address.v5.ui.m.a(mVarK, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.address.v5.ui.k.a(mVarK.f29074g, null, null, false, false, null, null, null, cVar2, false, false, false, 1919), false, null, 4031);
                }
                bVar.h();
                this.f29093d.invoke(bVar.w);
            }
            return Unit.f87273a;
            z zVar = bVar.b;
            AddressMapManager$makeRGCallForEditAddress$1$geocodeData$1 addressMapManager$makeRGCallForEditAddress$1$geocodeData$1 = new AddressMapManager$makeRGCallForEditAddress$1$geocodeData$1(bVar, eVar, null);
            this.f29091a = 2;
            objD = kotlinx.coroutines.n.D(zVar, addressMapManager$makeRGCallForEditAddress$1$geocodeData$1, this);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            cVar.invoke();
            throw e3;
        }
    }
}
