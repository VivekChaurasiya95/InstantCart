package in.swiggy.android.imPdp.views;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.ComposeShader;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Build;
import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.h2;
import androidx.core.view.k2;
import androidx.core.view.o0;
import androidx.core.view.p0;
import androidx.core.view.x0;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment;
import in.swiggy.android.menupage.viewmodel.x;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetBehaviour;
import in.swiggy.android.mxn.bindingadapters.w;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EdpEntityMastHeadWidgetItem;
import in.swiggy.android.mxn.feature.dineout.featureAds.ui.AnimatedFeaturedDineoutWidget;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.mxn.grid.viewmodels.f0;
import in.swiggy.android.nux.databinding.n;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.tejas.commons.container.model.AnimationType;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.ranges.r;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53027a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f53028c;

    public /* synthetic */ g(in.swiggy.android.screenshotcapture.internal.upload.b bVar, in.swiggy.android.screenshotcapture.internal.upload.l lVar, in.swiggy.android.screenshotcapture.internal.upload.l lVar2) {
        this.f53027a = 27;
        this.b = lVar;
        this.f53028c = lVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:216:0x02ee, code lost:
    
        r0 = null;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int iJ;
        ObservableInt observableInt;
        int i2 = this.f53027a;
        int i3 = 12;
        int i4 = 1;
        int iMax = 0;
        Object obj = this.f53028c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) obj;
                in.swiggy.android.commonapp.navigator.a aVar = IMPdpFragment.g2;
                if (((IMPdpFragment) obj2).getView() == null || function0 == null) {
                    return;
                }
                return;
            case 1:
                IMPdpFragment iMPdpFragment = (IMPdpFragment) obj2;
                String str = (String) obj;
                in.swiggy.android.commonapp.navigator.a aVar2 = IMPdpFragment.g2;
                if (((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.f52983j || ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).S.b) {
                    iMPdpFragment.H1(str);
                    return;
                } else {
                    iMPdpFragment.I1(str);
                    return;
                }
            case 2:
                IMPdpFragment iMPdpFragment2 = (IMPdpFragment) obj2;
                IMPdpChildLayout iMPdpChildLayout = (IMPdpChildLayout) obj;
                in.swiggy.android.commonapp.navigator.a aVar3 = IMPdpFragment.g2;
                if (iMPdpFragment2.getView() == null || com.facebook.appevents.j.C(Boolean.valueOf(iMPdpChildLayout.isAttachedToWindow()))) {
                    return;
                }
                iMPdpFragment2.C1(1.0f, 1.0f, null);
                return;
            case 3:
                ((in.swiggy.android.instamart_widgets.featuredproducts.l) obj2).u(((RecyclerView) obj).computeHorizontalScrollOffset());
                return;
            case 4:
                RecyclerView recyclerView = (RecyclerView) obj2;
                in.swiggy.android.commonsui.rv.d dVar = (in.swiggy.android.commonsui.rv.d) obj;
                if (in.swiggy.android.foodcartcommons.services.c.D(recyclerView, dVar)) {
                    return;
                }
                while (recyclerView.getItemDecorationCount() > 0) {
                    recyclerView.m0(0);
                }
                recyclerView.h(dVar);
                return;
            case 5:
                View view = (View) obj2;
                in.swiggy.android.tejas.commons.gradient.b bVar = (in.swiggy.android.tejas.commons.gradient.b) obj;
                float width = view.getWidth();
                float height = view.getHeight();
                try {
                    List listA = bVar.a();
                    ArrayList arrayList = new ArrayList(b0.q(listA, 10));
                    int i5 = 0;
                    for (Object obj3 : listA) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            a0.p();
                            throw null;
                        }
                        int iQ = com.facebook.appevents.internal.e.Q((String) obj3, 0);
                        Float f2 = (Float) CollectionsKt.W(i5, bVar.c());
                        if (f2 != null) {
                            float fFloatValue = f2.floatValue();
                            if (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO <= fFloatValue && fFloatValue <= 1.0f) {
                                iQ = androidx.core.graphics.b.e(iQ, (int) (f2.floatValue() * 255.0f));
                            }
                        }
                        arrayList.add(Integer.valueOf(iQ));
                        i5 = i6;
                    }
                    int[] iArrD0 = CollectionsKt.D0(arrayList);
                    if (iArrD0.length < 2) {
                        return;
                    }
                    int length = iArrD0.length;
                    float[] fArr = new float[length];
                    for (int i7 = 0; i7 < length; i7++) {
                        fArr[i7] = i7 / (iArrD0.length - 1);
                    }
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    view.setBackground(new in.swiggy.android.commonsui.drawables.a(new ComposeShader(new RadialGradient(width * 0.84f, height * 0.5f, width * 1.4f, iArrD0, fArr, tileMode), new RadialGradient(width * (-0.7f), height * 1.18f, height * 1.8f, new int[]{0, -1}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, tileMode), PorterDuff.Mode.SRC_OVER)));
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 6:
                View view2 = (View) obj;
                in.swiggy.android.commonapp.navigator.e eVar = SplitPageOverlayFragment.W1;
                if (!((SplitPageOverlayFragment) obj2).isAdded()) {
                    return;
                }
                if (Build.VERSION.SDK_INT <= 29) {
                    Context context = view2.getContext();
                    context.getClass();
                    Resources resources = context.getResources();
                    int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                    if (identifier > 0) {
                        iMax = resources.getDimensionPixelSize(identifier);
                    }
                } else {
                    WeakHashMap weakHashMap = x0.f10008a;
                    k2 k2VarA = p0.a(view2);
                    if (k2VarA != null) {
                        h2 h2Var = k2VarA.f9964a;
                        androidx.core.graphics.c cVarG = h2Var.g(519);
                        iMax = Math.max(cVarG.f9753d, com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128).f9753d);
                    }
                }
                if (iMax <= 0 || view2.getPaddingBottom() >= iMax) {
                    return;
                }
                Object parent = view2.getParent();
                if (parent instanceof View) {
                    View view3 = (View) parent;
                    while (view3 != null) {
                        if (view3.getPaddingBottom() >= iMax) {
                            return;
                        }
                        Object parent2 = view3.getParent();
                        view3 = parent2 instanceof View ? (View) parent2 : null;
                    }
                    view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), iMax);
                    return;
                }
                break;
            case 7:
                in.swiggy.android.instamartcommons.imReels.fragment.f fVar = ImReelsFragment.b2;
                ((in.swiggy.android.instamartcommons.imReels.fragment.k) ((ImReelsFragment) obj2).u1()).K.f(((ViewPager2) obj).getCurrentItem() + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return;
            case 8:
                in.swiggy.android.listingkit.rv.c cVar = (in.swiggy.android.listingkit.rv.c) obj2;
                RecyclerView recyclerView2 = (RecyclerView) obj;
                cVar.f55449h = false;
                if (recyclerView2.s) {
                    WeakReference weakReference = cVar.f55447f;
                    if ((weakReference != null ? (RecyclerView) weakReference.get() : null) != recyclerView2) {
                        return;
                    }
                    cVar.k();
                    return;
                }
                return;
            case 9:
                x xVar = (x) obj2;
                if (Intrinsics.e(xVar.q, (in.swiggy.android.menu.tabsection.a) obj)) {
                    xVar.f56952m = false;
                    return;
                }
                return;
            case 10:
                ((in.swiggy.android.mvvm.aarch.g) obj2).a((in.swiggy.android.commons.utils.l) obj);
                return;
            case 11:
                ((LinearLayout) obj2).setVisibility(8);
                ((Function1) obj).invoke(Boolean.FALSE);
                return;
            case 12:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj2;
                if (Intrinsics.e(lottieAnimationView.getTag(in.swiggy.android.commonapp.h.surgeLottieView), (String) obj)) {
                    lottieAnimationView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    lottieAnimationView.setVisibility(0);
                    lottieAnimationView.j();
                    lottieAnimationView.animate().alpha(1.0f).setDuration(500L).start();
                    return;
                }
                return;
            case 13:
                int i8 = CustomBottomSheetBehaviour.d0;
                ((View) obj2).setLayoutParams((ViewGroup.LayoutParams) obj);
                return;
            case 14:
                RecyclerView recyclerView3 = (RecyclerView) obj2;
                b1 b1Var = (b1) obj;
                int i9 = w.f58362a;
                int itemDecorationCount = recyclerView3.getItemDecorationCount();
                for (int i10 = 0; i10 < itemDecorationCount; i10++) {
                    if (recyclerView3.V(i10) == b1Var) {
                        return;
                    }
                }
                while (recyclerView3.getItemDecorationCount() > 0) {
                    recyclerView3.m0(0);
                }
                recyclerView3.h(b1Var);
                return;
            case 15:
                ((u) obj2).A1((RecyclerView) obj);
                return;
            case 16:
                View view4 = (View) obj;
                int x = (int) (view4.getX() + (view4.getWidth() / 2));
                in.swiggy.android.mxn.instamart.grid.viewModel.marker.d dVar2 = (in.swiggy.android.mxn.instamart.grid.viewModel.marker.d) ((in.swiggy.android.imshoppinglist.databinding.f) obj2).b;
                in.swiggy.android.mvvm.services.k kVar = dVar2.r;
                if (kVar == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                int iN = x - kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_20dp);
                dVar2.v = iN;
                if (dVar2.u.b) {
                    ObservableInt observableInt2 = dVar2.f59846f;
                    if (observableInt2.b != iN) {
                        observableInt2.f(iN);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                EdpEntityMastHeadWidgetItem.a((EdpEntityMastHeadWidgetItem) obj2, (in.swiggy.dls.componentkit.rdpmasthead.datamodels.b) obj);
                return;
            case 18:
                AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget = (AnimatedFeaturedDineoutWidget) obj2;
                in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar4 = (in.swiggy.android.mxn.feature.dineout.featureAds.model.a) obj;
                in.swiggy.android.mxn.databinding.a aVar5 = animatedFeaturedDineoutWidget.f58583k;
                int width2 = aVar5.y.getWidth();
                int i11 = aVar4.f58563d;
                boolean z = aVar4.n;
                int i12 = width2 - i11;
                if (i12 < 0) {
                    i12 = 0;
                }
                if (z) {
                    iJ = 0;
                } else {
                    iJ = (int) in.swiggy.android.menupage.fragment.g.j(45.0f, animatedFeaturedDineoutWidget.getContext());
                    if (iJ > i12) {
                        iJ = i12;
                    }
                    i12 -= iJ;
                }
                ViewPager2 viewPager2 = aVar5.y;
                viewPager2.setPadding(iJ, 0, i12, 0);
                int width3 = (viewPager2.getWidth() - iJ) - i12;
                i4 = width3 >= 1 ? width3 : 1;
                float fC = 1.13f;
                if (z && i4 > 0) {
                    float f3 = 1.86f - (i12 / i4);
                    if (f3 > 0.01f) {
                        fC = r.c(2.0f / f3, 1.01f, 2.5f);
                    }
                }
                float f4 = fC;
                ContainerAnimation containerAnimation = aVar4.f58562c;
                if ((containerAnimation != null ? containerAnimation.getType() : null) == AnimationType.ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT) {
                    int i13 = aVar4.f58561a;
                    boolean z2 = aVar4.n;
                    viewPager2.setPageTransformer(new f0(viewPager2, i13, z2 ? f4 : 1.15f, f4, z2));
                }
                in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar3 = animatedFeaturedDineoutWidget.f58582j;
                if (dVar3 == null || (observableInt = dVar3.Y) == null) {
                    return;
                }
                viewPager2.i(observableInt.b, false);
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget2 = (AnimatedFeaturedDineoutWidget) obj2;
                in.swiggy.android.mxn.databinding.a aVar6 = animatedFeaturedDineoutWidget2.f58583k;
                aVar6.x.setDataModel((in.swiggy.dls.common_component_kit.view.dotIndicator.model.f) obj);
                aVar6.x.post(new in.swiggy.android.imOverlay.ui.b(animatedFeaturedDineoutWidget2, i3));
                return;
            case 20:
                ((in.swiggy.android.listingkit.interfaces.g) obj).e((int) in.swiggy.android.nux.loginlimit.h.F((View) obj2));
                return;
            case 21:
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) obj2;
                Function1 function1 = (Function1) obj;
                int[] iArr = new int[2];
                lottieAnimationView2.getLocationOnScreen(iArr);
                utils.b bVar2 = new utils.b(lottieAnimationView2.getHeight(), (lottieAnimationView2.getWidth() / 2.0f) + iArr[0], (lottieAnimationView2.getHeight() / 2.0f) + iArr[1], lottieAnimationView2.getWidth());
                if (function1 != null) {
                    return;
                }
                return;
            case 22:
                in.swiggy.android.widget.grid.meals.view.di.a.h((RecyclerView) obj2, (in.swiggy.android.mxn.grid.usecase.a) obj);
                return;
            case 23:
                in.swiggy.android.mxn.instamart.pdp.a aVar7 = (in.swiggy.android.mxn.instamart.pdp.a) obj2;
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj;
                in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar8 = aVar7.f59927h;
                if (aVar8 == null) {
                    Intrinsics.l("currentViewMode");
                    throw null;
                }
                aVar8.s0().f(ref$IntRef.f87427a);
                in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar9 = aVar7.f59927h;
                if (aVar9 != null) {
                    aVar9.s0().b();
                    return;
                } else {
                    Intrinsics.l("currentViewMode");
                    throw null;
                }
            case 24:
                in.swiggy.android.mxn_common.bindingadapters.e eVar2 = (in.swiggy.android.mxn_common.bindingadapters.e) obj;
                if (((RecyclerView) obj2).getAdapter() == eVar2) {
                    eVar2.h();
                    return;
                }
                return;
            case 25:
                n nVar = (n) obj2;
                View view5 = nVar.f10142e;
                com.phonepe.intent.sdk.api.c cVar2 = new com.phonepe.intent.sdk.api.c(i3, (LoginSignupServices) obj, nVar);
                WeakHashMap weakHashMap2 = x0.f10008a;
                o0.m(view5, cVar2);
                return;
            case 26:
                ((in.swiggy.android.perfkit.jankstats.internal.i) obj2).x((Activity) obj);
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(new in.swiggy.android.screenshotcapture.internal.upload.a((in.swiggy.android.screenshotcapture.internal.upload.l) obj2, (in.swiggy.android.screenshotcapture.internal.upload.l) obj));
                return;
            case 28:
                in.swiggy.android.searchlanding.helper.a aVar10 = (in.swiggy.android.searchlanding.helper.a) obj;
                ConstraintLayout constraintLayout = ((in.swiggy.android.searchlanding.helper.d) obj2).f63688a;
                TransitionManager.beginDelayedTransition(constraintLayout, aVar10.b);
                aVar10.f63682a.b(constraintLayout);
                return;
            default:
                View view6 = (View) obj2;
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(view6.getContext(), in.swiggy.android.commonsui.ui.b.translate_out);
                animationLoadAnimation.setAnimationListener(new in.swiggy.android.feature.landing.utils.b(i4, view6, (Function0) obj));
                view6.startAnimation(animationLoadAnimation);
                return;
        }
    }

    public /* synthetic */ g(int i2, Object obj, Object obj2) {
        this.f53027a = i2;
        this.b = obj;
        this.f53028c = obj2;
    }
}
