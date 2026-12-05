package in.swiggy.android.swiggylynx.ui.fragment.utils;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dataencryption.userdetails.g;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.permission.e;
import in.swiggy.android.swiggylynx.lynxFragment.d;
import in.swiggy.android.swiggylynx.plugin.modularsearch.c;
import in.swiggy.android.swiggylynx.plugin.overlayplugin.OverlayOpenResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.utils.s;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    /* JADX WARN: Type inference failed for: r7v1, types: [in.swiggy.android.swiggylynx.ui.fragment.utils.a] */
    public static final void a(final LynxFragment lynxFragment, String str, String str2, ArrayList arrayList, String str3, Map map, String str4, in.swiggy.android.commons.remoteConfig.a aVar, in.swiggy.android.repositories.address.a aVar2, g gVar) {
        String string;
        String string2;
        String string3;
        str.getClass();
        str2.getClass();
        map.getClass();
        gVar.getClass();
        SwiggyLynxWebView swiggyLynxWebViewV1 = lynxFragment.v1();
        io.reactivex.disposables.a aVarH1 = lynxFragment.H1();
        in.swiggy.android.swiggylynx.ui.fragment.di.a aVarW1 = lynxFragment.w1();
        Bundle arguments = lynxFragment.getArguments();
        String str5 = (arguments == null || (string3 = arguments.getString("orderJson")) == null) ? "" : string3;
        Bundle arguments2 = lynxFragment.getArguments();
        String str6 = (arguments2 == null || (string2 = arguments2.getString("launchScreen")) == null) ? "" : string2;
        Bundle arguments3 = lynxFragment.getArguments();
        String str7 = (arguments3 == null || (string = arguments3.getString("source")) == null) ? "" : string;
        in.swiggy.android.dependencyconfig.g gVarB1 = lynxFragment.B1();
        in.swiggy.android.repositories.interfaces.b bVar = lynxFragment.x1;
        if (bVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        in.swiggy.android.analytics.newrelic.b bVarD1 = lynxFragment.D1();
        com.google.net.cronet.okhttptransport.b bVar2 = lynxFragment.I1().f65999h;
        in.swiggy.android.commons.utils.a aVarT1 = lynxFragment.t1();
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lynxFragment);
        in.swiggy.android.feature.ozone.a aVar3 = lynxFragment.Z1;
        if (aVar3 == null) {
            Intrinsics.l("ozoneStorageManager");
            throw null;
        }
        s sVar = lynxFragment.i2;
        if (sVar == null) {
            Intrinsics.l("launcherIconsUtility");
            throw null;
        }
        e eVar = lynxFragment.H2;
        e eVar2 = lynxFragment.I2;
        e eVar3 = lynxFragment.M2;
        c0 c0Var = lynxFragment.k2;
        if (c0Var == null) {
            Intrinsics.l("swiggyDataSourceHandler");
            throw null;
        }
        e eVar4 = lynxFragment.O2;
        in.swiggy.android.swiggylocation.base.a aVar4 = lynxFragment.t2;
        if (aVar4 == null) {
            Intrinsics.l("addressPresentation");
            throw null;
        }
        k kVar = lynxFragment.v2;
        if (kVar == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        final int i2 = 0;
        arrayList.add(new d(lynxFragment, lynxFragment, aVarH1, str, str2, swiggyLynxWebViewV1, new Function0() { // from class: in.swiggy.android.swiggylynx.ui.fragment.utils.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                LynxFragment lynxFragment2 = lynxFragment;
                switch (i3) {
                    case 0:
                        lynxFragment2.e0();
                        break;
                    case 1:
                        lynxFragment2.e0();
                        break;
                    default:
                        Function0 function0C = lynxFragment2.E1().c();
                        if (function0C != null) {
                            function0C.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }, aVarW1, str6, str5, str7, gVarB1, bVar, bVarD1, bVar2, aVarT1, str3, lifecycleScope, aVar3, map, str4, sVar, eVar, eVar2, eVar3, eVar4, c0Var, aVar, aVar2, gVar, aVar4, kVar));
        FragmentActivity fragmentActivityRequireActivity = lynxFragment.requireActivity();
        fragmentActivityRequireActivity.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) fragmentActivityRequireActivity;
        SharedPreferences sharedPreferences = lynxFragment.w1().f65953e;
        String str8 = lynxFragment.j2;
        if (str8 == null) {
            Intrinsics.l("facebookAppId");
            throw null;
        }
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.d(appCompatActivity, sharedPreferences, str8));
        FragmentActivity fragmentActivityRequireActivity2 = lynxFragment.requireActivity();
        fragmentActivityRequireActivity2.getClass();
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.submitfeedback.d((AppCompatActivity) fragmentActivityRequireActivity2, lynxFragment.w1().f65959k, new LynxFragmentPluginHelperKt$initCorePlugin$1(1, lynxFragment, LynxFragment.class, "onSubmitFeedback", "onSubmitFeedback(Ljava/lang/String;)V", 0)));
        arrayList.add(new c());
        in.swiggy.android.swiggylynx.plugin.tns.a aVar5 = in.swiggy.android.swiggylynx.plugin.tns.b.Companion;
        IFeatureFlags iFeatureFlagsX1 = lynxFragment.x1();
        SharedPreferences sharedPreferencesF1 = lynxFragment.F1();
        in.swiggy.koordinates.compass.core.b bVarZ1 = lynxFragment.z1();
        in.swiggy.android.commons.utils.contextservice.c cVar = lynxFragment.c0;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        aVar5.getClass();
        in.swiggy.android.swiggylynx.plugin.tns.c cVarA = in.swiggy.android.swiggylynx.plugin.tns.a.a(iFeatureFlagsX1, sharedPreferencesF1, bVarZ1, cVar);
        if (cVarA != null) {
            arrayList.add(cVarA);
        }
        FragmentActivity fragmentActivityRequireActivity3 = lynxFragment.requireActivity();
        AppCompatActivity appCompatActivity2 = fragmentActivityRequireActivity3 instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivityRequireActivity3 : null;
        if (appCompatActivity2 != null) {
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.groupcart.b(lynxFragment.B1(), appCompatActivity2));
        }
        in.swiggy.android.swiggylynx.plugin.addressSorting.d dVar = in.swiggy.android.swiggylynx.plugin.addressSorting.e.Companion;
        IFeatureFlags iFeatureFlagsX2 = lynxFragment.x1();
        in.swiggy.android.swiggylynx.plugin.addressSorting.c cVar2 = lynxFragment.X1;
        if (cVar2 == null) {
            Intrinsics.l("addressSortingPluginMapper");
            throw null;
        }
        dVar.getClass();
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.addressSorting.a(iFeatureFlagsX2, cVar2));
        FragmentActivity fragmentActivityRequireActivity4 = lynxFragment.requireActivity();
        fragmentActivityRequireActivity4.getClass();
        AppCompatActivity appCompatActivity3 = (AppCompatActivity) fragmentActivityRequireActivity4;
        in.swiggy.android.dependencyconfig.g gVarB2 = lynxFragment.B1();
        io.reactivex.disposables.a aVarH2 = lynxFragment.H1();
        in.swiggy.android.repositories.interfaces.a aVar6 = lynxFragment.A0;
        if (aVar6 == null) {
            Intrinsics.l(LogSubCategory.Action.USER);
            throw null;
        }
        in.swiggy.android.swiggylynx.headers.b bVar3 = lynxFragment.I1().f65993a;
        aVarH2.getClass();
        bVar3.getClass();
        arrayList.add(new in.swiggy.android.swiggylynx.lynxFragment.c(appCompatActivity3, gVarB2, aVarH2, aVar6, bVar3));
        SharedPreferences sharedPreferences2 = lynxFragment.w1().f65953e;
        in.swiggy.android.repositories.interfaces.b bVar4 = lynxFragment.x1;
        if (bVar4 == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.dynamicXPWP.a(sharedPreferences2, bVar4));
        in.swiggy.android.cappingsdk.b bVar5 = lynxFragment.g2;
        if (bVar5 == null) {
            Intrinsics.l("frequencyCappingHelper");
            throw null;
        }
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.frequencyCapping.b(bVar5));
        in.swiggy.android.feature.ozone.a aVar7 = lynxFragment.Z1;
        if (aVar7 == null) {
            Intrinsics.l("ozoneStorageManager");
            throw null;
        }
        in.swiggy.android.commons.ozone.a aVar8 = lynxFragment.b2;
        if (aVar8 == null) {
            Intrinsics.l("ozoneTokenFetchAndRefreshManager");
            throw null;
        }
        FragmentActivity fragmentActivityRequireActivity5 = lynxFragment.requireActivity();
        fragmentActivityRequireActivity5.getClass();
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.ozone.d(aVar7, aVar8, (AppCompatActivity) fragmentActivityRequireActivity5));
        io.reactivex.processors.a aVar9 = lynxFragment.V1;
        if (aVar9 == null) {
            Intrinsics.l("quizFeedback");
            throw null;
        }
        FragmentActivity fragmentActivityRequireActivity6 = lynxFragment.requireActivity();
        fragmentActivityRequireActivity6.getClass();
        final int i3 = 1;
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.quizplugin.d(aVar9, (AppCompatActivity) fragmentActivityRequireActivity6, lynxFragment.w1().f65956h, new Function0() { // from class: in.swiggy.android.swiggylynx.ui.fragment.utils.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                LynxFragment lynxFragment2 = lynxFragment;
                switch (i4) {
                    case 0:
                        lynxFragment2.e0();
                        break;
                    case 1:
                        lynxFragment2.e0();
                        break;
                    default:
                        Function0 function0C = lynxFragment2.E1().c();
                        if (function0C != null) {
                            function0C.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i4 = 2;
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.overlayplugin.d(new OverlayOpenResponsePayload(lynxFragment.E1().d(), lynxFragment.E1().e(), lynxFragment.E1().a()), new Function0() { // from class: in.swiggy.android.swiggylynx.ui.fragment.utils.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                LynxFragment lynxFragment2 = lynxFragment;
                switch (i5) {
                    case 0:
                        lynxFragment2.e0();
                        break;
                    case 1:
                        lynxFragment2.e0();
                        break;
                    default:
                        Function0 function0C = lynxFragment2.E1().c();
                        if (function0C != null) {
                            function0C.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }, new in.swiggy.android.nux.login.b(lynxFragment, 28)));
        FragmentActivity fragmentActivityRequireActivity7 = lynxFragment.requireActivity();
        AppCompatActivity appCompatActivity4 = fragmentActivityRequireActivity7 instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivityRequireActivity7 : null;
        if (appCompatActivity4 != null) {
            arrayList.add(new in.swiggy.android.swiggylynx.plugin.dinersCart.d(appCompatActivity4, lynxFragment.w1().q, lynxFragment.z1(), lynxFragment.D1(), lynxFragment.B1(), lynxFragment.w1().s, lynxFragment.w1().o, lynxFragment.w1().t, lynxFragment.w1().u));
        }
        FragmentActivity activity = lynxFragment.getActivity();
        activity.getClass();
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.addressplugin.d((AppCompatActivity) activity, lynxFragment.z1(), lynxFragment.B1(), false, null, lynxFragment.M2));
        FragmentActivity fragmentActivityRequireActivity8 = lynxFragment.requireActivity();
        fragmentActivityRequireActivity8.getClass();
        arrayList.add(new in.swiggy.android.swiggylynx.plugin.contactsplugin.d((AppCompatActivity) fragmentActivityRequireActivity8, lynxFragment.B1(), lynxFragment.N2, lynxFragment.A1()));
    }
}
