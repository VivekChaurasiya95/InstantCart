package androidx.compose.material;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.databinding.ObservableBoolean;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.AbstractC0233r;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.accounts.fragment.AccountFragment;
import in.swiggy.android.activities.AddressActivityV5;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.activities.RequestAddressActivity;
import in.swiggy.android.activities.SearchLocationActivityV3;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import in.swiggy.android.addresskit.models.AddressPageMetaData;
import in.swiggy.android.apputils.AddressTwoStepScreen1Configuration;
import in.swiggy.android.apputils.PickLocationConfiguration;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.DocPreviewRouteItem;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.discovery.fragment.HomeDiscoveryFragment;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.feature.chatbubble.v2.FloatingBubbleServiceV2;
import in.swiggy.android.feature.kycDownloader.KycDownloaderBottomSheetFragment;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.feature.userConsent.ui.ConsentSnackBarUiState;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.print.data.DocumentMetaInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5700a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k0(Object obj, int i2) {
        this.f5700a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0260  */
    /* JADX WARN: Code duplicated, block: B:124:0x0264  */
    /* JADX WARN: Code duplicated, block: B:76:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0171  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v2, types: [in.swiggy.dls.componentkit.snackbar.datamodels.e] */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        Intent intent;
        Intent intent2;
        String name;
        String name2;
        String str;
        Integer numValueOf;
        String string;
        String str2;
        Object value;
        int i2 = this.f5700a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.foundation.interaction.k kVar = (androidx.compose.foundation.interaction.k) obj;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                if (kVar instanceof androidx.compose.foundation.interaction.i) {
                    snapshotStateList.add(kVar);
                } else if (kVar instanceof androidx.compose.foundation.interaction.j) {
                    snapshotStateList.remove(((androidx.compose.foundation.interaction.j) kVar).f3507a);
                } else if (kVar instanceof androidx.compose.foundation.interaction.f) {
                    snapshotStateList.add(kVar);
                } else if (kVar instanceof androidx.compose.foundation.interaction.g) {
                    snapshotStateList.remove(((androidx.compose.foundation.interaction.g) kVar).f3506a);
                } else if (kVar instanceof androidx.compose.foundation.interaction.n) {
                    snapshotStateList.add(kVar);
                } else if (kVar instanceof androidx.compose.foundation.interaction.o) {
                    snapshotStateList.remove(((androidx.compose.foundation.interaction.o) kVar).f3511a);
                } else if (kVar instanceof androidx.compose.foundation.interaction.m) {
                    snapshotStateList.remove(((androidx.compose.foundation.interaction.m) kVar).f3509a);
                }
                return Unit.f87273a;
            case 1:
                ((androidx.compose.runtime.u1) ((androidx.compose.runtime.t1) obj2)).setValue(obj);
                return Unit.f87273a;
            case 2:
                ((androidx.compose.ui.platform.a2) obj2).f7996c.j(((Number) obj).floatValue());
                return Unit.f87273a;
            case 3:
                androidx.databinding.d0 d0Var = ((androidx.databinding.a0) obj2).f10112c;
                androidx.databinding.z zVar = (androidx.databinding.z) d0Var.get();
                if (zVar == null) {
                    d0Var.a();
                }
                if (zVar != null) {
                    zVar.o(d0Var.b, 0, d0Var.f10123c);
                }
                return Unit.f87273a;
            case 4:
                AddressFormFocusField addressFormFocusField = (AddressFormFocusField) obj;
                in.swiggy.address.formV2.ui.l lVar = (in.swiggy.address.formV2.ui.l) obj2;
                lVar.getClass();
                addressFormFocusField.getClass();
                ((androidx.compose.runtime.w2) lVar.f28265i).setValue(addressFormFocusField);
                return Unit.f87273a;
            case 5:
                in.swiggy.android.apputils.appUpdate.d dVar2 = (in.swiggy.android.apputils.appUpdate.d) obj;
                if (dVar2 instanceof in.swiggy.android.apputils.appUpdate.a) {
                    int i3 = AccountFragment.U1;
                    int i4 = ((in.swiggy.android.apputils.appUpdate.a) dVar2).f30278a.f22672a;
                    in.swiggy.android.commons.utils.w.e("AccountFragment", "onStateUpdate: " + i4);
                    AccountFragment accountFragment = (AccountFragment) obj2;
                    if (i4 == 1) {
                        ((in.swiggy.android.accounts.viewmodel.m) accountFragment.u1()).v2 = true;
                    }
                    if (i4 == 2) {
                        ((in.swiggy.android.accounts.viewmodel.m) accountFragment.u1()).v2 = true;
                        in.swiggy.android.constants.f.f39055c = true;
                    }
                    if (i4 == 11) {
                        in.swiggy.android.constants.f.f39055c = false;
                        in.swiggy.android.constants.f.b = true;
                        ((in.swiggy.android.accounts.viewmodel.m) accountFragment.u1()).v2 = false;
                        in.swiggy.android.accounts.viewmodel.m mVar = (in.swiggy.android.accounts.viewmodel.m) accountFragment.u1();
                        in.swiggy.android.analytics.interfaces.a aVarB4 = mVar.b4();
                        mVar.S.getClass();
                        mVar.b4().a(aVarB4.t("ux4-home-page", "impression-app-update-downloaded", String.valueOf(1895), 9999));
                    }
                    if (i4 == 3) {
                        in.swiggy.android.accounts.viewmodel.m mVar2 = (in.swiggy.android.accounts.viewmodel.m) accountFragment.u1();
                        in.swiggy.android.analytics.interfaces.a aVarB5 = mVar2.b4();
                        mVar2.S.getClass();
                        mVar2.b4().a(aVarB5.t("ux4-home-page", "impression-app-update-installed", String.valueOf(1895), 9999));
                    }
                    if (i4 == 5) {
                        ((in.swiggy.android.accounts.viewmodel.m) accountFragment.u1()).v2 = false;
                    }
                    in.swiggy.android.accounts.viewmodel.m mVar3 = (in.swiggy.android.accounts.viewmodel.m) accountFragment.u1();
                    mVar3.getClass();
                    if (i4 != mVar3.r2) {
                        mVar3.r2 = i4;
                        String string2 = mVar3.f4().getString(in.swiggy.android.accounts.h.app_settings_in_app_update_available_title);
                        String strG5 = mVar3.G5(i4);
                        String str3 = (String) mVar3.q2.b;
                        mVar3.G2 = new in.swiggy.android.accounts.inappupdate.a(string2, strG5, str3 == null ? "" : str3, mVar3.D, mVar3.v2, mVar3.M, mVar3.J);
                        mVar3.t4();
                    }
                }
                return Unit.f87273a;
            case 6:
                in.swiggy.address.v5.ui.externalNavigation.a aVar = (in.swiggy.address.v5.ui.externalNavigation.a) obj;
                AddressActivityV5 addressActivityV5 = (AddressActivityV5) obj2;
                if (!(aVar instanceof in.swiggy.address.v5.ui.externalNavigation.f)) {
                    if (aVar instanceof in.swiggy.address.v5.ui.externalNavigation.c) {
                        addressActivityV5.finish();
                    } else if (aVar instanceof in.swiggy.address.v5.ui.externalNavigation.b) {
                        addressActivityV5.setResult(-1, new Intent());
                        addressActivityV5.finish();
                    } else if (aVar instanceof in.swiggy.address.v5.ui.externalNavigation.g) {
                        in.swiggy.address.v5.ui.externalNavigation.g gVar = (in.swiggy.address.v5.ui.externalNavigation.g) aVar;
                        Address address = gVar.f29052a;
                        AddressPageMetaData addressPageMetaData = gVar.b;
                        in.swiggy.android.utils.c.o(addressActivityV5, addressActivityV5.v, in.swiggy.android.utils.c.b(address.t1(), address.getId(), addressActivityV5.x, addressPageMetaData.getSource(), addressPageMetaData.getGooglePlaceId(), addressPageMetaData.getSearchedLocationData(), gVar.f29053c, addressPageMetaData.isEditMode(), (String) addressActivityV5.C0().f28987g.getF87262a(), null, null, false, null, 7680), -1);
                    } else if (aVar instanceof in.swiggy.address.v5.ui.externalNavigation.d) {
                        in.swiggy.address.v5.ui.externalNavigation.d dVar3 = (in.swiggy.address.v5.ui.externalNavigation.d) aVar;
                        Address address2 = dVar3.f29049a;
                        AddressFormConfig addressFormConfig = new AddressFormConfig(address2.t1(), address2.getId(), null, "", null, dVar3.b.getSearchedLocationData(), null, false, null, null, null, null, null, 8132, null);
                        Intent intent3 = new Intent();
                        intent3.putExtra("extra_address_form_config", addressFormConfig);
                        addressActivityV5.setResult(-1, intent3);
                        addressActivityV5.finish();
                    } else {
                        if (!(aVar instanceof in.swiggy.address.v5.ui.externalNavigation.e)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        int i5 = AddressActivityV5.y;
                        try {
                            intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.parse("package:" + addressActivityV5.getPackageName()));
                        } catch (ActivityNotFoundException e2) {
                            Intent intent4 = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                            in.swiggy.android.commons.utils.w.l("PermissionsUtil", e2);
                            intent = intent4;
                        }
                        addressActivityV5.w.a(intent);
                    }
                    break;
                } else {
                    in.swiggy.android.utils.c.r(addressActivityV5, addressActivityV5.u, 147, addressActivityV5.x, 296);
                }
                return Unit.f87273a;
            case 7:
                CouponLessCroutonData couponLessCroutonData = (CouponLessCroutonData) ((in.swiggy.android.commons.utils.l) obj).a();
                if (couponLessCroutonData != null) {
                    int i6 = QuickOverlayActivity.L;
                    in.swiggy.android.activityservices.impl.quickOverlayAnimation.g gVarW0 = ((QuickOverlayActivity) obj2).W0();
                    QuickOverlayActivity quickOverlayActivity = gVarW0.f29903a;
                    try {
                        if (quickOverlayActivity.getSupportFragmentManager().findFragmentByTag("CouponLessOfferSuccessFragment") == null) {
                            String str4 = gVarW0.f29905d;
                            CouponLessOfferSuccessFragment couponLessOfferSuccessFragment = new CouponLessOfferSuccessFragment();
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("KEY_COUPON_LESS_CROUTON_DATA", couponLessCroutonData);
                            String str5 = !StringsKt.T(str4) ? str4 : null;
                            if (str5 != null) {
                                bundle.putString("KEY_SCREEN_NAME", str5);
                            }
                            couponLessOfferSuccessFragment.setArguments(bundle);
                            androidx.fragment.app.q1 q1VarBeginTransaction = quickOverlayActivity.getSupportFragmentManager().beginTransaction();
                            q1VarBeginTransaction.g(0, couponLessOfferSuccessFragment, "CouponLessOfferSuccessFragment", 1);
                            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                            break;
                        }
                    } catch (Exception e3) {
                        in.swiggy.android.commons.utils.w.h("CouponLessOfferSuccessFragment", e3.getMessage());
                    }
                }
                return Unit.f87273a;
            case 8:
                in.swiggy.address.requestAddress.navigation.e eVar = (in.swiggy.address.requestAddress.navigation.e) obj;
                RequestAddressActivity requestAddressActivity = (RequestAddressActivity) obj2;
                if (Intrinsics.e(eVar, in.swiggy.address.requestAddress.navigation.a.f28400a)) {
                    if (requestAddressActivity.f29813l == null) {
                        Intrinsics.l("addAddressEntryPoints");
                        throw null;
                    }
                    androidx.activity.result.b bVar = requestAddressActivity.r;
                    in.swiggy.android.commons.utils.a aVar2 = requestAddressActivity.n;
                    if (aVar2 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar2).a();
                    appTypeA.getClass();
                    BusinessLine businessLine = com.bumptech.glide.d.c0(appTypeA) ? BusinessLine.Instamart : BusinessLine.Food;
                    bVar.getClass();
                    businessLine.getClass();
                    in.swiggy.android.utils.c.m(requestAddressActivity, bVar, new AddressTwoStepScreen1Configuration(true, false, false, "request-address", null, null, 1008), 155, null, null, null, businessLine, 64);
                } else if (Intrinsics.e(eVar, in.swiggy.address.requestAddress.navigation.b.f28401a)) {
                    requestAddressActivity.finish();
                } else {
                    if (!Intrinsics.e(eVar, in.swiggy.address.requestAddress.navigation.c.f28402a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    requestAddressActivity.setResult(-1);
                    requestAddressActivity.finish();
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.address.searchLocation.service.navigation.m mVar4 = (in.swiggy.address.searchLocation.service.navigation.m) obj;
                SearchLocationActivityV3 searchLocationActivityV3 = (SearchLocationActivityV3) obj2;
                if (Intrinsics.e(mVar4, in.swiggy.address.searchLocation.service.navigation.c.f28515a)) {
                    searchLocationActivityV3.finish();
                } else if (Intrinsics.e(mVar4, in.swiggy.address.searchLocation.service.navigation.d.f28516a)) {
                    searchLocationActivityV3.setResult(-1);
                    searchLocationActivityV3.finish();
                } else if (Intrinsics.e(mVar4, in.swiggy.address.searchLocation.service.navigation.g.f28519a)) {
                    dagger.a aVar3 = searchLocationActivityV3.f29819k;
                    if (aVar3 == null) {
                        Intrinsics.l("bottomBarNavigator");
                        throw null;
                    }
                    Object obj3 = aVar3.get();
                    obj3.getClass();
                    in.swiggy.android.deeplink.interfaces.a aVar4 = (in.swiggy.android.deeplink.interfaces.a) obj3;
                    dagger.a aVar5 = searchLocationActivityV3.f29820l;
                    if (aVar5 == null) {
                        Intrinsics.l("deeplinkProcessor");
                        throw null;
                    }
                    Object obj4 = aVar5.get();
                    obj4.getClass();
                    io.reactivex.processors.a aVar6 = (io.reactivex.processors.a) obj4;
                    dagger.a aVar7 = searchLocationActivityV3.o;
                    if (aVar7 == null) {
                        Intrinsics.l("referrerProcessor");
                        throw null;
                    }
                    Object obj5 = aVar7.get();
                    obj5.getClass();
                    io.reactivex.processors.a aVar8 = (io.reactivex.processors.a) obj5;
                    dagger.a aVar9 = searchLocationActivityV3.q;
                    if (aVar9 == null) {
                        Intrinsics.l("mSharedPreferences");
                        throw null;
                    }
                    Object obj6 = aVar9.get();
                    obj6.getClass();
                    SharedPreferences sharedPreferences = (SharedPreferences) obj6;
                    dagger.a aVar10 = searchLocationActivityV3.p;
                    if (aVar10 == null) {
                        Intrinsics.l("deepLinkHandler");
                        throw null;
                    }
                    Object obj7 = aVar10.get();
                    obj7.getClass();
                    in.swiggy.android.utils.c.q(searchLocationActivityV3, aVar4, aVar6, aVar8, sharedPreferences, (in.swiggy.android.deeplink.c) obj7);
                } else if (Intrinsics.e(mVar4, in.swiggy.address.searchLocation.service.navigation.f.f28518a)) {
                    int i7 = SearchLocationActivityV3.B;
                    try {
                        intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + searchLocationActivityV3.getPackageName()));
                    } catch (ActivityNotFoundException e4) {
                        Intent intent5 = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                        in.swiggy.android.commons.utils.w.l("PermissionsUtil", e4);
                        intent2 = intent5;
                    }
                    searchLocationActivityV3.w.a(intent2);
                    break;
                } else if (Intrinsics.e(mVar4, in.swiggy.address.searchLocation.service.navigation.a.f28513a)) {
                    in.swiggy.android.utils.c.m(searchLocationActivityV3, searchLocationActivityV3.x, new AddressTwoStepScreen1Configuration(true, false, false, "location-search", null, null, 1008), 155, null, null, null, searchLocationActivityV3.C0().K3(), 64);
                } else if (mVar4 instanceof in.swiggy.address.searchLocation.service.navigation.b) {
                    in.swiggy.android.utils.c.m(searchLocationActivityV3, searchLocationActivityV3.x, new AddressTwoStepScreen1Configuration(false, true, false, "location-search", null, null, 1008), 156, null, ((in.swiggy.address.searchLocation.service.navigation.b) mVar4).f28514a, null, searchLocationActivityV3.C0().K3(), 64);
                } else if (mVar4 instanceof in.swiggy.address.searchLocation.service.navigation.h) {
                    in.swiggy.address.searchLocation.service.navigation.h hVar = (in.swiggy.address.searchLocation.service.navigation.h) mVar4;
                    in.swiggy.android.utils.c.m(searchLocationActivityV3, searchLocationActivityV3.x, new PickLocationConfiguration(hVar.f28520a, hVar.b, hVar.f28521c, hVar.f28522d), 145, null, null, null, searchLocationActivityV3.C0().K3(), 64);
                } else if (mVar4 instanceof in.swiggy.address.searchLocation.service.navigation.k) {
                    Intent intent6 = new Intent();
                    in.swiggy.address.searchLocation.service.navigation.k kVar2 = (in.swiggy.address.searchLocation.service.navigation.k) mVar4;
                    intent6.putExtra("pickCurrentLocation", kVar2.f28525a);
                    intent6.putExtra("placeId", kVar2.b);
                    intent6.putExtra("place_area_name", kVar2.f28526c);
                    intent6.putExtra("place_searched_string", kVar2.f28527d);
                    searchLocationActivityV3.setResult(-1, intent6);
                    searchLocationActivityV3.finish();
                } else {
                    if (!Intrinsics.e(mVar4, in.swiggy.address.searchLocation.service.navigation.e.f28517a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    int i8 = AccountContainerActivity.C;
                    searchLocationActivityV3.y.a(new Intent(searchLocationActivityV3, (Class<?>) AccountContainerActivity.class));
                }
                return Unit.f87273a;
            case 10:
                in.swiggy.android.tejas.feature.chathead.f fVar = (in.swiggy.android.tejas.feature.chathead.f) obj;
                in.swiggy.android.mvvm.home.f1 f1Var = (in.swiggy.android.mvvm.home.f1) ((in.swiggy.android.mvvm.home.e1) obj2).f57568a;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.tejas.feature.chathead.k) {
                    f1Var.getClass();
                    in.swiggy.android.tejas.feature.chathead.models.b bVar2 = (in.swiggy.android.tejas.feature.chathead.models.b) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.feature.chathead.k) fVar).a()).getData();
                    in.swiggy.android.feature.chatbubble.a.d(bVar2 != null ? bVar2.getAggregation() : null);
                    f1Var.f57572c.edit().putString("multi_chat_data", kotlin.jvm.internal.m.t().c(in.swiggy.android.feature.chatbubble.a.a())).apply();
                    if (!in.swiggy.android.mvvm.home.f1.f57570f) {
                        f1Var.f57574e.a(in.swiggy.android.mvvm.home.s0.f57607a);
                    }
                } else if (fVar instanceof in.swiggy.android.tejas.feature.chathead.j) {
                    f1Var.a();
                    f1Var.b();
                    f1Var.f57574e.a(in.swiggy.android.mvvm.home.y0.f57875a);
                } else if (fVar instanceof in.swiggy.android.tejas.feature.chathead.i) {
                    f1Var.a();
                } else if (fVar instanceof in.swiggy.android.tejas.feature.chathead.g) {
                    in.swiggy.android.tejas.feature.chathead.g gVar2 = (in.swiggy.android.tejas.feature.chathead.g) fVar;
                    if (gVar2.a() instanceof in.swiggy.android.tejas.commons.error.g) {
                        in.swiggy.android.tejas.commons.error.s sVarA = gVar2.a();
                        sVarA.getClass();
                        String strB = ((in.swiggy.android.tejas.commons.error.g) sVarA).b();
                        if (strB != null) {
                            if (in.swiggy.android.mvvm.home.e1.class.isAnonymousClass()) {
                                name2 = in.swiggy.android.mvvm.home.e1.class.getName();
                                if (name2.length() > 23) {
                                    name2 = name2.substring(name2.length() - 23, name2.length());
                                }
                            } else {
                                name2 = in.swiggy.android.mvvm.home.e1.class.getSimpleName();
                                if (name2.length() > 23) {
                                    name2 = name2.substring(0, 23);
                                }
                            }
                            in.swiggy.android.commons.utils.w.l(name2, new Throwable(strB));
                        }
                    }
                    f1Var.a();
                } else if (fVar instanceof in.swiggy.android.tejas.feature.chathead.e) {
                    if (in.swiggy.android.mvvm.home.e1.class.isAnonymousClass()) {
                        name = in.swiggy.android.mvvm.home.e1.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = in.swiggy.android.mvvm.home.e1.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    in.swiggy.android.commons.utils.w.l(name, ((in.swiggy.android.tejas.feature.chathead.e) fVar).a().a());
                    f1Var.b();
                    f1Var.a();
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j jVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j) obj2;
                if (!jVar.v) {
                    return Unit.f87273a;
                }
                in.swiggy.android.imCart.data.l lVarV3 = jVar.V3();
                if (lVarV3 == null) {
                    return Unit.f87273a;
                }
                jVar.v = false;
                String itemId = lVarV3.f52274c.getItemId();
                jVar.u = itemId;
                String str6 = lVarV3.f52276e;
                in.swiggy.android.compose.instamart.giftcard.customization.a aVar11 = jVar.f33372l;
                aVar11.getClass();
                itemId.getClass();
                str6.getClass();
                aVar11.f33183f = itemId;
                aVar11.f33184g = str6;
                jVar.S3();
                return Unit.f87273a;
            case 12:
                if (((in.swiggy.android.compose.instamart.print.viewmodel.v) obj) instanceof in.swiggy.android.compose.instamart.print.viewmodel.m) {
                    ((in.swiggy.android.compose.navigation.e) obj2).b();
                }
                return Unit.f87273a;
            case 13:
                Object objA = ((q3) obj2).a((String) obj, null, SnackbarDuration.Short, dVar);
                return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
            case 14:
                in.swiggy.android.compose.instamart.print.result.a aVar12 = (in.swiggy.android.compose.instamart.print.result.a) obj;
                in.swiggy.android.compose.instamart.print.viewmodel.k kVar3 = (in.swiggy.android.compose.instamart.print.viewmodel.k) obj2;
                kVar3.o4(aVar12.b);
                ArrayList arrayList = aVar12.f33589a;
                if (arrayList.isEmpty()) {
                    return Unit.f87273a;
                }
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
                for (Iterator it = arrayList.iterator(); it.hasNext(); it = it) {
                    DocPreviewRouteItem docPreviewRouteItem = (DocPreviewRouteItem) it.next();
                    in.swiggy.android.feature.print.d dVar4 = kVar3.f33695e;
                    DocumentMetaInfo documentMetaInfo = new DocumentMetaInfo(docPreviewRouteItem.f33910f, docPreviewRouteItem.f33911g, docPreviewRouteItem.f33907c, docPreviewRouteItem.b, docPreviewRouteItem.f33908d, docPreviewRouteItem.f33909e, docPreviewRouteItem.f33906a, docPreviewRouteItem.f33912h, docPreviewRouteItem.f33913i, docPreviewRouteItem.f33914j);
                    dVar4.getClass();
                    arrayList2.add(in.swiggy.android.feature.print.d.a(documentMetaInfo));
                }
                Collection collectionValues = kVar3.f33694d.f49719f.values();
                collectionValues.getClass();
                ArrayList arrayList3 = new ArrayList(collectionValues);
                arrayList3.addAll(arrayList2);
                in.swiggy.android.tejas.feature.print.a aVar13 = (in.swiggy.android.tejas.feature.print.a) CollectionsKt.firstOrNull(arrayList2);
                kVar3.L = aVar13 != null ? aVar13.b() : null;
                Object objX3 = in.swiggy.android.compose.instamart.print.viewmodel.k.X3(kVar3, arrayList3, dVar, 6);
                return objX3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objX3 : Unit.f87273a;
            case 15:
                List list = (List) obj;
                in.swiggy.android.compose.mrocart.x xVar = (in.swiggy.android.compose.mrocart.x) obj2;
                list.getClass();
                xVar.t(xVar.a(list));
                return Unit.f87273a;
            case 16:
                in.swiggy.android.compose.search.presearch.i iVar = (in.swiggy.android.compose.search.presearch.i) obj2;
                if (!iVar.f36474e && Intrinsics.e(iVar.f36475f, in.swiggy.android.compose.search.core.b1.f36082a)) {
                    iVar.f36480k.h();
                }
                return Unit.f87273a;
            case 17:
                ((in.swiggy.android.compose.search.state.h) obj2).f37508d.k(null);
                return Unit.f87273a;
            case 18:
                in.swiggy.android.compose.search.contract.n nVar = (in.swiggy.android.compose.search.contract.n) obj;
                in.swiggy.android.compose.search.suggestion.k kVar4 = (in.swiggy.android.compose.search.suggestion.k) obj2;
                if (kVar4.W3()) {
                    kVar4.u.m(nVar);
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj2, Haptic.Weak);
                return Unit.f87273a;
            case 20:
                HomeDiscoveryFragment homeDiscoveryFragment = (HomeDiscoveryFragment) obj2;
                if (((in.swiggy.android.apputils.network.d) obj) instanceof in.swiggy.android.apputils.network.a) {
                    in.swiggy.android.discovery.pageviewmodels.c0 c0Var = (in.swiggy.android.discovery.pageviewmodels.c0) homeDiscoveryFragment.u1();
                    in.swiggy.android.searchresults.f fVar2 = homeDiscoveryFragment.p1;
                    if (fVar2 == null) {
                        Intrinsics.l("networkStatusListener");
                        throw null;
                    }
                    c0Var.L4(fVar2);
                }
                return Unit.f87273a;
            case 21:
                in.swiggy.android.overlays.l lVar2 = (in.swiggy.android.overlays.l) obj;
                if (lVar2 instanceof in.swiggy.android.overlays.k) {
                    in.swiggy.android.discovery.gifting.f fVar3 = (in.swiggy.android.discovery.gifting.f) obj2;
                    if (!fVar3.r) {
                        Pair pair = new Pair("bl", "GIFTING");
                        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar14 = fVar3.c().n;
                        Pair pair2 = new Pair("subtext", aVar14 != null ? aVar14.f61459c : null);
                        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar15 = fVar3.c().n;
                        LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(pair, pair2, new Pair("shipmentID", aVar15 != null ? aVar15.f61458a : null));
                        in.swiggy.android.analytics.interfaces.a aVar16 = fVar3.f41976e;
                        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar17 = fVar3.c().n;
                        fVar3.f41976e.a(aVar16.v(9999, "GIFTING", "impression-tracking-hud", (aVar17 == null || (str = aVar17.f61458a) == null) ? "-" : str, linkedHashMapI));
                        fVar3.r = true;
                    }
                } else if (!(lVar2 instanceof in.swiggy.android.overlays.j)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                return Unit.f87273a;
            case 22:
                in.swiggy.android.overlays.l lVar3 = (in.swiggy.android.overlays.l) obj;
                in.swiggy.android.discovery.services.y yVar = (in.swiggy.android.discovery.services.y) obj2;
                if (!(lVar3 instanceof in.swiggy.android.overlays.k) && !(lVar3 instanceof in.swiggy.android.overlays.j)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                if (yVar.f42432a.L1()) {
                    yVar.A(true);
                } else {
                    yVar.A(false);
                }
                return Unit.f87273a;
            case 23:
                in.swiggy.android.commonsFeature.floatingbubble.b bVar3 = (in.swiggy.android.commonsFeature.floatingbubble.b) obj;
                if (bVar3 != null) {
                    FloatingBubbleServiceV2 floatingBubbleServiceV2 = (FloatingBubbleServiceV2) obj2;
                    int i9 = FloatingBubbleServiceV2.o;
                    if (floatingBubbleServiceV2.f47874d != null) {
                        ((androidx.compose.runtime.w2) floatingBubbleServiceV2.n).setValue(bVar3);
                        if (bVar3.f32060a != 0 && !in.swiggy.android.feature.chatbubble.v2.manager.b.f47915m) {
                            LynxActivity.Companion.getClass();
                            if (LynxActivity.q3) {
                                if (in.swiggy.android.feature.chatbubble.v2.manager.b.n) {
                                    floatingBubbleServiceV2.b();
                                }
                            } else if (!in.swiggy.android.feature.chatbubble.v2.manager.b.n) {
                                floatingBubbleServiceV2.d();
                            }
                        } else if (in.swiggy.android.feature.chatbubble.v2.manager.b.n) {
                            floatingBubbleServiceV2.b();
                        }
                    }
                }
                return Unit.f87273a;
            case 24:
                in.swiggy.android.commonsFeature.floatingbubble.b bVar4 = (in.swiggy.android.commonsFeature.floatingbubble.b) obj;
                if (bVar4 != null) {
                    in.swiggy.android.feature.chatbubble.v2.e eVar2 = (in.swiggy.android.feature.chatbubble.v2.e) obj2;
                    eVar2.f47898k = bVar4.f32064f;
                    eVar2.f47899l = bVar4.f32065g;
                    String str7 = bVar4.f32061c;
                    eVar2.f47900m = str7 != null ? str7 : "";
                    eVar2.n = bVar4.f32060a;
                    eVar2.o = bVar4.b;
                }
                return Unit.f87273a;
            case 25:
                ((in.swiggy.android.feature.dbbpopup.view.utils.timer.a) obj2).f48427a.invoke();
                return Unit.f87273a;
            case 26:
                in.swiggy.android.feature.kycDownloader.a aVar18 = (in.swiggy.android.feature.kycDownloader.a) obj;
                KycDownloaderBottomSheetFragment kycDownloaderBottomSheetFragment = (KycDownloaderBottomSheetFragment) obj2;
                if (Intrinsics.e(aVar18, in.swiggy.android.feature.kycDownloader.a.b)) {
                    kycDownloaderBottomSheetFragment.dismissAllowingStateLoss();
                } else if (!Intrinsics.e(aVar18, in.swiggy.android.feature.kycDownloader.a.f49216c)) {
                    if (Intrinsics.e(aVar18, in.swiggy.android.feature.kycDownloader.a.f49217d)) {
                        kycDownloaderBottomSheetFragment.w1();
                    } else {
                        if (!Intrinsics.e(aVar18, in.swiggy.android.feature.kycDownloader.a.f49215a)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        kycDownloaderBottomSheetFragment.getParentFragmentManager().setFragmentResult("downlod_hyperverge", com.facebook.appevents.cloudbridge.c.g(new Pair("download_result", "successs")));
                        kycDownloaderBottomSheetFragment.dismissAllowingStateLoss();
                    }
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ConsentSnackBarUiState consentSnackBarUiState = (ConsentSnackBarUiState) obj;
                if (consentSnackBarUiState != null) {
                    UserPhoneNumberConsentActivity userPhoneNumberConsentActivity = (UserPhoneNumberConsentActivity) obj2;
                    in.swiggy.dls.componentkit.snackbar.helpers.e eVar3 = userPhoneNumberConsentActivity.z;
                    if (eVar3 != null) {
                        eVar3.b();
                    }
                    int[] iArr = in.swiggy.android.feature.userConsent.c.f50542a;
                    int i10 = iArr[consentSnackBarUiState.ordinal()];
                    if (i10 == 1) {
                        numValueOf = Integer.valueOf(in.swiggy.android.apputils.u.green_tick_circular);
                    } else if (i10 != 2) {
                        numValueOf = i10 != 3 ? null : Integer.valueOf(AbstractC0233r.ic_error_filled_round);
                    } else {
                        numValueOf = Integer.valueOf(AbstractC0233r.ic_info_filled_round_white);
                    }
                    if (numValueOf != null) {
                        Drawable drawable = userPhoneNumberConsentActivity.getDrawable(numValueOf.intValue());
                        int i11 = iArr[consentSnackBarUiState.ordinal()];
                        if (i11 == 1) {
                            in.swiggy.android.mvvm.services.k kVar5 = userPhoneNumberConsentActivity.x;
                            if (kVar5 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            string = kVar5.getString(in.swiggy.android.w.contact_sharing_enabled);
                        } else if (i11 != 2) {
                            if (i11 != 3) {
                                str2 = "";
                            } else {
                                in.swiggy.android.mvvm.services.k kVar6 = userPhoneNumberConsentActivity.x;
                                if (kVar6 == null) {
                                    Intrinsics.l("resourceService");
                                    throw null;
                                }
                                string = kVar6.getString(in.swiggy.android.w.contact_sharing_failure);
                            }
                            if (!StringsKt.T(StringsKt.u0(str2).toString())) {
                                in.swiggy.dls.componentkit.snackbar.datamodels.g gVar3 = new in.swiggy.dls.componentkit.snackbar.datamodels.g(str2, (in.swiggy.dls.componentkit.snackbar.datamodels.e) (drawable != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, new in.swiggy.android.feature.rating.sampling.ui.c(15)) : null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, false, new in.swiggy.android.dls.a(str2, ""), 84);
                                View view = ((in.swiggy.android.databinding.j) userPhoneNumberConsentActivity.C0()).f10142e;
                                view.getClass();
                                in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view, gVar3, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                                userPhoneNumberConsentActivity.z = eVarE;
                                eVarE.c();
                            }
                        } else {
                            in.swiggy.android.mvvm.services.k kVar7 = userPhoneNumberConsentActivity.x;
                            if (kVar7 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            string = kVar7.getString(in.swiggy.android.w.contact_sharing_disabled);
                        }
                        str2 = string;
                        if (!StringsKt.T(StringsKt.u0(str2).toString())) {
                            in.swiggy.dls.componentkit.snackbar.datamodels.g gVar4 = new in.swiggy.dls.componentkit.snackbar.datamodels.g(str2, (in.swiggy.dls.componentkit.snackbar.datamodels.e) (drawable != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, new in.swiggy.android.feature.rating.sampling.ui.c(15)) : null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, false, new in.swiggy.android.dls.a(str2, ""), 84);
                            View view2 = ((in.swiggy.android.databinding.j) userPhoneNumberConsentActivity.C0()).f10142e;
                            view2.getClass();
                            in.swiggy.dls.componentkit.snackbar.helpers.e eVarE2 = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view2, gVar4, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                            userPhoneNumberConsentActivity.z = eVarE2;
                            eVarE2.c();
                        }
                    }
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                in.swiggy.android.feature.userConsent.viewModel.c cVar = (in.swiggy.android.feature.userConsent.viewModel.c) obj2;
                ObservableBoolean observableBoolean = cVar.f50569j;
                if (fVar4 instanceof in.swiggy.android.tejas.h) {
                    in.swiggy.android.tejas.feature.userConsent.model.d dVarA = ((in.swiggy.android.tejas.feature.userConsent.model.a) ((in.swiggy.android.tejas.h) fVar4).c()).a();
                    boolean zA = dVarA != null ? dVarA.a() : false;
                    dagger.a aVar19 = cVar.f50566g;
                    if (aVar19 == null) {
                        Intrinsics.l("userDetailsUseCase");
                        throw null;
                    }
                    String strE = ((in.swiggy.android.dataencryption.userdetails.g) aVar19.get()).e();
                    dagger.a aVar20 = cVar.f50566g;
                    if (aVar20 == null) {
                        Intrinsics.l("userDetailsUseCase");
                        throw null;
                    }
                    String strF = ((in.swiggy.android.dataencryption.userdetails.g) aVar20.get()).f();
                    in.swiggy.android.feature.userConsent.ui.a aVar21 = new in.swiggy.android.feature.userConsent.ui.a(false, false);
                    kotlinx.coroutines.flow.q0 q0Var = cVar.f50571l;
                    do {
                        value = q0Var.getValue();
                    } while (!q0Var.j(value, new in.swiggy.android.feature.userConsent.ui.c(strE, strF, zA, aVar21, true)));
                    observableBoolean.f(false);
                    cVar.R3();
                } else {
                    if (!(fVar4 instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    cVar.R3();
                    in.swiggy.android.mvvm.services.k kVar8 = cVar.f50567h;
                    if (kVar8 == null) {
                        Intrinsics.l("resourceService");
                        throw null;
                    }
                    String string3 = kVar8.getString(in.swiggy.android.commonsui.ui.n.we_are_unable_to_load_page_data);
                    in.swiggy.android.mvvm.services.k kVar9 = cVar.f50567h;
                    if (kVar9 == null) {
                        Intrinsics.l("resourceService");
                        throw null;
                    }
                    String string4 = kVar9.getString(in.swiggy.android.commonsui.ui.n.please_check_your_internet_connection);
                    in.swiggy.android.mvvm.services.k kVar10 = cVar.f50567h;
                    if (kVar10 == null) {
                        Intrinsics.l("resourceService");
                        throw null;
                    }
                    ((in.swiggy.android.viewmodelfactoryutils.f) cVar.f50570k.getF87262a()).Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.commonsui.ui.h.connection_error), string3, string4, kVar10.getString(in.swiggy.android.commonsui.ui.n.retry), new in.swiggy.android.customisationsheets.sheets.ui.f(cVar, 1));
                    observableBoolean.f(true);
                    cVar.S3().a(cVar.S3().g("cx_phone_consent_Screen", "error_dialogue", "-", "-"));
                }
                return Unit.f87273a;
        }
    }
}
