package in.swiggy.android.menupage.viewmodel;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$onCartChanged$3", f = "MenuFragmentViewModel.kt", l = {3470}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFragmentViewModel$onCartChanged$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56862a;
    public final /* synthetic */ s b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFragmentViewModel$onCartChanged$3(s sVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFragmentViewModel$onCartChanged$3(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFragmentViewModel$onCartChanged$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zEquals;
        in.swiggy.android.menupage.lpg.d dVarE;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarC;
        in.swiggy.android.menupage.usecase.b bVarB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56862a;
        boolean z = true;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f56862a = 1;
            if (kotlinx.coroutines.n.l(320L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        s sVar = this.b;
        in.swiggy.android.menupage.usecase.d dVar = sVar.R;
        String str = sVar.l4;
        String itemId = sVar.f5().getItemId();
        in.swiggy.android.menupage.usecase.e eVar = (in.swiggy.android.menupage.usecase.e) sVar.W2.getF87262a();
        dVar.getClass();
        eVar.getClass();
        IFeatureFlags iFeatureFlags = dVar.f56705a;
        in.swiggy.android.commons.utils.a aVar = dVar.f56707d;
        iFeatureFlags.getClass();
        aVar.getClass();
        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
            String value = iFeatureFlags.getValue("lpg_app");
            if (value == null) {
                value = "old";
            }
            zEquals = value.equals("new");
        } else {
            zEquals = false;
        }
        if (zEquals && (dVarE = dVar.e()) != null) {
            dVar.f56708e.t(dVarE);
            if (dVar.d(dVarE)) {
                dVar.f56709f.getClass();
                if (!in.swiggy.android.menupage.lpg.a.a(str) && ((itemId == null || StringsKt.T(itemId)) && (aVarC = dVar.c(str)) != null && Intrinsics.e(aVarC.g0(), str) && aVarC.S() == 1 && ((MenuItemInCart) CollectionsKt.firstOrNull(aVarC.B())) != null && (bVarB = dVar.b(dVarE)) != null)) {
                    dVar.a(bVarB, eVar);
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            s.q4(sVar);
        }
        return Unit.f87273a;
    }
}
