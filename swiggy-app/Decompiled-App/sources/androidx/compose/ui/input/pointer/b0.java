package androidx.compose.ui.input.pointer;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import androidx.compose.runtime.h1;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.imCart.customisation.ui.GiftingIMVariantSelectionFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.navigation.c2;
import in.swiggy.android.mndutils.navigation.d2;
import in.swiggy.android.mndutils.navigation.f2;
import in.swiggy.android.mndutils.navigation.g2;
import in.swiggy.android.mndutils.navigation.i3;
import in.swiggy.android.mndutils.navigation.k3;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.mndutils.navigation.z3;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.q0;
import okhttp3.Call;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7509a;
    public Object b;

    public /* synthetic */ b0(Object obj, int i2) {
        this.f7509a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = true;
        switch (this.f7509a) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                x xVar = (x) this.b;
                if (xVar != null) {
                    xVar.f7594d = zBooleanValue;
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.g gVar = (in.swiggy.android.activityservices.impl.quickOverlayAnimation.g) this.b;
                String str = gVar.f29905d;
                QuickOverlayActivity quickOverlayActivity = gVar.f29903a;
                obj.getClass();
                u4 u4Var = (u4) obj;
                if (u4Var instanceof g2) {
                    g2 g2Var = (g2) u4Var;
                    IMProductWithAnalytics iMProductWithAnalytics = g2Var.f57282a;
                    ArrayList arrayList = g2Var.f57283c;
                    HashMap map = g2Var.f57284d;
                    if (quickOverlayActivity.getSupportFragmentManager().findFragmentByTag("InstamartVariantSelectionFragment") == null) {
                        int i2 = InstamartVariantSelectionFragment.c2;
                        Boolean bool = Boolean.FALSE;
                        dagger.a aVar = quickOverlayActivity.x;
                        if (aVar == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        Object obj2 = aVar.get();
                        obj2.getClass();
                        in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.accounts.utils.b.p(iMProductWithAnalytics, bool, str, ((in.swiggy.android.instamart.repository.k) obj2).f(StoreType.PRIMARY), arrayList, map), quickOverlayActivity.getSupportFragmentManager(), "InstamartVariantSelectionFragment", false);
                    }
                } else if (u4Var instanceof f2) {
                    f2 f2Var = (f2) u4Var;
                    IMProductWithAnalytics iMProductWithAnalytics2 = f2Var.f57267a;
                    String str2 = f2Var.b;
                    ArrayList arrayList2 = f2Var.f57269d;
                    HashMap map2 = f2Var.f57270e;
                    Bundle bundle = new Bundle();
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_ITEM", iMProductWithAnalytics2);
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, "product_id", iMProductWithAnalytics2.getItem().getProductId());
                    String parentProductId = iMProductWithAnalytics2.getItem().getParentProductId();
                    if (parentProductId == null) {
                        parentProductId = "";
                    }
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentProductId", parentProductId);
                    if (str2 == null) {
                        str2 = "";
                    }
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, "spinId", str2);
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, "screen_name", str);
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, "pageId", "variants");
                    if (arrayList2 != null) {
                        in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentData", arrayList2);
                    }
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentWidgetData", map2);
                    int i3 = MiniOverlayWrapperActivity.y;
                    in.swiggy.android.feature.home.bookinghud.f.J(quickOverlayActivity, bundle);
                } else if (u4Var instanceof z3) {
                    z3 z3Var = (z3) u4Var;
                    IMProductWithAnalytics iMProductWithAnalytics3 = z3Var.f57438a;
                    iMProductWithAnalytics3.getItem().getProductId();
                    ArrayList arrayList3 = z3Var.b;
                    HashMap map3 = z3Var.f57439c;
                    List<in.swiggy.android.mndutils.model.j> list = z3Var.f57440d;
                    for (in.swiggy.android.mndutils.model.j jVar : list) {
                        View view = jVar.b;
                        String str3 = jVar.f57218a;
                        WeakHashMap weakHashMap = x0.f10008a;
                        o0.n(view, str3);
                    }
                    int i4 = QuickOverlayActivity.L;
                    com.google.android.gms.measurement.internal.x.t(quickOverlayActivity, iMProductWithAnalytics3, iMProductWithAnalytics3.getItem().getProductId(), arrayList3, map3, list);
                } else if (u4Var instanceof c2) {
                    c2 c2Var = (c2) u4Var;
                    ProductCardWidgetDataModel productCardWidgetDataModel = c2Var.f57240a;
                    List<in.swiggy.android.mndutils.model.j> list2 = c2Var.b;
                    for (in.swiggy.android.mndutils.model.j jVar2 : list2) {
                        View view2 = jVar2.b;
                        String str4 = jVar2.f57218a;
                        WeakHashMap weakHashMap2 = x0.f10008a;
                        o0.n(view2, str4);
                    }
                    int i5 = QuickOverlayActivity.L;
                    com.google.android.gms.measurement.internal.x.q(quickOverlayActivity, productCardWidgetDataModel, productCardWidgetDataModel.getProductId(), list2);
                } else if (u4Var instanceof d2) {
                    IMProductWithAnalytics iMProductWithAnalytics4 = ((d2) u4Var).f57249a;
                    if (quickOverlayActivity.getSupportFragmentManager().findFragmentByTag("GiftingIMVariantSelectionFragment") == null) {
                        int i6 = GiftingIMVariantSelectionFragment.b2;
                        Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics4.getItem().getVariations());
                        GiftingIMVariantSelectionFragment giftingIMVariantSelectionFragmentB = in.swiggy.android.widget.list.expandable.cta.di.a.B(iMProductWithAnalytics4, str, variation != null ? variation.getStoreId() : null);
                        FragmentManager supportFragmentManager = quickOverlayActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        in.swiggy.android.dodineoutwidgets.di.a.O(giftingIMVariantSelectionFragmentB, supportFragmentManager, "GiftingIMVariantSelectionFragment");
                    }
                } else if (u4Var instanceof k3) {
                    k3 k3Var = (k3) u4Var;
                    IMProductWithAnalytics iMProductWithAnalytics5 = k3Var.f57314a;
                    ArrayList arrayList4 = k3Var.b;
                    HashMap map4 = k3Var.f57315c;
                    List list3 = k3Var.f57316d;
                    boolean z2 = k3Var.f57317e;
                    if (!quickOverlayActivity.isDestroyed() && !quickOverlayActivity.isFinishing()) {
                        int i7 = IMPdpActivity.C;
                        in.swiggy.android.commonapp.navigator.e.w(quickOverlayActivity, iMProductWithAnalytics5, iMProductWithAnalytics5.getItem().getProductId(), arrayList4, map4, list3, z2, null, 0);
                    }
                } else if (u4Var instanceof i3) {
                    i3 i3Var = (i3) u4Var;
                    in.swiggy.android.menupage.fragment.g.y(i3Var.f57300a, i3Var.b, quickOverlayActivity);
                }
                return Unit.f87273a;
            case 2:
                ((Animation) this.b).cancel();
                return Unit.f87273a;
            case 3:
                ((h1) this.b).setValue(Integer.valueOf(((Number) obj).intValue()));
                return Unit.f87273a;
            case 4:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                in.swiggy.android.discovery.pageviewmodels.c0 c0Var = (in.swiggy.android.discovery.pageviewmodels.c0) this.b;
                if (zBooleanValue2) {
                    c0Var.c4 = true;
                } else if (c0Var.o3) {
                    c0Var.d4 = true;
                } else {
                    c0Var.d4 = true;
                    c0Var.k5();
                }
                return Unit.f87273a;
            case 5:
                KeyEvent keyEvent = ((androidx.compose.ui.input.key.b) obj).f7476a;
                keyEvent.getClass();
                if (androidx.compose.ui.input.key.a.a(in.swiggy.android.feature.fingerprint.e.M(keyEvent), androidx.compose.ui.input.key.a.s)) {
                    ((Function0) this.b).invoke();
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 6:
                ((in.swiggy.android.feature.search.facets.f) this.b).N = null;
                return Unit.f87273a;
            case 7:
                ((in.swiggy.android.menupage.widgetviewmodel.r) this.b).f57081j = null;
                return Unit.f87273a;
            case 8:
                ((Ref$ObjectRef) this.b).f87429a = null;
                return Unit.f87273a;
            case 9:
                ((in.swiggy.android.swiggylynx.plugin.addressplugin.d) this.b).f64982l = null;
                return Unit.f87273a;
            case 10:
                ((q0) this.b).dispose();
                return Unit.f87273a;
            case 11:
                Throwable th = (Throwable) obj;
                if (th != null) {
                    CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException(th.getMessage());
                    }
                    ((kotlinx.coroutines.h1) this.b).y(cancellationException);
                }
                return Unit.f87273a;
            case 12:
                ((Call) this.b).cancel();
                return Unit.f87273a;
            default:
                ((com.google.common.util.concurrent.j) this.b).cancel(false);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b0() {
        this.f7509a = 0;
    }
}
