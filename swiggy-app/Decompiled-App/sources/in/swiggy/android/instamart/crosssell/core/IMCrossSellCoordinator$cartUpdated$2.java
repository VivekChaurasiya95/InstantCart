package in.swiggy.android.instamart.crosssell.core;

import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.instamart_base.product.Variation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.crosssell.core.IMCrossSellCoordinator$cartUpdated$2", f = "IMCrossSellCoordinator.kt", l = {189}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMCrossSellCoordinator$cartUpdated$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53451a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f53452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.instamart.item.kit.interfaces.c f53453d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCrossSellCoordinator$cartUpdated$2(e eVar, i iVar, in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f53452c = iVar;
        this.f53453d = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMCrossSellCoordinator$cartUpdated$2(this.b, this.f53452c, this.f53453d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMCrossSellCoordinator$cartUpdated$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String superCategory;
        String brandName;
        Variation variation;
        Variation variation2;
        Variation variation3;
        String category;
        Variation variation4;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53451a;
        if (i2 == 0) {
            l.b(obj);
            this.f53451a = 1;
            e eVar = this.b;
            eVar.getClass();
            i iVar = this.f53452c;
            boolean z = iVar instanceof in.swiggy.android.imCart.operations.f;
            in.swiggy.android.imCart.operations.f fVar = z ? (in.swiggy.android.imCart.operations.f) iVar : null;
            String str3 = "";
            if (fVar == null || (str = fVar.f52426g) == null) {
                str = "";
            }
            in.swiggy.android.imCart.operations.f fVar2 = z ? (in.swiggy.android.imCart.operations.f) iVar : null;
            if (fVar2 == null || (str2 = fVar2.f52421a) == null) {
                str2 = "";
            }
            in.swiggy.android.imCart.operations.f fVar3 = z ? (in.swiggy.android.imCart.operations.f) iVar : null;
            Boolean boolValueOf = fVar3 != null ? Boolean.valueOf(fVar3.f52424e) : null;
            in.swiggy.android.imCart.operations.f fVar4 = z ? (in.swiggy.android.imCart.operations.f) iVar : null;
            in.swiggy.android.imCart.data.l lVar = fVar4 != null ? fVar4.b : null;
            if (lVar == null || (variation4 = lVar.f52274c) == null || (superCategory = variation4.getSuperCategory()) == null) {
                superCategory = "";
            }
            if (lVar != null && (variation3 = lVar.f52274c) != null && (category = variation3.getCategory()) != null) {
                str3 = category;
            }
            if (lVar == null || (variation2 = lVar.f52274c) == null || (brandName = variation2.getBrandName()) == null || StringsKt.T(brandName)) {
                brandName = null;
            }
            Object objE = e.e(eVar, str, str2, boolValueOf, superCategory, str3, brandName, (lVar == null || (variation = lVar.f52274c) == null || !variation.isSwitchItem()) ? false : true, this.f53453d, this, 32);
            if (objE != obj2) {
                objE = Unit.f87273a;
            }
            if (objE == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
