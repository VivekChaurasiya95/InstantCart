package in.swiggy.android.swiggylynx.plugin.dinersCart;

import android.content.Intent;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DigitalMenuPinSyncPayLoad;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.MenuConfigPayLoad;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.RefreshMenuPayLoad;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface f extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final e Companion = e.f65277a;

    /* JADX WARN: Code duplicated, block: B:62:0x0128  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        boolean zE;
        String message;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str = cVar.b;
        com.swiggy.lynx.model.request.f fVar = cVar.f26938c;
        Companion.getClass();
        if (Intrinsics.e(dVar, e.b)) {
            DinersCartPayLoad dinersCartPayLoad = fVar instanceof DinersCartPayLoad ? (DinersCartPayLoad) fVar : null;
            d dVar2 = (d) this;
            str.getClass();
            dVar2.D(str, dinersCartPayLoad, "dineout_get_local_cart");
            n.w(LifecycleOwnerKt.getLifecycleScope(dVar2.b), null, null, new DinersCartPlugin$processGetLocalCartInfo$1(dVar2, dinersCartPayLoad != null ? dinersCartPayLoad.getFlowType() : null, swiggyLynxWebView, str, dinersCartPayLoad != null ? dinersCartPayLoad.getUseV2Structure() : null, dinersCartPayLoad, null), 3);
            return;
        }
        SwiggyLynxWebView swiggyLynxWebView2 = swiggyLynxWebView;
        if (Intrinsics.e(dVar, e.f65278c)) {
            DinersCartPayLoad dinersCartPayLoad2 = fVar instanceof DinersCartPayLoad ? (DinersCartPayLoad) fVar : null;
            d dVar3 = (d) this;
            str.getClass();
            dVar3.D(str, dinersCartPayLoad2, "dineout_clear_local_cart");
            n.w(LifecycleOwnerKt.getLifecycleScope(dVar3.b), null, null, new DinersCartPlugin$processClearLocalCartInfo$1(dVar3, dinersCartPayLoad2, swiggyLynxWebView2, str, null), 3);
            return;
        }
        if (Intrinsics.e(dVar, e.f65279d)) {
            DinersCartPayLoad dinersCartPayLoad3 = fVar instanceof DinersCartPayLoad ? (DinersCartPayLoad) fVar : null;
            d dVar4 = (d) this;
            str.getClass();
            dVar4.D(str, dinersCartPayLoad3, "dineout_update_local_cart");
            n.w(LifecycleOwnerKt.getLifecycleScope(dVar4.b), null, null, new DinersCartPlugin$processUpdateLocalCartInfo$1(dVar4, dinersCartPayLoad3, swiggyLynxWebView2, str, null), 3);
            return;
        }
        if (Intrinsics.e(dVar, e.f65280e)) {
            MenuConfigPayLoad menuConfigPayLoad = fVar instanceof MenuConfigPayLoad ? (MenuConfigPayLoad) fVar : null;
            d dVar5 = (d) this;
            str.getClass();
            dVar5.D(str, menuConfigPayLoad, "get_digital_menu_config");
            n.w(LifecycleOwnerKt.getLifecycleScope(dVar5.b), null, null, new DinersCartPlugin$processGetMenuConfig$1(dVar5, swiggyLynxWebView2, str, menuConfigPayLoad, null), 3);
            return;
        }
        if (!Intrinsics.e(dVar, e.f65281f)) {
            if (Intrinsics.e(dVar, e.f65282g)) {
                com.swiggy.lynx.model.request.f fVar2 = fVar instanceof DigitalMenuPinSyncPayLoad ? (DigitalMenuPinSyncPayLoad) fVar : null;
                d dVar6 = (d) this;
                str.getClass();
                dVar6.D(str, fVar2, "digital_menu_pin_data_sync");
                if (fVar2 == null) {
                    dVar6.E(str, swiggyLynxWebView2, null, "digital_menu_pin_data_sync", "TRANSFORMATION_FAILED", "Digital menu PIN sync payload is null");
                    return;
                }
                a aVar = dVar6.f65262i;
                aVar.getClass();
                aVar.f65253a.g(fVar2);
                com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView2.b(str, 0, null, aVar2, aVar2.serializer());
                return;
            }
            return;
        }
        RefreshMenuPayLoad refreshMenuPayLoad = fVar instanceof RefreshMenuPayLoad ? (RefreshMenuPayLoad) fVar : null;
        d dVar7 = (d) this;
        str.getClass();
        dVar7.D(str, refreshMenuPayLoad, "dm_refresh_menu");
        if (refreshMenuPayLoad != null) {
            try {
                zE = Intrinsics.e(refreshMenuPayLoad.getRefresh(), Boolean.TRUE);
            } catch (Exception e2) {
                e = e2;
                message = e.getMessage();
                if (message == null) {
                    message = "Unknown storage fetch error";
                }
                dVar7.E(str, swiggyLynxWebView2, refreshMenuPayLoad, "dm_refresh_menu", "DM_REFRESH_MENU_FAILED", message);
            }
        } else {
            zE = false;
        }
        if (zE) {
            dVar7.f65261h.f65254a.a(Unit.f87273a);
        }
        com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
        try {
            swiggyLynxWebView2.b(str, 0, null, aVar3, aVar3.serializer());
        } catch (Exception e3) {
            e = e3;
            swiggyLynxWebView2 = swiggyLynxWebView2;
            message = e.getMessage();
            if (message == null) {
                message = "Unknown storage fetch error";
            }
            dVar7.E(str, swiggyLynxWebView2, refreshMenuPayLoad, "dm_refresh_menu", "DM_REFRESH_MENU_FAILED", message);
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    default void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    default void c() {
    }

    @Override // com.swiggy.lynx.plugin.a
    default boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        return false;
    }

    @Override // com.swiggy.lynx.plugin.a
    default void onActivityResult(int i2, int i3, Intent intent) {
    }
}
