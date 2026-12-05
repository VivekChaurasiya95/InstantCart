package in.swiggy.android.nux.login;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.w2;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.r;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
import defpackage.b0;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nux.loginsignup.e0;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment;
import in.swiggy.android.nux.loginsignup.ui.otp.OtpFragmentV3;
import in.swiggy.android.permission.i;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.reels.model.j;
import in.swiggy.android.reels.model.l;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.repositories.cart.services.MroParentCartMetadata;
import in.swiggy.android.repositories.cart.services.MroRetainedState;
import in.swiggy.android.repositories.cart.services.MroScopeMetadata;
import in.swiggy.android.searchcommons.tabs.n;
import in.swiggy.android.searchlanding.recents.RecentsHeaderViewModel$HeaderType;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.swiggylynx.utils.s;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60608a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(in.swiggy.android.searchresults.aisearchloader.g gVar, Lazy lazy) {
        this.f60608a = 21;
        this.b = lazy;
    }

    /* JADX WARN: Code duplicated, block: B:423:0x0902  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Integer statusCode;
        int iN;
        int iN2;
        in.swiggy.android.listingkit.handlers.a aVar;
        t tVar;
        AppCompatActivity appCompatActivity;
        int i2 = this.f60608a;
        iN = 0;
        iN = 0;
        iN = 0;
        iN = 0;
        int iN3 = 0;
        int i3 = 1;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                in.swiggy.android.base.services.uicomponent.a aVar2 = ((f) obj2).I.f60999l;
                try {
                    Context context = aVar2.getF30397e();
                    context.getClass();
                    aVar2.startActivity(in.swiggy.android.dodineoutwidgets.di.a.o(context, str));
                    break;
                } catch (Exception e2) {
                    w.l("LoginSignupServices", e2);
                }
                return Unit.f87273a;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                ((in.swiggy.android.repositories.saveablecontexts.f) ((h) obj2).d4()).b0(arrayList);
                return Unit.f87273a;
            case 2:
                e0 e0Var = (e0) obj2;
                List list = (List) obj;
                list.getClass();
                if (!list.isEmpty()) {
                    HashMap map = new HashMap();
                    map.put("suspicious_libs", list.toString());
                    dagger.a aVar3 = e0Var.S;
                    if (aVar3 == null) {
                        Intrinsics.l("newRelicPerformanceUtils");
                        throw null;
                    }
                    ((in.swiggy.android.analytics.newrelic.b) aVar3.get()).a("found_suspicious_libs_event", map);
                }
                return Unit.f87273a;
            case 3:
                GiftIntrigueFragment giftIntrigueFragment = (GiftIntrigueFragment) obj2;
                String str2 = (String) obj;
                int i4 = GiftIntrigueFragment.A1;
                str2.getClass();
                try {
                    Uri uri = Uri.parse(str2);
                    ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) giftIntrigueFragment.u1()).t = uri.getQueryParameter("referral_code");
                    ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) giftIntrigueFragment.u1()).s = uri.getQueryParameter(FirebaseAnalytics.Param.CAMPAIGN_ID);
                    ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) giftIntrigueFragment.u1()).getClass();
                    break;
                } catch (Exception e3) {
                    w.l("GiftIntrigueFragment", e3);
                }
                return Unit.f87273a;
            case 4:
                String str3 = (String) obj;
                int i5 = OtpFragmentV3.y1;
                str3.getClass();
                in.swiggy.android.nux.loginsignup.ui.otp.f fVar = (in.swiggy.android.nux.loginsignup.ui.otp.f) ((OtpFragmentV3) obj2).u1();
                ObservableField observableField = fVar.E;
                str3.getClass();
                MutableLiveData mutableLiveData = fVar.e1;
                Boolean bool = Boolean.FALSE;
                mutableLiveData.postValue(bool);
                fVar.u4();
                fVar.A4(str3);
                if (!StringsKt.T(str3) && fVar.j4()) {
                    ((w2) fVar.n2).setValue(bool);
                    fVar.F4(false);
                    fVar.C4(false);
                } else if (!StringsKt.T(str3) && fVar.i4()) {
                    ((w2) fVar.o2).setValue(bool);
                }
                observableField.f(Boolean.valueOf(fVar.c4().length() == 6));
                if (fVar.O.b(str3)) {
                    fVar.L.f(str3);
                    if (!fVar.i2) {
                        in.swiggy.android.repositories.interfaces.b bVar = fVar.u;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        if (((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("auto_submit_otp", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true")) {
                            if (Intrinsics.e((Boolean) observableField.b, Boolean.TRUE)) {
                                fVar.t4("Sms-automatic");
                                in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar4 = fVar.f60994k;
                                aVar4.getClass();
                                z zVar = new z(o0.b(new Pair("click_type", m.c("Auto_submit"))));
                                in.swiggy.android.analytics.interfaces.a aVar5 = aVar4.b;
                                aVar5.d(aVar5.q(aVar4.f60645a, "click-verify-otp", "-", "-", zVar.toString()));
                                w.e("LoginSignupAnalyticsHan", "sendOtpAutoSubmitClick: screenName: " + aVar4.f60645a + ", objectName: click-verify-otp, objectValue: -, pos: -, context: " + zVar);
                            }
                        }
                    } else if (Intrinsics.e((Boolean) observableField.b, Boolean.TRUE) && !fVar.f2.b) {
                        fVar.t4("Sms-automatic");
                        in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar6 = fVar.f60994k;
                        aVar6.getClass();
                        z zVar2 = new z(o0.b(new Pair("click_type", m.c("Auto_submit"))));
                        in.swiggy.android.analytics.interfaces.a aVar7 = aVar6.b;
                        aVar7.d(aVar7.q(aVar6.f60645a, "click-verify-otp", "-", "-", zVar2.toString()));
                        w.e("LoginSignupAnalyticsHan", "sendOtpAutoSubmitClick: screenName: " + aVar6.f60645a + ", objectName: click-verify-otp, objectValue: -, pos: -, context: " + zVar2);
                    }
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.payment.services.eligibility.d.e((in.swiggy.android.payment.services.eligibility.d) obj2, "BaseEligibilityService", (Throwable) obj);
                return Unit.f87273a;
            case 6:
                Map map2 = (Map) obj;
                map2.getClass();
                ((in.swiggy.android.payment.services.eligibility.c) obj2).invoke(map2);
                return Unit.f87273a;
            case 7:
                in.swiggy.android.tejas.feature.inappupi.a aVar8 = (in.swiggy.android.tejas.feature.inappupi.a) obj;
                aVar8.getClass();
                ((in.swiggy.android.payment.services.eligibility.b) obj2).invoke(aVar8);
                return Unit.f87273a;
            case 8:
                in.swiggy.android.payment.utility.placeorder.f fVar2 = (in.swiggy.android.payment.utility.placeorder.f) obj2;
                Response response = (Response) obj;
                response.getClass();
                in.swiggy.android.tejas.commons.api.models.a aVar9 = (in.swiggy.android.tejas.commons.api.models.a) response.body();
                if (aVar9 != null && (statusCode = aVar9.getStatusCode()) != null && statusCode.intValue() == 0) {
                    return response;
                }
                in.swiggy.android.analytics.newrelic.b bVar2 = fVar2.f61809a;
                in.swiggy.android.tejas.commons.api.models.a aVar10 = (in.swiggy.android.tejas.commons.api.models.a) response.body();
                bVar2.h("JUSPAY_AUTH_V3_API_ERROR_NEW_RELIC_EVENT", o0.b(new Pair("JUSPAY_AUTH_V3_API_ERROR_STATUS_CODE_ATR", String.valueOf(aVar10 != null ? aVar10.getStatusCode() : null))));
                in.swiggy.android.tejas.commons.api.models.a aVar11 = (in.swiggy.android.tejas.commons.api.models.a) response.body();
                throw new Exception("statusCode: " + (aVar11 != null ? aVar11.getStatusCode() : null));
            case 9:
                in.swiggy.android.perfkit.jankstats.h hVar = (in.swiggy.android.perfkit.jankstats.h) obj;
                hVar.getClass();
                ((in.swiggy.android.perfkit.perfkit.b) obj2).b(hVar);
                return Unit.f87273a;
            case 10:
                Map map3 = (Map) obj;
                map3.getClass();
                ((in.swiggy.android.perfkit.perfkit.c) obj2).a(map3);
                return Unit.f87273a;
            case 11:
                in.swiggy.android.permission.d dVar = (in.swiggy.android.permission.d) obj2;
                MutableLiveData mutableLiveData2 = dVar.f62155e;
                Map map4 = (Map) obj;
                map4.getClass();
                Iterator it = dVar.f62152a.iterator();
                while (it.hasNext()) {
                    if (!Intrinsics.e(map4.get((String) it.next()), Boolean.TRUE)) {
                        ArrayList arrayListB = dVar.b();
                        if (arrayListB.isEmpty()) {
                            mutableLiveData2.setValue(new in.swiggy.android.permission.h(map4));
                        } else {
                            mutableLiveData2.setValue(new i(arrayListB));
                        }
                        return Unit.f87273a;
                    }
                }
                mutableLiveData2.setValue(in.swiggy.android.permission.g.f62162a);
                return Unit.f87273a;
            case 12:
                ReelsFragment reelsFragment = (ReelsFragment) obj2;
                in.swiggy.android.reels.model.m mVar = (in.swiggy.android.reels.model.m) obj;
                int i6 = ReelsFragment.V1;
                mVar.getClass();
                if (mVar instanceof in.swiggy.android.reels.model.c) {
                    ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).w.setIconTint(IconColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                    reelsFragment.H1(0);
                    in.swiggy.android.widget.grid.rxcards.view.di.b.g0(reelsFragment.getActivity(), true);
                } else if (mVar.equals(in.swiggy.android.reels.model.d.f62469a)) {
                    ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).w.setIconTint(IconColor.COLOR_BACKGROUND_PRIMARY);
                    if (reelsFragment.C1()) {
                        k kVar = reelsFragment.c0;
                        if (kVar == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_56dp);
                    } else {
                        iN2 = 0;
                    }
                    reelsFragment.H1(iN2);
                    in.swiggy.android.widget.grid.rxcards.view.di.b.g0(reelsFragment.getActivity(), false);
                    Bundle arguments = reelsFragment.getArguments();
                    if (Intrinsics.e(arguments != null ? arguments.getString("business_line") : null, "BUSINESS_LINE_REGULAR")) {
                        SharedPreferences sharedPreferences = reelsFragment.g1;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        if (!Boolean.valueOf(sharedPreferences.getBoolean("food_reel_education_shown", false)).booleanValue()) {
                            ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).x.f10142e.setOnTouchListener(new in.swiggy.android.reels.fragment.b(reelsFragment));
                            ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).H.f(true);
                        }
                    }
                } else if (mVar.equals(in.swiggy.android.reels.model.e.f62470a)) {
                    ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).w.setIconTint(IconColor.COLOR_BACKGROUND_PRIMARY);
                    if (reelsFragment.C1()) {
                        k kVar2 = reelsFragment.c0;
                        if (kVar2 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        iN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_56dp);
                    } else {
                        iN = 0;
                    }
                    reelsFragment.H1(iN);
                    in.swiggy.android.widget.grid.rxcards.view.di.b.g0(reelsFragment.getActivity(), false);
                } else if (mVar instanceof in.swiggy.android.reels.model.h) {
                    int currentItem = ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).D.getCurrentItem();
                    in.swiggy.android.reels.player.impl.d dVarB1 = reelsFragment.B1();
                    int i7 = ((in.swiggy.android.reels.model.h) mVar).f62473a;
                    int i8 = currentItem % 3;
                    ArrayList arrayList2 = dVarB1.x;
                    ((r) arrayList2.get(i8)).seekTo((((r) arrayList2.get(i8)).getDuration() * ((long) i7)) / 100);
                } else if (mVar.equals(in.swiggy.android.reels.model.k.f62476a)) {
                    ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).D.getCurrentItem();
                    in.swiggy.android.reels.player.impl.d dVarB2 = reelsFragment.B1();
                    in.swiggy.android.reels.player.impl.d dVar2 = dVarB2 != null ? dVarB2 : null;
                    if (dVar2 != null) {
                        dVar2.o = true;
                    }
                } else if (mVar.equals(l.f62477a)) {
                    in.swiggy.android.reels.player.impl.d dVarB3 = reelsFragment.B1();
                    in.swiggy.android.reels.player.impl.d dVar3 = dVarB3 != null ? dVarB3 : null;
                    if (dVar3 != null) {
                        dVar3.o = false;
                    }
                } else if (mVar.equals(in.swiggy.android.reels.model.a.f62466a)) {
                    reelsFragment.E1();
                    FragmentActivity activity = reelsFragment.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                } else if (mVar.equals(in.swiggy.android.reels.model.b.f62467a)) {
                    reelsFragment.E1();
                    FragmentActivity activity2 = reelsFragment.getActivity();
                    if (activity2 != null) {
                        activity2.onBackPressed();
                    }
                } else if (mVar.equals(in.swiggy.android.reels.model.f.f62471a)) {
                    in.swiggy.android.reels.player.impl.d dVarB4 = reelsFragment.B1();
                    ArrayList arrayList3 = dVarB4.x;
                    ViewPager2 viewPager2 = dVarB4.f62489g;
                    r rVar = (r) arrayList3.get((viewPager2 != null ? viewPager2.getCurrentItem() : 0) % arrayList3.size());
                    i3 = (rVar.H() && rVar.Z() == 3) ? 1 : 0;
                    if (i3 != 0) {
                        reelsFragment.B1().j();
                        reelsFragment.A1().x();
                        Object objW = CollectionsKt.W(((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).D.getCurrentItem(), ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R);
                        in.swiggy.android.mxn.feature.reels.a aVar12 = objW instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW : null;
                        if (aVar12 != null) {
                            aVar12.d();
                        }
                    } else {
                        reelsFragment.B1().k();
                        reelsFragment.A1().y();
                        Object objW2 = CollectionsKt.W(((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).D.getCurrentItem(), ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R);
                        in.swiggy.android.mxn.feature.reels.a aVar13 = objW2 instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW2 : null;
                        if (aVar13 != null) {
                            aVar13.f();
                        }
                    }
                    in.swiggy.android.imOverlay.ui.b bVar3 = reelsFragment.U1;
                    Icon icon = i3 == 0 ? Icon.PLAY_24_DP : Icon.PAUSE_24_DP;
                    ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).C.setVisibility(0);
                    ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).C.setIcon(icon);
                    ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).C.removeCallbacks(bVar3);
                    ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).C.postDelayed(bVar3, 500L);
                } else if (mVar.equals(in.swiggy.android.reels.model.i.f62474a)) {
                    Fragment parentFragment = reelsFragment.getParentFragment();
                    in.swiggy.android.reels.interfaces.c cVar = parentFragment instanceof in.swiggy.android.reels.interfaces.c ? (in.swiggy.android.reels.interfaces.c) parentFragment : null;
                    if (cVar != null) {
                        cVar.Z0();
                    } else {
                        FragmentActivity activity3 = reelsFragment.getActivity();
                        in.swiggy.android.reels.interfaces.c cVar2 = activity3 instanceof in.swiggy.android.reels.interfaces.c ? (in.swiggy.android.reels.interfaces.c) activity3 : null;
                        if (cVar2 != null) {
                            cVar2.Z0();
                        }
                    }
                } else if (mVar.equals(in.swiggy.android.reels.model.g.f62472a)) {
                    reelsFragment.y1 = false;
                    in.swiggy.android.reels.player.impl.d dVarB5 = reelsFragment.B1();
                    if (dVarB5 == null) {
                        dVarB5 = null;
                    }
                    if (dVarB5 != null) {
                        dVarB5.o = false;
                    }
                    in.swiggy.android.reels.player.impl.d dVarB6 = reelsFragment.B1();
                    dVarB6.o = false;
                    dVarB6.c();
                    dVarB6.h(dVarB6.b);
                    reelsFragment.A1().z(EmptyList.f87280a);
                    ObservableArrayList observableArrayList = ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R;
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : observableArrayList) {
                        if (obj3 instanceof in.swiggy.android.mxn.feature.reels.a) {
                            arrayList4.add(obj3);
                        }
                    }
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        ((in.swiggy.android.mxn.feature.reels.a) it2.next()).e();
                    }
                    in.swiggy.android.reels.player.impl.d dVarB7 = reelsFragment.B1();
                    ObservableBoolean observableBoolean = reelsFragment.x1;
                    if (observableBoolean == null) {
                        Intrinsics.l("isMuted");
                        throw null;
                    }
                    dVarB7.o(observableBoolean.b);
                } else {
                    if (!(mVar instanceof j)) {
                        p.j();
                        return null;
                    }
                    FragmentActivity activity4 = reelsFragment.getActivity();
                    if (activity4 != null) {
                        if (reelsFragment.T1 == null) {
                            Intrinsics.l("dynamicWidgetManger");
                            throw null;
                        }
                        FragmentManager supportFragmentManager = activity4.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        in.swiggy.android.dynamicwidget.a.a(supportFragmentManager, in.swiggy.android.fragments.p004dynamicwidget.l.a(((j) mVar).f62475a, null));
                    }
                }
                return Unit.f87273a;
            case 13:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                b0Var.a(((in.swiggy.android.reels.view.c) obj2).f62509g);
                return Unit.f87273a;
            case 14:
                return MroCartService.retainLastInteractedContext$lambda$0((MroCartContext) obj2, (MroRetainedState) obj);
            case 15:
                return MroCartService.retainParentCartMetadata$lambda$0$0((MroParentCartMetadata) obj2, (MroScopeMetadata) obj);
            case 16:
                in.swiggy.android.restaurantlistingpage.repeatitems.g gVar = (in.swiggy.android.restaurantlistingpage.repeatitems.g) obj2;
                gVar.e();
                Integer num = (Integer) gVar.F.b;
                if ((num != null ? num.intValue() : 0) > 0 && (aVar = gVar.v) != null) {
                    MenuItemV2Entity menuItemV2Entity = gVar.A;
                    if (menuItemV2Entity == null) {
                        Intrinsics.l("menuItemV2Entity");
                        throw null;
                    }
                    aVar.Q0(menuItemV2Entity);
                }
                return Unit.f87273a;
            case 17:
                in.swiggy.android.screenshotcapture.internal.recording.h hVar2 = (in.swiggy.android.screenshotcapture.internal.recording.h) obj2;
                in.swiggy.android.screenshotcapture.kit.f fVar3 = (in.swiggy.android.screenshotcapture.kit.f) obj;
                fVar3.getClass();
                hVar2.f63124e.post(new in.swiggy.android.screenshotcapture.internal.recording.e(hVar2, fVar3, i3));
                return Unit.f87273a;
            case 18:
                in.swiggy.android.searchkit.l lVar = (in.swiggy.android.searchkit.l) obj;
                lVar.getClass();
                ((n) obj2).S = lVar;
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.searchlanding.g gVar2 = (in.swiggy.android.searchlanding.g) obj2;
                Drawable drawable = (Drawable) obj;
                drawable.getClass();
                gVar2.f63673f.f(drawable.getMinimumHeight());
                gVar2.f63677j = gVar2.f63679l < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? -1 : (int) (((1.0f - gVar2.f63679l) * drawable.getMinimumHeight()) - gVar2.b.n(in.swiggy.android.searchlanding.m.pre_search_text_input_height));
                gVar2.f63674g.postValue(new in.swiggy.android.searchlanding.j(drawable));
                return Unit.f87273a;
            case 20:
                in.swiggy.android.searchlanding.recents.e eVar = (in.swiggy.android.searchlanding.recents.e) obj2;
                ((RecentsHeaderViewModel$HeaderType) obj).getClass();
                ArrayList arrayList5 = new ArrayList();
                Lazy lazy = eVar.p;
                in.swiggy.android.searchlanding.recents.c cVar3 = (in.swiggy.android.searchlanding.recents.c) lazy.getF87262a();
                Collection collectionW0 = eVar.f63751l;
                RecentsHeaderViewModel$HeaderType recentsHeaderViewModel$HeaderType = cVar3.f63739g;
                RecentsHeaderViewModel$HeaderType recentsHeaderViewModel$HeaderType2 = RecentsHeaderViewModel$HeaderType.SHOW_MORE;
                if (recentsHeaderViewModel$HeaderType == recentsHeaderViewModel$HeaderType2) {
                    in.swiggy.android.searchlanding.recents.c cVar4 = (in.swiggy.android.searchlanding.recents.c) lazy.getF87262a();
                    cVar4.a(RecentsHeaderViewModel$HeaderType.SHOW_LESS);
                    arrayList5.add(cVar4);
                    if (eVar.b().c() > 0) {
                        collectionW0 = CollectionsKt.w0(collectionW0, eVar.b().c());
                    }
                    arrayList5.addAll(collectionW0);
                } else if (((in.swiggy.android.searchlanding.recents.c) lazy.getF87262a()).f63739g == RecentsHeaderViewModel$HeaderType.SHOW_LESS) {
                    in.swiggy.android.searchlanding.recents.c cVar5 = (in.swiggy.android.searchlanding.recents.c) lazy.getF87262a();
                    cVar5.a(recentsHeaderViewModel$HeaderType2);
                    arrayList5.add(cVar5);
                    arrayList5.addAll(CollectionsKt.w0(collectionW0, eVar.b().d()));
                }
                ObservableArrayList observableArrayList2 = eVar.f63743d;
                observableArrayList2.clear();
                observableArrayList2.addAll(arrayList5);
                return Unit.f87273a;
            case 21:
                Lazy lazy2 = (Lazy) obj2;
                in.swiggy.android.commonsui.bindingadapters.e0 e0Var2 = (in.swiggy.android.commonsui.bindingadapters.e0) obj;
                e0Var2.getClass();
                String str4 = e0Var2.f32172a;
                return (x.x(str4, "https://", true) || x.x(str4, "http://", true)) ? str4 : ((in.swiggy.android.dls.imageloading.h) lazy2.getF87262a()).b(336, 336, str4);
            case 22:
                ((in.swiggy.android.smart_filters.i) obj2).f64462k.f(((Integer) obj).intValue());
                return Unit.f87273a;
            case 23:
                in.swiggy.android.commoninterfaces.fragmentservices.a aVar14 = ((in.swiggy.android.splashcommon.navigator.a) obj2).f64537a;
                in.swiggy.android.splashcommon.models.k kVar3 = (in.swiggy.android.splashcommon.models.k) obj;
                kVar3.getClass();
                if (kVar3 instanceof in.swiggy.android.splashcommon.models.g) {
                    if (aVar14 != null) {
                        String str5 = ((in.swiggy.android.splashcommon.models.g) kVar3).f64533a;
                        in.swiggy.android.splashcommon.service.a aVar15 = (in.swiggy.android.splashcommon.service.a) aVar14;
                        t tVar2 = aVar15.f64544h;
                        if (tVar2 != null) {
                            o oVar = (o) tVar2;
                            oVar.w0(true);
                            oVar.v0(false);
                            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar4 = aVar15.f64543g;
                            if (bVar4 == null) {
                                Intrinsics.l("pageSkeletonDataManager");
                                throw null;
                            }
                            if (!((in.swiggy.android.discovery.datamanager.c) bVar4).q()) {
                                oVar.o0();
                            }
                            in.swiggy.android.perfmetrics.b bVar5 = in.swiggy.android.perfmetrics.h.f62120a;
                            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.c("actual-splash-time"));
                        }
                        if (str5 != null && ((StringsKt.K(str5, "http", false) || StringsKt.K(str5, "swiggy://", false) || StringsKt.K(str5, "swiggydiners://", false) || StringsKt.K(str5, "swiggyirctc://", false) || StringsKt.K(str5, "toing://", false)) && (appCompatActivity = aVar15.b) != null)) {
                            if (aVar15.f64541e == null) {
                                Intrinsics.l("kClassProvider");
                                throw null;
                            }
                            Intent intent = new Intent(appCompatActivity, (Class<?>) HomeActivity.class);
                            intent.setAction("android.intent.action.VIEW");
                            intent.setData(Uri.parse(str5));
                            intent.addFlags(603979776);
                            dagger.a aVar16 = aVar15.f64540d;
                            if (aVar16 == null) {
                                Intrinsics.l("deepLinkHandler");
                                throw null;
                            }
                            Object obj4 = aVar16.get();
                            obj4.getClass();
                            ((in.swiggy.android.deeplink.c) obj4).a(intent, appCompatActivity, true);
                        }
                        aVar15.b(aVar15.f64538a);
                    }
                } else if (kVar3 instanceof in.swiggy.android.splashcommon.models.j) {
                    if (aVar14 != null) {
                        in.swiggy.android.splashcommon.service.a aVar17 = (in.swiggy.android.splashcommon.service.a) aVar14;
                        t tVar3 = aVar17.f64544h;
                        if (tVar3 != null) {
                            o oVar2 = (o) tVar3;
                            oVar2.w0(true);
                            oVar2.v0(false);
                            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar6 = aVar17.f64543g;
                            if (bVar6 == null) {
                                Intrinsics.l("pageSkeletonDataManager");
                                throw null;
                            }
                            if (!((in.swiggy.android.discovery.datamanager.c) bVar6).q()) {
                                oVar2.o0();
                            }
                        }
                        in.swiggy.android.perfmetrics.b bVar7 = in.swiggy.android.perfmetrics.h.f62120a;
                        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.c("actual-splash-time"));
                        aVar17.b(aVar17.f64538a);
                    }
                } else if (kVar3 instanceof in.swiggy.android.splashcommon.models.h) {
                    if (aVar14 != null) {
                        in.swiggy.android.splashcommon.service.a aVar18 = (in.swiggy.android.splashcommon.service.a) aVar14;
                        t tVar4 = aVar18.f64544h;
                        if (tVar4 != null) {
                            o oVar3 = (o) tVar4;
                            oVar3.w0(true);
                            oVar3.v0(false);
                            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar8 = aVar18.f64543g;
                            if (bVar8 == null) {
                                Intrinsics.l("pageSkeletonDataManager");
                                throw null;
                            }
                            if (!((in.swiggy.android.discovery.datamanager.c) bVar8).q()) {
                                oVar3.o0();
                            }
                        }
                        if (!aVar18.f64539c.f64514f) {
                            in.swiggy.android.perfmetrics.b bVar9 = in.swiggy.android.perfmetrics.h.f62120a;
                            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.c("actual-splash-time"));
                        }
                    }
                } else if (!(kVar3 instanceof in.swiggy.android.splashcommon.models.f)) {
                    if (!(kVar3 instanceof in.swiggy.android.splashcommon.models.i)) {
                        p.j();
                        return null;
                    }
                    if (aVar14 != null && (tVar = ((in.swiggy.android.splashcommon.service.a) aVar14).f64544h) != null) {
                        ((o) tVar).w0(true);
                    }
                } else if (aVar14 != null) {
                    ((in.swiggy.android.splashcommon.service.a) aVar14).a(((in.swiggy.android.splashcommon.models.f) kVar3).f64532a);
                }
                return Unit.f87273a;
            case 24:
                in.swiggy.koordinates.core.c cVar6 = (in.swiggy.koordinates.core.c) obj;
                cVar6.getClass();
                ((in.swiggy.android.splashcommon.viewmodels.location.base.b) obj2).V3(cVar6);
                return Unit.f87273a;
            case 25:
                in.swiggy.android.swiggylynx.plugin.addressplugin.d dVar4 = (in.swiggy.android.swiggylynx.plugin.addressplugin.d) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                String str6 = dVar4.f64980j;
                if (str6 != null) {
                    SwiggyLynxWebView swiggyLynxWebView = dVar4.f64978h;
                    if (zBooleanValue) {
                        if (swiggyLynxWebView != null) {
                            swiggyLynxWebView.b(str6, 0, null, null, com.facebook.appevents.j.x(com.swiggy.lynx.model.response.a.INSTANCE.serializer()));
                        }
                    } else if (swiggyLynxWebView != null) {
                        swiggyLynxWebView.a(str6, 1, null, null, com.facebook.appevents.j.x(com.swiggy.lynx.model.response.a.INSTANCE.serializer()));
                    }
                }
                return Unit.f87273a;
            case 26:
                in.swiggy.android.swiggylynx.plugin.loginplugin.d dVar5 = (in.swiggy.android.swiggylynx.plugin.loginplugin.d) obj2;
                if (((Boolean) obj).booleanValue()) {
                    dVar5.D();
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.imshoppinglist.databinding.f fVar4 = (in.swiggy.android.imshoppinglist.databinding.f) ((com.google.net.cronet.okhttptransport.b) obj2).f23455a;
                in.swiggy.android.swiggylynx.ui.fragment.eventhandler.h hVar3 = (in.swiggy.android.swiggylynx.ui.fragment.eventhandler.h) obj;
                hVar3.getClass();
                if (hVar3 instanceof in.swiggy.android.swiggylynx.ui.fragment.eventhandler.b) {
                    androidx.navigation.internal.f fVar5 = ((in.swiggy.android.swiggylynx.ui.fragment.eventhandler.b) hVar3).f65964a;
                    LynxFragment lynxFragment = (LynxFragment) fVar4.b;
                    if (!lynxFragment.N1() && !lynxFragment.P1() && !lynxFragment.R1() && lynxFragment.getActivity() != null) {
                        in.swiggy.android.notificationkit.utils.j jVar = lynxFragment.w1().f65960l;
                        if (((in.swiggy.android.apputils.bottombar.d) jVar.f60455c).b().size() >= 2) {
                            iN3 = ((k) jVar.b).n(in.swiggy.android.commonsui.ui.g.dimen_56dp);
                        }
                    }
                    fVar5.invoke(Integer.valueOf(iN3));
                } else if (hVar3 instanceof in.swiggy.android.swiggylynx.ui.fragment.eventhandler.c) {
                    androidx.activity.compose.c cVar7 = ((in.swiggy.android.swiggylynx.ui.fragment.eventhandler.c) hVar3).f65965a;
                    LynxFragment lynxFragment2 = (LynxFragment) fVar4.b;
                    Bundle arguments2 = lynxFragment2.getArguments();
                    boolean z = arguments2 != null ? arguments2.getBoolean("isInstamart", false) : false;
                    Bundle arguments3 = lynxFragment2.getArguments();
                    cVar7.invoke(Boolean.valueOf(z || (arguments3 != null ? arguments3.getBoolean("isGenie", false) : false)));
                } else if (hVar3 instanceof in.swiggy.android.swiggylynx.ui.fragment.eventhandler.f) {
                    in.swiggy.android.swiggylynx.ui.fragment.eventhandler.f fVar6 = (in.swiggy.android.swiggylynx.ui.fragment.eventhandler.f) hVar3;
                    LynxFragment lynxFragment3 = (LynxFragment) fVar4.b;
                    if (lynxFragment3.X != null) {
                        lynxFragment3.y1().f65981c = false;
                    }
                    fVar6.f65968a.invoke();
                } else if (hVar3 instanceof in.swiggy.android.swiggylynx.ui.fragment.eventhandler.a) {
                    LynxFragment lynxFragment4 = (LynxFragment) fVar4.b;
                    Stack stack = lynxFragment4.S;
                    Iterator it3 = stack.iterator();
                    while (it3.hasNext()) {
                        ((SwiggyLynxWebView) it3.next()).destroy();
                    }
                    stack.clear();
                    lynxFragment4.u1().G.removeAllViews();
                    ((in.swiggy.android.swiggylynx.ui.fragment.eventhandler.a) hVar3).f65963a.invoke();
                } else if (hVar3 instanceof in.swiggy.android.swiggylynx.ui.fragment.eventhandler.d) {
                    in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.android.swiggylynx.ui.fragment.eventhandler.d) hVar3).f65966a;
                    eVar2.getClass();
                    LynxFragment lynxFragment5 = (LynxFragment) fVar4.b;
                    FragmentActivity activity5 = lynxFragment5.getActivity();
                    if (activity5 != null) {
                        lynxFragment5.w1();
                        in.swiggy.android.notificationkit.utils.j.j(activity5, eVar2);
                    }
                } else if (hVar3 instanceof in.swiggy.android.swiggylynx.ui.fragment.eventhandler.e) {
                    SwiggyLynxWebView swiggyLynxWebViewV1 = ((LynxFragment) fVar4.b).v1();
                    if (swiggyLynxWebViewV1 != null) {
                        swiggyLynxWebViewV1.evaluateJavascript("javascript:try{UPDATE_SELECTED_ADDRESS()}catch(error){}", null);
                    }
                } else {
                    if (!(hVar3 instanceof in.swiggy.android.swiggylynx.ui.fragment.eventhandler.g)) {
                        p.j();
                        return null;
                    }
                    Fragment parentFragment2 = ((LynxFragment) fVar4.b).getParentFragment();
                    in.swiggy.android.swiggylynx.ui.fragment.interfaces.a aVar19 = parentFragment2 instanceof in.swiggy.android.swiggylynx.ui.fragment.interfaces.a ? (in.swiggy.android.swiggylynx.ui.fragment.interfaces.a) parentFragment2 : null;
                    if (aVar19 != null) {
                        ((DiscoveryWrapperFragment) aVar19).H1().f();
                    }
                }
                return Unit.f87273a;
            case 28:
                String str7 = (String) obj;
                Function1 function1B = ((LynxFragment) obj2).E1().b();
                if (function1B != null) {
                    function1B.invoke(str7);
                }
                return Unit.f87273a;
            default:
                s sVar = (s) obj2;
                Boolean bool2 = (Boolean) obj;
                if (!Boolean.valueOf(sVar.f66096d).equals(bool2)) {
                    bool2.getClass();
                    sVar.f66096d = bool2.booleanValue();
                    sVar.f66097e.t(bool2);
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(Object obj, int i2) {
        this.f60608a = i2;
        this.b = obj;
    }
}
