package in.swiggy.android.swiggylynx.plugin.dash;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.gms.ads.internal.client.b2;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.accounts.components.ui.header.s;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.feature.kycDownloader.KycDownloaderBottomSheetFragment;
import in.swiggy.android.instamart.repository.i;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.superV2.OpenSuperV2RequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.voicesearch.OpenVoiceSearchRequestPayload;
import in.swiggy.android.swiggylynx.plugin.dash.currentaddress.CurrentAddressPayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartGetLocalCartPayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartSessionInfoPayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartUpdateCartItemsPayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartUpdateLocalCartPayload;
import in.swiggy.android.swiggylynx.plugin.dash.kyc.KycInitPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.im.feature.model.GetIMCartResponse;
import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartCoupon;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface e extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final d Companion = d.f65178a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        SwiggyLynxWebView swiggyLynxWebView2;
        String str;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str2 = cVar.b;
        f fVar = cVar.f26938c;
        Companion.getClass();
        if (Intrinsics.e(dVar, d.b)) {
            fVar.getClass();
            g((AddNewAddressRequestPayload) fVar, str2, swiggyLynxWebView);
            return;
        }
        int i2 = 1;
        if (Intrinsics.e(dVar, d.f65181e)) {
            fVar.getClass();
            c cVar3 = (c) this;
            str2.getClass();
            cVar3.o = str2;
            cVar3.p = swiggyLynxWebView;
            cVar3.n = (KycInitPayload) fVar;
            if (cVar3.r.c().contains("kyc_helper_dfm")) {
                cVar3.G();
                return;
            }
            LogInstrumentation.d("KYC_DFM", "feature install requested");
            if (cVar3.f65167d != null) {
                a aVar = new a(cVar3, 0);
                a aVar2 = new a(cVar3, i2);
                FragmentActivity fragmentActivity = cVar3.b;
                fragmentActivity.getClass();
                Context applicationContext = fragmentActivity.getApplicationContext();
                CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
                if (commonAppApplication == null) {
                    return;
                }
                Optional optionalA = ((in.swiggy.android.commonapp.navigator.b) commonAppApplication.l().get()).a();
                Optional optional = optionalA.isPresent() ? optionalA : null;
                if (optional == null || ((in.swiggy.android.commonapp.navigator.f) optional.get()) == null) {
                    return;
                }
                String str3 = in.swiggy.android.commonapp.navigator.f.f31358e;
                KycDownloaderBottomSheetFragment kycDownloaderBottomSheetFragment = new KycDownloaderBottomSheetFragment();
                in.swiggy.android.dodineoutwidgets.di.a.M(kycDownloaderBottomSheetFragment, fragmentActivity.getSupportFragmentManager(), "KycDownloaderBottomSheetFragment", false);
                n.H(kycDownloaderBottomSheetFragment, "downlod_hyperverge", new s(8, aVar, aVar2));
                return;
            }
            return;
        }
        String str4 = "";
        if (Intrinsics.e(dVar, d.f65182f)) {
            c cVar4 = (c) this;
            fVar.getClass();
            str2.getClass();
            List listP = ((in.swiggy.android.repositories.saveablecontexts.f) cVar4.f65169f).p();
            listP.getClass();
            in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(cVar4.f65168e, listP, cVar4.f65175l);
            if (aVarM != null && (str = aVarM.f64733c) != null) {
                str4 = str;
            }
            swiggyLynxWebView.b(str2, 0, null, new CurrentAddressPayload(str4), CurrentAddressPayload.INSTANCE.serializer());
            return;
        }
        if (Intrinsics.e(dVar, d.f65183g)) {
            c cVar5 = (c) this;
            fVar.getClass();
            str2.getClass();
            if (cVar5.f65172i.f1976a) {
                kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(cVar5.b), null, null, new DashPlugin$processGetIMCart$1(cVar5, str2, fVar, swiggyLynxWebView, null), 3);
                return;
            }
            try {
                InstamartGetLocalCartPayload instamartGetLocalCartPayloadD = cVar5.f65176m.d();
                cVar5.E(str2, fVar, instamartGetLocalCartPayloadD);
                swiggyLynxWebView2 = swiggyLynxWebView;
                try {
                    swiggyLynxWebView2.b(str2, 0, null, instamartGetLocalCartPayloadD, InstamartGetLocalCartPayload.INSTANCE.serializer());
                } catch (Exception e2) {
                    e = e2;
                    w.l("DashPlugin", e);
                    c.F(swiggyLynxWebView2, str2, e);
                }
            } catch (Exception e3) {
                e = e3;
                swiggyLynxWebView2 = swiggyLynxWebView;
            }
        } else {
            if (Intrinsics.e(dVar, d.f65184h)) {
                fVar.getClass();
                InstamartUpdateLocalCartPayload instamartUpdateLocalCartPayload = (InstamartUpdateLocalCartPayload) fVar;
                c cVar6 = (c) this;
                str2.getClass();
                cVar6.f65166c.edit().putBoolean("IM_SHOULD_NOT_MAKE_API_CALL", true).apply();
                HashMap map = new HashMap();
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str2);
                map.put("request_payload", cVar6.q.d(InstamartUpdateLocalCartPayload.INSTANCE.serializer(), instamartUpdateLocalCartPayload));
                cVar6.f65170g.a("im_update_local_cart_nr_event", map);
                if (cVar6.f65172i.f1976a) {
                    kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(cVar6.b), null, null, new DashPlugin$processUpdateIMCart$1(cVar6, instamartUpdateLocalCartPayload, swiggyLynxWebView, str2, null), 3);
                    return;
                }
                ICartService iCartService = cVar6.f65171h;
                in.swiggy.android.repositories.cart.interfaces.cart.c instamartCart = iCartService.getInstamartCart();
                GetIMCartResponse getIMCartResponse = instamartUpdateLocalCartPayload.f65209a;
                GetIMCartData data = getIMCartResponse != null ? getIMCartResponse.getData() : null;
                in.swiggy.android.repositories.cart.impl.b bVar = (in.swiggy.android.repositories.cart.impl.b) instamartCart;
                bVar.getClass();
                if (data != null) {
                    bVar.f62767d = in.swiggy.android.nux.fragments.b.N(data);
                    InstamartCoupon coupon = data.getCoupon();
                    bVar.f62769f = coupon != null ? coupon.getCoupon() : null;
                    bVar.f62765a = in.swiggy.android.nux.fragments.b.K(data);
                    bVar.b(data);
                    bVar.a("setInstamartCartData");
                    bVar.c();
                    bVar.f62776m.onNext(Unit.f87273a);
                }
                iCartService.saveIMCart();
                com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.b(str2, 0, null, aVar3, aVar3.serializer());
                return;
            }
            if (Intrinsics.e(dVar, d.f65185i)) {
                fVar.getClass();
                InstamartUpdateCartItemsPayload instamartUpdateCartItemsPayload = (InstamartUpdateCartItemsPayload) fVar;
                c cVar7 = (c) this;
                str2.getClass();
                kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(cVar7.b), null, null, new DashPlugin$processUpdateIMCartItems$1(cVar7, instamartUpdateCartItemsPayload, swiggyLynxWebView, str2, null), 3);
                return;
            }
            if (Intrinsics.e(dVar, d.f65186j)) {
                c cVar8 = (c) this;
                ICartService iCartService2 = cVar8.f65171h;
                fVar.getClass();
                str2.getClass();
                try {
                    if (cVar8.f65172i.f1976a) {
                        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(cVar8.b), null, null, new DashPlugin$processClearIMCart$1(cVar8, swiggyLynxWebView, str2, null), 3);
                    } else {
                        in.swiggy.android.repositories.cart.impl.b bVar2 = (in.swiggy.android.repositories.cart.impl.b) iCartService2.getInstamartCart();
                        bVar2.d();
                        bVar2.f62768e = "";
                        iCartService2.saveIMCart();
                    }
                    HashMap map2 = new HashMap();
                    map2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str2);
                    map2.put("request_payload", cVar8.q.d(f.Companion.serializer(), fVar));
                    cVar8.f65170g.a("im_clear_local_cart_nr_event", map2);
                    com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                    try {
                        swiggyLynxWebView.b(str2, 0, null, aVar4, aVar4.serializer());
                    } catch (Exception e4) {
                        e = e4;
                        str2 = str2;
                        w.l("DashPlugin", e);
                        c.F(swiggyLynxWebView, str2, e);
                    }
                } catch (Exception e5) {
                    e = e5;
                }
            } else {
                if (!Intrinsics.e(dVar, d.f65187k)) {
                    if (Intrinsics.e(dVar, d.f65188l)) {
                        fVar.getClass();
                        t((OpenSuperV2RequestPayload) fVar, str2, swiggyLynxWebView);
                        return;
                    }
                    if (Intrinsics.e(dVar, d.f65189m)) {
                        fVar.getClass();
                        OpenVoiceSearchRequestPayload openVoiceSearchRequestPayload = (OpenVoiceSearchRequestPayload) fVar;
                        c cVar9 = (c) this;
                        str2.getClass();
                        cVar9.o = str2;
                        cVar9.p = swiggyLynxWebView;
                        in.swiggy.android.instamartcommons.fragments.b bVar3 = new in.swiggy.android.instamartcommons.fragments.b(7, swiggyLynxWebView, str2);
                        in.swiggy.android.navigation.a aVar5 = cVar9.f65167d;
                        if (aVar5 != null) {
                            String str5 = openVoiceSearchRequestPayload.f65127a;
                            FragmentActivity fragmentActivity2 = cVar9.b;
                            fragmentActivity2.getClass();
                            str5.getClass();
                            in.swiggy.android.permission.d dVar2 = cVar9.f65173j;
                            dVar2.getClass();
                            b2 b2Var = new b2((AppCompatActivity) fragmentActivity2, aVar5.f60184e, aVar5.f60185f, str5, aVar5.f60186g, ((in.swiggy.android.dependencyconfig.d) aVar5.f60192m).a(), (Function2) bVar3, (BusinessLine) null, (Function0) null, false, (j9) null, 3968);
                            com.airbnb.lottie.network.f fVar2 = new com.airbnb.lottie.network.f(fragmentActivity2, dVar2);
                            if (fVar2.z()) {
                                b2Var.d();
                                return;
                            }
                            SharedPreferences sharedPreferences = aVar5.f60186g;
                            sharedPreferences.getClass();
                            if (Boolean.valueOf(sharedPreferences.getBoolean("record_audio_permission_canbe_asked", true)).booleanValue()) {
                                b2Var.b(fVar2);
                                return;
                            } else {
                                b2Var.c(fVar2);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                fVar.getClass();
                InstamartSessionInfoPayload instamartSessionInfoPayload = (InstamartSessionInfoPayload) fVar;
                c cVar10 = (c) this;
                str2.getClass();
                try {
                    ((i) ((dagger.a) cVar10.f65172i.f1980f).get()).c(instamartSessionInfoPayload.f65205a);
                    com.swiggy.lynx.model.response.a aVar6 = com.swiggy.lynx.model.response.a.INSTANCE;
                    try {
                        swiggyLynxWebView.b(str2, 0, null, aVar6, aVar6.serializer());
                    } catch (Exception e6) {
                        e = e6;
                        str2 = str2;
                        w.l("DashPlugin", e);
                        c.F(swiggyLynxWebView, str2, e);
                    }
                } catch (Exception e7) {
                    e = e7;
                }
            }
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

    void g(AddNewAddressRequestPayload addNewAddressRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void t(OpenSuperV2RequestPayload openSuperV2RequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);
}
