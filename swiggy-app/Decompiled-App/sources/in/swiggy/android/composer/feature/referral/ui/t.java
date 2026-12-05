package in.swiggy.android.composer.feature.referral.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.compose.runtime.h1;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dash.tracking.map.MapViewModel;
import in.swiggy.android.deeplinks.processor.DineoutScenesLinkProcessor;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.filterchip.inline.MoreFilterChip;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.header_widget.tooltip_manager.DiscoveryTooltipType;
import in.swiggy.android.mndutils.navigation.x4;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.swiggylocation.animator.PolyLineAnimator;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.VendorInfo;
import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralMediaCta;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.EngagementStatus;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import in.swiggy.android.tejas.feature.timeline.model.DeInfo;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38600a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38602d;

    public /* synthetic */ t(in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, in.swiggy.android.dls.compose.filterchip.dropdown.h hVar, Function0 function0) {
        this.f38600a = 26;
        this.f38602d = aVar;
        this.b = hVar;
        this.f38601c = function0;
    }

    /* JADX WARN: Code duplicated, block: B:263:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:265:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:86:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ReferralMediaCta referralMediaCta;
        String value;
        String engagementId;
        String engagementEntityType;
        ItemInfo itemInfo;
        List listE;
        Context context;
        in.swiggy.android.mndutils.model.f fVarM;
        String screenName;
        String clickObjectName;
        String value2;
        Integer position;
        VendorInfo vendorInfo;
        CTA cta;
        int i2 = this.f38600a;
        int i3 = 10;
        boolean z = false;
        Object obj = null;
        view = null;
        view = null;
        View view = null;
        Bundle bundle = null;
        Object obj2 = this.b;
        Object obj3 = this.f38602d;
        Object obj4 = this.f38601c;
        switch (i2) {
            case 0:
                ((Function0) obj4).invoke();
                ((Function1) obj3).invoke((String) obj2);
                return Unit.f87273a;
            case 1:
                h1 h1Var = (h1) obj4;
                h1Var.setValue(Boolean.valueOf(!((Boolean) h1Var.getValue()).booleanValue()));
                ((Function2) obj3).invoke((String) obj2, "REMINDER_LIST");
                return Unit.f87273a;
            case 2:
                in.swiggy.android.composer.feature.referral.data.o0 o0Var = (in.swiggy.android.composer.feature.referral.data.o0) obj2;
                Function1 function1 = (Function1) obj3;
                String str = ((in.swiggy.android.composer.feature.referral.data.k) obj4).b;
                if (str != null) {
                    o0Var.f38265e.f38243d.invoke();
                    function1.invoke(str);
                }
                return Unit.f87273a;
            case 3:
                ((in.swiggy.android.composer.feature.referral.data.o0) obj4).f38265e.f38243d.invoke();
                ((Function1) obj3).invoke((String) obj2);
                return Unit.f87273a;
            case 4:
                Function1 function2 = (Function1) obj3;
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj4, Haptic.Weak);
                List<ReferralMediaCta> cta2 = ((MediaReferralData) obj2).getCta();
                if (cta2 != null) {
                    for (Object obj5 : cta2) {
                        if (Intrinsics.e(((ReferralMediaCta) obj5).getType(), FirebaseAnalytics.Event.SHARE)) {
                            obj = obj5;
                            referralMediaCta = (ReferralMediaCta) obj;
                            if (referralMediaCta != null) {
                                value = referralMediaCta.getValue();
                                if (value == null) {
                                    value = "";
                                }
                                function2.invoke(value);
                            }
                        }
                    }
                    referralMediaCta = (ReferralMediaCta) obj;
                    if (referralMediaCta != null) {
                        value = referralMediaCta.getValue();
                        if (value == null) {
                            value = "";
                        }
                        function2.invoke(value);
                    }
                }
                return Unit.f87273a;
            case 5:
                ((h1) obj3).setValue(Boolean.FALSE);
                ((Function0) obj4).invoke();
                ((Function0) obj2).invoke();
                return Unit.f87273a;
            case 6:
                in.swiggy.android.crosspollination.feature.productexpiryalert.b bVar = (in.swiggy.android.crosspollination.feature.productexpiryalert.b) obj4;
                String str2 = (String) obj2;
                in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE = ((in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) obj3).e();
                bVar.f39165a.S();
                if (bVarE != null && (engagementId = bVarE.getEngagementId()) != null && !StringsKt.T(engagementId) && (engagementEntityType = bVarE.getEngagementEntityType()) != null && !StringsKt.T(engagementEntityType)) {
                    in.swiggy.android.utils.crosspollination.a.b(bVar.f39170g, str2, bVar.f39169f, bVarE, EngagementStatus.Dismissed, in.swiggy.android.utils.crosspollination.a.a(bVar.b), null);
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.dash.timeline.j jVar = (in.swiggy.android.dash.timeline.j) obj4;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj3;
                TimelineResponseData timelineResponseData = (TimelineResponseData) obj2;
                int i4 = jVar.N + 1;
                ObservableArrayList observableArrayList = jVar.L;
                if (i4 >= observableArrayList.size()) {
                    observableArrayList.add(ref$ObjectRef.f87429a);
                } else {
                    observableArrayList.set(jVar.N + 1, ref$ObjectRef.f87429a);
                }
                in.swiggy.android.dash.timeline.list.viewModel.b bVar2 = (in.swiggy.android.dash.timeline.list.viewModel.b) observableArrayList.get(jVar.N);
                TimelineState timelineState = bVar2.x;
                if (timelineState != null) {
                    timelineState.p("COMPLETED");
                }
                TimelineState timelineState2 = bVar2.x;
                if (timelineState2 != null) {
                    timelineState2.o(bVar2.c().getString(in.swiggy.android.dash.l.done_lable));
                }
                bVar2.x = bVar2.x;
                bVar2.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                jVar.Q.f(jVar.N + 1);
                jVar.N++;
                jVar.M = (in.swiggy.android.dash.timeline.list.viewModel.b) ref$ObjectRef.f87429a;
                jVar.s(timelineResponseData);
                return Unit.f87273a;
            case 8:
                in.swiggy.android.dash.timeline.list.viewModel.u uVar = (in.swiggy.android.dash.timeline.list.viewModel.u) obj4;
                MarkerOptions markerOptions = (MarkerOptions) obj3;
                MarkerOptions markerOptions2 = (MarkerOptions) obj2;
                ArrayList arrayList = uVar.J;
                arrayList.add(markerOptions);
                arrayList.add(markerOptions2);
                ArrayList arrayList2 = uVar.P;
                arrayList2.clear();
                LatLng latLng = markerOptions.f21236a;
                latLng.getClass();
                LatLng latLng2 = markerOptions2.f21236a;
                latLng2.getClass();
                arrayList2.addAll(in.swiggy.android.dash.timeline.list.viewModel.u.f(latLng, latLng2, in.swiggy.android.discovery.services.b0.I(latLng, latLng2, 2.0d)));
                ArrayList arrayList3 = uVar.O;
                arrayList3.clear();
                LatLng latLng3 = markerOptions.f21236a;
                latLng3.getClass();
                LatLng latLng4 = markerOptions2.f21236a;
                latLng4.getClass();
                arrayList3.addAll(in.swiggy.android.dash.timeline.list.viewModel.u.f(latLng3, latLng4, in.swiggy.android.discovery.services.b0.I(latLng3, latLng4, 16.0d)));
                return Unit.f87273a;
            case 9:
                in.swiggy.android.dash.timeline.list.viewModel.component.k kVar = (in.swiggy.android.dash.timeline.list.viewModel.component.k) obj4;
                MarkerOptions markerOptions3 = (MarkerOptions) obj3;
                MarkerOptions markerOptions4 = (MarkerOptions) obj2;
                ArrayList arrayList4 = kVar.f41067i;
                arrayList4.add(markerOptions3);
                arrayList4.add(markerOptions4);
                ArrayList arrayList5 = kVar.o;
                arrayList5.clear();
                LatLng latLng5 = markerOptions3.f21236a;
                latLng5.getClass();
                LatLng latLng6 = markerOptions4.f21236a;
                latLng6.getClass();
                arrayList5.addAll(in.swiggy.android.dash.timeline.list.viewModel.component.k.f(latLng5, latLng6, in.swiggy.android.discovery.services.b0.I(latLng5, latLng6, 2.0d)));
                ArrayList arrayList6 = kVar.n;
                arrayList6.clear();
                LatLng latLng7 = markerOptions3.f21236a;
                latLng7.getClass();
                LatLng latLng8 = markerOptions4.f21236a;
                latLng8.getClass();
                arrayList6.addAll(in.swiggy.android.dash.timeline.list.viewModel.component.k.f(latLng7, latLng8, in.swiggy.android.discovery.services.b0.I(latLng7, latLng8, 16.0d)));
                return Unit.f87273a;
            case 10:
                in.swiggy.android.dash.timeline.list.viewModel.component.u uVar2 = (in.swiggy.android.dash.timeline.list.viewModel.component.u) obj4;
                TimelineState timelineState3 = (TimelineState) obj3;
                DashItem dashItem = (DashItem) obj2;
                in.swiggy.android.dash.timeline.k kVar2 = uVar2.f41113e;
                String str3 = uVar2.b;
                MetaInfo meta = timelineState3.getMeta();
                ArrayList arrayList7 = new ArrayList((meta == null || (itemInfo = meta.getItemInfo()) == null || (listE = itemInfo.getItemList()) == null) ? EmptyList.f87280a : listE);
                DeInfo deInfo = timelineState3.getDeInfo();
                kVar2.b(str3, arrayList7, dashItem, deInfo != null ? deInfo.getMobile() : null);
                return Unit.f87273a;
            case 11:
                ((MapViewModel) obj4).b((ArrayList) obj3, (t) obj2);
                return Unit.f87273a;
            case 12:
                new PolyLineAnimator((com.google.android.gms.maps.model.g) obj4, (ArrayList) obj3, 1200).a(null);
                ((MapViewModel) obj2).f41300f.f41337m = 0;
                return Unit.f87273a;
            case 13:
                in.swiggy.android.dinersone.navigation.d dVar = (in.swiggy.android.dinersone.navigation.d) obj3;
                Function0 function0 = (Function0) obj4;
                Function0 function3 = (Function0) obj2;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - dVar.f41571g >= 1000) {
                    dVar.f41571g = jCurrentTimeMillis;
                    String str4 = (String) function0.invoke();
                    if (str4 != null && (!StringsKt.T(str4))) {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.putExtra("android.intent.extra.TEXT", str4);
                        intent.setType("text/plain");
                        FragmentActivity fragmentActivity = dVar.f41568d;
                        if (fragmentActivity != null) {
                            fragmentActivity.startActivity(Intent.createChooser(intent, null));
                        }
                        function3.invoke();
                    }
                }
                return Unit.f87273a;
            case 14:
                int i5 = CollectionFragment.w2;
                CollectionFragment collectionFragmentX = in.swiggy.android.instamart_widgets.di.a.x(((in.swiggy.android.discovery.dynamicbottombar.mapper.a) obj4).b((String) obj2));
                collectionFragmentX.h2 = (in.swiggy.android.mndutils.interfaces.t) obj3;
                return collectionFragmentX;
            case 15:
                DineoutScenesFragment dineoutScenesFragment = new DineoutScenesFragment();
                dineoutScenesFragment.p0 = (in.swiggy.android.mndutils.interfaces.t) obj4;
                dineoutScenesFragment.setArguments(((in.swiggy.android.discovery.dynamicbottombar.mapper.a) obj3).b((String) obj2));
                return dineoutScenesFragment;
            case 16:
                String str5 = (String) obj2;
                in.swiggy.android.mndutils.interfaces.t tVar = (in.swiggy.android.mndutils.interfaces.t) obj3;
                Bundle bundle2 = new Bundle();
                in.swiggy.android.discovery.b.K(str5, bundle2, true);
                Optional optional = ((in.swiggy.android.discovery.dynamicbottombar.mapper.c) obj4).f41816c;
                boolean z2 = bundle2.getBoolean("has_its_own_bottom_bar");
                boolean z3 = bundle2.getBoolean("activity_controlled_bottom_bar");
                if (!z2 || !optional.isPresent()) {
                    DiscoveryFragment discoveryFragment = new DiscoveryFragment();
                    discoveryFragment.setArguments(bundle2);
                    return discoveryFragment;
                }
                ((in.swiggy.android.commonapp.fragmentprovider.a) optional.get()).getClass();
                int i6 = DiscoveryWrapperFragment.g2;
                DiscoveryWrapperFragment discoveryWrapperFragmentX = in.swiggy.android.commonapp.navigator.d.x(((in.swiggy.android.mvvm.home.services.o) tVar).p1, str5, z3, null);
                discoveryWrapperFragmentX.setArguments(bundle2);
                discoveryWrapperFragmentX.C0 = tVar;
                return discoveryWrapperFragmentX;
            case 17:
                in.swiggy.android.mndutils.interfaces.t tVar2 = (in.swiggy.android.mndutils.interfaces.t) obj4;
                in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.a aVar = (in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.a) obj3;
                String str6 = (String) obj2;
                if (tVar2 != null) {
                    ((in.swiggy.android.mvvm.home.services.o) tVar2).t0(new in.swiggy.android.dagger.generated.c(24));
                }
                int i7 = CollectionFragment.w2;
                Bundle extras = aVar.f41822a.createXmlCollectionIntent(str6).getExtras();
                if (extras != null) {
                    extras.putBoolean("IS_LAUNCHED_FROM_HOME", true);
                    extras.putBoolean("hide_overlays", true);
                    extras.putBoolean("is_launched_from_business_line_bottom_bar", true);
                    bundle = extras;
                }
                CollectionFragment collectionFragmentX2 = in.swiggy.android.instamart_widgets.di.a.x(bundle);
                collectionFragmentX2.h2 = tVar2;
                return collectionFragmentX2;
            case 18:
                String str7 = (String) obj2;
                DineoutScenesLinkProcessor dineoutScenesLinkProcessor = (DineoutScenesLinkProcessor) ((in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c) obj4).b;
                Intent intent2 = new Intent();
                intent2.setData(Uri.parse(str7));
                Intent intentProcess = dineoutScenesLinkProcessor.process(intent2);
                DineoutScenesFragment dineoutScenesFragment2 = new DineoutScenesFragment();
                dineoutScenesFragment2.p0 = (in.swiggy.android.mndutils.interfaces.t) obj3;
                dineoutScenesFragment2.setArguments(intentProcess.getExtras());
                Bundle arguments = dineoutScenesFragment2.getArguments();
                if (arguments != null) {
                    arguments.putString("deeplink", str7);
                }
                Bundle arguments2 = dineoutScenesFragment2.getArguments();
                if (arguments2 != null) {
                    arguments2.putBoolean("is_launched_from_business_line_bottom_bar", true);
                }
                return dineoutScenesFragment2;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) obj4;
                DiscoveryFragment discoveryFragment2 = (DiscoveryFragment) obj3;
                View view2 = (View) obj2;
                int i8 = DiscoveryFragment.v2;
                if (dLSLottieAnimationView != null) {
                    dLSLottieAnimationView.f();
                }
                in.swiggy.android.discovery.services.o oVar = (in.swiggy.android.discovery.services.o) ((x4) discoveryFragment2.D1().get()).f57426a;
                oVar.getClass();
                view2.getClass();
                in.swiggy.android.mndutils.interfaces.t tVar3 = oVar.E;
                if (tVar3 != null) {
                    ((in.swiggy.android.mvvm.home.services.o) tVar3).r0(view2);
                }
                in.swiggy.android.feature.dineout.overlay.c cVarX4 = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment2.u1()).x4();
                cVarX4.j(false);
                cVarX4.s = false;
                return Unit.f87273a;
            case 20:
                ((in.swiggy.android.feature.home.c) obj4).a((in.swiggy.android.tejas.feature.home.model.pageconfig.h) obj3, (BusinessLine) obj2);
                return Unit.f87273a;
            case 21:
                in.swiggy.android.discovery.pageviewmodels.c0 c0Var = (in.swiggy.android.discovery.pageviewmodels.c0) obj4;
                c0Var.w.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.h1((Address) obj3, (OperationType) obj2, c0Var.C4, BusinessLine.Food)));
                return Unit.f87273a;
            case 22:
                in.swiggy.android.discovery.services.o oVar2 = (in.swiggy.android.discovery.services.o) obj4;
                Nudge nudge = (Nudge) obj3;
                in.swiggy.android.discovery.services.j jVar2 = (in.swiggy.android.discovery.services.j) obj2;
                Fragment fragment = oVar2.f42409a;
                if (oVar2.m() && (context = fragment.getContext()) != null && !((in.swiggy.android.nudgeFramework.d) oVar2.f42411d.get()).f60514c) {
                    if (oVar2.f42417j.d()) {
                        kotlinx.coroutines.flow.q0 q0Var = in.swiggy.android.header_widget.tooltip_manager.b.f51822a;
                        DiscoveryTooltipType discoveryTooltipType = DiscoveryTooltipType.LAT_LNG_CORRECTION;
                        if (in.swiggy.android.header_widget.tooltip_manager.b.b(discoveryTooltipType)) {
                            in.swiggy.android.mndutils.interfaces.t tVar4 = oVar2.E;
                            if (tVar4 == null || (fVarM = ((in.swiggy.android.mvvm.home.services.o) tVar4).m()) == null) {
                                in.swiggy.android.header_widget.tooltip_manager.b.a(discoveryTooltipType);
                            } else {
                                if (fragment instanceof in.swiggy.android.discovery.interfaces.e) {
                                    View view3 = fragment.getView();
                                    if (view3 instanceof FrameLayout) {
                                        view = (FrameLayout) view3;
                                    }
                                } else if (fragment instanceof in.swiggy.android.discovery.interfaces.d) {
                                    View view4 = fragment.getView();
                                    if (view4 instanceof ConstraintLayout) {
                                        view = (ConstraintLayout) view4;
                                    }
                                }
                                if (view == null) {
                                    in.swiggy.android.header_widget.tooltip_manager.b.a(discoveryTooltipType);
                                } else {
                                    int[] iArr = new int[2];
                                    view.getLocationInWindow(iArr);
                                    oVar2.h(context, nudge, (fVarM.f57198a - iArr[0]) + ((in.swiggy.android.mvvm.services.k) oVar2.G().get()).n(in.swiggy.android.commonsui.ui.g.dimen_16dp), (fVarM.b - iArr[1]) + ((in.swiggy.android.mvvm.services.k) oVar2.G().get()).n(in.swiggy.android.commonsui.ui.g.dimen_8dp), new in.swiggy.android.dataencryption.c(jVar2, 5));
                                }
                            }
                        }
                    } else {
                        View viewO = ((in.swiggy.android.mndutils.interfaces.r) oVar2.b.get()).o();
                        if (viewO != null) {
                            oVar2.h(context, nudge, ((int) viewO.getX()) + ((in.swiggy.android.mvvm.services.k) oVar2.G().get()).n(in.swiggy.android.commonsui.ui.g.dimen_16dp), ((in.swiggy.android.mvvm.services.k) oVar2.G().get()).p() + viewO.getBottom(), jVar2);
                        }
                    }
                }
                return Unit.f87273a;
            case 23:
                in.swiggy.android.discovery.viewmodels.e eVar = (in.swiggy.android.discovery.viewmodels.e) obj4;
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj3;
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj2;
                eVar.D = Facet.b(dVar2.a(), false, 2015).toString();
                HashMap map = eVar.Z;
                HashMap map2 = eVar.c0;
                if (map2.containsKey(eVar2.j())) {
                    List list = (List) map2.get(eVar2.j());
                    if (list != null) {
                        List list2 = list;
                        ArrayList arrayList8 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList8.add(((Facet) it.next()).getId());
                        }
                        if (arrayList8.contains(dVar2.a().getId())) {
                            List arrayList9 = (List) map.get(eVar2.j());
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                            }
                            arrayList9.add(dVar2.a());
                            map.put(eVar2.j(), arrayList9);
                            list.remove(dVar2.a());
                            if (list.isEmpty()) {
                                map2.remove(eVar2.j());
                            }
                        } else {
                            if (eVar2.r() == FacetSelectionType.SINGLE_SELECT && list != null) {
                                list.clear();
                            }
                            if (list != null) {
                                list.add(dVar2.a());
                            }
                        }
                    } else {
                        if (eVar2.r() == FacetSelectionType.SINGLE_SELECT) {
                            list.clear();
                        }
                        if (list != null) {
                            list.add(dVar2.a());
                        }
                    }
                    z = true;
                } else {
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.add(dVar2.a());
                    map2.put(eVar2.j(), arrayList10);
                }
                if (eVar.Y) {
                    in.swiggy.android.smart_filters.f fVar = eVar.p;
                    if (fVar == null) {
                        Intrinsics.l("smartFiltersManager");
                        throw null;
                    }
                    fVar.f64441a.clear();
                    in.swiggy.android.smart_filters.f fVar2 = eVar.p;
                    if (fVar2 == null) {
                        Intrinsics.l("smartFiltersManager");
                        throw null;
                    }
                    fVar2.f64441a.putAll(map2);
                    in.swiggy.android.facets.a aVar2 = eVar.d2;
                    if (aVar2 != null) {
                        aVar2.R(map2, eVar.e1, eVar.p0, z);
                    }
                } else if (eVar.n2 == WidgetVariant.VARIANT_SEARCH && eVar.o2 == BusinessLine.Events) {
                    in.swiggy.android.facets.a aVar3 = eVar.d2;
                    if (aVar3 != null) {
                        in.swiggy.android.facets.a.Y(aVar3, map2, eVar.e1, eVar.p0, false, 16);
                    }
                } else {
                    in.swiggy.android.facets.a aVar4 = eVar.d2;
                    if (aVar4 != null) {
                        in.swiggy.android.facets.a.Y(aVar4, map2, eVar.e1, eVar.p0, z, 16);
                    }
                }
                return Unit.f87273a;
            case 24:
                TextView textView = (TextView) obj4;
                textView.setText((String) obj2);
                in.swiggy.android.discovery.utils.cache.c cVar = new in.swiggy.android.discovery.utils.cache.c((in.swiggy.android.accounts.servicelines.o) obj3);
                textView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                textView.setVisibility(0);
                textView.animate().alpha(1.0f).setDuration(250L).withEndAction(new in.swiggy.android.commonsui.swipeslider.e(cVar, i3));
                return Unit.f87273a;
            case 25:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj4, (Haptic) obj3);
                ((in.swiggy.android.dls.addbutton.g) obj2).f43955d.invoke();
                return Boolean.TRUE;
            case 26:
                ((in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj3).K(((in.swiggy.android.dls.compose.filterchip.dropdown.h) obj2).f44228a);
                ((Function0) obj4).invoke();
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return MoreFilterChip.t((MoreFilterChip) obj4, (in.swiggy.android.dls.filterchip.inline.p) obj3, (in.swiggy.android.nux.loginlimit.h) obj2);
            case 28:
                VoucherDetailCardFragment voucherDetailCardFragment = (VoucherDetailCardFragment) obj4;
                String str8 = (String) obj2;
                int i9 = VoucherDetailCardFragment.c2;
                in.swiggy.android.dovoucher.viewmodels.p pVar = (in.swiggy.android.dovoucher.viewmodels.p) voucherDetailCardFragment.E1();
                SkuInfoData info = ((SkuData) obj3).getInfo();
                AnalyticsData analytics = (info == null || (vendorInfo = info.getVendorInfo()) == null || (cta = vendorInfo.getCta()) == null) ? null : cta.getAnalytics();
                in.swiggy.android.analytics.interfaces.a aVarA4 = pVar.a4();
                if (analytics == null || (screenName = analytics.getScreenName()) == null) {
                    screenName = "voucher_half_card";
                }
                String str9 = screenName;
                if (analytics == null || (clickObjectName = analytics.getClickObjectName()) == null) {
                    clickObjectName = "outlet_object_click";
                }
                String str10 = clickObjectName;
                if (analytics == null || (value2 = analytics.getValue()) == null) {
                    value2 = "outlet_object_click_value";
                }
                pVar.a4().d(aVarA4.s(str9, str10, value2, (analytics == null || (position = analytics.getPosition()) == null) ? 9999 : position.intValue(), analytics != null ? analytics.getContext() : null, analytics != null ? analytics.getExtraData() : null));
                DineoutRestaurantDetailActivity dineoutRestaurantDetailActivity = voucherDetailCardFragment.Z1;
                if (dineoutRestaurantDetailActivity == null || !Intrinsics.e(Uri.parse(str8).getPathSegments().get(0), dineoutRestaurantDetailActivity.f47234k)) {
                    in.swiggy.android.discovery.services.a aVar5 = voucherDetailCardFragment.a2;
                    if (aVar5 == null) {
                        Intrinsics.l("clickNavigatorService");
                        throw null;
                    }
                    aVar5.c(str8, null, null);
                } else {
                    voucherDetailCardFragment.dismiss();
                }
                return Unit.f87273a;
            default:
                ((in.swiggy.android.feature.address.smartNudges.latLngCorrection.i) obj4).O3((Nudge) obj3, (String) obj2);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ t(int i2, Object obj, Object obj2, Object obj3) {
        this.f38600a = i2;
        this.f38601c = obj;
        this.f38602d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ t(Object obj, Object obj2, Object obj3, boolean z, int i2) {
        this.f38600a = i2;
        this.f38601c = obj;
        this.b = obj2;
        this.f38602d = obj3;
    }

    public /* synthetic */ t(Object obj, Function0 function0, Function0 function1, int i2) {
        this.f38600a = i2;
        this.f38602d = obj;
        this.f38601c = function0;
        this.b = function1;
    }
}
