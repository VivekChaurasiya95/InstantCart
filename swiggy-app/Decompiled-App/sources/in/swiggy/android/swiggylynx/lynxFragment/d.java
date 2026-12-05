package in.swiggy.android.swiggylynx.lynxFragment;

import android.content.Intent;
import android.content.SharedPreferences;
import android.provider.ContactsContract;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commonapp.databinding.a2;
import in.swiggy.android.dependencyconfig.g;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.feature.collection.s0;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.swiggylynx.plugin.statusbar.StatusBarColorChangePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.bottombar.WebBottomBarPresentPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getSwiggyHeaders.GetSwiggyHeaderResponsePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.toggleBottomBarViewParams.ToggleBottomBarViewRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.toggleTabViewParams.ToggleTabViewRequestPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.utils.s;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends i {
    public final LynxFragment v0;
    public final in.swiggy.android.swiggylynx.ui.fragment.di.a w0;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(LynxFragment lynxFragment, LynxFragment lynxFragment2, io.reactivex.disposables.a aVar, String str, String str2, SwiggyLynxWebView swiggyLynxWebView, in.swiggy.android.swiggylynx.ui.fragment.utils.a aVar2, in.swiggy.android.swiggylynx.ui.fragment.di.a aVar3, String str3, String str4, String str5, g gVar, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, com.google.net.cronet.okhttptransport.b bVar3, in.swiggy.android.commons.utils.a aVar4, String str6, LifecycleCoroutineScope lifecycleCoroutineScope, in.swiggy.android.feature.ozone.a aVar5, Map map, String str7, s sVar, in.swiggy.android.permission.d dVar, in.swiggy.android.permission.d dVar2, in.swiggy.android.permission.d dVar3, in.swiggy.android.permission.d dVar4, c0 c0Var, in.swiggy.android.commons.remoteConfig.a aVar6, in.swiggy.android.repositories.address.a aVar7, in.swiggy.android.dataencryption.userdetails.g gVar2, in.swiggy.android.swiggylocation.base.a aVar8, k kVar) {
        aVar.getClass();
        str.getClass();
        str2.getClass();
        bVar3.getClass();
        lifecycleCoroutineScope.getClass();
        map.getClass();
        sVar.getClass();
        dVar2.getClass();
        dVar3.getClass();
        dVar4.getClass();
        gVar2.getClass();
        FragmentActivity fragmentActivityRequireActivity = lynxFragment.requireActivity();
        fragmentActivityRequireActivity.getClass();
        SharedPreferences sharedPreferences = aVar3.f65953e;
        IFoodCartMetadataService iFoodCartMetadataService = aVar3.f65957i;
        in.swiggy.android.commons.utils.contextservice.c cVar = aVar3.f65954f;
        in.swiggy.koordinates.compass.core.b bVar4 = aVar3.f65951c;
        in.swiggy.android.analytics.impl.a aVar9 = aVar3.f65952d;
        in.swiggy.android.navigation.a aVar10 = aVar3.f65956h;
        in.swiggy.android.repositories.saveablecontexts.g gVar3 = aVar3.f65958j;
        super((AppCompatActivity) fragmentActivityRequireActivity, aVar3.f65959k, swiggyLynxWebView, aVar3.b, bVar4, aVar9, lynxFragment.requireActivity().getClass(), sharedPreferences, cVar, aVar10, lynxFragment2, aVar2, null, iFoodCartMetadataService, str2, null, str, aVar, gVar3, str4, str3, str5, gVar, bVar, bVar2, bVar3, null, str6, null, aVar4, lifecycleCoroutineScope, aVar5, aVar3.o, null, null, map, null, str7, null, false, false, "", null, (dagger.a) aVar3.p.f1980f, sVar, dVar, dVar2, dVar3, c0Var, aVar6, aVar3.r, dVar4, aVar7, null, gVar2, aVar8, null, kVar, aVar3.w, aVar3.x, null, null, null, 671088640, -499120088);
        this.v0 = lynxFragment;
        this.w0 = aVar3;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i, in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.b
    public final void A(f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        StatusBarColorChangePayload statusBarColorChangePayload;
        String str2;
        String str3;
        fVar.getClass();
        str.getClass();
        LynxFragment lynxFragment = this.v0;
        if (lynxFragment.isResumed() && lynxFragment.isVisible()) {
            if (lynxFragment.N1()) {
                super.A(fVar, str, swiggyLynxWebView);
            } else {
                statusBarColorChangePayload = fVar instanceof StatusBarColorChangePayload ? (StatusBarColorChangePayload) fVar : null;
                if (statusBarColorChangePayload != null && (str3 = statusBarColorChangePayload.b) != null) {
                    String str4 = statusBarColorChangePayload.f65694c;
                    lynxFragment.I1().l4(str3, str4);
                    if (!lynxFragment.N1()) {
                        in.swiggy.android.widget.grid.rxcards.view.di.b.w0(lynxFragment, str3, str4);
                    }
                }
            }
        } else if (lynxFragment.isVisible()) {
            statusBarColorChangePayload = fVar instanceof StatusBarColorChangePayload ? (StatusBarColorChangePayload) fVar : null;
            if (statusBarColorChangePayload != null && (str2 = statusBarColorChangePayload.b) != null) {
                String str5 = statusBarColorChangePayload.f65694c;
                lynxFragment.I1().l4(str2, str5);
                if (!lynxFragment.N1()) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.w0(lynxFragment, str2, str5);
                }
            }
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i, in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.b
    public final void B(ToggleTabViewRequestPayload toggleTabViewRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        Boolean bool = toggleTabViewRequestPayload.f65870a;
        str.getClass();
        LynxFragment lynxFragment = this.v0;
        if (lynxFragment.isVisible() && lynxFragment.isResumed() && !lynxFragment.N1()) {
            lynxFragment.I1().a4().l(!(bool != null ? bool.booleanValue() : true));
            if (this.w0.f65956h != null) {
                boolean zE = Intrinsics.e(bool, Boolean.TRUE);
                LifecycleOwner parentFragment = lynxFragment.getParentFragment();
                in.swiggy.android.discovery.interfaces.a aVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.a ? (in.swiggy.android.discovery.interfaces.a) parentFragment : null;
                if (aVar != null) {
                    CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) aVar;
                    collectionViewPagerFragment.T1 = !zE;
                    if (zE) {
                        ObservableInt observableIntB1 = collectionViewPagerFragment.B1();
                        if (observableIntB1 != null) {
                            observableIntB1.f(((s0) collectionViewPagerFragment.u1()).R3());
                        }
                    } else {
                        ObservableInt observableIntB2 = collectionViewPagerFragment.B1();
                        if (observableIntB2 != null) {
                            observableIntB2.f(0);
                        }
                    }
                    ((a2) collectionViewPagerFragment.t1()).w.e(zE, false, true);
                }
            }
            View view = lynxFragment.u1().E;
            view.getClass();
            view.setVisibility(8);
        }
        super.B(toggleTabViewRequestPayload, str, swiggyLynxWebView);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i
    public final GetSwiggyHeaderResponsePayload F() {
        GetSwiggyHeaderResponsePayload getSwiggyHeaderResponsePayloadF = super.F();
        LynxFragment lynxFragment = this.v0;
        return GetSwiggyHeaderResponsePayload.a(getSwiggyHeaderResponsePayloadF, null, String.valueOf(lynxFragment.I1().w), null, String.valueOf(lynxFragment.R1()), null, null, null, null, null, -524289, 2147483631);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i, in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.b
    public final void h(f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        fVar.getClass();
        str.getClass();
        this.p0 = str;
        this.q0 = swiggyLynxWebView;
        this.v0.startActivityForResult(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI), 5);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i, com.swiggy.lynx.plugin.core.f
    public final void i(com.swiggy.lynx.plugin.core.webnavigate.c cVar, String str, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        str.getClass();
        cVar2.getClass();
        LynxFragment lynxFragment = this.v0;
        if (lynxFragment.X != null) {
            lynxFragment.y1().f65981c = true;
        }
        super.i(cVar, str, swiggyLynxWebView, cVar2);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i, in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.b
    public final void q(WebBottomBarPresentPayload webBottomBarPresentPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        str.getClass();
        LynxFragment lynxFragment = this.v0;
        if (lynxFragment.isVisible() && !lynxFragment.N1()) {
            lynxFragment.I1().a4().l(!webBottomBarPresentPayload.f65721a);
            if (this.w0.f65956h != null) {
                FragmentActivity fragmentActivityRequireActivity = lynxFragment.requireActivity();
                fragmentActivityRequireActivity.getClass();
                HomeActivity homeActivity = fragmentActivityRequireActivity instanceof HomeActivity ? (HomeActivity) fragmentActivityRequireActivity : null;
                if (homeActivity != null) {
                    homeActivity.W0();
                }
            }
        }
        super.q(webBottomBarPresentPayload, str, swiggyLynxWebView);
    }

    @Override // com.swiggy.lynx.plugin.core.c, com.swiggy.lynx.plugin.core.f
    public final void v(f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        FragmentActivity activity;
        in.swiggy.android.navigation.a aVar;
        fVar.getClass();
        str.getClass();
        com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar2, aVar2.serializer());
        LynxFragment lynxFragment = this.v0;
        if (!lynxFragment.isVisible() || (activity = lynxFragment.getActivity()) == null || (aVar = this.w0.f65956h) == null) {
            return;
        }
        aVar.i(activity);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i, in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.b
    public final void w(ToggleBottomBarViewRequestPayload toggleBottomBarViewRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        Boolean bool = toggleBottomBarViewRequestPayload.f65869a;
        str.getClass();
        LynxFragment lynxFragment = this.v0;
        if (lynxFragment.isVisible() && lynxFragment.isResumed() && !lynxFragment.N1()) {
            lynxFragment.I1().a4().l(!(bool != null ? bool.booleanValue() : true));
            if (this.w0.f65956h != null) {
                FragmentActivity fragmentActivityRequireActivity = lynxFragment.requireActivity();
                fragmentActivityRequireActivity.getClass();
                boolean zE = Intrinsics.e(bool, Boolean.TRUE);
                HomeActivity homeActivity = fragmentActivityRequireActivity instanceof HomeActivity ? (HomeActivity) fragmentActivityRequireActivity : null;
                if (homeActivity != null) {
                    homeActivity.L1(zE, true);
                }
            }
        }
        super.w(toggleBottomBarViewRequestPayload, str, swiggyLynxWebView);
    }
}
