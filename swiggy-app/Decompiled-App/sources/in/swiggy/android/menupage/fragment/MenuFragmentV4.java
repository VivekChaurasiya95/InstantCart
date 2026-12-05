package in.swiggy.android.menupage.fragment;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Property;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.work.impl.model.p;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.swiggy.android.commonapp.search.compose.result.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.compose.screen.host.w7;
import in.swiggy.android.composer.common.m;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.feature.menuv2.viewmodel.i;
import in.swiggy.android.foodcartcommons.fragment.ComponentCartFragment;
import in.swiggy.android.instamart_tooltip_kit.o1;
import in.swiggy.android.listingkit.interfaces.h;
import in.swiggy.android.menupage.databinding.h0;
import in.swiggy.android.menupage.databinding.t0;
import in.swiggy.android.menupage.databinding.v0;
import in.swiggy.android.menupage.databinding.y;
import in.swiggy.android.menupage.j;
import in.swiggy.android.menupage.menuprogressbar.u;
import in.swiggy.android.menupage.view.CartFabV4;
import in.swiggy.android.menupage.viewmodel.s;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.view.SwiggyCardView;
import in.swiggy.dls.common_component_kit.nudgecallout.ui.NudgeCallOutView;
import in.swiggy.dls.im.componentkit.items.tooltip.ImageTooltipConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.a0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006:\u0001\tB\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lin/swiggy/android/menupage/fragment/MenuFragmentV4;", "Lin/swiggy/android/foodcartcommons/fragment/ComponentCartFragment;", "Lin/swiggy/android/menupage/viewmodel/s;", "Lin/swiggy/android/menupage/databinding/h0;", "Lin/swiggy/android/listingkit/interfaces/h;", "Lin/swiggy/android/menucommons/intefaces/a;", "Lin/swiggy/android/menukit/interfaces/a;", "<init>", "()V", "in/swiggy/android/menupage/fragment/g", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuFragmentV4 extends ComponentCartFragment<s, h0> implements h, in.swiggy.android.menucommons.intefaces.a, in.swiggy.android.menukit.interfaces.a {
    public static final /* synthetic */ int p2 = 0;
    public in.swiggy.android.searchresults.f A1;
    public dagger.a C1;
    public dagger.a T1;
    public IFeatureFlags U1;
    public Optional V1;
    public String W1;
    public WebView X1;
    public com.google.net.cronet.okhttptransport.b Y1;
    public in.swiggy.android.activityservices.impl.quickOverlayAnimation.f Z1;
    public g0 a2;
    public b b2;
    public final LinkedHashMap c2;
    public boolean d2;
    public in.swiggy.android.widgetitem.dishfirst.kit.c e1;
    public boolean e2;
    public w7 f2;
    public k g1;
    public in.swiggy.android.menupage.menuprogressbar.a g2;
    public NudgeData h2;
    public String i2;
    public final ViewModelLazy j2;
    public final Lazy k2;
    public y l2;
    public t0 m2;
    public v0 n2;
    public m o2;
    public in.swiggy.android.commons.utils.contextservice.c p1;
    public in.swiggy.android.listingkit.interfaces.k x1;
    public in.swiggy.android.menupage.service.b y1;

    /* JADX INFO: renamed from: in.swiggy.android.menupage.fragment.MenuFragmentV4$onViewCreated$5, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.fragment.MenuFragmentV4$onViewCreated$5", f = "MenuFragmentV4.kt", l = {240}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass5 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56286a;

        /* JADX INFO: renamed from: in.swiggy.android.menupage.fragment.MenuFragmentV4$onViewCreated$5$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.fragment.MenuFragmentV4$onViewCreated$5$1", f = "MenuFragmentV4.kt", l = {242}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56287a;
            public final /* synthetic */ MenuFragmentV4 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MenuFragmentV4 menuFragmentV4, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = menuFragmentV4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass1(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f56287a;
                if (i2 == 0) {
                    l.b(obj);
                    AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
                    MenuFragmentV4 menuFragmentV4 = this.b;
                    IFeatureFlags iFeatureFlags = menuFragmentV4.U1;
                    if (iFeatureFlags == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    if (!in.swiggy.android.apputils.network.f.d(iFeatureFlags)) {
                        return Unit.f87273a;
                    }
                    q0 q0Var = in.swiggy.android.apputils.network.f.f30376d;
                    in.swiggy.android.foodcart.fragments.d dVar = new in.swiggy.android.foodcart.fragments.d(menuFragmentV4, 10);
                    this.f56287a = 1;
                    if (q0Var.collect(dVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                p.e();
                return null;
            }
        }

        public AnonymousClass5(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return MenuFragmentV4.this.new AnonymousClass5(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f56286a;
            if (i2 == 0) {
                l.b(obj);
                Lifecycle.State state = Lifecycle.State.RESUMED;
                MenuFragmentV4 menuFragmentV4 = MenuFragmentV4.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(menuFragmentV4, null);
                this.f56286a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(menuFragmentV4, state, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    public MenuFragmentV4() {
        super(j.menu_fragment_v4, q.a(s.class));
        this.W1 = "";
        this.c2 = new LinkedHashMap();
        this.j2 = new ViewModelLazy(q.a(i.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.menupage.fragment.MenuFragmentV4$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.menupage.fragment.MenuFragmentV4$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.menupage.fragment.MenuFragmentV4$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        });
        this.k2 = LazyKt.lazy(new a(this, 0));
    }

    public static final boolean S1(t0 t0Var) {
        SwiggyCardView swiggyCardView = t0Var.D;
        return swiggyCardView.isShown() && swiggyCardView.getTranslationY() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && swiggyCardView.getAlpha() == 1.0f;
    }

    public static final void T1(t0 t0Var, in.swiggy.android.mvvm.viewmodels.k kVar) {
        View viewFindViewById;
        MroCartEntry mroCartEntry;
        boolean zS1 = S1(t0Var);
        CartFabV4 cartFabV4 = t0Var.x;
        if (zS1 && (viewFindViewById = cartFabV4.findViewById(in.swiggy.android.menupage.i.cart_fab)) != null && viewFindViewById.isShown() && viewFindViewById.getWidth() > 0 && viewFindViewById.getHeight() > 0) {
            if (!kVar.H.b) {
                ICartServiceProvider iCartServiceProvider = kVar.X1;
                if (iCartServiceProvider == null || (mroCartEntry = (MroCartEntry) CollectionsKt.p0(kVar.m4())) == null || !iCartServiceProvider.isMultiCartEnabledForScope(mroCartEntry.getContext().getScope())) {
                    return;
                }
                String strM = w.m(mroCartEntry.getContext().getScope(), ":", mroCartEntry.getContext().getRestaurantId());
                if (Intrinsics.e(kVar.Y1, strM)) {
                    return;
                }
                kVar.b4().a(kVar.b4().t("menu", "impression-cart", null, 9999));
                kVar.Y1 = strM;
                return;
            }
            View viewFindViewById2 = cartFabV4.findViewById(in.swiggy.android.menupage.i.view_all_carts);
            if (viewFindViewById2 == null || !viewFindViewById2.isShown() || viewFindViewById2.getWidth() <= 0 || viewFindViewById2.getHeight() <= 0) {
                return;
            }
            List listM4 = kVar.m4();
            if (!in.swiggy.android.mvvm.viewmodels.k.z4(listM4)) {
                listM4 = null;
            }
            if (listM4 == null) {
                listM4 = EmptyList.f87280a;
            }
            List list = listM4.size() > 1 ? listM4 : null;
            if (list != null) {
                String strB0 = CollectionsKt.b0(list, CLConstants.SALT_DELIMETER, null, null, new in.swiggy.android.menupage.viewmodel.q(11), 30);
                if (Intrinsics.e(kVar.Z1, strB0)) {
                    return;
                }
                in.swiggy.android.mvvm.viewmodels.k.G4(kVar, "impression-cart", listM4, 2);
                kVar.Z1 = strB0;
            }
        }
    }

    public static final void U1(final int i2, final t0 t0Var, final MenuFragmentV4 menuFragmentV4, final in.swiggy.android.mvvm.viewmodels.k kVar, final Ref$BooleanRef ref$BooleanRef) {
        if (!menuFragmentV4.isAdded() || menuFragmentV4.getView() == null || ref$BooleanRef.f87424a || menuFragmentV4.d2 || !kVar.v.b || !kVar.H.b) {
            return;
        }
        try {
            if (menuFragmentV4.getParentFragmentManager().findFragmentByTag("ExclusivityCommsBottomSheetFragment") == null) {
                if (menuFragmentV4.e2 || !((s) menuFragmentV4.u1()).e6()) {
                    in.swiggy.android.menupage.service.b bVar = menuFragmentV4.y1;
                    if (bVar == null) {
                        Intrinsics.l("menuService");
                        throw null;
                    }
                    if (bVar.b()) {
                        boolean zS1 = S1(t0Var);
                        CartFabV4 cartFabV4 = t0Var.x;
                        if (!zS1) {
                            if (i2 > 0) {
                                SwiggyCardView swiggyCardView = t0Var.D;
                                swiggyCardView.getClass();
                                final int i3 = 0;
                                menuFragmentV4.O1(swiggyCardView, 100L, new Function0(menuFragmentV4) { // from class: in.swiggy.android.menupage.fragment.c
                                    public final /* synthetic */ MenuFragmentV4 b;

                                    {
                                        this.b = menuFragmentV4;
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i4 = i3;
                                        t0 t0Var2 = t0Var;
                                        in.swiggy.android.mvvm.viewmodels.k kVar2 = kVar;
                                        Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                                        int i5 = i2;
                                        MenuFragmentV4 menuFragmentV5 = this.b;
                                        switch (i4) {
                                            case 0:
                                                int i6 = MenuFragmentV4.p2;
                                                if (menuFragmentV5.isAdded() && menuFragmentV5.getView() != null) {
                                                    MenuFragmentV4.U1(i5 - 1, t0Var2, menuFragmentV5, kVar2, ref$BooleanRef2);
                                                }
                                                break;
                                            default:
                                                int i7 = MenuFragmentV4.p2;
                                                if (menuFragmentV5.isAdded() && menuFragmentV5.getView() != null) {
                                                    MenuFragmentV4.U1(i5 - 1, t0Var2, menuFragmentV5, kVar2, ref$BooleanRef2);
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        FragmentActivity activity = menuFragmentV4.getActivity();
                        if (activity == null) {
                            return;
                        }
                        View viewFindViewById = cartFabV4.findViewById(in.swiggy.android.menupage.i.view_all_carts);
                        if (viewFindViewById != null) {
                            int i4 = 1;
                            if (viewFindViewById.isShown() && viewFindViewById.getWidth() > 0 && viewFindViewById.getHeight() > 0) {
                                in.swiggy.android.menupage.tooltip.a aVar = (in.swiggy.android.menupage.tooltip.a) menuFragmentV4.k2.getF87262a();
                                Object obj = menuFragmentV4.F1().get();
                                obj.getClass();
                                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                                IFeatureFlags iFeatureFlags = menuFragmentV4.U1;
                                if (iFeatureFlags == null) {
                                    Intrinsics.l("featureFlags");
                                    throw null;
                                }
                                a aVar2 = new a(menuFragmentV4, i4);
                                aVar.getClass();
                                Boolean bool = o1.f54402a;
                                ToolTipType toolTipType = ToolTipType.MENU_CART_FTUE;
                                if (o1.b(z.c(toolTipType), sharedPreferences, iFeatureFlags, null) != null) {
                                    String value = iFeatureFlags.getValue("android_menu_cart_ftue_asset_id");
                                    if (value == null) {
                                        value = "";
                                    }
                                    if (StringsKt.T(value)) {
                                        value = "MRO/Tooltip5.png";
                                    }
                                    Resources resources = activity.getResources();
                                    resources.getClass();
                                    ImageTooltipConfig imageTooltipConfigN = new androidx.constraintlayout.core.motion.utils.f(value, resources, aVar.f56678a).n(toolTipType);
                                    if (imageTooltipConfigN == null) {
                                        return;
                                    }
                                    ToolTipTargetData toolTipTargetData = new ToolTipTargetData(toolTipType, "menu_cart_ftue_tooltip_manager", "", imageTooltipConfigN, new in.swiggy.android.food.utils.a(viewFindViewById, i4), null, new AnalyticsData("menu", "", "{}", "impression-cart-compare-ftue", null, 0, null, null, 208, null), null, false, 416);
                                    toolTipTargetData.e(viewFindViewById);
                                    FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                                    supportFragmentManager.getClass();
                                    if (supportFragmentManager.isDestroyed() || supportFragmentManager.isStateSaved() || supportFragmentManager.findFragmentByTag("menu_cart_ftue_tooltip_manager") != null) {
                                        return;
                                    }
                                    String str = TooltipHighlightFragment.C0;
                                    TooltipHighlightFragment tooltipHighlightFragmentH = in.swiggy.android.nux.fragments.b.H(toolTipTargetData);
                                    tooltipHighlightFragmentH.T = aVar2;
                                    tooltipHighlightFragmentH.show(supportFragmentManager, "menu_cart_ftue_tooltip_manager");
                                    ref$BooleanRef.f87424a = true;
                                    menuFragmentV4.d2 = true;
                                    menuFragmentV4.g2 = null;
                                    menuFragmentV4.R1(false);
                                    return;
                                }
                                return;
                            }
                        }
                        if (i2 > 0) {
                            final int i5 = 1;
                            menuFragmentV4.O1(cartFabV4, 100L, new Function0(menuFragmentV4) { // from class: in.swiggy.android.menupage.fragment.c
                                public final /* synthetic */ MenuFragmentV4 b;

                                {
                                    this.b = menuFragmentV4;
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i6 = i5;
                                    t0 t0Var2 = t0Var;
                                    in.swiggy.android.mvvm.viewmodels.k kVar2 = kVar;
                                    Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                                    int i7 = i2;
                                    MenuFragmentV4 menuFragmentV5 = this.b;
                                    switch (i6) {
                                        case 0:
                                            int i8 = MenuFragmentV4.p2;
                                            if (menuFragmentV5.isAdded() && menuFragmentV5.getView() != null) {
                                                MenuFragmentV4.U1(i7 - 1, t0Var2, menuFragmentV5, kVar2, ref$BooleanRef2);
                                            }
                                            break;
                                        default:
                                            int i9 = MenuFragmentV4.p2;
                                            if (menuFragmentV5.isAdded() && menuFragmentV5.getView() != null) {
                                                MenuFragmentV4.U1(i7 - 1, t0Var2, menuFragmentV5, kVar2, ref$BooleanRef2);
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            });
                        }
                    }
                }
            }
        } catch (IllegalStateException unused) {
        }
    }

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment
    public final String B1() {
        return "menu";
    }

    public final void D1() {
        LinkedHashMap linkedHashMap = this.c2;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((View) entry.getValue()).removeCallbacks((Runnable) entry.getKey());
        }
        linkedHashMap.clear();
        t0 t0Var = this.m2;
        if (t0Var != null) {
            t0Var.Z(null);
        }
        g0 g0Var = this.a2;
        if (g0Var != null) {
            ((s) u1()).M4.f56907e.H.y3(g0Var);
            ((s) u1()).s4.y3(g0Var);
            ((s) u1()).S2.y3(g0Var);
            ((s) u1()).M4.f56907e.v.y3(g0Var);
        }
        this.a2 = null;
        this.b2 = null;
    }

    public final NudgeCallOutView E1(boolean z) {
        androidx.compose.runtime.internal.b bVar;
        t0 t0Var = this.m2;
        if (t0Var == null || (bVar = t0Var.C) == null) {
            return null;
        }
        if (!bVar.m()) {
            if (!z) {
                return null;
            }
            ViewStub viewStub = (ViewStub) bVar.f6552a;
            if (viewStub != null) {
                viewStub.inflate();
            }
        }
        View view = (View) bVar.f6553c;
        if (view instanceof NudgeCallOutView) {
            return (NudgeCallOutView) view;
        }
        return null;
    }

    public final dagger.a F1() {
        dagger.a aVar = this.C1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final void H1() {
        this.h2 = null;
        boolean z = ((s) u1()).D.T.b;
        NudgeCallOutView nudgeCallOutViewE1 = E1(false);
        if (nudgeCallOutViewE1 != null) {
            nudgeCallOutViewE1.setVisibility(8);
        }
        ((s) u1()).D.T.f(false);
        ((s) u1()).S5(true);
        if (z) {
            M1(false);
        }
    }

    public final void I1(boolean z) {
        try {
            if (((s) u1()).j4 || !z) {
                return;
            }
            ((s) u1()).j4 = true;
            n.w(LifecycleOwnerKt.getLifecycleScope(this), o0.f88175a, null, new MenuFragmentV4$inflatePeriodicUrlLoadingLayout$1(this, null), 2);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.g(e2.getMessage());
        }
    }

    public final boolean J1() {
        return ((s) u1()).M.b.b && !((s) u1()).X4().A.b;
    }

    public final boolean L1() {
        return ((s) u1()).D.v.b && ((s) u1()).D.H.b;
    }

    public final void M1(boolean z) {
        String name;
        if (((s) u1()).D.v.b) {
            k kVar = this.g1;
            if (kVar == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            int i2 = 0;
            try {
                y yVar = this.l2;
                if (yVar == null) {
                    return;
                }
                CardView cardView = yVar.B;
                cardView.getClass();
                MaterialCardView materialCardView = yVar.D;
                materialCardView.getClass();
                float fC = u.c(this, kVar, z);
                float f2 = -fC;
                if (cardView.getTranslationY() == f2) {
                    return;
                }
                cardView.animate().cancel();
                ObjectAnimator duration = ObjectAnimator.ofFloat(cardView, (Property<CardView, Float>) View.TRANSLATION_Y, cardView.getTranslationY(), f2).setDuration(250L);
                duration.getClass();
                duration.addListener(new in.swiggy.android.menupage.menuprogressbar.h(fC, duration, materialCardView, i2));
                duration.start();
            } catch (Exception e2) {
                if (u.class.isAnonymousClass()) {
                    name = u.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = u.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.e(name, e2.toString());
            }
        }
    }

    public final void N1(String str, String str2, String str3) {
        ((s) u1()).J5(str, str2, str3);
    }

    public final void O1(View view, long j2, Function0 function0) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        com.moengage.pushbase.activities.d dVar = new com.moengage.pushbase.activities.d(23, this, ref$ObjectRef, function0);
        ref$ObjectRef.f87429a = dVar;
        this.c2.put(dVar, view);
        Object obj = ref$ObjectRef.f87429a;
        if (j2 > 0) {
            if (obj != null) {
                view.postDelayed((Runnable) obj, j2);
                return;
            } else {
                Intrinsics.l("task");
                throw null;
            }
        }
        if (obj != null) {
            view.post((Runnable) obj);
        } else {
            Intrinsics.l("task");
            throw null;
        }
    }

    public final void P1(boolean z) {
        ((s) u1()).L5(z);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    public final void R1(boolean z) {
        boolean z2;
        in.swiggy.android.mvvm.viewmodels.k kVar = ((s) u1()).M4.f56907e;
        boolean z3 = z && kVar.J4();
        kVar.c1.f(z3);
        kVar.U.f(z3);
        ObservableBoolean observableBoolean = kVar.S;
        if (z3) {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarN4 = kVar.n4();
            z2 = (aVarN4 != null ? aVarN4.d() : 0) > 0;
        }
        observableBoolean.f(kVar.w4(z2));
        if (z3) {
            return;
        }
        kVar.C0.f(false);
    }

    public final void V1(NudgeData nudgeData) {
        nudgeData.getClass();
        if (this.m2 == null) {
            this.h2 = nudgeData;
            return;
        }
        this.h2 = null;
        boolean zE = Intrinsics.e(nudgeData.getNudgeId(), this.i2);
        boolean z = !zE;
        Optional optional = this.V1;
        if (optional == null) {
            Intrinsics.l("menuContentNudgeFactory");
            throw null;
        }
        in.swiggy.android.feature.menuv2.service.a aVar = (in.swiggy.android.feature.menuv2.service.a) in.swiggy.android.instamart_widgets.di.b.R(optional);
        in.swiggy.dls.common_component_kit.model.k kVarA = aVar != null ? aVar.a(nudgeData, z) : null;
        if (kVarA == null) {
            H1();
            return;
        }
        if (!zE) {
            this.i2 = nudgeData.getNudgeId();
        }
        NudgeCallOutView nudgeCallOutViewE1 = E1(true);
        if (nudgeCallOutViewE1 == null) {
            H1();
            return;
        }
        nudgeCallOutViewE1.setDataModel(kVarA);
        nudgeCallOutViewE1.setEmbeddedInParent(true);
        nudgeCallOutViewE1.setVisibility(0);
        ((s) u1()).D.T.f(true);
        ((s) u1()).S5(true);
        M1(true);
    }

    public final void W1(y yVar) {
        ((s) u1()).M4.p.f(((s) u1()).D.v.b);
        boolean z = ((s) u1()).X4().A.b || ((s) u1()).M2.b;
        boolean z2 = ((Boolean) ((s) u1()).O4().C.getValue()).booleanValue() && ((s) u1()).M.b.b && !((s) u1()).X4().A.b;
        yVar.e0(Boolean.valueOf(((s) u1()).i4.b && ((s) u1()).M4.z.b && !((s) u1()).b5()));
        yVar.Z(Boolean.valueOf(z));
        yVar.a0(Boolean.valueOf(z2));
        yVar.c0(Boolean.valueOf(J1()));
        yVar.d0(Boolean.valueOf(((s) u1()).D.v.b && ((s) u1()).D.H.b));
    }

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment, in.swiggy.android.mvvm.services.m
    public final FragmentManager getSupportFragmentManager() {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        FragmentManager childFragmentManager;
        AppCompatActivity appCompatActivityA0 = a0();
        if (appCompatActivityA0 != null && (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("MenuFragmentViewModel")) != null && (childFragmentManager = fragmentFindFragmentByTag.getChildFragmentManager()) != null) {
            return childFragmentManager;
        }
        AppCompatActivity appCompatActivityA1 = a0();
        if (appCompatActivityA1 != null) {
            return appCompatActivityA1.getSupportFragmentManager();
        }
        return null;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "MenuFragmentV4";
    }

    @Override // in.swiggy.android.menucommons.intefaces.a
    public final void m3(List list) {
        String str = (String) CollectionsKt.firstOrNull(list);
        if (str != null) {
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse("tel:".concat(str)));
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.h
    public final boolean onBackPress() {
        s sVar = (s) u1();
        sVar.getClass();
        new in.swiggy.android.menupage.viewmodel.i(sVar, 1).invoke();
        return true;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g0(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        f(101);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) v1()).a();
        appTypeA.getClass();
        if (com.bumptech.glide.d.c0(appTypeA)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = appTypeA == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ((s) u1()).C4().b();
        in.swiggy.android.widgetitem.dishfirst.kit.c cVar = this.e1;
        if (cVar == null) {
            Intrinsics.l("crossSellSharedViewModel");
            throw null;
        }
        cVar.b = null;
        cVar.f79491a = null;
        WebView webView = this.X1;
        if (webView != null) {
            webView.destroy();
        }
        this.X1 = null;
        in.swiggy.android.foodcartcommons.services.b bVar = this.c1;
        if (bVar != null) {
            bVar.y();
        }
        this.c1 = null;
        super.onDestroy();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        DLSLottieAnimationView dLSLottieAnimationView;
        ((h0) t1()).K.setAdapter(null);
        in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVar = this.Z1;
        if (fVar != null && (dLSLottieAnimationView = ((h0) t1()).E) != null) {
            dLSLottieAnimationView.l(fVar);
        }
        this.Z1 = null;
        D1();
        w7 w7Var = this.f2;
        if (w7Var != null) {
            getParentFragmentManager().unregisterFragmentLifecycleCallbacks(w7Var);
        }
        this.f2 = null;
        this.d2 = false;
        this.g2 = null;
        m mVar = this.o2;
        if (mVar != null) {
            ((s) u1()).i4.y3(mVar);
            ((s) u1()).M4.z.y3(mVar);
            ((s) u1()).X4().A.y3(mVar);
            ((s) u1()).M2.y3(mVar);
            ((s) u1()).M.b.y3(mVar);
            ((s) u1()).D.v.y3(mVar);
            ((s) u1()).D.H.y3(mVar);
        }
        this.o2 = null;
        this.l2 = null;
        this.m2 = null;
        this.n2 = null;
        this.h2 = null;
        ((s) u1()).D.T.f(false);
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((s) u1()).k3.observe(getViewLifecycleOwner(), new in.swiggy.android.imOverlay.ui.c(3, new e(this, 0)));
        b bVar = this.b2;
        if (bVar != null) {
            bVar.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x02de  */
    /* JADX WARN: Code duplicated, block: B:76:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x0358  */
    /* JADX WARN: Code duplicated, block: B:91:0x0361  */
    /* JADX WARN: Code duplicated, block: B:94:0x0368  */
    /* JADX WARN: Code duplicated, block: B:97:0x036e  */
    /* JADX WARN: Code duplicated, block: B:99:0x03a0  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment, in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        Set<String> stringSet;
        List listE0;
        IFeatureFlags iFeatureFlags;
        String str;
        dagger.a aVar;
        y yVar;
        t0 t0Var;
        v0 v0Var;
        t0 t0Var2;
        v0 v0Var2;
        Intent intent;
        Intent intent2;
        view.getClass();
        super.onViewCreated(view, bundle);
        View view2 = ((h0) t1()).Q;
        view2.getClass();
        k kVar = this.g1;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        in.swiggy.android.instamart_widgets.di.b.X(view2, kVar.p());
        ((h0) t1()).L.setChildScrollUpCallback(this);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("source", "")) == null) {
            string = "";
        }
        this.W1 = string;
        w7 w7Var = new w7(this, 4);
        this.f2 = w7Var;
        final int i2 = 1;
        getParentFragmentManager().registerFragmentLifecycleCallbacks(w7Var, true);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: in.swiggy.android.menupage.fragment.d
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public final void onWindowFocusChanged(boolean z) {
                    int i3 = MenuFragmentV4.p2;
                    if (z) {
                        MenuFragmentV4 menuFragmentV4 = this.f56302a;
                        ((s) menuFragmentV4.u1()).H5();
                        s sVar = (s) menuFragmentV4.u1();
                        in.swiggy.android.menupage.service.b bVar = menuFragmentV4.y1;
                        if (bVar == null) {
                            Intrinsics.l("menuService");
                            throw null;
                        }
                        sVar.getClass();
                        if (bVar.b()) {
                            in.swiggy.android.mvvm.viewmodels.k kVar2 = sVar.D;
                            kVar2.getClass();
                            kVar2.E4(false);
                            sVar.S5(true);
                        }
                        b bVar2 = menuFragmentV4.b2;
                        if (bVar2 != null) {
                            bVar2.invoke();
                        }
                    }
                }
            });
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && intent.hasExtra("orignal_deeplink")) {
            FragmentActivity activity2 = getActivity();
            ((s) u1()).N3 = (activity2 == null || (intent2 = activity2.getIntent()) == null) ? null : intent2.getStringExtra("orignal_deeplink");
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        in.swiggy.android.listingkit.interfaces.k kVar2 = this.x1;
        if (kVar2 == null) {
            Intrinsics.l("clickActionsDelegate");
            throw null;
        }
        in.swiggy.android.menupage.service.b bVar = this.y1;
        if (bVar == null) {
            Intrinsics.l("menuService");
            throw null;
        }
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(this, viewLifecycleOwner, kVar2, bVar);
        MutableLiveData mutableLiveData = ((s) u1()).Y4().b;
        mutableLiveData.getClass();
        mutableLiveData.observe(viewLifecycleOwner, new in.swiggy.android.commons.utils.m(new in.swiggy.android.menupage.service.a(aVar2, i2)));
        in.swiggy.android.dish.impl.c cVar = ((s) u1()).X1;
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        in.swiggy.android.listingkit.interfaces.k kVar3 = this.x1;
        if (kVar3 == null) {
            Intrinsics.l("clickActionsDelegate");
            throw null;
        }
        androidx.constraintlayout.core.motion.utils.f fVar = new androidx.constraintlayout.core.motion.utils.f(cVar, viewLifecycleOwner2, kVar3, C1(), ((s) u1()).V4, ((s) u1()).W4, ((s) u1()).X4, ((s) u1()).Y4(), ((s) u1()).L2);
        in.swiggy.android.dish.impl.a aVar3 = ((s) u1()).a2;
        if (aVar3 == null) {
            Intrinsics.l("dishClickNavigationService");
            throw null;
        }
        fVar.o(aVar3.b);
        in.swiggy.android.feature.menuv2.viewmodel.d dVarX4 = ((s) u1()).X4();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        dVarX4.getClass();
        viewLifecycleOwner3.getClass();
        com.google.net.cronet.okhttptransport.b bVar2 = new com.google.net.cronet.okhttptransport.b();
        bVar2.f23455a = dVarX4;
        bVar2.b = viewLifecycleOwner3;
        this.Y1 = bVar2;
        in.swiggy.android.dish.impl.c cVar2 = ((s) u1()).X1;
        final int i3 = 0;
        if (cVar2 != null) {
            com.google.net.cronet.okhttptransport.b bVar3 = this.Y1;
            if (bVar3 == null) {
                Intrinsics.l("menuCartRejectNavigator");
                throw null;
            }
            MutableLiveData mutableLiveData2 = cVar2.f43729c;
            mutableLiveData2.getClass();
            mutableLiveData2.observe((LifecycleOwner) bVar3.b, new in.swiggy.android.commons.utils.m(new in.swiggy.android.menupage.service.a(bVar3, i3)));
        }
        ((s) u1()).getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass5(null), 3);
        MutableLiveData mutableLiveData3 = ((i) this.j2.getF87262a()).f49597a;
        mutableLiveData3.getClass();
        mutableLiveData3.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new e(this, i2)));
        DLSLottieAnimationView dLSLottieAnimationView = ((h0) t1()).E;
        final int i4 = 2;
        this.Z1 = dLSLottieAnimationView != null ? in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new a(this, i4)) : null;
        final View view3 = getView();
        if (view3 != null) {
            ((h0) t1()).G.a(new androidx.asynclayoutinflater.view.e(this) { // from class: in.swiggy.android.menupage.fragment.f
                public final /* synthetic */ MenuFragmentV4 b;

                {
                    this.b = this;
                }

                @Override // androidx.asynclayoutinflater.view.e
                public final void b(int i5, View view4, ViewGroup viewGroup) {
                    int i6 = i3;
                    MenuFragmentV4 menuFragmentV4 = this.b;
                    View view5 = view3;
                    switch (i6) {
                        case 0:
                            int i7 = MenuFragmentV4.p2;
                            view4.getClass();
                            if (menuFragmentV4.getView() == view5) {
                                int i8 = y.O;
                                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                                y yVar2 = (y) androidx.databinding.z.e(j.menu_cart_fab_v4, view4, null);
                                yVar2.f0(((s) menuFragmentV4.u1()).M4);
                                menuFragmentV4.W1(yVar2);
                                yVar2.J(menuFragmentV4.getViewLifecycleOwner());
                                m mVar = new m(10, menuFragmentV4, yVar2);
                                menuFragmentV4.o2 = mVar;
                                ((s) menuFragmentV4.u1()).i4.z(mVar);
                                ((s) menuFragmentV4.u1()).M4.z.z(mVar);
                                ((s) menuFragmentV4.u1()).X4().A.z(mVar);
                                ((s) menuFragmentV4.u1()).M2.z(mVar);
                                ((s) menuFragmentV4.u1()).M.b.z(mVar);
                                ((s) menuFragmentV4.u1()).D.v.z(mVar);
                                ((s) menuFragmentV4.u1()).D.H.z(mVar);
                                n.w(LifecycleOwnerKt.getLifecycleScope(menuFragmentV4), null, null, new MenuFragmentV4$preInflateMenuCartViews$1$1$1(menuFragmentV4, yVar2, null), 3);
                                menuFragmentV4.l2 = yVar2;
                                break;
                            }
                            break;
                        case 1:
                            int i9 = MenuFragmentV4.p2;
                            view4.getClass();
                            MenuFragmentV4 menuFragmentV5 = this.b;
                            if (menuFragmentV5.getView() == view5) {
                                int i10 = t0.R;
                                DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                                t0 t0Var3 = (t0) androidx.databinding.z.e(j.menu_v4_cart_fab_crouton, view4, null);
                                t0Var3.a0((s) menuFragmentV5.u1());
                                t0Var3.J(menuFragmentV5.getViewLifecycleOwner());
                                menuFragmentV5.m2 = t0Var3;
                                menuFragmentV5.D1();
                                in.swiggy.android.mvvm.viewmodels.k kVar4 = ((s) menuFragmentV5.u1()).M4.f56907e;
                                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                                t0Var3.Z(new b(2, t0Var3, menuFragmentV5, kVar4, ref$BooleanRef));
                                menuFragmentV5.b2 = new b(menuFragmentV5, t0Var3, ref$BooleanRef, kVar4);
                                t0Var3.j();
                                g0 g0Var = new g0(menuFragmentV5, t0Var3, ref$BooleanRef, kVar4);
                                menuFragmentV5.a2 = g0Var;
                                kVar4.H.z(g0Var);
                                ((s) menuFragmentV5.u1()).s4.z(g0Var);
                                ((s) menuFragmentV5.u1()).S2.z(g0Var);
                                kVar4.v.z(g0Var);
                                b bVar4 = menuFragmentV5.b2;
                                if (bVar4 != null) {
                                    bVar4.invoke();
                                }
                                NudgeData nudgeData = menuFragmentV5.h2;
                                if (nudgeData != null) {
                                    menuFragmentV5.V1(nudgeData);
                                }
                                break;
                            }
                            break;
                        default:
                            int i11 = MenuFragmentV4.p2;
                            view4.getClass();
                            if (menuFragmentV4.getView() == view5) {
                                int i12 = v0.A;
                                DataBinderMapperImpl dataBinderMapperImpl3 = androidx.databinding.h.f10124a;
                                v0 v0Var3 = (v0) androidx.databinding.z.e(j.menu_v4_cart_reject_crouton, view4, null);
                                v0Var3.Z(((s) menuFragmentV4.u1()).X4());
                                v0Var3.J(menuFragmentV4.getViewLifecycleOwner());
                                menuFragmentV4.n2 = v0Var3;
                                break;
                            }
                            break;
                    }
                }
            });
            ((h0) t1()).F.a(new androidx.asynclayoutinflater.view.e(this) { // from class: in.swiggy.android.menupage.fragment.f
                public final /* synthetic */ MenuFragmentV4 b;

                {
                    this.b = this;
                }

                @Override // androidx.asynclayoutinflater.view.e
                public final void b(int i5, View view4, ViewGroup viewGroup) {
                    int i6 = i2;
                    MenuFragmentV4 menuFragmentV4 = this.b;
                    View view5 = view3;
                    switch (i6) {
                        case 0:
                            int i7 = MenuFragmentV4.p2;
                            view4.getClass();
                            if (menuFragmentV4.getView() == view5) {
                                int i8 = y.O;
                                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                                y yVar2 = (y) androidx.databinding.z.e(j.menu_cart_fab_v4, view4, null);
                                yVar2.f0(((s) menuFragmentV4.u1()).M4);
                                menuFragmentV4.W1(yVar2);
                                yVar2.J(menuFragmentV4.getViewLifecycleOwner());
                                m mVar = new m(10, menuFragmentV4, yVar2);
                                menuFragmentV4.o2 = mVar;
                                ((s) menuFragmentV4.u1()).i4.z(mVar);
                                ((s) menuFragmentV4.u1()).M4.z.z(mVar);
                                ((s) menuFragmentV4.u1()).X4().A.z(mVar);
                                ((s) menuFragmentV4.u1()).M2.z(mVar);
                                ((s) menuFragmentV4.u1()).M.b.z(mVar);
                                ((s) menuFragmentV4.u1()).D.v.z(mVar);
                                ((s) menuFragmentV4.u1()).D.H.z(mVar);
                                n.w(LifecycleOwnerKt.getLifecycleScope(menuFragmentV4), null, null, new MenuFragmentV4$preInflateMenuCartViews$1$1$1(menuFragmentV4, yVar2, null), 3);
                                menuFragmentV4.l2 = yVar2;
                                break;
                            }
                            break;
                        case 1:
                            int i9 = MenuFragmentV4.p2;
                            view4.getClass();
                            MenuFragmentV4 menuFragmentV5 = this.b;
                            if (menuFragmentV5.getView() == view5) {
                                int i10 = t0.R;
                                DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                                t0 t0Var3 = (t0) androidx.databinding.z.e(j.menu_v4_cart_fab_crouton, view4, null);
                                t0Var3.a0((s) menuFragmentV5.u1());
                                t0Var3.J(menuFragmentV5.getViewLifecycleOwner());
                                menuFragmentV5.m2 = t0Var3;
                                menuFragmentV5.D1();
                                in.swiggy.android.mvvm.viewmodels.k kVar4 = ((s) menuFragmentV5.u1()).M4.f56907e;
                                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                                t0Var3.Z(new b(2, t0Var3, menuFragmentV5, kVar4, ref$BooleanRef));
                                menuFragmentV5.b2 = new b(menuFragmentV5, t0Var3, ref$BooleanRef, kVar4);
                                t0Var3.j();
                                g0 g0Var = new g0(menuFragmentV5, t0Var3, ref$BooleanRef, kVar4);
                                menuFragmentV5.a2 = g0Var;
                                kVar4.H.z(g0Var);
                                ((s) menuFragmentV5.u1()).s4.z(g0Var);
                                ((s) menuFragmentV5.u1()).S2.z(g0Var);
                                kVar4.v.z(g0Var);
                                b bVar4 = menuFragmentV5.b2;
                                if (bVar4 != null) {
                                    bVar4.invoke();
                                }
                                NudgeData nudgeData = menuFragmentV5.h2;
                                if (nudgeData != null) {
                                    menuFragmentV5.V1(nudgeData);
                                }
                                break;
                            }
                            break;
                        default:
                            int i11 = MenuFragmentV4.p2;
                            view4.getClass();
                            if (menuFragmentV4.getView() == view5) {
                                int i12 = v0.A;
                                DataBinderMapperImpl dataBinderMapperImpl3 = androidx.databinding.h.f10124a;
                                v0 v0Var3 = (v0) androidx.databinding.z.e(j.menu_v4_cart_reject_crouton, view4, null);
                                v0Var3.Z(((s) menuFragmentV4.u1()).X4());
                                v0Var3.J(menuFragmentV4.getViewLifecycleOwner());
                                menuFragmentV4.n2 = v0Var3;
                                break;
                            }
                            break;
                    }
                }
            });
            ((h0) t1()).H.a(new androidx.asynclayoutinflater.view.e(this) { // from class: in.swiggy.android.menupage.fragment.f
                public final /* synthetic */ MenuFragmentV4 b;

                {
                    this.b = this;
                }

                @Override // androidx.asynclayoutinflater.view.e
                public final void b(int i5, View view4, ViewGroup viewGroup) {
                    int i6 = i4;
                    MenuFragmentV4 menuFragmentV4 = this.b;
                    View view5 = view3;
                    switch (i6) {
                        case 0:
                            int i7 = MenuFragmentV4.p2;
                            view4.getClass();
                            if (menuFragmentV4.getView() == view5) {
                                int i8 = y.O;
                                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                                y yVar2 = (y) androidx.databinding.z.e(j.menu_cart_fab_v4, view4, null);
                                yVar2.f0(((s) menuFragmentV4.u1()).M4);
                                menuFragmentV4.W1(yVar2);
                                yVar2.J(menuFragmentV4.getViewLifecycleOwner());
                                m mVar = new m(10, menuFragmentV4, yVar2);
                                menuFragmentV4.o2 = mVar;
                                ((s) menuFragmentV4.u1()).i4.z(mVar);
                                ((s) menuFragmentV4.u1()).M4.z.z(mVar);
                                ((s) menuFragmentV4.u1()).X4().A.z(mVar);
                                ((s) menuFragmentV4.u1()).M2.z(mVar);
                                ((s) menuFragmentV4.u1()).M.b.z(mVar);
                                ((s) menuFragmentV4.u1()).D.v.z(mVar);
                                ((s) menuFragmentV4.u1()).D.H.z(mVar);
                                n.w(LifecycleOwnerKt.getLifecycleScope(menuFragmentV4), null, null, new MenuFragmentV4$preInflateMenuCartViews$1$1$1(menuFragmentV4, yVar2, null), 3);
                                menuFragmentV4.l2 = yVar2;
                                break;
                            }
                            break;
                        case 1:
                            int i9 = MenuFragmentV4.p2;
                            view4.getClass();
                            MenuFragmentV4 menuFragmentV5 = this.b;
                            if (menuFragmentV5.getView() == view5) {
                                int i10 = t0.R;
                                DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                                t0 t0Var3 = (t0) androidx.databinding.z.e(j.menu_v4_cart_fab_crouton, view4, null);
                                t0Var3.a0((s) menuFragmentV5.u1());
                                t0Var3.J(menuFragmentV5.getViewLifecycleOwner());
                                menuFragmentV5.m2 = t0Var3;
                                menuFragmentV5.D1();
                                in.swiggy.android.mvvm.viewmodels.k kVar4 = ((s) menuFragmentV5.u1()).M4.f56907e;
                                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                                t0Var3.Z(new b(2, t0Var3, menuFragmentV5, kVar4, ref$BooleanRef));
                                menuFragmentV5.b2 = new b(menuFragmentV5, t0Var3, ref$BooleanRef, kVar4);
                                t0Var3.j();
                                g0 g0Var = new g0(menuFragmentV5, t0Var3, ref$BooleanRef, kVar4);
                                menuFragmentV5.a2 = g0Var;
                                kVar4.H.z(g0Var);
                                ((s) menuFragmentV5.u1()).s4.z(g0Var);
                                ((s) menuFragmentV5.u1()).S2.z(g0Var);
                                kVar4.v.z(g0Var);
                                b bVar4 = menuFragmentV5.b2;
                                if (bVar4 != null) {
                                    bVar4.invoke();
                                }
                                NudgeData nudgeData = menuFragmentV5.h2;
                                if (nudgeData != null) {
                                    menuFragmentV5.V1(nudgeData);
                                }
                                break;
                            }
                            break;
                        default:
                            int i11 = MenuFragmentV4.p2;
                            view4.getClass();
                            if (menuFragmentV4.getView() == view5) {
                                int i12 = v0.A;
                                DataBinderMapperImpl dataBinderMapperImpl3 = androidx.databinding.h.f10124a;
                                v0 v0Var3 = (v0) androidx.databinding.z.e(j.menu_v4_cart_reject_crouton, view4, null);
                                v0Var3.Z(((s) menuFragmentV4.u1()).X4());
                                v0Var3.J(menuFragmentV4.getViewLifecycleOwner());
                                menuFragmentV4.n2 = v0Var3;
                                break;
                            }
                            break;
                    }
                }
            });
        }
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
        Object obj = F1().get();
        obj.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) obj;
        IFeatureFlags iFeatureFlags2 = this.U1;
        if (iFeatureFlags2 == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        if (in.swiggy.android.instamart_tooltip_kit.u.B(sharedPreferences, iFeatureFlags2)) {
            Context context = getF30397e();
            c2 = 4;
            k kVar4 = this.g1;
            if (kVar4 == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            Object obj2 = F1().get();
            obj2.getClass();
            SharedPreferences sharedPreferences2 = (SharedPreferences) obj2;
            c3 = 1;
            boolean zBooleanValue = ((in.swiggy.android.repositories.saveablecontexts.f) A1()).Q().booleanValue();
            c4 = 2;
            dagger.a aVar4 = this.T1;
            if (aVar4 == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            Object obj3 = aVar4.get();
            obj3.getClass();
            in.swiggy.android.instamart_tooltip_kit.u.v(context, kVar4, sharedPreferences2, zBooleanValue, in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) obj3, false, null, null, false, false, 511));
            y yVar2 = this.l2;
            if (yVar2 != null && (t0Var2 = this.m2) != null && (v0Var2 = this.n2) != null) {
                in.swiggy.android.instamart_tooltip_kit.u.d();
                c8 = 3;
                c9 = '\b';
                c7 = 7;
                c6 = 6;
                c5 = 5;
                in.swiggy.android.instamart_tooltip_kit.u.y(a0.j(((h0) t1()).Q, yVar2.B, ((h0) t1()).z, ((h0) t1()).S, t0Var2.J, t0Var2.K, t0Var2.D, t0Var2.x, v0Var2.w));
            }
            stringSet = ((SharedPreferences) F1().get()).getStringSet("menu_filter_tooltip_asset_ids", null);
            if (stringSet == null) {
                stringSet = EmptySet.f87282a;
            }
            listE0 = CollectionsKt.E0(stringSet);
            if (!listE0.isEmpty()) {
                Context context2 = getF30397e();
                Object obj4 = F1().get();
                obj4.getClass();
                in.swiggy.android.instamart_tooltip_kit.u.r(context2, (SharedPreferences) obj4, listE0);
                yVar = this.l2;
                if (yVar != null && (t0Var = this.m2) != null && (v0Var = this.n2) != null) {
                    in.swiggy.android.instamart_tooltip_kit.u.d();
                    View view4 = ((h0) t1()).Q;
                    CardView cardView = yVar.B;
                    LinearLayout linearLayout = ((h0) t1()).z;
                    LinearLayout linearLayout2 = ((h0) t1()).S;
                    LinearLayout linearLayout3 = t0Var.J;
                    MaterialCardView materialCardView = t0Var.K;
                    SwiggyCardView swiggyCardView = t0Var.D;
                    CartFabV4 cartFabV4 = t0Var.x;
                    ConstraintLayout constraintLayout = v0Var.w;
                    View[] viewArr = new View[9];
                    viewArr[0] = view4;
                    viewArr[c3] = cardView;
                    viewArr[c4] = linearLayout;
                    viewArr[c8] = linearLayout2;
                    viewArr[c2] = linearLayout3;
                    viewArr[c5] = materialCardView;
                    viewArr[c6] = swiggyCardView;
                    viewArr[c7] = cartFabV4;
                    viewArr[c9] = constraintLayout;
                    in.swiggy.android.instamart_tooltip_kit.u.y(a0.j(viewArr));
                }
            }
            iFeatureFlags = this.U1;
            if (iFeatureFlags != null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            String value = iFeatureFlags.getValue("android_menu_search_tooltip_asset_id");
            str = value != null ? value : "";
            if (StringsKt.T(str)) {
                str = "menu/search/finalandroidpp";
            }
            aVar = this.T1;
            if (aVar != null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            Object obj5 = aVar.get();
            obj5.getClass();
            String strB = in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) obj5, false, null, null, false, false, 511).b(0, 0, str);
            Context context3 = getF30397e();
            Object obj6 = F1().get();
            obj6.getClass();
            in.swiggy.android.instamart_tooltip_kit.u.s(context3, (SharedPreferences) obj6, z.c(strB));
        }
        c2 = 4;
        c3 = 1;
        c4 = 2;
        c8 = 3;
        c9 = '\b';
        c7 = 7;
        c6 = 6;
        c5 = 5;
        stringSet = ((SharedPreferences) F1().get()).getStringSet("menu_filter_tooltip_asset_ids", null);
        if (stringSet == null) {
            stringSet = EmptySet.f87282a;
        }
        listE0 = CollectionsKt.E0(stringSet);
        if (!listE0.isEmpty()) {
            Context context4 = getF30397e();
            Object obj7 = F1().get();
            obj7.getClass();
            in.swiggy.android.instamart_tooltip_kit.u.r(context4, (SharedPreferences) obj7, listE0);
            yVar = this.l2;
            if (yVar != null) {
                in.swiggy.android.instamart_tooltip_kit.u.d();
                View view5 = ((h0) t1()).Q;
                CardView cardView2 = yVar.B;
                LinearLayout linearLayout4 = ((h0) t1()).z;
                LinearLayout linearLayout5 = ((h0) t1()).S;
                LinearLayout linearLayout6 = t0Var.J;
                MaterialCardView materialCardView2 = t0Var.K;
                SwiggyCardView swiggyCardView2 = t0Var.D;
                CartFabV4 cartFabV5 = t0Var.x;
                ConstraintLayout constraintLayout2 = v0Var.w;
                View[] viewArr2 = new View[9];
                viewArr2[0] = view5;
                viewArr2[c3] = cardView2;
                viewArr2[c4] = linearLayout4;
                viewArr2[c8] = linearLayout5;
                viewArr2[c2] = linearLayout6;
                viewArr2[c5] = materialCardView2;
                viewArr2[c6] = swiggyCardView2;
                viewArr2[c7] = cartFabV5;
                viewArr2[c9] = constraintLayout2;
                in.swiggy.android.instamart_tooltip_kit.u.y(a0.j(viewArr2));
            }
        }
        iFeatureFlags = this.U1;
        if (iFeatureFlags != null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value2 = iFeatureFlags.getValue("android_menu_search_tooltip_asset_id");
        if (value2 != null) {
        }
        if (StringsKt.T(str)) {
            str = "menu/search/finalandroidpp";
        }
        aVar = this.T1;
        if (aVar != null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        Object obj8 = aVar.get();
        obj8.getClass();
        String strB2 = in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) obj8, false, null, null, false, false, 511).b(0, 0, str);
        Context context5 = getF30397e();
        Object obj9 = F1().get();
        obj9.getClass();
        in.swiggy.android.instamart_tooltip_kit.u.s(context5, (SharedPreferences) obj9, z.c(strB2));
    }
}
