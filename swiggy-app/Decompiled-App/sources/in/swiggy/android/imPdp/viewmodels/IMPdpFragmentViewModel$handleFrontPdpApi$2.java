package in.swiggy.android.imPdp.viewmodels;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpFragmentViewModel$handleFrontPdpApi$2", f = "IMPdpFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMPdpFragmentViewModel$handleFrontPdpApi$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f52769a;
    public final /* synthetic */ h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpFragmentViewModel$handleFrontPdpApi$2(in.swiggy.android.tejas.f fVar, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f52769a = fVar;
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMPdpFragmentViewModel$handleFrontPdpApi$2(this.f52769a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpFragmentViewModel$handleFrontPdpApi$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        u uVar;
        Object obj2;
        String string;
        h hVar = this.b;
        ObservableArrayList observableArrayList = hVar.f52867e;
        Lazy lazy = hVar.f52868f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.tejas.f fVar = this.f52769a;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.h hVar2 = (in.swiggy.android.tejas.h) fVar;
            ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.W(0, ((in.swiggy.android.tejas.feature.listing.l) hVar2.c()).i());
            Object data = listingCardEntity != null ? listingCardEntity.getData() : null;
            CardGrid cardGrid = data instanceof CardGrid ? (CardGrid) data : null;
            GridWidgetItem widgetItem = cardGrid != null ? cardGrid.getWidgetItem() : null;
            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
            if (aVar == null || CollectionsKt.W(0, aVar.getItems()) == null) {
                hVar.h4(new in.swiggy.android.tejas.commons.error.m(), -2);
            } else {
                hVar.W.f(false);
                if (hVar.i4()) {
                    uVar = new w(hVar.e4(), hVar.W3(), hVar.V3(), hVar.U3(), true, hVar.f52871i, 0, hVar.f52866d, hVar.T);
                    dagger.b bVar = hVar.w;
                    if (bVar == null) {
                        Intrinsics.l("memberInjectItemV2");
                        throw null;
                    }
                    bVar.injectMembers(uVar);
                    e0 e0Var = (e0) lazy.getF87262a();
                    e0Var.getClass();
                    uVar.f52944m = e0Var;
                    uVar.V1 = Boolean.valueOf(hVar.j4());
                    hVar.p4(uVar);
                } else {
                    uVar = new u(hVar.e4(), hVar.W3(), hVar.V3(), hVar.U3(), true, hVar.f52871i, 0, hVar.f52866d, hVar.T);
                    dagger.b bVar2 = hVar.v;
                    if (bVar2 == null) {
                        Intrinsics.l("memberInjectItem");
                        throw null;
                    }
                    bVar2.injectMembers(uVar);
                    e0 e0Var2 = (e0) lazy.getF87262a();
                    e0Var2.getClass();
                    uVar.f52944m = e0Var2;
                    uVar.V1 = Boolean.valueOf(hVar.j4());
                    hVar.p4(uVar);
                }
                Bundle bundle = hVar.f57508a;
                if (bundle != null && (string = bundle.getString("spinId")) != null) {
                    uVar.a2 = string;
                }
                observableArrayList.add(uVar);
                Bundle bundle2 = hVar.f57508a;
                if (bundle2 != null) {
                    try {
                        obj2 = bundle2.get("parentWidgetData");
                    } catch (Throwable th) {
                        in.swiggy.android.commons.utils.w.k(th);
                    }
                } else {
                    obj2 = null;
                }
                HashMap map = obj2 instanceof HashMap ? (HashMap) obj2 : null;
                uVar.X1 = map;
                uVar.X1 = uVar.a4(map);
                Object obj3 = bundle2 != null ? bundle2.get("parentData") : null;
                uVar.Y1 = obj3 instanceof ArrayList ? (ArrayList) obj3 : null;
                uVar.e2 = bundle2 != null ? bundle2.getString("product_id") : null;
                String string2 = bundle2 != null ? bundle2.getString("orignal_deeplink") : null;
                if (string2 != null && string2.length() != 0) {
                    uVar.K4 = string2;
                }
                uVar.A4();
                uVar.c3.f(false);
                in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM4 = uVar.m4();
                if (aVarM4 != null) {
                    aVarM4.b();
                }
                in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM5 = uVar.m4();
                if (aVarM5 != null) {
                    aVarM5.f54833h.f(true);
                }
                uVar.g5();
                uVar.x4(hVar2, false);
                uVar.U4();
                ((in.swiggy.android.imPdp.clicknavigation.b) hVar.Z3().get()).f52738a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.instamart.pdp.e.f54033a));
                u1 u1Var = hVar.Y;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                hVar.Y = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(hVar), null, null, new IMPdpFragmentViewModel$listenMaxSaverUpdate$1(hVar, null), 3);
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(hVar), null, null, new IMPdpFragmentViewModel$handleSuccessResponse$2(hVar, null), 3);
                Object objW = CollectionsKt.W(hVar.f52872j, observableArrayList);
                u uVar2 = objW instanceof u ? (u) objW : null;
                if (uVar2 != null) {
                    uVar2.X4();
                    hVar.o4();
                }
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            hVar.h4(gVar.a(), gVar.c());
        }
        return Unit.f87273a;
    }
}
