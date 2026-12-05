package in.swiggy.android.compose.screen.host;

import androidx.fragment.app.Fragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuBottomNudgeController$activateCartReject$1", f = "MenuBottomNudgeController.kt", l = {767}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuBottomNudgeController$activateCartReject$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34078a;
    public final /* synthetic */ z7 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Restaurant f34079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ye f34080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuBottomNudgeController$activateCartReject$1(z7 z7Var, Restaurant restaurant, ye yeVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z7Var;
        this.f34079c = restaurant;
        this.f34080d = yeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuBottomNudgeController$activateCartReject$1(this.b, this.f34079c, this.f34080d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuBottomNudgeController$activateCartReject$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34078a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f34078a = 1;
            if (kotlinx.coroutines.n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        z7 z7Var = this.b;
        if (z7Var.C) {
            String str = this.f34079c.mId;
            Restaurant restaurant = z7Var.p;
            if (Intrinsics.e(str, restaurant != null ? restaurant.mId : null)) {
                z7Var.f35975h.f43728a = true;
                z7Var.d().wipe();
                in.swiggy.android.dagger.l8 l8Var = z7Var.f35976i;
                Fragment fragmentFindFragmentByTag = l8Var.f39911c.getSupportFragmentManager().findFragmentByTag("MenuItemDetailsBottomSheetV4Fragment");
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = fragmentFindFragmentByTag instanceof MenuItemDetailsBottomSheetV4Fragment ? (MenuItemDetailsBottomSheetV4Fragment) fragmentFindFragmentByTag : null;
                if (menuItemDetailsBottomSheetV4Fragment != null) {
                    menuItemDetailsBottomSheetV4Fragment.dismissAllowingStateLoss();
                }
                l8Var.f39912d.s();
                kotlinx.coroutines.flow.q0 q0Var = z7Var.f35978k;
                ye yeVar = this.f34080d;
                String str2 = yeVar.f35948a;
                String str3 = yeVar.b;
                l9 l9Var = new l9(str2, (str3 == null || StringsKt.T(str3)) ? null : str3, z7Var.F, yeVar.f35950d, yeVar.f35951e);
                q0Var.getClass();
                q0Var.l(null, l9Var);
            }
        }
        return Unit.f87273a;
    }
}
