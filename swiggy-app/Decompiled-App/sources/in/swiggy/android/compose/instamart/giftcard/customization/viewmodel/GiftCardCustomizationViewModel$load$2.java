package in.swiggy.android.compose.instamart.giftcard.customization.viewmodel;

import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.compose.instamart.giftcard.customization.data.GetGiftCardCustomizationMndUseCase$GiftCardCustomizationException;
import in.swiggy.android.compose.instamart.giftcard.customization.data.n;
import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import in.swiggy.android.compose.screen.host.ThemeMap;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.data.o;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.GiftCardCustomizationViewModel$load$2", f = "GiftCardCustomizationViewModel.kt", l = {146}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftCardCustomizationViewModel$load$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33338a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f33339c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardCustomizationViewModel$load$2(j jVar, l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f33339c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftCardCustomizationViewModel$load$2(this.b, this.f33339c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftCardCustomizationViewModel$load$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        s qVar;
        b bVar;
        List list;
        j jVar = this.b;
        q0 q0Var = jVar.f33373m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33338a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            n nVar = jVar.f33365e;
            GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParams = jVar.f33364d;
            this.f33338a = 1;
            Object objA = nVar.a(giftCardCustomizationLaunchParams, this);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj2 = objA;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            obj2 = ((Result) obj).f87264a;
        }
        k kVar = Result.b;
        if (!(obj2 instanceof Result.Failure)) {
            CustomizeItemWidget customizeItemWidget = (CustomizeItemWidget) obj2;
            if (jVar.t) {
                Object value = q0Var.getValue();
                if (value instanceof b) {
                    bVar = (b) value;
                } else {
                    bVar = null;
                }
            } else {
                bVar = null;
            }
            l lVar = this.f33339c;
            b bVarR3 = jVar.R3(customizeItemWidget, bVar, (lVar == null || (list = lVar.p) == null) ? null : (o) CollectionsKt.firstOrNull(list));
            CustomizeItemWidget customizeItemWidget2 = bVarR3.f33346a;
            String str = bVarR3.b;
            q0Var.getClass();
            q0Var.l(null, bVarR3);
            in.swiggy.android.compose.instamart.giftcard.customization.a aVar = jVar.f33372l;
            aVar.getClass();
            if (!aVar.b) {
                aVar.b = true;
                in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f33179a;
                aVar2.p(aVar2.s("store-egift-customization-instamart", "screen-view", str, 9999, aVar.a(), aVar.c(bVarR3, str)));
            }
            ArrayList arrayList = customizeItemWidget2.f33905g;
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ThemeMap) it.next()).f34605a);
            }
            ArrayList<String> arrayList3 = new ArrayList();
            for (Object obj3 : arrayList2) {
                if (aVar.f33180c.add((String) obj3)) {
                    arrayList3.add(obj3);
                }
            }
            for (String str2 : arrayList3) {
                in.swiggy.android.analytics.interfaces.a aVar3 = aVar.f33179a;
                aVar3.a(aVar3.s("store-egift-customization-instamart", "impression-theme", str2, 9999, aVar.a(), aVar.c(bVarR3, str2)));
            }
            if (!aVar.f33181d && customizeItemWidget2.f33903e.b && !in.swiggy.android.widget.instamart.item.kit.marker.c.I(customizeItemWidget2, str).isEmpty()) {
                aVar.f33181d = true;
                in.swiggy.android.analytics.interfaces.a aVar4 = aVar.f33179a;
                aVar4.a(aVar4.s("store-egift-customization-instamart", "impression-shuffle", str, 9999, aVar.a(), aVar.c(bVarR3, str)));
            }
            boolean zQ = in.swiggy.android.widget.multisizemxn.item.n.q(bVarR3);
            boolean z = zQ && !aVar.f33182e;
            aVar.f33182e = zQ;
            if (z) {
                in.swiggy.android.analytics.interfaces.a aVar5 = aVar.f33179a;
                aVar5.a(aVar5.s("store-egift-customization-instamart", "impression-save-changes", str, 9999, aVar.a(), aVar.c(bVarR3, str)));
            }
        }
        Throwable thA = Result.a(obj2);
        if (thA != null) {
            GetGiftCardCustomizationMndUseCase$GiftCardCustomizationException getGiftCardCustomizationMndUseCase$GiftCardCustomizationException = thA instanceof GetGiftCardCustomizationMndUseCase$GiftCardCustomizationException ? (GetGiftCardCustomizationMndUseCase$GiftCardCustomizationException) thA : null;
            in.swiggy.android.compose.instamart.error.b bVar2 = (in.swiggy.android.compose.instamart.error.b) jVar.s.getF87262a();
            if (getGiftCardCustomizationMndUseCase$GiftCardCustomizationException == null || (qVar = getGiftCardCustomizationMndUseCase$GiftCardCustomizationException.f33186a) == null) {
                String message = thA.getMessage();
                if (message == null) {
                    message = "";
                }
                qVar = new q(message, null, null, null, null, 30);
            }
            bVar2.a(qVar, new in.swiggy.android.logging.error.a("store-item-view-instamart", "mReferrer", null), getGiftCardCustomizationMndUseCase$GiftCardCustomizationException != null ? getGiftCardCustomizationMndUseCase$GiftCardCustomizationException.b : null);
            String message2 = thA.getMessage();
            if (message2 == null) {
                message2 = "Something went wrong";
            }
            c cVar = new c(message2);
            q0Var.getClass();
            q0Var.l(null, cVar);
        }
        return Unit.f87273a;
    }
}
