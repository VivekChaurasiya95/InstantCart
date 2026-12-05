package in.swiggy.android.feature.landing.navigation;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.compose.runtime.b3;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.j;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.databinding.r1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.collection.CollectionFtueConfig;
import in.swiggy.android.feature.collection.k0;
import in.swiggy.android.feature.collection.navigation.a0;
import in.swiggy.android.feature.collection.navigation.w;
import in.swiggy.android.feature.collection.navigation.y;
import in.swiggy.android.feature.collection.navigation.z;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.feature.fingerprint.TnsApiWorker;
import in.swiggy.android.feature.offers.newsortfilter.FilterBottomSheetDiscoveryFragment;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.interfaces.x;
import in.swiggy.android.mndutils.navigation.c1;
import in.swiggy.android.mndutils.navigation.c2;
import in.swiggy.android.mndutils.navigation.d3;
import in.swiggy.android.mndutils.navigation.e1;
import in.swiggy.android.mndutils.navigation.f1;
import in.swiggy.android.mndutils.navigation.h2;
import in.swiggy.android.mndutils.navigation.i2;
import in.swiggy.android.mndutils.navigation.k1;
import in.swiggy.android.mndutils.navigation.m1;
import in.swiggy.android.mndutils.navigation.m2;
import in.swiggy.android.mndutils.navigation.p0;
import in.swiggy.android.mndutils.navigation.q0;
import in.swiggy.android.mndutils.navigation.q3;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.mndutils.navigation.s0;
import in.swiggy.android.mndutils.navigation.s1;
import in.swiggy.android.mndutils.navigation.u1;
import in.swiggy.android.mndutils.navigation.u2;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.mndutils.navigation.v1;
import in.swiggy.android.mndutils.navigation.w0;
import in.swiggy.android.mndutils.navigation.w3;
import in.swiggy.android.supertooltips.ToolTip$AnimationType;
import in.swiggy.android.supertooltips.ToolTipRelativeLayout;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.VegModePopupInfo;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49266a;
    public final /* synthetic */ in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a b;

    public /* synthetic */ a(int i2, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar) {
        this.f49266a = i2;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:286:0x071a  */
    /* JADX WARN: Code duplicated, block: B:79:0x01af  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object failure;
        String strB;
        r1 r1Var;
        LinearLayout linearLayout;
        x xVarD;
        in.swiggy.android.feature.collection.k kVar;
        View view;
        in.swiggy.dls.componentkit.snackbar.helpers.e eVarE;
        View view2;
        Context f30397e;
        ThemeType themeTypeC;
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        Fragment fragment;
        in.swiggy.android.commonapp.navigator.c cVarO;
        in.swiggy.android.commonapp.navigator.c cVarO2;
        boolean z;
        in.swiggy.android.commonapp.navigator.c cVarO3;
        FragmentManager supportFragmentManager2;
        int i2 = this.f49266a;
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.feature.landing.service.g gVar = (in.swiggy.android.feature.landing.service.g) aVar.f73383c;
                a0 a0Var = (a0) obj;
                a0Var.getClass();
                if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.t)) {
                    if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.b)) {
                        if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.u)) {
                            if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.s)) {
                                if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.q)) {
                                    int i3 = 4;
                                    if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.j)) {
                                        if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.k)) {
                                            if (!(a0Var instanceof y)) {
                                                if (!(a0Var instanceof w)) {
                                                    if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.v)) {
                                                        if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.i)) {
                                                            if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.o)) {
                                                                if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.x)) {
                                                                    if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.c)) {
                                                                        if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.l)) {
                                                                            if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.f)) {
                                                                                if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.g)) {
                                                                                    if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.p)) {
                                                                                        if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.n)) {
                                                                                            if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.m)) {
                                                                                                if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.h)) {
                                                                                                    if (a0Var instanceof in.swiggy.android.feature.collection.navigation.d) {
                                                                                                        Fragment fragment2 = gVar.f49313e;
                                                                                                        CollectionFragment collectionFragment = fragment2 instanceof CollectionFragment ? (CollectionFragment) fragment2 : null;
                                                                                                        if (collectionFragment != null && (r1Var = (r1) collectionFragment.t1()) != null && (linearLayout = r1Var.p2) != null) {
                                                                                                            linearLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                                                                                            linearLayout.setAlpha(1.0f);
                                                                                                            linearLayout.setVisibility(0);
                                                                                                        }
                                                                                                    } else if (a0Var instanceof z) {
                                                                                                        Fragment parentFragment = gVar.f49313e.getParentFragment();
                                                                                                        DiscoveryWrapperFragment discoveryWrapperFragment = parentFragment instanceof DiscoveryWrapperFragment ? (DiscoveryWrapperFragment) parentFragment : null;
                                                                                                        if (discoveryWrapperFragment != null) {
                                                                                                            discoveryWrapperFragment.H1().f();
                                                                                                        }
                                                                                                    } else if (a0Var instanceof in.swiggy.android.feature.collection.navigation.a) {
                                                                                                        gVar.a(((in.swiggy.android.feature.collection.navigation.a) a0Var).f48089a);
                                                                                                    } else if (a0Var instanceof in.swiggy.android.feature.collection.navigation.e) {
                                                                                                        FragmentActivity activity2 = gVar.f49313e.getActivity();
                                                                                                        if (activity2 != null) {
                                                                                                            activity2.finish();
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (!(a0Var instanceof in.swiggy.android.feature.collection.navigation.r)) {
                                                                                                            androidx.work.impl.model.p.j();
                                                                                                            return null;
                                                                                                        }
                                                                                                        in.swiggy.android.feature.collection.navigation.r rVar = (in.swiggy.android.feature.collection.navigation.r) a0Var;
                                                                                                        CollectionFtueConfig collectionFtueConfig = rVar.f48118a;
                                                                                                        final com.moengage.pushbase.internal.r rVar2 = rVar.b;
                                                                                                        in.swiggy.android.feature.collection.v vVar = rVar.f48119c;
                                                                                                        in.swiggy.android.feature.collection.v vVar2 = rVar.f48120d;
                                                                                                        Function0 function0 = rVar.f48121e;
                                                                                                        gVar.getClass();
                                                                                                        collectionFtueConfig.getClass();
                                                                                                        in.swiggy.android.feature.collection.service.g gVar2 = gVar.f49315g;
                                                                                                        if (gVar2 == null) {
                                                                                                            function0.invoke();
                                                                                                        } else {
                                                                                                            String str = collectionFtueConfig.f47998a;
                                                                                                            String str2 = (str == null || StringsKt.T(str)) ? null : str;
                                                                                                            Context f30397e2 = gVar2.f48181a.getF30397e();
                                                                                                            View view3 = gVar2.a().f10142e;
                                                                                                            ViewGroup viewGroup = view3 instanceof ViewGroup ? (ViewGroup) view3 : null;
                                                                                                            if (str2 == null || f30397e2 == null || viewGroup == null) {
                                                                                                                function0.invoke();
                                                                                                            } else {
                                                                                                                try {
                                                                                                                    kotlin.k kVar2 = Result.b;
                                                                                                                    String str3 = collectionFtueConfig.f48000d;
                                                                                                                    if (str3 == null) {
                                                                                                                        str3 = "";
                                                                                                                    }
                                                                                                                    failure = Integer.valueOf(Color.parseColor(str3));
                                                                                                                } catch (Throwable th) {
                                                                                                                    kotlin.k kVar3 = Result.b;
                                                                                                                    failure = new Result.Failure(th);
                                                                                                                }
                                                                                                                Throwable thA = Result.a(failure);
                                                                                                                Object obj2 = failure;
                                                                                                                if (thA != null) {
                                                                                                                    obj2 = -1;
                                                                                                                }
                                                                                                                int iIntValue = ((Number) obj2).intValue();
                                                                                                                final FrameLayout frameLayout = new FrameLayout(f30397e2);
                                                                                                                frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                                                                                                                frameLayout.setElevation(f30397e2.getResources().getDisplayMetrics().density * 32.0f);
                                                                                                                frameLayout.setBackgroundColor(iIntValue);
                                                                                                                frameLayout.setClickable(true);
                                                                                                                Function0 function1 = function0;
                                                                                                                in.swiggy.android.feature.collection.service.b bVar = new in.swiggy.android.feature.collection.service.b(vVar, function1, viewGroup, frameLayout, 0);
                                                                                                                final ViewGroup viewGroup2 = viewGroup;
                                                                                                                frameLayout.setOnClickListener(bVar);
                                                                                                                final LottieAnimationView lottieAnimationView = new LottieAnimationView(f30397e2);
                                                                                                                lottieAnimationView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                                                                                                lottieAnimationView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                                                                                                lottieAnimationView.setRepeatCount(0);
                                                                                                                frameLayout.addView(lottieAnimationView);
                                                                                                                String str4 = collectionFtueConfig.b;
                                                                                                                if (str4 == null || StringsKt.T(str4)) {
                                                                                                                    str4 = null;
                                                                                                                }
                                                                                                                if (str4 != null) {
                                                                                                                    int i4 = (int) (f30397e2.getResources().getDisplayMetrics().density * 200.0f);
                                                                                                                    int i5 = (int) (f30397e2.getResources().getDisplayMetrics().density * 56.0f);
                                                                                                                    in.swiggy.android.commonsui.utils.dls.j jVar = gVar2.f48184e;
                                                                                                                    if (jVar == null) {
                                                                                                                        Intrinsics.l("dlsImageUrlBuilder");
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    strB = in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, Integer.valueOf(i4), Integer.valueOf(i5), true, false, 497).b(i5, i4, str4);
                                                                                                                } else {
                                                                                                                    strB = null;
                                                                                                                }
                                                                                                                if (strB != null) {
                                                                                                                    int i6 = (int) (48.0f * f30397e2.getResources().getDisplayMetrics().density);
                                                                                                                    ImageView imageView = new ImageView(f30397e2);
                                                                                                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 81);
                                                                                                                    layoutParams.bottomMargin = i6;
                                                                                                                    imageView.setLayoutParams(layoutParams);
                                                                                                                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                                                                                                    in.swiggy.android.feature.collection.service.b bVar2 = new in.swiggy.android.feature.collection.service.b(vVar2, function1, viewGroup2, frameLayout, 1);
                                                                                                                    function1 = function1;
                                                                                                                    imageView.setOnClickListener(bVar2);
                                                                                                                    frameLayout.addView(imageView);
                                                                                                                    in.swiggy.android.commonsui.utils.dls.i iVar = gVar2.f48183d;
                                                                                                                    if (iVar == null) {
                                                                                                                        Intrinsics.l("dlsImageLoader");
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 31).a(strB, imageView, new in.swiggy.android.commonapp.navigator.e(12));
                                                                                                                }
                                                                                                                viewGroup2.addView(frameLayout);
                                                                                                                frameLayout.bringToFront();
                                                                                                                d0 d0VarK = com.airbnb.lottie.n.k(f30397e2, str2);
                                                                                                                final Function0 function2 = function1;
                                                                                                                d0VarK.b(new com.airbnb.lottie.z() { // from class: in.swiggy.android.feature.collection.service.c
                                                                                                                    @Override // com.airbnb.lottie.z
                                                                                                                    public final void onResult(Object obj3) {
                                                                                                                        LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                                                                                                                        lottieAnimationView2.setComposition((j) obj3);
                                                                                                                        lottieAnimationView2.c(new f(rVar2, function2, viewGroup2, frameLayout, 0));
                                                                                                                        lottieAnimationView2.j();
                                                                                                                    }
                                                                                                                });
                                                                                                                d0VarK.a(new in.swiggy.android.commonsui.bindingadapters.k(3, function2, viewGroup2, frameLayout));
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    break;
                                                                                                } else {
                                                                                                    boolean z2 = ((in.swiggy.android.feature.collection.navigation.h) a0Var).f48097a;
                                                                                                    Fragment fragment3 = gVar.f49313e;
                                                                                                    Fragment parentFragment2 = fragment3.getParentFragment();
                                                                                                    DiscoveryWrapperFragment discoveryWrapperFragment2 = parentFragment2 instanceof DiscoveryWrapperFragment ? (DiscoveryWrapperFragment) parentFragment2 : null;
                                                                                                    if (discoveryWrapperFragment2 == null || (xVarD = discoveryWrapperFragment2.H1().d()) == null) {
                                                                                                        FragmentActivity activity3 = fragment3.getActivity();
                                                                                                        HomeActivity homeActivity = activity3 instanceof HomeActivity ? (HomeActivity) activity3 : null;
                                                                                                        if (homeActivity != null) {
                                                                                                            Object obj3 = homeActivity.u1().get();
                                                                                                            obj3.getClass();
                                                                                                            ((x) obj3).R("default", z2);
                                                                                                        }
                                                                                                    } else {
                                                                                                        xVarD.R("default", z2);
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                in.swiggy.android.feature.collection.navigation.m mVar = (in.swiggy.android.feature.collection.navigation.m) a0Var;
                                                                                                gVar.l(mVar.f48110a, mVar.b, mVar.f48111c, mVar.f48112d);
                                                                                            }
                                                                                        } else {
                                                                                            gVar.getClass();
                                                                                            AtomicBoolean atomicBoolean = TnsApiWorker.o;
                                                                                            Context f30397e3 = gVar.f49313e.getF30397e();
                                                                                            IFeatureFlags iFeatureFlags = gVar.t;
                                                                                            if (iFeatureFlags == null) {
                                                                                                Intrinsics.l("featureFlags");
                                                                                                throw null;
                                                                                            }
                                                                                            in.swiggy.android.analytics.gtm.b.e(f30397e3, iFeatureFlags, false);
                                                                                        }
                                                                                    } else {
                                                                                        List list = ((in.swiggy.android.feature.collection.navigation.p) a0Var).f48116a;
                                                                                        gVar.getClass();
                                                                                        String str5 = (String) CollectionsKt.firstOrNull(list);
                                                                                        if (str5 != null) {
                                                                                            Intent intent = new Intent("android.intent.action.DIAL");
                                                                                            intent.setData(Uri.parse("tel:".concat(str5)));
                                                                                            FragmentActivity activity4 = gVar.f49313e.getActivity();
                                                                                            if (activity4 != null) {
                                                                                                activity4.startActivity(intent);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    in.swiggy.android.feature.collection.navigation.g gVar3 = (in.swiggy.android.feature.collection.navigation.g) a0Var;
                                                                                    gVar.h(gVar3.f48095a, gVar3.b, gVar3.f48096c);
                                                                                }
                                                                            } else {
                                                                                in.swiggy.android.feature.collection.navigation.f fVar = (in.swiggy.android.feature.collection.navigation.f) a0Var;
                                                                                gVar.g(fVar.f48094a, fVar.b);
                                                                            }
                                                                        } else {
                                                                            in.swiggy.android.feature.collection.navigation.l lVar = (in.swiggy.android.feature.collection.navigation.l) a0Var;
                                                                            gVar.k(lVar.f48108d, lVar.f48107c, lVar.f48106a, lVar.b, lVar.f48109e);
                                                                        }
                                                                    } else {
                                                                        gVar.c();
                                                                        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = gVar.v;
                                                                        if (eVar != null) {
                                                                            eVar.b();
                                                                        }
                                                                        gVar.v = null;
                                                                        Fragment fragment4 = gVar.f49313e;
                                                                        CollectionFragment collectionFragment2 = fragment4 instanceof CollectionFragment ? (CollectionFragment) fragment4 : null;
                                                                        if (collectionFragment2 != null && (kVar = collectionFragment2.l2) != null) {
                                                                            kVar.e();
                                                                        }
                                                                    }
                                                                } else {
                                                                    in.swiggy.android.feature.collection.navigation.x xVar = (in.swiggy.android.feature.collection.navigation.x) a0Var;
                                                                    in.swiggy.dls.componentkit.snackbar.datamodels.g gVar4 = xVar.f48133a;
                                                                    if (xVar.b) {
                                                                        gVar.getClass();
                                                                        Fragment fragment5 = gVar.f49313e;
                                                                        View view4 = fragment5.getView();
                                                                        if (view4 != null) {
                                                                            boolean z3 = fragment5 instanceof CollectionFragment;
                                                                            CollectionFragment collectionFragment3 = z3 ? (CollectionFragment) fragment5 : null;
                                                                            if (collectionFragment3 != null) {
                                                                                view = ((r1) collectionFragment3.t1()).C;
                                                                                view.getClass();
                                                                                if (view.getVisibility() != 0) {
                                                                                    view = null;
                                                                                }
                                                                            } else {
                                                                                view = null;
                                                                            }
                                                                            if (view != null) {
                                                                                in.swiggy.android.commons.utils.contextservice.c cVar = gVar.n;
                                                                                if (cVar == null) {
                                                                                    Intrinsics.l("contextService");
                                                                                    throw null;
                                                                                }
                                                                                eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.d(view4, gVar4, view, com.google.android.play.core.appupdate.b.Q(10.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a), false);
                                                                            } else {
                                                                                eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view4, gVar4, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                                                                            }
                                                                            gVar.v = eVarE;
                                                                            eVarE.c();
                                                                            long j2 = gVar4.f82058d;
                                                                            CollectionFragment collectionFragment4 = z3 ? (CollectionFragment) fragment5 : null;
                                                                            if (collectionFragment4 != null && (view2 = ((CollectionFragment) fragment5).getView()) != null) {
                                                                                gVar.c();
                                                                                gVar.y = view2;
                                                                                in.swiggy.android.commonsui.swipeslider.e eVar2 = new in.swiggy.android.commonsui.swipeslider.e(collectionFragment4, 22);
                                                                                view2.postDelayed(eVar2, 120L);
                                                                                gVar.w = eVar2;
                                                                                if (j2 <= 0) {
                                                                                    j2 = 4000;
                                                                                }
                                                                                in.swiggy.android.commonsui.bindingadapters.b bVar3 = new in.swiggy.android.commonsui.bindingadapters.b(23, collectionFragment4, gVar);
                                                                                view2.postDelayed(bVar3, j2 + 220);
                                                                                gVar.x = bVar3;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        gVar.getClass();
                                                                        View view5 = gVar.f49313e.getView();
                                                                        if (view5 != null) {
                                                                            in.swiggy.dls.componentkit.snackbar.helpers.e eVarE2 = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view5, gVar4, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                                                                            gVar.v = eVarE2;
                                                                            eVarE2.c();
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                in.swiggy.android.feature.collection.navigation.o oVar = (in.swiggy.android.feature.collection.navigation.o) a0Var;
                                                                List list2 = oVar.f48114a;
                                                                String str6 = oVar.b;
                                                                int i7 = oVar.f48115c;
                                                                gVar.getClass();
                                                                list2.getClass();
                                                                str6.getClass();
                                                                Fragment fragment6 = gVar.f49313e;
                                                                if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment6)) {
                                                                    FragmentManager childFragmentManager = fragment6.getChildFragmentManager();
                                                                    FtuePopupDialog.f2.getClass();
                                                                    String str7 = FtuePopupDialog.h2;
                                                                    if (childFragmentManager.findFragmentByTag(str7) == null) {
                                                                        FtuePopupDialog ftuePopupDialogT = in.swiggy.android.commonapp.navigator.a.t(str6, i7, list2);
                                                                        dagger.b bVar4 = gVar.q;
                                                                        if (bVar4 == null) {
                                                                            Intrinsics.l("restoWarningPopupMembersInjector");
                                                                            throw null;
                                                                        }
                                                                        bVar4.injectMembers(ftuePopupDialogT);
                                                                        in.swiggy.android.dodineoutwidgets.di.a.M(ftuePopupDialogT, fragment6.getChildFragmentManager(), str7, true);
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            ((in.swiggy.android.feature.collection.navigation.i) a0Var).f48098a.invoke(Boolean.valueOf(gVar.i()));
                                                        }
                                                    } else {
                                                        in.swiggy.android.feature.collection.navigation.v vVar3 = (in.swiggy.android.feature.collection.navigation.v) a0Var;
                                                        View view6 = vVar3.f48124a;
                                                        String str8 = vVar3.b;
                                                        AnalyticsData analyticsData = vVar3.f48125c;
                                                        in.swiggy.android.feature.collection.v vVar4 = vVar3.f48126d;
                                                        gVar.getClass();
                                                        view6.getClass();
                                                        Fragment fragment7 = gVar.f49313e;
                                                        Context f30397e4 = fragment7.getF30397e();
                                                        if (f30397e4 != null) {
                                                            PopupWindow popupWindow = new PopupWindow(f30397e4);
                                                            in.swiggy.android.searchpagecommons.filterpopup.c cVar2 = new in.swiggy.android.searchpagecommons.filterpopup.c(str8, analyticsData, new in.swiggy.android.feature.home.b(2, vVar4, popupWindow));
                                                            Context applicationContext = f30397e4.getApplicationContext();
                                                            applicationContext.getClass();
                                                            cVar2.f63832d = (in.swiggy.android.analytics.interfaces.a) ((w1) ((SwiggyApplication) applicationContext).u()).N.get();
                                                            androidx.databinding.z zVarD = androidx.databinding.h.d(LayoutInflater.from(fragment7.getF30397e()), in.swiggy.android.searchpagecommons.e.filter_tool_tip_popup_ux4, null, false, null);
                                                            zVarD.getClass();
                                                            in.swiggy.android.searchpagecommons.databinding.d dVar = (in.swiggy.android.searchpagecommons.databinding.d) zVarD;
                                                            dVar.Z(cVar2);
                                                            DlsTextView dlsTextView = dVar.x;
                                                            Pattern pattern = in.swiggy.android.commonsui.utils.a0.f32549a;
                                                            in.swiggy.android.commonsui.view.fonts.d dVar2 = gVar.f49318j;
                                                            if (dVar2 == null) {
                                                                Intrinsics.l("fontService");
                                                                throw null;
                                                            }
                                                            dlsTextView.setText(in.swiggy.android.commonsui.utils.a0.a(str8, dVar2));
                                                            popupWindow.setContentView(dVar.f10142e);
                                                            popupWindow.setOutsideTouchable(true);
                                                            popupWindow.setFocusable(false);
                                                            popupWindow.setWidth((int) (f30397e4.getResources().getDisplayMetrics().widthPixels * 0.8f));
                                                            popupWindow.setHeight(-2);
                                                            popupWindow.setAnimationStyle(R.style.Animation.Dialog);
                                                            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                                                            cVar2.init();
                                                            int[] iArr = new int[2];
                                                            view6.getLocationOnScreen(iArr);
                                                            in.swiggy.android.commons.utils.contextservice.c cVar3 = gVar.n;
                                                            if (cVar3 == null) {
                                                                Intrinsics.l("contextService");
                                                                throw null;
                                                            }
                                                            in.swiggy.android.nux.fragments.b.f0(popupWindow, view6, iArr[0], view6.getHeight() + iArr[1] + com.google.android.play.core.appupdate.b.Q(9.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                                                        }
                                                    }
                                                } else {
                                                    w wVar = (w) a0Var;
                                                    in.swiggy.android.tejas.feature.listing.facets.model.e eVar3 = wVar.f48127a;
                                                    View view7 = wVar.b;
                                                    HashMap map = wVar.f48128c;
                                                    String str9 = wVar.f48129d;
                                                    AnalyticsData analyticsData2 = wVar.f48130e;
                                                    kotlin.jvm.functions.c cVar4 = wVar.f48131f;
                                                    Function1 function3 = wVar.f48132g;
                                                    gVar.getClass();
                                                    view7.getClass();
                                                    map.getClass();
                                                    function3.getClass();
                                                    Fragment fragment8 = gVar.f49313e;
                                                    Context f30397e5 = fragment8.getF30397e();
                                                    if (f30397e5 != null) {
                                                        PopupWindow popupWindow2 = new PopupWindow(f30397e5);
                                                        in.swiggy.android.searchpagecommons.filterpopup.e eVar4 = new in.swiggy.android.searchpagecommons.filterpopup.e(null, eVar3, map, analyticsData2, new in.swiggy.android.feature.landing.service.e(popupWindow2, cVar4, str9, map, 0), 1);
                                                        dagger.b bVar5 = gVar.f49317i;
                                                        if (bVar5 == null) {
                                                            Intrinsics.l("searchFilterPopupViewModelMembersInjector");
                                                            throw null;
                                                        }
                                                        bVar5.injectMembers(eVar4);
                                                        androidx.databinding.z zVarD2 = androidx.databinding.h.d(LayoutInflater.from(fragment8.getF30397e()), in.swiggy.android.searchpagecommons.e.search_filter_popup, null, false, null);
                                                        zVarD2.getClass();
                                                        in.swiggy.android.searchpagecommons.databinding.e eVar5 = (in.swiggy.android.searchpagecommons.databinding.e) zVarD2;
                                                        eVar5.Z(eVar4);
                                                        eVar4.init();
                                                        popupWindow2.setContentView(eVar5.f10142e);
                                                        popupWindow2.setOutsideTouchable(true);
                                                        popupWindow2.setFocusable(true);
                                                        popupWindow2.setWidth(-2);
                                                        popupWindow2.setHeight(-2);
                                                        popupWindow2.setAnimationStyle(R.style.Animation.Dialog);
                                                        popupWindow2.setBackgroundDrawable(com.bumptech.glide.e.q(f30397e5, in.swiggy.android.foodcommons.d.sort_tooltip_bg));
                                                        eVar5.Z(eVar4);
                                                        int[] iArr2 = new int[2];
                                                        view7.getLocationOnScreen(iArr2);
                                                        int dimensionPixelSize = iArr2[0] < f30397e5.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_10dp) ? f30397e5.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_10dp) : iArr2[0];
                                                        popupWindow2.setElevation(10.0f);
                                                        in.swiggy.android.nux.fragments.b.f0(popupWindow2, view7, dimensionPixelSize, f30397e5.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_16dp) + view7.getHeight() + iArr2[1]);
                                                        popupWindow2.setOnDismissListener(new in.swiggy.android.feature.landing.service.f(0, function3));
                                                    }
                                                }
                                            } else {
                                                y yVar = (y) a0Var;
                                                List list3 = yVar.f48134a;
                                                View view8 = yVar.b;
                                                HashMap map2 = yVar.f48135c;
                                                AnalyticsData analyticsData3 = yVar.f48136d;
                                                Function2 function4 = yVar.f48137e;
                                                gVar.getClass();
                                                list3.getClass();
                                                view8.getClass();
                                                map2.getClass();
                                                in.swiggy.android.feature.collection.service.g gVar5 = gVar.f49315g;
                                                if (gVar5 != null && (f30397e = gVar5.f48181a.getF30397e()) != null) {
                                                    in.swiggy.android.searchpagecommons.filterpopup.e eVar6 = new in.swiggy.android.searchpagecommons.filterpopup.e(list3, null, map2, analyticsData3, new in.swiggy.address.v5.ui.common.b(i3, gVar5, function4, map2), 2);
                                                    dagger.b bVar6 = gVar5.b;
                                                    if (bVar6 == null) {
                                                        Intrinsics.l("searchFilterPopupViewModelMembersInjector");
                                                        throw null;
                                                    }
                                                    bVar6.injectMembers(eVar6);
                                                    androidx.databinding.z zVarD3 = androidx.databinding.h.d(LayoutInflater.from(f30397e), in.swiggy.android.searchpagecommons.e.search_filter_popup, null, false, null);
                                                    zVarD3.getClass();
                                                    in.swiggy.android.searchpagecommons.databinding.e eVar7 = (in.swiggy.android.searchpagecommons.databinding.e) zVarD3;
                                                    eVar7.Z(eVar6);
                                                    eVar6.init();
                                                    com.google.android.exoplayer2.upstream.p pVar = new com.google.android.exoplayer2.upstream.p();
                                                    pVar.f19640c = eVar7.f10142e;
                                                    pVar.f19639a = true;
                                                    pVar.b = f30397e.getColor(in.swiggy.android.swiggylynx.c.red);
                                                    f30397e.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_9dp);
                                                    pVar.f19642e = Integer.valueOf(in.swiggy.android.foodcommons.d.sort_tooltip_bg);
                                                    pVar.f19641d = ToolTip$AnimationType.NONE;
                                                    ToolTipRelativeLayout toolTipRelativeLayout = gVar5.a().Z1;
                                                    toolTipRelativeLayout.setVisibility(0);
                                                    in.swiggy.android.supertooltips.b bVarA = toolTipRelativeLayout.a(pVar, view8);
                                                    toolTipRelativeLayout.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(8, bVarA, gVar5));
                                                    bVarA.setOnToolTipViewClickedListener(new in.swiggy.android.feature.collection.service.a(bVarA, 0));
                                                }
                                            }
                                        } else {
                                            in.swiggy.android.feature.collection.navigation.k kVar4 = (in.swiggy.android.feature.collection.navigation.k) a0Var;
                                            in.swiggy.android.tejas.feature.listing.facets.model.e eVar8 = kVar4.f48100a;
                                            HashMap map3 = kVar4.b;
                                            String str10 = kVar4.f48101c;
                                            AnalyticsData analyticsData4 = kVar4.f48102d;
                                            BusinessLine businessLine = kVar4.f48104f;
                                            String str11 = kVar4.f48105g;
                                            kotlin.jvm.functions.c cVar5 = kVar4.f48103e;
                                            gVar.getClass();
                                            eVar8.getClass();
                                            map3.getClass();
                                            Fragment fragment9 = gVar.f49313e;
                                            if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment9)) {
                                                int i8 = FilterBottomSheetDiscoveryFragment.y1;
                                                if (businessLine == BusinessLine.Dineout) {
                                                    in.swiggy.android.apputils.d0 d0Var = gVar.f49319k;
                                                    if (d0Var == null) {
                                                        Intrinsics.l("themeManager");
                                                        throw null;
                                                    }
                                                    themeTypeC = d0Var.c();
                                                } else {
                                                    themeTypeC = ThemeType.DEFAULT;
                                                }
                                                in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.e.h(businessLine, themeTypeC, analyticsData4, eVar8, str10, str11, map3, cVar5), fragment9.getChildFragmentManager(), "sortFilterBottomSheet", false);
                                            }
                                        }
                                    } else {
                                        in.swiggy.android.feature.collection.navigation.j jVar2 = (in.swiggy.android.feature.collection.navigation.j) a0Var;
                                        BusinessLine businessLine2 = jVar2.f48099a;
                                        String str12 = jVar2.b;
                                        gVar.getClass();
                                        businessLine2.getClass();
                                        Fragment fragment10 = gVar.f49313e;
                                        Context f30397e6 = fragment10.getF30397e();
                                        if (f30397e6 != null) {
                                            int i9 = FiltersActivityV3.E;
                                            fragment10.startActivityForResult(in.swiggy.android.commonapp.navigator.d.u(f30397e6, businessLine2, null, str12, 4), 257);
                                        }
                                    }
                                } else {
                                    FragmentActivity activity5 = gVar.f49310a.getActivity();
                                    if (activity5 != null) {
                                        activity5.onBackPressed();
                                    }
                                }
                            } else {
                                int i10 = ((in.swiggy.android.feature.collection.navigation.s) a0Var).f48122a;
                                Fragment fragment11 = gVar.f49310a;
                                FragmentActivity activity6 = fragment11.getActivity();
                                if (activity6 != null) {
                                    com.facebook.appevents.c.b0(activity6.getWindow(), false);
                                }
                                in.swiggy.android.widget.grid.rxcards.view.di.b.d0(i10, fragment11.getActivity());
                            }
                        } else {
                            in.swiggy.android.widget.grid.rxcards.view.di.b.i0(gVar.f49310a.getActivity(), true);
                        }
                    } else {
                        gVar.b(((in.swiggy.android.feature.collection.navigation.b) a0Var).f48090a);
                    }
                } else {
                    gVar.q(((in.swiggy.android.feature.collection.navigation.t) a0Var).f48123a);
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.discovery.services.a aVar2 = (in.swiggy.android.discovery.services.a) aVar.f73384d;
                in.swiggy.android.feature.landing.service.g gVar6 = (in.swiggy.android.feature.landing.service.g) aVar.f73383c;
                u4 u4Var = (u4) obj;
                u4Var.getClass();
                if (u4Var instanceof in.swiggy.android.mndutils.navigation.i) {
                    in.swiggy.android.commonapp_kit.feature.header.location.a aVar3 = gVar6.f49311c;
                    if (aVar3 != null) {
                        in.swiggy.android.commonapp_kit.feature.header.location.a.a(aVar3, false, ((in.swiggy.android.mndutils.navigation.i) u4Var).b, 5);
                    }
                } else if (u4Var instanceof in.swiggy.android.mndutils.navigation.w) {
                    in.swiggy.android.mndutils.navigation.w wVar2 = (in.swiggy.android.mndutils.navigation.w) u4Var;
                    ((in.swiggy.android.clusterwidget.masthead.k) gVar6.u.getF87262a()).b(wVar2.b, wVar2.f57409a);
                } else if (u4Var instanceof m1) {
                    m1 m1Var = (m1) u4Var;
                    gVar6.m(m1Var.f57327a, m1Var.b, m1Var.f57328c, m1Var.f57329d, m1Var.f57330e);
                } else if (u4Var instanceof r0) {
                    r0 r0Var = (r0) u4Var;
                    gVar6.j(r0Var.f57366a, r0Var.f57367c, r0Var.b);
                } else if (u4Var instanceof i2) {
                    i2 i2Var = (i2) u4Var;
                    gVar6.o(i2Var.b, i2Var.f57299a);
                } else if (u4Var instanceof h2) {
                    h2 h2Var = (h2) u4Var;
                    VegModePopupInfo vegModePopupInfo = h2Var.f57292a;
                    Function1 function5 = h2Var.b;
                    aVar2.getClass();
                    vegModePopupInfo.getClass();
                    Fragment fragment12 = (Fragment) aVar2.f42376f.get();
                    if (fragment12 != null && in.swiggy.android.accounts.utils.b.o(fragment12) != null && in.swiggy.android.dodineoutwidgets.di.a.z(fragment12) && (activity = fragment12.getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("VegPopupSelectionFragment");
                        VegPopupSelectionFragment vegPopupSelectionFragment = fragmentFindFragmentByTag instanceof VegPopupSelectionFragment ? (VegPopupSelectionFragment) fragmentFindFragmentByTag : null;
                        if (vegPopupSelectionFragment == null) {
                            vegPopupSelectionFragment = new VegPopupSelectionFragment();
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("popup_data", vegModePopupInfo);
                            bundle.putBoolean("is_gourmet_dark", false);
                            bundle.putString("veg_selection_result_key", "veg_selection_result");
                            vegPopupSelectionFragment.setArguments(bundle);
                        }
                        if (!vegPopupSelectionFragment.isAdded()) {
                            in.swiggy.android.dodineoutwidgets.di.a.M(vegPopupSelectionFragment, supportFragmentManager, "VegPopupSelectionFragment", true);
                        }
                        in.swiggy.android.widget.multisizemxn.item.n.H(vegPopupSelectionFragment, "veg_selection_result", new b3(1, function5));
                    }
                } else if (u4Var instanceof w3) {
                    w3 w3Var = (w3) u4Var;
                    gVar6.r(w3Var.f57414c, w3Var.f57413a, w3Var.b);
                } else if (u4Var instanceof in.swiggy.android.mndutils.navigation.w1) {
                    gVar6.s(((in.swiggy.android.mndutils.navigation.w1) u4Var).f57411a);
                } else if (u4Var instanceof m2) {
                    gVar6.p(((m2) u4Var).f57331a);
                } else if (u4Var instanceof u2) {
                    int i11 = ((u2) u4Var).f57397a;
                    Fragment fragment13 = gVar6.f49310a;
                    FragmentActivity activity7 = fragment13.getActivity();
                    if (activity7 != null) {
                        com.facebook.appevents.c.b0(activity7.getWindow(), false);
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.d0(i11, fragment13.getActivity());
                } else if (u4Var instanceof e1) {
                    in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar6 = ((e1) u4Var).f57255a;
                    Fragment fragment14 = gVar6.f49313e;
                    if (cVar6 != null && in.swiggy.android.dodineoutwidgets.di.a.z(fragment14)) {
                        CollectionFragment collectionFragment5 = fragment14 instanceof CollectionFragment ? (CollectionFragment) fragment14 : null;
                        if (collectionFragment5 != null) {
                            in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.d dVar3 = (in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.d) collectionFragment5.A0.getF87262a();
                            dVar3.getClass();
                            dVar3.f50817e = cVar6;
                        }
                        PCFilterSeeAllBottomSheet pCFilterSeeAllBottomSheet = new PCFilterSeeAllBottomSheet();
                        FragmentManager childFragmentManager2 = fragment14.getChildFragmentManager();
                        childFragmentManager2.getClass();
                        in.swiggy.android.dodineoutwidgets.di.a.O(pCFilterSeeAllBottomSheet, childFragmentManager2, "PCFilterSeeAllBottomShe");
                    }
                } else if (u4Var instanceof q0) {
                    q0 q0Var = (q0) u4Var;
                    in.swiggy.android.discovery.services.a.b(aVar2, q0Var.f57358a, q0Var.b);
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.feature.landing.service.g gVar7 = (in.swiggy.android.feature.landing.service.g) aVar.f73383c;
                in.swiggy.android.discovery.services.a aVar4 = (in.swiggy.android.discovery.services.a) aVar.f73384d;
                u4 u4Var2 = (u4) obj;
                u4Var2.getClass();
                if (u4Var2 instanceof r0) {
                    r0 r0Var2 = (r0) u4Var2;
                    String str13 = r0Var2.f57366a;
                    if (utils.a.c(str13)) {
                        Pair pairD = utils.a.d(str13);
                        String str14 = (String) pairD.f87263a;
                        String str15 = (String) pairD.b;
                        FragmentActivity activity8 = gVar7.f49313e.getActivity();
                        if (activity8 != null && (supportFragmentManager2 = activity8.getSupportFragmentManager()) != null) {
                            dagger.a aVar5 = gVar7.s;
                            if (aVar5 == null) {
                                Intrinsics.l("voucherFragmentLauncher");
                                throw null;
                            }
                            ((in.swiggy.android.dovoucher.fragments.c) aVar5.get()).getClass();
                            VoucherDetailCardFragment voucherDetailCardFragment = new VoucherDetailCardFragment();
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("voucherId", str14);
                            bundle2.putString("brandId", str15);
                            voucherDetailCardFragment.setArguments(bundle2);
                            q1 q1VarBeginTransaction = supportFragmentManager2.beginTransaction();
                            q1VarBeginTransaction.g(0, voucherDetailCardFragment, "VoucherDetailDialog", 1);
                            q1VarBeginTransaction.f();
                        }
                    } else {
                        gVar7.getClass();
                        Fragment fragment15 = gVar7.f49313e;
                        if (fragment15 instanceof CollectionFragment) {
                            String strConcat = !StringsKt.K(str13, "?", false) ? str13.concat("?") : str13.concat("&");
                            str13 = strConcat + "delivery_date=" + ((k0) ((CollectionFragment) fragment15).u1()).b2;
                        }
                        aVar4.c(str13, r0Var2.f57367c, r0Var2.b);
                    }
                } else if (u4Var2 instanceof p0) {
                    aVar4.a(((p0) u4Var2).f57352a);
                } else if (u4Var2 instanceof s0) {
                    aVar4.d();
                } else if (u4Var2 instanceof w0) {
                    aVar4.c("swiggy://dislike", null, null);
                } else if (u4Var2 instanceof f1) {
                    f1 f1Var = (f1) u4Var2;
                    aVar4.h(f1Var.f57264a, f1Var.b, f1Var.f57265c, f1Var.f57266d);
                } else if (u4Var2 instanceof k1) {
                    aVar4.i();
                } else if (u4Var2 instanceof s1) {
                    aVar4.j();
                } else if (u4Var2 instanceof u1) {
                    aVar4.k(((u1) u4Var2).f57396a);
                } else if (u4Var2 instanceof in.swiggy.android.mndutils.navigation.q1) {
                    aVar4.n(((in.swiggy.android.mndutils.navigation.q1) u4Var2).f57359a);
                } else if (u4Var2 instanceof c1) {
                    aVar4.e(((c1) u4Var2).f57239a, false);
                } else if (u4Var2 instanceof d3) {
                    aVar4.o(((d3) u4Var2).f57250a);
                } else if (u4Var2 instanceof v1) {
                    aVar4.l(((v1) u4Var2).f57405a);
                } else if (u4Var2 instanceof c2) {
                    c2 c2Var = (c2) u4Var2;
                    ProductCardWidgetDataModel productCardWidgetDataModel = c2Var.f57240a;
                    List<in.swiggy.android.mndutils.model.j> list4 = c2Var.b;
                    aVar4.getClass();
                    list4.getClass();
                    for (in.swiggy.android.mndutils.model.j jVar3 : list4) {
                        View view9 = jVar3.b;
                        String str16 = jVar3.f57218a;
                        WeakHashMap weakHashMap = x0.f10008a;
                        o0.n(view9, str16);
                    }
                    Fragment fragment16 = (Fragment) aVar4.f42376f.get();
                    if (fragment16 != null && (cVarO3 = in.swiggy.android.accounts.utils.b.o(fragment16)) != null) {
                        cVarO3.b(fragment16, productCardWidgetDataModel, list4);
                    }
                } else if (u4Var2 instanceof q3) {
                    ToolTipTargetData toolTipTargetData = ((q3) u4Var2).f57363a;
                    aVar4.getClass();
                    toolTipTargetData.getClass();
                    WeakReference weakReference = aVar4.f42376f;
                    Fragment fragment17 = (Fragment) weakReference.get();
                    if (fragment17 != null && (cVarO2 = in.swiggy.android.accounts.utils.b.o(fragment17)) != null) {
                        Fragment fragment18 = (Fragment) weakReference.get();
                        if (fragment18 != null) {
                            DiscoveryFragment discoveryFragment = fragment18 instanceof DiscoveryFragment ? (DiscoveryFragment) fragment18 : null;
                            z = (discoveryFragment != null ? discoveryFragment.B1().c() : null) == BusinessLine.Instamart;
                        }
                        cVarO2.c(fragment17, z, toolTipTargetData);
                    }
                } else if ((u4Var2 instanceof in.swiggy.android.mndutils.navigation.r) && (fragment = (Fragment) aVar4.f42376f.get()) != null && (cVarO = in.swiggy.android.accounts.utils.b.o(fragment)) != null) {
                    cVarO.a(fragment);
                }
                return Unit.f87273a;
        }
    }
}
