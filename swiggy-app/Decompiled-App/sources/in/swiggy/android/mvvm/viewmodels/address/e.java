package in.swiggy.android.mvvm.viewmodels.address;

import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebook.internal.x;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.Instruction;
import in.swiggy.android.apputils.deeplink.DeeplinkSource;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commonsui.utils.v;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftRevealFragment;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.referral.faq.FaqBottomSheetFragment;
import in.swiggy.android.search.query.compose.q;
import in.swiggy.android.swiggylynx.model.address.edit.EditAddressDirectionsResponsePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.PermissionStatus;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.PermissionStatusResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeDeclineBottomFragment;
import in.swiggy.android.track.n;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.dish.compose.kit.e0;
import in.swiggy.android.widget.dish.compose.kit.y;
import in.swiggy.android.widget.dish.compose.t;
import in.swiggy.android.widget.grid.compose.l1;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58038a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f58038a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar;
        in.swiggy.android.analytics.gtm.c cVarT;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.menupage.navigator.b bVar;
        SwiggyLynxWebView swiggyLynxWebView;
        int i2 = this.f58038a;
        z = false;
        boolean z = false;
        boolean z2 = false;
        ArrayList arrayList = null;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                g gVar = (g) obj3;
                String str = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str.getClass();
                gVar.o = true;
                gVar.n = str;
                if (zBooleanValue) {
                    gVar.R3(false);
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g gVar2 = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g) obj3;
                AutoScrollRecyclerView.SwipeDirection swipeDirection = (AutoScrollRecyclerView.SwipeDirection) obj;
                int iIntValue = ((Integer) obj2).intValue();
                swipeDirection.getClass();
                AnalyticsData analyticsData = gVar2.f58527c;
                List list = gVar2.f58530f;
                if (list != null && (cVar = (in.swiggy.dls.componentkit.rdpmasthead.datamodels.c) CollectionsKt.W(iIntValue, list)) != null) {
                    gVar2.Q0().m(gVar2.Q0().c(analyticsData != null ? analyticsData.getScreenName() : null, analyticsData != null ? analyticsData.getValue() : null, iIntValue, JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("imageCount", Integer.valueOf(gVar2.f58526a.getMediaFiles().size())), new Pair("imageId", cVar.b), new Pair("tag", cVar.f81626c), new Pair("scrollDirection", swipeDirection.name()))))));
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.a aVar2 = (in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.a) obj3;
                String str2 = (String) obj;
                String str3 = (String) obj2;
                if (str3 != null && str3.length() != 0) {
                    aVar2.f58628c.invoke(str2 != null ? str2 : "", str3, null);
                }
                return Unit.f87273a;
            case 3:
                return Integer.valueOf(((in.swiggy.android.mxn.grid.basevm.d) obj3).f1((String) obj, ((Integer) obj2).intValue(), new in.swiggy.android.dosplitbill.presentation.ui.c(18)));
            case 4:
                in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) obj3;
                Lazy lazy = eVar.A0;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                Long l2 = (Long) obj2;
                l2.getClass();
                if (!zBooleanValue2) {
                    return Unit.f87273a;
                }
                ConcurrentHashMap concurrentHashMap = v.f32681a;
                String str4 = (String) lazy.getF87262a();
                SharedPreferences sharedPreferences = eVar.r;
                String strA = v.a(str4);
                Set setC = v.c(sharedPreferences);
                if (setC != null && !setC.contains(strA)) {
                    ArrayList arrayList2 = new ArrayList(setC);
                    arrayList2.add(strA);
                    v.i(sharedPreferences, CollectionsKt.H0(arrayList2));
                    HashMap map = new HashMap();
                    map.put("remote_lottie_url", (String) lazy.getF87262a());
                    map.put("remote_lottie_url_tat", l2);
                    eVar.q.a("remote_lottie_url_tat_metric_name", map);
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.nux.login.f fVar = (in.swiggy.android.nux.login.f) obj3;
                in.swiggy.android.nux.onboarding.d dVar = (in.swiggy.android.nux.onboarding.d) obj;
                String str5 = (String) obj2;
                dVar.getClass();
                str5.getClass();
                fVar.C1 = false;
                ObservableField observableField = fVar.g1;
                int i3 = dVar.f60874a;
                observableField.f("+" + i3);
                in.swiggy.android.logincommon.viewmodels.b bVar2 = fVar.p0;
                if (bVar2 != null) {
                    bVar2.f55594c = Integer.valueOf(i3);
                }
                fVar.A1 = str5;
                fVar.v4(String.valueOf(i3));
                LoginSignupServices loginSignupServices = fVar.I;
                BottomSheetBehavior bottomSheetBehavior = loginSignupServices.q;
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(loginSignupServices, "newPeekHeight", bottomSheetBehavior != null ? bottomSheetBehavior.A() : 0, loginSignupServices.N());
                objectAnimatorOfInt.setDuration(300L);
                objectAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
                objectAnimatorOfInt.start();
                x.L(new androidx.work.impl.utils.g(loginSignupServices, 15), 250L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
                return Unit.f87273a;
            case 6:
                String str6 = (String) obj;
                String str7 = (String) obj2;
                int i4 = GiftRevealFragment.y1;
                str6.getClass();
                str7.getClass();
                in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar2 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) ((GiftRevealFragment) obj3).u1();
                eVar2.getClass();
                if (!eVar2.d4()) {
                    in.swiggy.android.repositories.interfaces.b bVar3 = eVar2.o;
                    if (bVar3 == null) {
                        Intrinsics.l("xpContext");
                        throw null;
                    }
                    boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("enable_new_nu_du_flow", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
                    io.reactivex.processors.a aVar3 = eVar2.q;
                    if (zEquals) {
                        if (aVar3 == null) {
                            Intrinsics.l("deeplinkProcessor");
                            throw null;
                        }
                        aVar3.t(new in.swiggy.android.apputils.deeplink.a(str6, DeeplinkSource.NORMAL_DEEPLINK));
                        eVar2.z.setValue(Boolean.TRUE);
                    } else {
                        if (aVar3 == null) {
                            Intrinsics.l("deeplinkProcessor");
                            throw null;
                        }
                        aVar3.t(new in.swiggy.android.apputils.deeplink.a(str6, DeeplinkSource.NORMAL_DEEPLINK));
                        eVar2.f4();
                    }
                } else if (eVar2.f60701i) {
                    eVar2.M.postValue(str6);
                    eVar2.K.setValue(new l(in.swiggy.android.nux.onboarding.x.f60997a));
                } else {
                    io.reactivex.processors.a aVar4 = eVar2.q;
                    if (aVar4 == null) {
                        Intrinsics.l("deeplinkProcessor");
                        throw null;
                    }
                    aVar4.t(new in.swiggy.android.apputils.deeplink.a(str6, DeeplinkSource.NORMAL_DEEPLINK));
                    eVar2.e4();
                }
                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar5 = eVar2.f60696d;
                aVar5.getClass();
                in.swiggy.android.analytics.interfaces.a aVar6 = aVar5.f39125a;
                if (aVar6 != null && (cVarT = aVar6.t("onboarding-gift-reveal", "click-claim-gift", str7, 9999)) != null && (aVar = aVar5.f39125a) != null) {
                    aVar.d(cVarT);
                }
                eVar2.W3().edit().remove("nuxGiftRevealSetupInProgress").apply();
                return Unit.f87273a;
            case 7:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj3;
                Integer num = (Integer) obj2;
                ((String) obj).getClass();
                int iIntValue2 = num != null ? num.intValue() : 0;
                ref$BooleanRef.f87424a = iIntValue2 < 3;
                int i5 = iIntValue2 + 1;
                return Integer.valueOf(i5 > 3 ? 3 : i5);
            case 8:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.rating.compose.screen.g) obj3).a((m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.rating.compose.screen.i.b((h0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 10:
                ReelsFragment reelsFragment = (ReelsFragment) obj3;
                int iIntValue3 = ((Integer) obj).intValue();
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                int i6 = ReelsFragment.V1;
                Object objW = CollectionsKt.W(iIntValue3, ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R);
                in.swiggy.android.mxn.feature.reels.a aVar7 = objW instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW : null;
                Boolean bool2 = aVar7 != null ? aVar7.f59120f : null;
                Object objW2 = CollectionsKt.W(iIntValue3, ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R);
                in.swiggy.android.mxn.feature.reels.a aVar8 = objW2 instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW2 : null;
                if (aVar8 != null) {
                    aVar8.i(bool);
                }
                if (iIntValue3 == ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).D.getCurrentItem()) {
                    Object objW3 = CollectionsKt.W(iIntValue3, ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R);
                    in.swiggy.android.mxn.feature.reels.a aVar9 = objW3 instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW3 : null;
                    if (aVar9 != null) {
                        aVar9.g();
                    }
                    if (!Intrinsics.e(bool2, Boolean.TRUE) && ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).X3()) {
                        Object objW4 = CollectionsKt.W(iIntValue3, ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R);
                        in.swiggy.android.mxn.feature.reels.a aVar10 = objW4 instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW4 : null;
                        if (aVar10 != null) {
                            aVar10.f();
                        }
                    }
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.reels.player.impl.d dVar2 = (in.swiggy.android.reels.player.impl.d) obj3;
                String str8 = (String) obj;
                String str9 = (String) obj2;
                str8.getClass();
                str9.getClass();
                dVar2.i("mp4_fallback", str9, str8);
                return dVar2.b(str8, str9);
            case 12:
                FaqBottomSheetFragment faqBottomSheetFragment = (FaqBottomSheetFragment) obj3;
                m mVar = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar11 = FaqBottomSheetFragment.c2;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    in.swiggy.android.referral.faq.a aVar12 = faqBottomSheetFragment.Z1;
                    if (aVar12 == null) {
                        Intrinsics.l("faqViewModel");
                        throw null;
                    }
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(1434777919, new in.swiggy.android.instamartcommons.fragments.b(5, coil3.network.g.N(aVar12.f62605g, i0Var), faqBottomSheetFragment), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 13:
                String str10 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                bool3.getClass();
                in.swiggy.android.restaurantlistingpage.f fVar2 = ((in.swiggy.android.restaurantlistingpage.i) obj3).D;
                fVar2.getClass();
                str10.getClass();
                Optional optional = fVar2.f62861h;
                if (optional == null) {
                    Intrinsics.l("menuNavigator");
                    throw null;
                }
                if (!optional.isPresent()) {
                    optional = null;
                }
                if (optional != null && (bVar = (in.swiggy.android.menupage.navigator.b) optional.get()) != null) {
                    FragmentActivity activity = fVar2.f62858e.getActivity();
                    AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                    if (appCompatActivity != null) {
                        Object obj4 = bVar.f56473a.get();
                        obj4.getClass();
                        in.swiggy.android.menupage.d.e((in.swiggy.android.menupage.d) obj4, appCompatActivity, str10, bool3, "explore", null, null, null, null, 0L, null, null, Barcode.FORMAT_PDF417);
                    }
                }
                return Unit.f87273a;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.search.query.compose.a.c((q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 15:
                in.swiggy.android.searchlanding.pmm.b bVar4 = (in.swiggy.android.searchlanding.pmm.b) obj3;
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                Long l3 = (Long) obj2;
                l3.getClass();
                if (!zBooleanValue3 || bVar4.p) {
                    return Unit.f87273a;
                }
                in.swiggy.android.searchlanding.x xVar = bVar4.n;
                if (xVar != null) {
                    xVar.invoke();
                }
                ConcurrentHashMap concurrentHashMap2 = v.f32681a;
                ObservableField observableField2 = bVar4.f63712m;
                String str11 = (String) observableField2.b;
                if (str11 == null) {
                    str11 = "";
                }
                String strA2 = v.a(str11);
                SharedPreferences sharedPreferences2 = bVar4.f63702c;
                if (sharedPreferences2 == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                Set setC2 = v.c(sharedPreferences2);
                if (setC2 != null && !setC2.contains(strA2)) {
                    ArrayList arrayList3 = new ArrayList(setC2);
                    arrayList3.add(strA2);
                    SharedPreferences sharedPreferences3 = bVar4.f63702c;
                    if (sharedPreferences3 == null) {
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                    v.i(sharedPreferences3, CollectionsKt.H0(arrayList3));
                    HashMap map2 = new HashMap();
                    String str12 = (String) observableField2.b;
                    map2.put("remote_lottie_url", str12 != null ? str12 : "");
                    map2.put("remote_lottie_url_tat", l3);
                    in.swiggy.android.analytics.newrelic.b bVar5 = bVar4.f63703d;
                    if (bVar5 == null) {
                        Intrinsics.l("newrelic");
                        throw null;
                    }
                    bVar5.a("remote_lottie_url_tat_metric_name", map2);
                }
                return Unit.f87273a;
            case 16:
                in.swiggy.android.swiggylynx.plugin.addressplugin.d dVar3 = (in.swiggy.android.swiggylynx.plugin.addressplugin.d) obj3;
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                ((String) obj2).getClass();
                EditAddressDirectionsResponsePayload editAddressDirectionsResponsePayload = new EditAddressDirectionsResponsePayload(zBooleanValue4);
                String str13 = dVar3.f64980j;
                if (str13 != null && (swiggyLynxWebView = dVar3.f64978h) != null) {
                    swiggyLynxWebView.b(str13, 0, null, editAddressDirectionsResponsePayload, EditAddressDirectionsResponsePayload.INSTANCE.serializer());
                }
                return Unit.f87273a;
            case 17:
                String str14 = (String) obj;
                com.swiggy.lynx.webinterface.a aVar13 = (com.swiggy.lynx.webinterface.a) obj2;
                str14.getClass();
                aVar13.getClass();
                aVar13.b(str14, 0, null, new PermissionStatusResponsePayload((PermissionStatus) obj3), PermissionStatusResponsePayload.INSTANCE.serializer());
                return Unit.f87273a;
            case 18:
                AddressChangeDeclineBottomFragment addressChangeDeclineBottomFragment = (AddressChangeDeclineBottomFragment) obj3;
                m mVar2 = (m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar3 = AddressChangeDeclineBottomFragment.g2;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    String string = addressChangeDeclineBottomFragment.getResources().getString(n.address_change_generic_message);
                    string.getClass();
                    in.swiggy.android.track.addressUpdate.handlers.e eVar3 = (in.swiggy.android.track.addressUpdate.handlers.e) addressChangeDeclineBottomFragment.E1();
                    String str15 = (String) eVar3.f66199i.getValue(eVar3, in.swiggy.android.track.addressUpdate.handlers.e.r[1]);
                    if (str15 == null) {
                        str15 = ((in.swiggy.android.track.addressUpdate.handlers.e) addressChangeDeclineBottomFragment.E1()).f66203m;
                    }
                    in.swiggy.android.dish.dishviewmodels.h0.a(0, i0Var2, null, string, str15, (String) ((in.swiggy.android.track.addressUpdate.handlers.e) addressChangeDeclineBottomFragment.E1()).p.getF87262a());
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.dish.dishviewmodels.h0.b((in.swiggy.android.track.addressUpdate.models.a) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 20:
                in.swiggy.android.track.deliveryInstructions.c cVar2 = (in.swiggy.android.track.deliveryInstructions.c) obj3;
                String str16 = (String) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                str16.getClass();
                MutableLiveData mutableLiveData = cVar2.p;
                in.swiggy.android.mvvm.services.k kVar = cVar2.f66285d;
                mutableLiveData.setValue(Boolean.TRUE);
                MutableLiveData mutableLiveData2 = cVar2.G;
                List list2 = (List) mutableLiveData2.getValue();
                if (list2 != null) {
                    ArrayList<in.swiggy.android.composer.feature.deliveryInstructions.data.e> arrayList4 = new ArrayList();
                    arrayList4.addAll(list2);
                    in.swiggy.android.composer.feature.deliveryInstructions.data.e eVar4 = (in.swiggy.android.composer.feature.deliveryInstructions.data.e) arrayList4.get(iIntValue6);
                    if (eVar4.f37869g) {
                        if (eVar4.f37868f) {
                            arrayList4.set(iIntValue6, in.swiggy.android.composer.feature.deliveryInstructions.data.e.a((in.swiggy.android.composer.feature.deliveryInstructions.data.e) arrayList4.get(iIntValue6), false));
                        } else {
                            boolean z3 = false;
                            int i7 = 0;
                            for (in.swiggy.android.composer.feature.deliveryInstructions.data.e eVar5 : arrayList4) {
                                int i8 = i7 + 1;
                                ArrayList arrayList5 = arrayList;
                                Instruction instruction = (Instruction) cVar2.E.get(eVar5.f37864a);
                                List<String> incompatible_instruction_ids = instruction != null ? instruction.getIncompatible_instruction_ids() : arrayList5;
                                if (eVar5.f37868f && incompatible_instruction_ids != null && incompatible_instruction_ids.contains(str16)) {
                                    arrayList4.set(i7, in.swiggy.android.composer.feature.deliveryInstructions.data.e.a(eVar5, false));
                                    z3 = true;
                                }
                                i7 = i8;
                                arrayList = arrayList5;
                                z3 = z3;
                            }
                            arrayList4.set(iIntValue6, in.swiggy.android.composer.feature.deliveryInstructions.data.e.a((in.swiggy.android.composer.feature.deliveryInstructions.data.e) arrayList4.get(iIntValue6), true));
                            z = z3 ? 1 : 0;
                        }
                    }
                    in.swiggy.android.customisationsheets.analytics.interfaces.a aVar14 = cVar2.f66294m;
                    String str17 = cVar2.f66287f;
                    String str18 = eVar4.b;
                    aVar14.getClass();
                    str18.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar15 = aVar14.f39206a;
                    if (str17 == null) {
                        str17 = "-";
                    }
                    aVar15.d(aVar15.f(iIntValue6, "delivery-instruction-screen", "delivery-instruction-toggle", str17, str18));
                    arrayList = arrayList4;
                    z2 = z;
                }
                mutableLiveData2.setValue(arrayList);
                if (z2) {
                    cVar2.f66292k.setValue(new in.swiggy.android.composer.feature.deliveryInstructions.data.a(kVar.getString(n.instructions_incompatible_message), kVar.getString(n.delivery_instructions_ok), new in.swiggy.android.track.deliveryInstructions.a(cVar2, 3)));
                } else {
                    cVar2.K3();
                }
                return Unit.f87273a;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.d((in.swiggy.android.track.v4.data.trackactions.f) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 22:
                ((Integer) obj2).getClass();
                b0.a((in.swiggy.android.track.v4.data.trackactions.d) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 23:
                ((Integer) obj2).getClass();
                t.s((y) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 24:
                ((Integer) obj2).getClass();
                com.facebook.appevents.iap.t.h((e0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 25:
                ((Integer) obj2).getClass();
                com.facebook.appevents.iap.t.k((in.swiggy.android.widget.dish.compose.kit.h0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 26:
                in.swiggy.android.widget.dynamic.widget.compose.kit.c cVar3 = (in.swiggy.android.widget.dynamic.widget.compose.kit.c) obj3;
                m mVar3 = (m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    int i9 = 0;
                    for (Object obj5 : cVar3.f71241a) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            a0.p();
                            throw null;
                        }
                        in.swiggy.android.widget.dynamic.widget.compose.e.a((in.swiggy.android.widget.dynamic.widget.compose.kit.a) obj5, i0Var3, 0);
                        if (i9 < cVar3.f71241a.size() - 1) {
                            i0Var3.j0(1219973294);
                            in.swiggy.android.widget.dynamic.widget.compose.kit.b bVar6 = cVar3.b;
                            if (bVar6 == null) {
                                i0Var3.j0(-835533549);
                            } else {
                                i0Var3.j0(-835533548);
                                in.swiggy.android.widget.dynamic.widget.compose.e.b(bVar6, i0Var3, 0);
                            }
                            i0Var3.s(false);
                        } else {
                            i0Var3.j0(-837616376);
                        }
                        i0Var3.s(false);
                        i9 = i10;
                    }
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.dynamic.widget.compose.e.b((in.swiggy.android.widget.dynamic.widget.compose.kit.b) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 28:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.entity.masthead.compose.m.c((in.swiggy.android.widget.entity.masthead.compose.kit.j) obj3, (m) obj, androidx.compose.runtime.j.t(9));
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                com.payu.otpparser.d.l((l1) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ e(Object obj, int i2, int i3) {
        this.f58038a = i3;
        this.b = obj;
    }
}
