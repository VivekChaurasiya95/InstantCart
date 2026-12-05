package in.swiggy.android.feature.collection;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.compose.runtime.w2;
import androidx.fragment.app.FragmentManager;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.commonapp.databinding.r1;
import in.swiggy.android.commonsui.swipeslider.SwipeSliderView;
import in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48078a;
    public final /* synthetic */ CollectionFragment b;

    public /* synthetic */ n(CollectionFragment collectionFragment, int i2) {
        this.f48078a = i2;
        this.b = collectionFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.partialcart.z zVar;
        ViewStub viewStub;
        ViewStub viewStub2;
        int i2 = this.f48078a;
        Object bVar = null;
        CollectionFragment collectionFragment = this.b;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) obj;
                int i3 = CollectionFragment.w2;
                function0.getClass();
                CollectionFragment collectionFragment2 = this.b;
                View view = ((r1) collectionFragment2.t1()).C;
                view.getClass();
                View view2 = ((r1) collectionFragment2.t1()).D;
                FragmentManager childFragmentManager = collectionFragment2.getChildFragmentManager();
                childFragmentManager.getClass();
                in.swiggy.android.navigation.a aVar = collectionFragment2.Y1;
                if (aVar == null) {
                    Intrinsics.l("navigation");
                    throw null;
                }
                CollectionFragment$bindPartialWebCart$1$1 collectionFragment$bindPartialWebCart$1$1 = new CollectionFragment$bindPartialWebCart$1$1(0, collectionFragment2, CollectionFragment.class, "buildPartialCartBundle", "buildPartialCartBundle()Landroid/os/Bundle;", 0);
                in.swiggy.android.foodcart.overlay.a aVar2 = collectionFragment2.W1;
                if (aVar2 == null) {
                    Intrinsics.l("transparentCartOverlayState");
                    throw null;
                }
                ICartPageLifecycleObserver iCartPageLifecycleObserver = collectionFragment2.b2;
                if (iCartPageLifecycleObserver != null) {
                    return new in.swiggy.android.foodcart.partialcart.j(view, view2, childFragmentManager, aVar, collectionFragment$bindPartialWebCart$1$1, function0, false, aVar2, iCartPageLifecycleObserver, null, 576);
                }
                Intrinsics.l("cartPageLifecycleObserver");
                throw null;
            case 1:
                in.swiggy.android.partialcart.p pVar = (in.swiggy.android.partialcart.p) obj;
                if (pVar != null) {
                    int i4 = CollectionFragment.w2;
                    String string = pVar.f61698a;
                    if (string == null) {
                        string = collectionFragment.getString(in.swiggy.android.commonapp.m.aip_restaurant_closing_default_message);
                        string.getClass();
                    }
                    bVar = new in.swiggy.android.composer.feature.restaurantclosing.b(string, pVar.b);
                }
                ((w2) collectionFragment.r2).setValue(bVar);
                return Unit.f87273a;
            case 2:
                int i5 = CollectionFragment.w2;
                ((r1) collectionFragment.t1()).c0.requestFocus();
                ((r1) collectionFragment.t1()).c0.sendAccessibilityEvent(8);
                return Unit.f87273a;
            case 3:
                in.swiggy.android.feature.menuv2.viewmodel.h hVar = (in.swiggy.android.feature.menuv2.viewmodel.h) obj;
                int i6 = CollectionFragment.w2;
                hVar.getClass();
                if (hVar instanceof in.swiggy.android.feature.menuv2.viewmodel.h) {
                    CTA cta = hVar.f49596a;
                    if (hVar.a()) {
                        androidx.camera.core.c.u(((k0) collectionFragment.u1()).I(), cta.getType(), cta.getLink(), new n(collectionFragment, 5));
                    }
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b bVar2 = (in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b) obj;
                int i7 = CollectionFragment.w2;
                if (bVar2 == null) {
                    return Unit.f87273a;
                }
                ViewStub viewStub3 = (ViewStub) ((r1) collectionFragment.t1()).Y.f6552a;
                if (viewStub3 != null) {
                    viewStub3.inflate();
                }
                SwipeSliderView swipeSliderViewD1 = collectionFragment.D1();
                if (swipeSliderViewD1 == null) {
                    return Unit.f87273a;
                }
                swipeSliderViewD1.setAnalyticsDelegate(new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b(collectionFragment.C1(), false));
                int i8 = r.f48150a[bVar2.h().ordinal()];
                if (i8 == 1) {
                    swipeSliderViewD1.setDataModel(androidx.camera.core.c.H(bVar2, false));
                    swipeSliderViewD1.setOnSlideCompleteListener(new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(collectionFragment, bVar2));
                } else if (i8 == 2) {
                    q qVar = new q(0, bVar2, collectionFragment);
                    in.swiggy.android.commonsui.swipeslider.c cVarH = androidx.camera.core.c.H(bVar2, true);
                    swipeSliderViewD1.p = true;
                    swipeSliderViewD1.q = qVar;
                    swipeSliderViewD1.b(cVarH, false);
                    ((FrameLayout) swipeSliderViewD1.f32363a.f32434k).setOnClickListener(new com.google.android.exoplayer2.ui.b0(swipeSliderViewD1, 7));
                }
                swipeSliderViewD1.g();
                return Unit.f87273a;
            case 5:
                int i9 = CollectionFragment.w2;
                ((in.swiggy.android.listingkit.handlers.c) collectionFragment.u1()).x0((String) obj, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                return Unit.f87273a;
            case 6:
                in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.b bVar3 = (in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.b) obj;
                int i10 = CollectionFragment.w2;
                if (bVar3 != null) {
                    k0 k0Var = (k0) collectionFragment.u1();
                    in.swiggy.android.listingkit.actions.c cVar = bVar3.f50804a;
                    in.swiggy.android.widget.primaryfilters.internal.e eVar = bVar3.b;
                    String str = bVar3.f50806d;
                    String str2 = bVar3.f50807e;
                    k0Var.getClass();
                    cVar.getClass();
                    eVar.getClass();
                    str.getClass();
                    str2.getClass();
                    k0Var.R6().c(cVar, eVar, new in.swiggy.android.tejas.feature.restaurant.model.f(str, str2));
                }
                return Unit.f87273a;
            case 7:
                Boolean bool = (Boolean) obj;
                int i11 = CollectionFragment.w2;
                k0 k0Var2 = (k0) collectionFragment.u1();
                bool.getClass();
                k0Var2.J4(bool.booleanValue());
                if (!bool.booleanValue() && collectionFragment.f2) {
                    collectionFragment.f2 = false;
                    in.swiggy.android.partialcart.y yVar = collectionFragment.d2;
                    if (yVar != null && (zVar = yVar.f61724e) != null) {
                        zVar.m();
                    }
                }
                return Unit.f87273a;
            case 8:
                int i12 = CollectionFragment.w2;
                if (!((k0) collectionFragment.u1()).g1) {
                    ((k0) collectionFragment.u1()).O4().f();
                }
                return Unit.f87273a;
            case 9:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i13 = CollectionFragment.w2;
                in.swiggy.android.fragmentservices.impl.e eVar2 = collectionFragment.g1;
                if (eVar2 != null) {
                    eVar2.a(zBooleanValue);
                    return Unit.f87273a;
                }
                Intrinsics.l("locationComponentService");
                throw null;
            case 10:
                float fFloatValue = ((Float) obj).floatValue();
                int i14 = CollectionFragment.w2;
                in.swiggy.android.floatingcta.kit.b bVarA6 = ((k0) collectionFragment.u1()).A6();
                if (bVarA6 != null) {
                    bVarA6.b(fFloatValue);
                }
                return Unit.f87273a;
            case 11:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                int i15 = CollectionFragment.w2;
                ((k0) collectionFragment.u1()).O4().f41761a.f41726k.invoke(num);
                ((k0) collectionFragment.u1()).N4().f41726k.invoke(num);
                ((k0) collectionFragment.u1()).E7(iIntValue);
                return Unit.f87273a;
            case 12:
                int iIntValue2 = ((Integer) obj).intValue();
                int i16 = CollectionFragment.w2;
                ((r1) collectionFragment.t1()).m2.setBackgroundColor(iIntValue2);
                return Unit.f87273a;
            case 13:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i17 = CollectionFragment.w2;
                androidx.compose.runtime.internal.b bVar4 = ((r1) collectionFragment.t1()).V.w;
                bVar4.getClass();
                try {
                    if (bVar4.m()) {
                        bVar = (View) bVar4.f6553c;
                    } else if (zBooleanValue2 && (viewStub = (ViewStub) bVar4.f6552a) != null) {
                        bVar = viewStub.inflate();
                    }
                    break;
                } catch (Exception unused) {
                }
                if (zBooleanValue2 && bVar != null) {
                    collectionFragment.E1();
                }
                return bVar;
            case 14:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                int i18 = CollectionFragment.w2;
                androidx.compose.runtime.internal.b bVar5 = ((r1) collectionFragment.t1()).V.y;
                bVar5.getClass();
                try {
                    if (bVar5.m()) {
                        bVar = (View) bVar5.f6553c;
                    } else if (zBooleanValue3 && (viewStub2 = (ViewStub) bVar5.f6552a) != null) {
                        bVar = viewStub2.inflate();
                    }
                    break;
                } catch (Exception unused2) {
                }
                return bVar;
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                ((k0) collectionFragment.u1()).I7.invoke(bool2);
                return Unit.f87273a;
        }
    }
}
