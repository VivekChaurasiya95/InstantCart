package in.swiggy.android.swiggylynx.plugin.cart;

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
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.cart.CartPluginV2$bottomsheetDismissed$1$1", f = "CartPluginV2.kt", l = {1262}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CartPluginV2$bottomsheetDismissed$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64991a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f64992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f64993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MenuItemInCart f64994e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartPluginV2$bottomsheetDismissed$1$1(e eVar, SwiggyLynxWebView swiggyLynxWebView, String str, MenuItemInCart menuItemInCart, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f64992c = swiggyLynxWebView;
        this.f64993d = str;
        this.f64994e = menuItemInCart;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CartPluginV2$bottomsheetDismissed$1$1(this.b, this.f64992c, this.f64993d, this.f64994e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CartPluginV2$bottomsheetDismissed$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ce A[EDGE_INSN: B:36:0x00ce->B:37:0x00cf BREAK  A[LOOP:0: B:25:0x005b->B:46:?]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.repositories.cart.data.a aVar;
        LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> linkedHashMap;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64991a;
        LinkedHashMap<String, MenuItemInCart> linkedHashMap2 = null;
        boolean z = true;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f64991a = 1;
            if (n.l(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        e eVar = this.b;
        LinkedHashMap linkedHashMap3 = eVar.J;
        String str = this.f64993d;
        str.getClass();
        if (eVar.H != null) {
            boolean zE = Intrinsics.e(eVar.K, "");
            SwiggyLynxWebView swiggyLynxWebView = this.f64992c;
            if (!zE) {
                in.swiggy.android.repositories.cart.impl.a aVar2 = eVar.L;
                if (aVar2 != null && (aVar = aVar2.f62754a) != null && (linkedHashMap = aVar.f62738a) != null) {
                    linkedHashMap2 = linkedHashMap.get(eVar.K);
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
                    boolean zContainsKey = linkedHashMap3.containsKey(next.getValue().i());
                    MenuItemInCart menuItemInCart = this.f64994e;
                    if (!zContainsKey) {
                        MenuItemInCart value = next.getValue();
                        value.getClass();
                        eVar.P(menuItemInCart, value);
                        MenuItemInCart value2 = next.getValue();
                        value2.getClass();
                        eVar.E(swiggyLynxWebView, str, value2);
                        break;
                    }
                    Integer num = (Integer) linkedHashMap3.get(next.getValue().i());
                    int iP = next.getValue().p();
                    if (num == null || num.intValue() != iP) {
                        MenuItemInCart value3 = next.getValue();
                        value3.getClass();
                        eVar.P(menuItemInCart, value3);
                        MenuItemInCart value4 = next.getValue();
                        value4.getClass();
                        eVar.E(swiggyLynxWebView, str, value4);
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            linkedHashMap3.clear();
            if (!z) {
                eVar.M(swiggyLynxWebView, str);
            }
        }
        return Unit.f87273a;
    }
}
