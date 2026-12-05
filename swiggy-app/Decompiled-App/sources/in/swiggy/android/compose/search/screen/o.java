package in.swiggy.android.compose.search.screen;

import androidx.compose.runtime.y2;
import in.swiggy.android.compose.search.result.filters.i0;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.UpdateLocalCartRequestPayload;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37375a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f37378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f37379f;

    public /* synthetic */ o(Object obj, Object obj2, Object obj3, boolean z, Object obj4, int i2) {
        this.f37375a = i2;
        this.f37376c = obj;
        this.f37377d = obj2;
        this.f37378e = obj3;
        this.b = z;
        this.f37379f = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x014a  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        boolean zM;
        boolean zO;
        int i2 = this.f37375a;
        Object obj = this.f37379f;
        boolean z2 = this.b;
        Object obj2 = this.f37378e;
        Object obj3 = this.f37377d;
        Object obj4 = this.f37376c;
        switch (i2) {
            case 0:
                f fVar = (f) obj3;
                in.swiggy.android.compose.search.result.f0 f0Var = (in.swiggy.android.compose.search.result.f0) obj2;
                i0 i0Var = (i0) obj;
                if (((Boolean) ((y2) obj4).getValue()).booleanValue() && ((Number) fVar.f37319c.d()).floatValue() > -1.0f && z2) {
                    if ((f0Var != null ? f0Var.f36601l : null) != i0Var) {
                        if ((f0Var != null ? f0Var.f36602m : null) != i0Var) {
                            z = false;
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                in.swiggy.android.foodcart.plugins.f fVar2 = (in.swiggy.android.foodcart.plugins.f) obj4;
                UpdateLocalCartRequestPayload updateLocalCartRequestPayload = (UpdateLocalCartRequestPayload) obj3;
                String str = (String) obj2;
                in.swiggy.android.swiggylynx.plugin.cart.k kVar = (in.swiggy.android.swiggylynx.plugin.cart.k) obj;
                in.swiggy.android.menupage.utils.cart.k kVar2 = (in.swiggy.android.menupage.utils.cart.k) fVar2.z;
                if (kVar2.a(fVar2.D)) {
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    kVar2.f56776k.incrementAndGet();
                    try {
                        ref$BooleanRef.f87424a = fVar2.M(updateLocalCartRequestPayload, str, z2, kVar);
                        kVar2.l();
                        zM = ref$BooleanRef.f87424a;
                    } catch (Throwable th) {
                        kVar2.l();
                        throw th;
                    }
                } else {
                    zM = fVar2.M(updateLocalCartRequestPayload, str, z2, kVar);
                }
                return Boolean.valueOf(zM);
            case 2:
                in.swiggy.android.foodcart.plugins.f fVar3 = (in.swiggy.android.foodcart.plugins.f) obj4;
                in.swiggy.android.swiggylynx.plugin.cart.l lVar = (in.swiggy.android.swiggylynx.plugin.cart.l) obj;
                in.swiggy.android.swiggylynx.plugin.cart.l lVarW = in.swiggy.android.instamart_widgets.di.a.w(fVar3.B, (String) obj3, z2, fVar3.F((UpdateLocalCartRequestPayload) obj2));
                lVar.getClass();
                return new in.swiggy.android.swiggylynx.plugin.cart.l(lVar.f65086a, lVar.b, lVarW.f65087c, lVarW.f65088d);
            case 3:
                in.swiggy.android.swiggylynx.plugin.cart.e eVar = (in.swiggy.android.swiggylynx.plugin.cart.e) obj4;
                UpdateLocalCartRequestPayload updateLocalCartRequestPayload2 = (UpdateLocalCartRequestPayload) obj3;
                String str2 = (String) obj2;
                in.swiggy.android.swiggylynx.plugin.cart.k kVar3 = (in.swiggy.android.swiggylynx.plugin.cart.k) obj;
                in.swiggy.android.menupage.utils.cart.k kVar4 = (in.swiggy.android.menupage.utils.cart.k) eVar.y;
                if (kVar4.a(eVar.C)) {
                    Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                    kVar4.f56776k.incrementAndGet();
                    try {
                        ref$BooleanRef2.f87424a = eVar.O(updateLocalCartRequestPayload2, str2, z2, kVar3);
                        kVar4.l();
                        zO = ref$BooleanRef2.f87424a;
                    } catch (Throwable th2) {
                        kVar4.l();
                        throw th2;
                    }
                } else {
                    zO = eVar.O(updateLocalCartRequestPayload2, str2, z2, kVar3);
                }
                return Boolean.valueOf(zO);
            case 4:
                in.swiggy.android.swiggylynx.plugin.cart.e eVar2 = (in.swiggy.android.swiggylynx.plugin.cart.e) obj4;
                in.swiggy.android.swiggylynx.plugin.cart.l lVar2 = (in.swiggy.android.swiggylynx.plugin.cart.l) obj;
                in.swiggy.android.swiggylynx.plugin.cart.l lVarW2 = in.swiggy.android.instamart_widgets.di.a.w(eVar2.A, (String) obj3, z2, eVar2.G((UpdateLocalCartRequestPayload) obj2));
                lVar2.getClass();
                return new in.swiggy.android.swiggylynx.plugin.cart.l(lVar2.f65086a, lVar2.b, lVarW2.f65087c, lVarW2.f65088d);
            default:
                in.swiggy.android.mvvm.services.k kVar5 = (in.swiggy.android.mvvm.services.k) obj4;
                Integer num = (Integer) obj3;
                in.swiggy.android.widgetitem.dishfirst.p pVar = (in.swiggy.android.widgetitem.dishfirst.p) obj2;
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj;
                int iN = kVar5.n(in.swiggy.android.widgetitem.dishfirst.w.small_dish_item_card_height_without_image);
                int iN2 = kVar5.n(in.swiggy.android.widgetitem.dishfirst.w.small_dish_item_card_height);
                int iN3 = kVar5.n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
                int iN4 = kVar5.n(in.swiggy.android.widgetitem.dishfirst.w.small_dish_item_card_rx_info_height);
                int iN5 = kVar5.n(in.swiggy.android.commonsui.ui.g.dimen_31dp);
                if (num != null) {
                    iN2 = num.intValue() + iN;
                }
                if (pVar.P) {
                    iN2 -= kVar5.n(in.swiggy.android.commonsui.ui.g.dimen_17dp);
                }
                if (!z2) {
                    iN2 -= iN3;
                }
                return Integer.valueOf((aVar.getHideRestaurantDetails() ? iN2 - iN4 : iN2 + iN4) + iN5);
        }
    }

    public /* synthetic */ o(Object obj, Object obj2, boolean z, Object obj3, Object obj4, int i2) {
        this.f37375a = i2;
        this.f37376c = obj;
        this.f37377d = obj2;
        this.b = z;
        this.f37378e = obj3;
        this.f37379f = obj4;
    }
}
