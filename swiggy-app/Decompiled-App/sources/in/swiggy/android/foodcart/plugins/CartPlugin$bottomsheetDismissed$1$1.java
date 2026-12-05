package in.swiggy.android.foodcart.plugins;

import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.foodcart.plugins.CartPlugin$bottomsheetDismissed$1$1", f = "CartPlugin.kt", l = {1154}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CartPlugin$bottomsheetDismissed$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51216a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f51217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f51218d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartPlugin$bottomsheetDismissed$1$1(f fVar, SwiggyLynxWebView swiggyLynxWebView, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f51217c = swiggyLynxWebView;
        this.f51218d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CartPlugin$bottomsheetDismissed$1$1(this.b, this.f51217c, this.f51218d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CartPlugin$bottomsheetDismissed$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b4 A[EDGE_INSN: B:36:0x00b4->B:37:0x00b5 BREAK  A[LOOP:0: B:25:0x005b->B:46:?]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.repositories.cart.data.a aVar;
        LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> linkedHashMap;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51216a;
        LinkedHashMap<String, MenuItemInCart> linkedHashMap2 = null;
        boolean z = true;
        if (i2 == 0) {
            l.b(obj);
            this.f51216a = 1;
            if (n.l(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        f fVar = this.b;
        LinkedHashMap linkedHashMap3 = fVar.L;
        String str = this.f51218d;
        str.getClass();
        if (fVar.J != null) {
            boolean zE = Intrinsics.e(fVar.M, "");
            SwiggyLynxWebView swiggyLynxWebView = this.f51217c;
            if (!zE) {
                in.swiggy.android.repositories.cart.impl.a aVar2 = fVar.N;
                if (aVar2 != null && (aVar = aVar2.f62754a) != null && (linkedHashMap = aVar.f62738a) != null) {
                    linkedHashMap2 = linkedHashMap.get(fVar.M);
                }
                if (linkedHashMap2 == null) {
                    z = false;
                    break;
                }
                Iterator<Map.Entry<String, MenuItemInCart>> it = linkedHashMap2.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Map.Entry<String, MenuItemInCart> next = it.next();
                    if (!linkedHashMap3.containsKey(next.getValue().i())) {
                        MenuItemInCart value = next.getValue();
                        value.getClass();
                        fVar.D(swiggyLynxWebView, str, value);
                        break;
                    }
                    Integer num = (Integer) linkedHashMap3.get(next.getValue().i());
                    int iP = next.getValue().p();
                    if (num == null || num.intValue() != iP) {
                        MenuItemInCart value2 = next.getValue();
                        value2.getClass();
                        fVar.D(swiggyLynxWebView, str, value2);
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            linkedHashMap3.clear();
            if (!z) {
                fVar.K(swiggyLynxWebView, str);
            }
        }
        return Unit.f87273a;
    }
}
