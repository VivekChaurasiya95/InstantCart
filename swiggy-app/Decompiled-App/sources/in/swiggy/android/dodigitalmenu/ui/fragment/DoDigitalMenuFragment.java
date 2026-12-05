package in.swiggy.android.dodigitalmenu.ui.fragment;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.v;
import androidx.camera.core.imagecapture.k;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.databinding.w;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.mlkit.common.MlKit;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dagger.d2;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dodigitalmenu.manager.DigitalMenuAction$TablePinAction$PinState;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.dodigitalmenu.ui.bottomsheet.TablePinBottomSheetFragment;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.android.dodigitalmenu.viewmodel.s;
import in.swiggy.android.dodigitalmenu.viewmodel.u;
import in.swiggy.android.mndutils.navigation.c1;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuLayout;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.do_component_kit.databinding.m1;
import in.swiggy.dls.do_component_kit.databinding.y;
import in.swiggy.dls.do_component_kit.databinding.z;
import in.swiggy.dls.do_component_kit.digitalMenuMasthead.ui.DoMenuMastheadView;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.SideNavigationMenuBarWidget;
import in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.DmTablePinWidget;
import in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.DmTopToolBarWidget;
import in.swiggy.dls.dodigitalmenu.databinding.m;
import in.swiggy.dls.dodigitalmenu.databinding.n;
import in.swiggy.dls.dodigitalmenu.databinding.q;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00072\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0015²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000e\u001a\u0004\u0018\u00010\r8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u00118\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0014\u001a\u0004\u0018\u00010\u00138\nX\u008a\u0084\u0002"}, d2 = {"Lin/swiggy/android/dodigitalmenu/ui/fragment/DoDigitalMenuFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/dodigitalmenu/viewmodel/e0;", "Lin/swiggy/dls/dodigitalmenu/databinding/e;", "Lin/swiggy/android/dodigitalmenu/manager/observer/a;", "<init>", "()V", "Companion", "in/swiggy/android/dodigitalmenu/ui/fragment/j", "Lin/swiggy/android/dodigitalmenu/viewmodel/h0;", "fabButtonVM", "Lin/swiggy/android/dodigitalmenu/model/l;", "digitalMenuUiState", "Lin/swiggy/android/dodigitalmenu/ui/state/a;", "fabUiState", "Lin/swiggy/android/dodigitalmenu/viewmodel/c;", "bottomBarVM", "Lin/swiggy/android/dodigitalmenu/viewmodel/k0;", "floatingProgressButtonVM", "Lin/swiggy/dls/do_component_kit/bottomNavigationWidget/ui/state/a;", "bottomBarState", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DoDigitalMenuFragment extends BaseFragment implements in.swiggy.android.dodigitalmenu.manager.observer.a {

    @NotNull
    public static final j Companion = new j();
    public boolean A0;
    public boolean A1;
    public String C0;
    public final Handler C1;
    public final a T1;
    public g U1;
    public d2 V1;
    public in.swiggy.android.dodigitalmenu.navigator.d W1;
    public in.swiggy.android.deeplink.c X1;
    public in.swiggy.android.discovery.services.a Y1;
    public in.swiggy.android.dish.impl.a Z1;
    public in.swiggy.android.menu.impl.a a2;
    public in.swiggy.android.dish.impl.c b2;
    public q c0;
    public Pair c1;
    public dagger.a c2;
    public final Lazy d2;
    public String e1;
    public View e2;
    public in.swiggy.android.cartkit.interfaces.a f2;
    public final Handler g1;
    public boolean g2;
    public boolean h2;
    public m p0;
    public final a p1;
    public Uri x1;
    public boolean y1;

    public DoDigitalMenuFragment() {
        super(in.swiggy.dls.dodigitalmenu.d.fragment_digital_menu, kotlin.jvm.internal.q.a(e0.class));
        this.g1 = new Handler(Looper.getMainLooper());
        int i2 = 0;
        this.p1 = new a(this, i2);
        this.C1 = new Handler(Looper.getMainLooper());
        this.T1 = new a(this, 1);
        g gVar = new g(this, i2);
        Lazy lazy = p.f32020a;
        this.d2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) gVar);
    }

    public static Unit A1(DoDigitalMenuFragment doDigitalMenuFragment, Boolean bool) {
        View view;
        Boolean bool2 = Boolean.TRUE;
        boolean zE = Intrinsics.e(bool, bool2);
        if (Build.VERSION.SDK_INT >= 31) {
            RenderEffect renderEffectCreateBlurEffect = zE ? RenderEffect.createBlurEffect(20.0f, 20.0f, Shader.TileMode.CLAMP) : null;
            q qVar = doDigitalMenuFragment.c0;
            if (qVar != null && (view = qVar.f10142e) != null) {
                view.setRenderEffect(renderEffectCreateBlurEffect);
            }
            ((in.swiggy.dls.dodigitalmenu.databinding.e) doDigitalMenuFragment.t1()).w.setRenderEffect(renderEffectCreateBlurEffect);
            ((in.swiggy.dls.dodigitalmenu.databinding.e) doDigitalMenuFragment.t1()).x.setRenderEffect(renderEffectCreateBlurEffect);
        }
        if (doDigitalMenuFragment.h2 && !Intrinsics.e(bool, bool2)) {
            ((in.swiggy.dls.dodigitalmenu.databinding.e) doDigitalMenuFragment.t1()).f10142e.post(new a(doDigitalMenuFragment, 3));
        }
        doDigitalMenuFragment.h2 = Intrinsics.e(bool, bool2);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object B1(DoDigitalMenuFragment doDigitalMenuFragment, ContinuationImpl continuationImpl) {
        DoDigitalMenuFragment$getViewType$1 doDigitalMenuFragment$getViewType$1;
        if (continuationImpl instanceof DoDigitalMenuFragment$getViewType$1) {
            doDigitalMenuFragment$getViewType$1 = (DoDigitalMenuFragment$getViewType$1) continuationImpl;
            int i2 = doDigitalMenuFragment$getViewType$1.f46188c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                doDigitalMenuFragment$getViewType$1.f46188c = i2 - Integer.MIN_VALUE;
            } else {
                doDigitalMenuFragment$getViewType$1 = new DoDigitalMenuFragment$getViewType$1(doDigitalMenuFragment, continuationImpl);
            }
        } else {
            doDigitalMenuFragment$getViewType$1 = new DoDigitalMenuFragment$getViewType$1(doDigitalMenuFragment, continuationImpl);
        }
        Object objA = doDigitalMenuFragment$getViewType$1.f46187a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = doDigitalMenuFragment$getViewType$1.f46188c;
        if (i3 == 0) {
            kotlin.l.b(objA);
            dagger.a aVar = doDigitalMenuFragment.c2;
            if (aVar == null) {
                Intrinsics.l("menuConfigStore");
                throw null;
            }
            in.swiggy.android.swiggylynx.plugin.dinersCart.i iVar = (in.swiggy.android.swiggylynx.plugin.dinersCart.i) aVar.get();
            doDigitalMenuFragment$getViewType$1.f46188c = 1;
            objA = iVar.a();
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objA);
        }
        RestaurantMenuConfig restaurantMenuConfig = (RestaurantMenuConfig) objA;
        return Boolean.valueOf((restaurantMenuConfig != null ? restaurantMenuConfig.b : null) == DigitalMenuLayout.MENU_LAYOUT_2X2);
    }

    public final void C1() {
        q qVar = this.c0;
        if (qVar != null) {
            qVar.w.animate().cancel();
            qVar.K.animate().cancel();
            qVar.D.animate().cancel();
            qVar.L.animate().cancel();
            qVar.A.animate().cancel();
            qVar.F.animate().cancel();
        }
    }

    public final void D1(String str) {
        String str2;
        str.getClass();
        Uri uri = Uri.parse(str);
        String authority = uri.getAuthority();
        List<String> pathSegments = uri.getPathSegments();
        if (Intrinsics.e(authority, "dm_v2")) {
            pathSegments.getClass();
            if (!Intrinsics.e(CollectionsKt.firstOrNull(pathSegments), "category") || (str2 = (String) CollectionsKt.W(1, pathSegments)) == null) {
                return;
            }
            ((e0) u1()).F4(str2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (r8.equals("VIEW_MENU") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ec, code lost:
    
        if (r8.equals("MENU") == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0101, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.e(((in.swiggy.android.dodigitalmenu.viewmodel.e0) u1()).S2.getValue(), java.lang.Boolean.TRUE) != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0103, code lost:
    
        r7 = ((in.swiggy.android.dodigitalmenu.viewmodel.e0) u1()).V2;
        r7.observe(getViewLifecycleOwner(), new androidx.databinding.w(r2, new in.swiggy.android.dodigitalmenu.ui.fragment.d(r6, r1), r7));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E1(Uri uri, String str) {
        str.getClass();
        uri.getClass();
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        String strReplace = upperCase.replace('-', '_');
        strReplace.getClass();
        int i2 = 11;
        int i3 = 1;
        String str2 = "VIEW_MENU";
        switch (strReplace.hashCode()) {
            case -2113129122:
                if (strReplace.equals("PAY_BILL")) {
                    if (!Intrinsics.e(((e0) u1()).S2.getValue(), Boolean.TRUE)) {
                        MutableLiveData mutableLiveData = ((e0) u1()).V2;
                        mutableLiveData.observe(getViewLifecycleOwner(), new w(i3, new d(this, i2), mutableLiveData));
                        MutableLiveData mutableLiveData2 = ((e0) u1()).S2;
                        mutableLiveData2.observe(getViewLifecycleOwner(), new w(i3, new in.swiggy.android.dls.span.d(3, this, uri), mutableLiveData2));
                    } else {
                        H1(uri);
                    }
                }
                String string = uri.toString();
                string.getClass();
                F1(string);
                break;
            case 2362719:
                break;
            case 323407331:
                if (strReplace.equals("CALL_WAITER")) {
                    if (!Intrinsics.e(((e0) u1()).S2.getValue(), Boolean.TRUE)) {
                        this.x1 = uri;
                        this.y1 = false;
                        this.A1 = false;
                        Handler handler = this.C1;
                        a aVar = this.T1;
                        handler.removeCallbacks(aVar);
                        handler.postDelayed(aVar, 15000L);
                        MutableLiveData mutableLiveData3 = ((e0) u1()).V2;
                        mutableLiveData3.observe(getViewLifecycleOwner(), new w(i3, new d(this, i2), mutableLiveData3));
                        this.U1 = new g(this, 2);
                        MutableLiveData mutableLiveData4 = ((e0) u1()).S2;
                        mutableLiveData4.observe(getViewLifecycleOwner(), new w(i3, new d(this, 10), mutableLiveData4));
                    } else {
                        J1(uri);
                    }
                }
                String string2 = uri.toString();
                string2.getClass();
                F1(string2);
                break;
            case 1242919609:
                break;
            case 1669513305:
                if (strReplace.equals("CONTENT")) {
                    String queryParameter = uri.getQueryParameter("tab");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    String path = uri.getPath();
                    String str3 = path != null ? path : "";
                    String queryParameter2 = uri.getQueryParameter("actionId");
                    if (!(queryParameter2 == null || StringsKt.T(queryParameter2)) || StringsKt.K(str3, "quickActions", true)) {
                        str2 = "CALL_WAITER";
                    } else if (queryParameter.equalsIgnoreCase("payBill")) {
                        str2 = "PAY_BILL";
                    }
                    E1(uri, str2);
                }
                String string3 = uri.toString();
                string3.getClass();
                F1(string3);
                break;
            default:
                String string4 = uri.toString();
                string4.getClass();
                F1(string4);
                break;
        }
    }

    public final void F1(String str) {
        str.getClass();
        HashMap map = new HashMap();
        String queryParameter = Uri.parse(str).getQueryParameter("tab");
        if (queryParameter != null && queryParameter.equalsIgnoreCase("search")) {
            in.swiggy.android.menu.category.b bVar = (in.swiggy.android.menu.category.b) ((e0) u1()).f46401k.f45956j.b;
            if (bVar != null) {
                bVar.c();
            }
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            DoDigitalMenuActivity doDigitalMenuActivity = fragmentActivityRequireActivity instanceof DoDigitalMenuActivity ? (DoDigitalMenuActivity) fragmentActivityRequireActivity : null;
            if (doDigitalMenuActivity != null) {
                doDigitalMenuActivity.O0();
                return;
            }
            return;
        }
        if (queryParameter != null && queryParameter.equalsIgnoreCase("cart")) {
            ((e0) u1()).r4();
            if (!((e0) u1()).A4()) {
                return;
            } else {
                map = ((e0) u1()).r4();
            }
        }
        Uri uri = Uri.parse(str);
        if (x.q(uri.getQueryParameter("tab"), "payBill", true) || (x.q(uri.getScheme(), "swiggydiners", true) && x.q(uri.getHost(), "pay", true))) {
            if (!((e0) u1()).y4()) {
                this.e1 = str;
                return;
            } else {
                str = ((e0) u1()).h4(str);
                map = ((e0) u1()).r4();
            }
        }
        in.swiggy.android.dodigitalmenu.navigator.d dVar = this.W1;
        if (dVar != null) {
            dVar.f46041a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dodigitalmenu.navigator.a(str, map)));
        } else {
            Intrinsics.l("clickNavigationServices");
            throw null;
        }
    }

    public final void H1(Uri uri) {
        String str;
        Object failure;
        if (!((e0) u1()).y4()) {
            this.c1 = new Pair("PAY_BILL", uri);
            Handler handler = this.g1;
            a aVar = this.p1;
            handler.removeCallbacks(aVar);
            handler.postDelayed(aVar, 5000L);
            return;
        }
        String queryParameter = uri.getQueryParameter("parentOrderId");
        if (queryParameter == null) {
            queryParameter = "";
        }
        e0 e0Var = (e0) u1();
        e0Var.getClass();
        if (StringsKt.T(e0Var.n2) || StringsKt.T(e0Var.o2)) {
            str = null;
        } else {
            if (StringsKt.T(queryParameter)) {
                queryParameter = e0Var.p2;
                if (StringsKt.T(queryParameter)) {
                    queryParameter = e0Var.m4().f46446c;
                }
            }
            try {
                kotlin.k kVar = Result.b;
                failure = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.g(e0Var.n2, e0Var.o2, queryParameter, false);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Throwable thA = Result.a(failure);
            if (thA != null) {
                e0Var.q4().a("dm_pay_bill_deeplink_exception", p0.i(new Pair("dm_pay_bill_deeplink_exception", thA), new Pair("deeplink", "https://swiggy.com/dineout/qr/bill-summary/")));
                failure = null;
            }
            str = (String) failure;
        }
        if (str == null) {
            return;
        }
        in.swiggy.android.dodigitalmenu.navigator.d dVar = this.W1;
        if (dVar == null) {
            Intrinsics.l("clickNavigationServices");
            throw null;
        }
        dVar.f46041a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dodigitalmenu.navigator.a(str, ((e0) u1()).r4())));
    }

    public final void I1() {
        Uri uri;
        if (this.y1 && this.A1 && (uri = this.x1) != null) {
            this.x1 = null;
            this.C1.removeCallbacks(this.T1);
            e0 e0Var = (e0) u1();
            if (e0Var.c1) {
                e0Var.J4();
            }
            J1(uri);
        }
    }

    public final void J1(Uri uri) {
        if (((e0) u1()).A4()) {
            String queryParameter = uri.getQueryParameter("actionId");
            if (queryParameter == null) {
                queryParameter = APIConstants.AUTH_OUTSIDE_PAYU;
            }
            ((e0) u1()).Z4(0, queryParameter, "Call Waiter", "Call Waiter");
            return;
        }
        this.c1 = new Pair("CALL_WAITER", uri);
        Handler handler = this.g1;
        a aVar = this.p1;
        handler.removeCallbacks(aVar);
        handler.postDelayed(aVar, 5000L);
    }

    public final void L1() {
        com.facebook.appevents.cloudbridge.c m2Var;
        com.facebook.appevents.cloudbridge.c m2Var2;
        q qVar = this.c0;
        if (qVar == null) {
            return;
        }
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = qVar.F;
        AppBarLayout appBarLayout = qVar.w;
        DoMenuMastheadView doMenuMastheadView = qVar.y;
        ViewPager2 viewPager2 = qVar.L;
        DotIndicator dotIndicator = qVar.A;
        ConstraintLayout constraintLayout = qVar.K;
        in.swiggy.dls.dodigitalmenu.databinding.p pVar = qVar.B;
        if (((e0) u1()).c1) {
            if (!((e0) u1()).I.isEmpty()) {
                pVar.f10142e.setVisibility(8);
                viewPager2.setAlpha(1.0f);
                viewPager2.setVisibility(0);
                dotIndicator.setAlpha(1.0f);
                dotIndicator.setVisibility(0);
                doMenuMastheadView.setVisibility(0);
                constraintLayout.setAlpha(1.0f);
                constraintLayout.setVisibility(0);
                appBarLayout.setVisibility(8);
                swiggyCommonRecyclerView.setVisibility(8);
                FragmentActivity activity = getActivity();
                Window window = activity != null ? activity.getWindow() : null;
                View decorView = window != null ? window.getDecorView() : null;
                if (window != null && decorView != null) {
                    v vVar = new v(decorView);
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 35) {
                        m2Var2 = new o2(window, vVar);
                    } else if (i2 >= 30) {
                        m2Var2 = new n2(window, vVar);
                    } else {
                        m2Var2 = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
                    }
                    m2Var2.B();
                    m2Var2.Z(false);
                }
            }
        } else if (!((e0) u1()).J.isEmpty()) {
            pVar.f10142e.setVisibility(8);
            viewPager2.setVisibility(8);
            viewPager2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            dotIndicator.setVisibility(8);
            constraintLayout.setVisibility(8);
            doMenuMastheadView.setVisibility(8);
            appBarLayout.setVisibility(0);
            appBarLayout.setAlpha(1.0f);
            swiggyCommonRecyclerView.setVisibility(0);
            swiggyCommonRecyclerView.setAlpha(1.0f);
            FragmentActivity activity2 = getActivity();
            Window window2 = activity2 != null ? activity2.getWindow() : null;
            View decorView2 = window2 != null ? window2.getDecorView() : null;
            if (window2 != null && decorView2 != null) {
                v vVar2 = new v(decorView2);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 35) {
                    m2Var = new o2(window2, vVar2);
                } else if (i3 >= 30) {
                    m2Var = new n2(window2, vVar2);
                } else {
                    m2Var = i3 >= 26 ? new m2(window2, vVar2) : new l2(window2, vVar2);
                }
                m2Var.B();
                m2Var.Z(true);
            }
        }
        qVar.f10142e.requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M1() {
        FrameLayout frameLayout;
        in.swiggy.android.dodigitalmenu.model.l lVar = (in.swiggy.android.dodigitalmenu.model.l) ((e0) u1()).R2.getValue();
        boolean z = (lVar == null || !lVar.a() || ((e0) u1()).I2.getValue() == 0) ? false : true;
        m mVar = this.p0;
        if (mVar == null || (frameLayout = mVar.w) == null) {
            return;
        }
        frameLayout.setVisibility(z ? 0 : 8);
        if (!z || this.A0) {
            return;
        }
        this.A0 = true;
        frameLayout.post(new a(this, 2));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        e0 e0Var = (e0) u1();
        Bundle arguments = getArguments();
        e0Var.getClass();
        if (arguments != null) {
            String string = arguments.getString(CollectionLinkProcessor.THEME);
            if (string == null) {
                string = "THEME_DEFAULT";
            }
            e0Var.i3 = string;
            e0Var.f46401k.f45954h = string;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.apputils.c.b(((e0) u1()).i3, ((in.swiggy.android.dependencyconfig.d) v1()).a())));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        in.swiggy.android.dodigitalmenu.manager.j.b.remove(this);
        this.c0 = null;
        this.p0 = null;
        this.A0 = false;
        this.g1.removeCallbacks(this.p1);
        this.c1 = null;
        this.e1 = null;
        this.C1.removeCallbacks(this.T1);
        this.x1 = null;
        this.U1 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        in.swiggy.android.menu.category.b bVar;
        super.onHiddenChanged(z);
        if (z) {
            in.swiggy.android.menu.category.b bVar2 = (in.swiggy.android.menu.category.b) ((e0) u1()).f46401k.f45956j.b;
            if (bVar2 != null) {
                bVar2.c();
                return;
            }
            return;
        }
        if (!((e0) u1()).c1 || ((e0) u1()).f2 || (bVar = (in.swiggy.android.menu.category.b) ((e0) u1()).f46401k.f45956j.b) == null) {
            return;
        }
        bVar.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        e0 e0Var = (e0) u1();
        e0Var.b5((in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) e0Var.K2.getValue());
        ((e0) u1()).H4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        String string2;
        com.facebook.appevents.cloudbridge.c m2Var;
        Object failure;
        view.getClass();
        super.onViewCreated(view, bundle);
        ((in.swiggy.dls.dodigitalmenu.databinding.e) t1()).J(getViewLifecycleOwner());
        ((in.swiggy.dls.dodigitalmenu.databinding.e) t1()).Z(((e0) u1()).n4());
        in.swiggy.android.dodigitalmenu.manager.j.a(this);
        final int i2 = 0;
        final int i3 = 1;
        ((in.swiggy.dls.dodigitalmenu.databinding.e) t1()).w.setContent(new androidx.compose.runtime.internal.f(new b(this, i2), true, -1635713909));
        ((in.swiggy.dls.dodigitalmenu.databinding.e) t1()).x.setContent(new androidx.compose.runtime.internal.f(new b(this, i3), true, 755176138));
        e0 e0Var = (e0) u1();
        in.swiggy.android.dodigitalmenu.curation.i iVar = in.swiggy.android.dodigitalmenu.curation.j.Companion;
        IFeatureFlags iFeatureFlags = e0Var.z;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        iVar.getClass();
        if (in.swiggy.android.dodigitalmenu.curation.i.a(iFeatureFlags) && Build.VERSION.SDK_INT >= 26) {
            in.swiggy.android.ondevicellm.core.a aVar = in.swiggy.android.ondevicellm.core.a.f61098a;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            AtomicBoolean atomicBoolean = in.swiggy.android.ondevicellm.core.a.b;
            if (atomicBoolean.compareAndSet(false, true)) {
                try {
                    kotlin.k kVar = Result.b;
                    MlKit.initialize(contextRequireContext.getApplicationContext());
                    failure = Unit.f87273a;
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (Result.a(failure) != null) {
                    atomicBoolean.set(false);
                }
            }
        }
        androidx.compose.runtime.internal.b bVar = ((in.swiggy.dls.dodigitalmenu.databinding.e) t1()).C;
        bVar.getClass();
        bVar.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.c
            public final /* synthetic */ DoDigitalMenuFragment b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view2) {
                SideNavigationMenuBarWidget sideNavigationMenuBarWidget;
                ViewPager2 viewPager2;
                int i4 = i2;
                DoDigitalMenuFragment doDigitalMenuFragment = this.b;
                switch (i4) {
                    case 0:
                        j jVar = DoDigitalMenuFragment.Companion;
                        q qVar = (q) androidx.databinding.h.a(view2);
                        doDigitalMenuFragment.c0 = qVar;
                        if (qVar != null) {
                            ViewPager2 viewPager3 = qVar.L;
                            qVar.Z((e0) doDigitalMenuFragment.u1());
                            qVar.J(doDigitalMenuFragment.getViewLifecycleOwner());
                            q qVar2 = doDigitalMenuFragment.c0;
                            int i5 = 1;
                            if (qVar2 != null) {
                                SwiggyCommonRecyclerView swiggyCommonRecyclerView = qVar2.F;
                                swiggyCommonRecyclerView.setNestedScrollingEnabled(true);
                                swiggyCommonRecyclerView.l(new in.swiggy.android.discovery.pageviewmodels.j(i5, doDigitalMenuFragment, qVar2));
                            }
                            viewPager3.setOffscreenPageLimit(1);
                            viewPager3.setOrientation(1);
                            q qVar3 = doDigitalMenuFragment.c0;
                            if (qVar3 != null && (viewPager2 = qVar3.L) != null) {
                                viewPager2.setUserInputEnabled(!((e0) doDigitalMenuFragment.u1()).f2);
                            }
                            DmTopToolBarWidget dmTopToolBarWidget = qVar.I;
                            Context context = dmTopToolBarWidget.getContext();
                            context.getClass();
                            int iG0 = in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorPrimary);
                            z zVar = dmTopToolBarWidget.f83252a;
                            DlsTextView dlsTextView = zVar.y;
                            LinearLayout linearLayout = zVar.x;
                            TextColor textColor = TextColor.COLOR_PRIMARY;
                            dlsTextView.setTextColor(textColor);
                            zVar.w.setImageTintList(ColorStateList.valueOf(iG0));
                            Drawable background = linearLayout.getBackground();
                            Drawable drawableMutate = background != null ? background.mutate() : null;
                            if (drawableMutate instanceof GradientDrawable) {
                                ((GradientDrawable) drawableMutate).setStroke((int) androidx.compose.ui.contentcapture.b.c(1.5f, dmTopToolBarWidget.getContext()), iG0);
                                linearLayout.setBackground(drawableMutate);
                            }
                            DmTablePinWidget dmTablePinWidget = qVar.G;
                            Context context2 = dmTablePinWidget.getContext();
                            context2.getClass();
                            in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.colorPrimary);
                            y yVar = dmTablePinWidget.f83250a;
                            yVar.x.setTextColor(textColor);
                            yVar.w.setTextColor(textColor);
                            qVar.f10142e.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            String str = doDigitalMenuFragment.C0;
                            if (str != null && (sideNavigationMenuBarWidget = qVar.D) != null) {
                                if (sideNavigationMenuBarWidget.m465getDataModel() == null) {
                                    sideNavigationMenuBarWidget.getViewTreeObserver().addOnGlobalLayoutListener(new com.afollestad.materialdialogs.utils.a(6, sideNavigationMenuBarWidget, str, doDigitalMenuFragment));
                                } else {
                                    sideNavigationMenuBarWidget.d(str);
                                    doDigitalMenuFragment.C0 = null;
                                }
                                break;
                            }
                        }
                        break;
                    case 1:
                        doDigitalMenuFragment.e2 = view2;
                        view2.setElevation(10.0f);
                        n nVar = (n) androidx.databinding.h.a(view2);
                        if (nVar != null) {
                            nVar.Z((e0) doDigitalMenuFragment.u1());
                        }
                        if (nVar != null) {
                            nVar.J(doDigitalMenuFragment.getViewLifecycleOwner());
                        }
                        break;
                    default:
                        j jVar2 = DoDigitalMenuFragment.Companion;
                        m mVar = (m) androidx.databinding.h.a(view2);
                        doDigitalMenuFragment.p0 = mVar;
                        if (mVar != null) {
                            mVar.J(doDigitalMenuFragment.getViewLifecycleOwner());
                        }
                        break;
                }
            }
        });
        final int i4 = 2;
        ((in.swiggy.dls.dodigitalmenu.databinding.e) t1()).z.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.c
            public final /* synthetic */ DoDigitalMenuFragment b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view2) {
                SideNavigationMenuBarWidget sideNavigationMenuBarWidget;
                ViewPager2 viewPager2;
                int i5 = i4;
                DoDigitalMenuFragment doDigitalMenuFragment = this.b;
                switch (i5) {
                    case 0:
                        j jVar = DoDigitalMenuFragment.Companion;
                        q qVar = (q) androidx.databinding.h.a(view2);
                        doDigitalMenuFragment.c0 = qVar;
                        if (qVar != null) {
                            ViewPager2 viewPager3 = qVar.L;
                            qVar.Z((e0) doDigitalMenuFragment.u1());
                            qVar.J(doDigitalMenuFragment.getViewLifecycleOwner());
                            q qVar2 = doDigitalMenuFragment.c0;
                            int i6 = 1;
                            if (qVar2 != null) {
                                SwiggyCommonRecyclerView swiggyCommonRecyclerView = qVar2.F;
                                swiggyCommonRecyclerView.setNestedScrollingEnabled(true);
                                swiggyCommonRecyclerView.l(new in.swiggy.android.discovery.pageviewmodels.j(i6, doDigitalMenuFragment, qVar2));
                            }
                            viewPager3.setOffscreenPageLimit(1);
                            viewPager3.setOrientation(1);
                            q qVar3 = doDigitalMenuFragment.c0;
                            if (qVar3 != null && (viewPager2 = qVar3.L) != null) {
                                viewPager2.setUserInputEnabled(!((e0) doDigitalMenuFragment.u1()).f2);
                            }
                            DmTopToolBarWidget dmTopToolBarWidget = qVar.I;
                            Context context = dmTopToolBarWidget.getContext();
                            context.getClass();
                            int iG0 = in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorPrimary);
                            z zVar = dmTopToolBarWidget.f83252a;
                            DlsTextView dlsTextView = zVar.y;
                            LinearLayout linearLayout = zVar.x;
                            TextColor textColor = TextColor.COLOR_PRIMARY;
                            dlsTextView.setTextColor(textColor);
                            zVar.w.setImageTintList(ColorStateList.valueOf(iG0));
                            Drawable background = linearLayout.getBackground();
                            Drawable drawableMutate = background != null ? background.mutate() : null;
                            if (drawableMutate instanceof GradientDrawable) {
                                ((GradientDrawable) drawableMutate).setStroke((int) androidx.compose.ui.contentcapture.b.c(1.5f, dmTopToolBarWidget.getContext()), iG0);
                                linearLayout.setBackground(drawableMutate);
                            }
                            DmTablePinWidget dmTablePinWidget = qVar.G;
                            Context context2 = dmTablePinWidget.getContext();
                            context2.getClass();
                            in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.colorPrimary);
                            y yVar = dmTablePinWidget.f83250a;
                            yVar.x.setTextColor(textColor);
                            yVar.w.setTextColor(textColor);
                            qVar.f10142e.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            String str = doDigitalMenuFragment.C0;
                            if (str != null && (sideNavigationMenuBarWidget = qVar.D) != null) {
                                if (sideNavigationMenuBarWidget.m465getDataModel() == null) {
                                    sideNavigationMenuBarWidget.getViewTreeObserver().addOnGlobalLayoutListener(new com.afollestad.materialdialogs.utils.a(6, sideNavigationMenuBarWidget, str, doDigitalMenuFragment));
                                } else {
                                    sideNavigationMenuBarWidget.d(str);
                                    doDigitalMenuFragment.C0 = null;
                                }
                                break;
                            }
                        }
                        break;
                    case 1:
                        doDigitalMenuFragment.e2 = view2;
                        view2.setElevation(10.0f);
                        n nVar = (n) androidx.databinding.h.a(view2);
                        if (nVar != null) {
                            nVar.Z((e0) doDigitalMenuFragment.u1());
                        }
                        if (nVar != null) {
                            nVar.J(doDigitalMenuFragment.getViewLifecycleOwner());
                        }
                        break;
                    default:
                        j jVar2 = DoDigitalMenuFragment.Companion;
                        m mVar = (m) androidx.databinding.h.a(view2);
                        doDigitalMenuFragment.p0 = mVar;
                        if (mVar != null) {
                            mVar.J(doDigitalMenuFragment.getViewLifecycleOwner());
                        }
                        break;
                }
            }
        });
        ((e0) u1()).U2.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(14, new d(this, i3)));
        FragmentActivity activity = getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        View decorView = window != null ? window.getDecorView() : null;
        if (window != null && decorView != null) {
            v vVar = new v(decorView);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i5 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i5 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.B();
            m2Var.Z(false);
        }
        e0 e0Var2 = (e0) u1();
        Lazy lazy = this.d2;
        e0Var2.h3 = (in.swiggy.android.dodigitalmenu.viewmodel.l) lazy.getF87262a();
        in.swiggy.android.dodigitalmenu.viewmodel.l lVar = (in.swiggy.android.dodigitalmenu.viewmodel.l) lazy.getF87262a();
        int i6 = 3;
        if (lVar != null) {
            in.swiggy.android.dodigitalmenu.lda.d dVar = lVar.f46438f;
            dVar.f45928l.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(14, new d(this, i6)));
            dVar.p.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new d(this, 4)));
        }
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID)) == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID)) != null) {
            str = string2;
        }
        if (string.length() > 0 && str.length() > 0) {
            e0 e0Var3 = (e0) u1();
            e0Var3.getClass();
            boolean z = (Intrinsics.e(e0Var3.n2, string) && Intrinsics.e(e0Var3.o2, str)) ? false : true;
            e0Var3.n2 = string;
            e0Var3.o2 = str;
            if (z) {
                e0Var3.P4();
            }
            e0Var3.a5(string, str, e0Var3.p2);
            in.swiggy.android.dodigitalmenu.viewmodel.p0 p0Var = (in.swiggy.android.dodigitalmenu.viewmodel.p0) e0Var3.D2.getValue();
            if (p0Var != null) {
                p0Var.p = str;
            }
            in.swiggy.android.dodigitalmenu.viewmodel.m mVarM4 = e0Var3.m4();
            if (e0Var3.x4()) {
                mVarM4.f46447d = new u(e0Var3, i4);
            } else {
                mVarM4.f46447d = new u(e0Var3, i6);
            }
            mVarM4.f46448e = new s(e0Var3, i3);
            in.swiggy.android.docart.cart.d dVar2 = e0Var3.v;
            if (dVar2 == null) {
                Intrinsics.l("dineoutCartService");
                throw null;
            }
            dVar2.setOnDineoutCartChangedListener(e0Var3);
            e0Var3.G4();
            ((e0) u1()).C4(string, str);
        }
        androidx.compose.runtime.internal.b bVar2 = ((in.swiggy.dls.dodigitalmenu.databinding.e) t1()).y;
        bVar2.getClass();
        bVar2.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.c
            public final /* synthetic */ DoDigitalMenuFragment b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view2) {
                SideNavigationMenuBarWidget sideNavigationMenuBarWidget;
                ViewPager2 viewPager2;
                int i7 = i3;
                DoDigitalMenuFragment doDigitalMenuFragment = this.b;
                switch (i7) {
                    case 0:
                        j jVar = DoDigitalMenuFragment.Companion;
                        q qVar = (q) androidx.databinding.h.a(view2);
                        doDigitalMenuFragment.c0 = qVar;
                        if (qVar != null) {
                            ViewPager2 viewPager3 = qVar.L;
                            qVar.Z((e0) doDigitalMenuFragment.u1());
                            qVar.J(doDigitalMenuFragment.getViewLifecycleOwner());
                            q qVar2 = doDigitalMenuFragment.c0;
                            int i8 = 1;
                            if (qVar2 != null) {
                                SwiggyCommonRecyclerView swiggyCommonRecyclerView = qVar2.F;
                                swiggyCommonRecyclerView.setNestedScrollingEnabled(true);
                                swiggyCommonRecyclerView.l(new in.swiggy.android.discovery.pageviewmodels.j(i8, doDigitalMenuFragment, qVar2));
                            }
                            viewPager3.setOffscreenPageLimit(1);
                            viewPager3.setOrientation(1);
                            q qVar3 = doDigitalMenuFragment.c0;
                            if (qVar3 != null && (viewPager2 = qVar3.L) != null) {
                                viewPager2.setUserInputEnabled(!((e0) doDigitalMenuFragment.u1()).f2);
                            }
                            DmTopToolBarWidget dmTopToolBarWidget = qVar.I;
                            Context context = dmTopToolBarWidget.getContext();
                            context.getClass();
                            int iG0 = in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorPrimary);
                            z zVar = dmTopToolBarWidget.f83252a;
                            DlsTextView dlsTextView = zVar.y;
                            LinearLayout linearLayout = zVar.x;
                            TextColor textColor = TextColor.COLOR_PRIMARY;
                            dlsTextView.setTextColor(textColor);
                            zVar.w.setImageTintList(ColorStateList.valueOf(iG0));
                            Drawable background = linearLayout.getBackground();
                            Drawable drawableMutate = background != null ? background.mutate() : null;
                            if (drawableMutate instanceof GradientDrawable) {
                                ((GradientDrawable) drawableMutate).setStroke((int) androidx.compose.ui.contentcapture.b.c(1.5f, dmTopToolBarWidget.getContext()), iG0);
                                linearLayout.setBackground(drawableMutate);
                            }
                            DmTablePinWidget dmTablePinWidget = qVar.G;
                            Context context2 = dmTablePinWidget.getContext();
                            context2.getClass();
                            in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.colorPrimary);
                            y yVar = dmTablePinWidget.f83250a;
                            yVar.x.setTextColor(textColor);
                            yVar.w.setTextColor(textColor);
                            qVar.f10142e.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            String str2 = doDigitalMenuFragment.C0;
                            if (str2 != null && (sideNavigationMenuBarWidget = qVar.D) != null) {
                                if (sideNavigationMenuBarWidget.m465getDataModel() == null) {
                                    sideNavigationMenuBarWidget.getViewTreeObserver().addOnGlobalLayoutListener(new com.afollestad.materialdialogs.utils.a(6, sideNavigationMenuBarWidget, str2, doDigitalMenuFragment));
                                } else {
                                    sideNavigationMenuBarWidget.d(str2);
                                    doDigitalMenuFragment.C0 = null;
                                }
                                break;
                            }
                        }
                        break;
                    case 1:
                        doDigitalMenuFragment.e2 = view2;
                        view2.setElevation(10.0f);
                        n nVar = (n) androidx.databinding.h.a(view2);
                        if (nVar != null) {
                            nVar.Z((e0) doDigitalMenuFragment.u1());
                        }
                        if (nVar != null) {
                            nVar.J(doDigitalMenuFragment.getViewLifecycleOwner());
                        }
                        break;
                    default:
                        j jVar2 = DoDigitalMenuFragment.Companion;
                        m mVar = (m) androidx.databinding.h.a(view2);
                        doDigitalMenuFragment.p0 = mVar;
                        if (mVar != null) {
                            mVar.J(doDigitalMenuFragment.getViewLifecycleOwner());
                        }
                        break;
                }
            }
        });
        ((e0) u1()).R2.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(14, new d(this, i2)));
        MutableLiveData mutableLiveData = ((e0) u1()).S2;
        mutableLiveData.observe(getViewLifecycleOwner(), new w(i3, new d(this, 8), mutableLiveData));
        ((e0) u1()).I2.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(14, new d(this, 5)));
        ((e0) u1()).R2.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(14, new d(this, 6)));
        ((e0) u1()).X2.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(14, new d(this, i4)));
        ((e0) u1()).a3.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(14, new d(this, 7)));
        ((e0) u1()).Z2.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new d(this, 12)));
        in.swiggy.android.dish.impl.c cVar = this.b2;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        in.swiggy.android.listingkit.interfaces.k kVar3 = ((e0) u1()).s;
        if (kVar3 == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        in.swiggy.android.cartkit.interfaces.a aVar2 = this.f2;
        if (aVar2 == null) {
            Intrinsics.l("cartCommunicationService");
            throw null;
        }
        androidx.constraintlayout.core.motion.utils.f fVar = new androidx.constraintlayout.core.motion.utils.f(cVar, viewLifecycleOwner, kVar3, aVar2, null, null, null, null, null);
        in.swiggy.android.dish.impl.a aVar3 = this.Z1;
        if (aVar3 == null) {
            Intrinsics.l("dishClickNavigationService");
            throw null;
        }
        fVar.o(aVar3.b);
        in.swiggy.android.dodigitalmenu.navigator.d dVar3 = this.W1;
        if (dVar3 == null) {
            Intrinsics.l("clickNavigationServices");
            throw null;
        }
        in.swiggy.android.discovery.services.a aVar4 = this.Y1;
        if (aVar4 == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        in.swiggy.android.deeplink.c cVar2 = this.X1;
        if (cVar2 == null) {
            Intrinsics.l("deeplinkHandler");
            throw null;
        }
        final androidx.camera.core.imagecapture.k kVar4 = new androidx.camera.core.imagecapture.k(dVar3, aVar4, viewLifecycleOwner2, cVar2, getActivity(), this);
        dVar3.f46041a.observe(viewLifecycleOwner2, new in.swiggy.android.commons.utils.m(new Function1() { // from class: in.swiggy.android.dodigitalmenu.navigator.c
            /* JADX WARN: Code duplicated, block: B:32:0x0090  */
            /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str2;
                int i7 = i3;
                k kVar5 = kVar4;
                switch (i7) {
                    case 0:
                        DoDigitalMenuFragment doDigitalMenuFragment = (DoDigitalMenuFragment) kVar5.f1368f;
                        u4 u4Var = (u4) obj;
                        u4Var.getClass();
                        if (u4Var instanceof c1) {
                            c1 c1Var = (c1) u4Var;
                            ((in.swiggy.android.discovery.services.a) kVar5.f1365c).e(c1Var.f57239a, c1Var.b);
                        } else if (u4Var instanceof r0) {
                            r0 r0Var = (r0) u4Var;
                            String str3 = r0Var.f57366a;
                            Uri uri = Uri.parse(str3);
                            String authority = uri.getAuthority();
                            if (Intrinsics.e(authority, "dm_v2")) {
                                List<String> pathSegments = uri.getPathSegments();
                                pathSegments.getClass();
                                if (Intrinsics.e(CollectionsKt.firstOrNull(pathSegments), "category")) {
                                    doDigitalMenuFragment.D1(str3);
                                } else if (Intrinsics.e(authority, "digital-menu") || uri.getQueryParameter("tab") == null) {
                                    kVar5.y(str3, r0Var.b);
                                } else {
                                    doDigitalMenuFragment.F1(str3);
                                }
                            } else if (Intrinsics.e(authority, "digital-menu")) {
                                kVar5.y(str3, r0Var.b);
                            } else {
                                kVar5.y(str3, r0Var.b);
                            }
                        }
                        break;
                    default:
                        a aVar5 = (a) obj;
                        aVar5.getClass();
                        if ((aVar5 instanceof a) && (str2 = aVar5.f46038a) != null && (StringsKt.K(str2, "http", false) || StringsKt.K(str2, "swiggy://", false) || StringsKt.K(str2, "swiggydiners://", false) || StringsKt.K(str2, "swiggyirctc://", false) || StringsKt.K(str2, "toing://", false))) {
                            kVar5.y(str2, aVar5.b);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        in.swiggy.android.mndutils.interfaces.p pVar = ((e0) u1()).t;
        if (pVar == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        MutableLiveData mutableLiveDataF = pVar.f();
        mutableLiveDataF.getClass();
        mutableLiveDataF.observe(viewLifecycleOwner2, new in.swiggy.android.commons.utils.m(new Function1() { // from class: in.swiggy.android.dodigitalmenu.navigator.c
            /* JADX WARN: Code duplicated, block: B:32:0x0090  */
            /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str2;
                int i7 = i2;
                k kVar5 = kVar4;
                switch (i7) {
                    case 0:
                        DoDigitalMenuFragment doDigitalMenuFragment = (DoDigitalMenuFragment) kVar5.f1368f;
                        u4 u4Var = (u4) obj;
                        u4Var.getClass();
                        if (u4Var instanceof c1) {
                            c1 c1Var = (c1) u4Var;
                            ((in.swiggy.android.discovery.services.a) kVar5.f1365c).e(c1Var.f57239a, c1Var.b);
                        } else if (u4Var instanceof r0) {
                            r0 r0Var = (r0) u4Var;
                            String str3 = r0Var.f57366a;
                            Uri uri = Uri.parse(str3);
                            String authority = uri.getAuthority();
                            if (Intrinsics.e(authority, "dm_v2")) {
                                List<String> pathSegments = uri.getPathSegments();
                                pathSegments.getClass();
                                if (Intrinsics.e(CollectionsKt.firstOrNull(pathSegments), "category")) {
                                    doDigitalMenuFragment.D1(str3);
                                } else if (Intrinsics.e(authority, "digital-menu") || uri.getQueryParameter("tab") == null) {
                                    kVar5.y(str3, r0Var.b);
                                } else {
                                    doDigitalMenuFragment.F1(str3);
                                }
                            } else if (Intrinsics.e(authority, "digital-menu")) {
                                kVar5.y(str3, r0Var.b);
                            } else {
                                kVar5.y(str3, r0Var.b);
                            }
                        }
                        break;
                    default:
                        a aVar5 = (a) obj;
                        aVar5.getClass();
                        if ((aVar5 instanceof a) && (str2 = aVar5.f46038a) != null && (StringsKt.K(str2, "http", false) || StringsKt.K(str2, "swiggy://", false) || StringsKt.K(str2, "swiggydiners://", false) || StringsKt.K(str2, "swiggyirctc://", false) || StringsKt.K(str2, "toing://", false))) {
                            kVar5.y(str2, aVar5.b);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        in.swiggy.android.menu.impl.a aVar5 = this.a2;
        if (aVar5 == null) {
            Intrinsics.l("menuClickNavigationService");
            throw null;
        }
        aVar5.b.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new d(this, 9)));
        FragmentActivity activity2 = getActivity();
        DoDigitalMenuActivity doDigitalMenuActivity = activity2 instanceof DoDigitalMenuActivity ? (DoDigitalMenuActivity) activity2 : null;
        if (doDigitalMenuActivity != null) {
            doDigitalMenuActivity.D0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.dodigitalmenu.manager.observer.a
    public final void x2(final in.swiggy.android.widget.grid.rxcards.view.di.b bVar) {
        String string;
        String str;
        String string2;
        SideNavigationMenuBarWidget sideNavigationMenuBarWidget;
        SideNavigationMenuBarWidget sideNavigationMenuBarWidget2;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView;
        SideNavigationMenuBarWidget sideNavigationMenuBarWidget3;
        Object next;
        SideNavigationMenuBarWidget sideNavigationMenuBarWidget4;
        q qVar;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView2;
        final int i2 = 0;
        if (bVar instanceof in.swiggy.android.dodigitalmenu.manager.b) {
            e0 e0Var = (e0) u1();
            String str2 = ((in.swiggy.android.dodigitalmenu.manager.b) bVar).b;
            int iT4 = e0Var.T4(str2, false);
            C1();
            L1();
            if (iT4 != -1 && (qVar = this.c0) != null && (swiggyCommonRecyclerView2 = qVar.F) != null) {
                swiggyCommonRecyclerView2.y0(iT4);
            }
            q qVar2 = this.c0;
            if (qVar2 == null || (sideNavigationMenuBarWidget4 = qVar2.D) == null) {
                this.C0 = str2;
                return;
            } else if (sideNavigationMenuBarWidget4.m465getDataModel() != null) {
                sideNavigationMenuBarWidget4.d(str2);
                return;
            } else {
                this.C0 = str2;
                return;
            }
        }
        if (bVar instanceof in.swiggy.android.dodigitalmenu.manager.f) {
            String str3 = ((in.swiggy.android.dodigitalmenu.manager.f) bVar).b;
            in.swiggy.android.dodigitalmenu.viewmodel.p0 p0Var = (in.swiggy.android.dodigitalmenu.viewmodel.p0) ((e0) u1()).E2.getValue();
            if (p0Var == null) {
                return;
            }
            q qVar3 = this.c0;
            SideNavigationMenuBarWidget sideNavigationMenuBarWidget5 = qVar3 != null ? qVar3.D : null;
            if (sideNavigationMenuBarWidget5 == null) {
                this.C0 = str3;
                return;
            }
            in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f fVarS3 = p0Var.S3();
            str3.getClass();
            fVarS3.getClass();
            if (sideNavigationMenuBarWidget5.isAttachedToWindow()) {
                sideNavigationMenuBarWidget5.c();
                sideNavigationMenuBarWidget5.b = str3;
                sideNavigationMenuBarWidget5.f83233h = fVarS3;
                Iterator it = fVarS3.f83216a.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d) next).f83213a, str3));
                in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d dVar = (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d) next;
                List list = dVar != null ? dVar.f83214c : null;
                if (list == null) {
                    list = EmptyList.f87280a;
                }
                sideNavigationMenuBarWidget5.j(list, false);
                return;
            }
            return;
        }
        final int i3 = 1;
        if (bVar instanceof in.swiggy.android.dodigitalmenu.manager.e) {
            e0 e0Var2 = (e0) u1();
            String str4 = ((in.swiggy.android.dodigitalmenu.manager.e) bVar).b;
            if (e0Var2.z4(str4)) {
                if (!((e0) u1()).c1) {
                    ((e0) u1()).U4(true);
                    C1();
                    L1();
                }
                q qVar4 = this.c0;
                if (qVar4 == null || (sideNavigationMenuBarWidget3 = qVar4.D) == null) {
                    return;
                }
                sideNavigationMenuBarWidget3.post(new Runnable(this) { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.i
                    public final /* synthetic */ DoDigitalMenuFragment b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        SideNavigationMenuBarWidget sideNavigationMenuBarWidget6;
                        SideNavigationMenuBarWidget sideNavigationMenuBarWidget7;
                        int i4 = i2;
                        in.swiggy.android.widget.grid.rxcards.view.di.b bVar2 = bVar;
                        DoDigitalMenuFragment doDigitalMenuFragment = this.b;
                        switch (i4) {
                            case 0:
                                q qVar5 = doDigitalMenuFragment.c0;
                                if (qVar5 != null && (sideNavigationMenuBarWidget6 = qVar5.D) != null) {
                                    sideNavigationMenuBarWidget6.h(((in.swiggy.android.dodigitalmenu.manager.e) bVar2).b);
                                    break;
                                }
                                break;
                            default:
                                q qVar6 = doDigitalMenuFragment.c0;
                                if (qVar6 != null && (sideNavigationMenuBarWidget7 = qVar6.D) != null) {
                                    sideNavigationMenuBarWidget7.h(((in.swiggy.android.dodigitalmenu.manager.e) bVar2).b);
                                    break;
                                }
                                break;
                        }
                    }
                });
                return;
            }
            if (((e0) u1()).c1) {
                ((e0) u1()).U4(false);
                C1();
                L1();
            }
            e0 e0Var3 = (e0) u1();
            e0Var3.getClass();
            LinkedHashMap linkedHashMap = e0Var3.g1;
            String str5 = (String) e0Var3.p1.get(str4);
            if (str5 != null) {
                str4 = str5;
            }
            Integer num = (Integer) linkedHashMap.get(str4);
            int iIntValue = num != null ? num.intValue() : -1;
            if (iIntValue != -1) {
                q qVar5 = this.c0;
                d1 layoutManager = (qVar5 == null || (swiggyCommonRecyclerView = qVar5.F) == null) ? null : swiggyCommonRecyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.t1(iIntValue, 75);
                }
            }
            q qVar6 = this.c0;
            if (qVar6 == null || (sideNavigationMenuBarWidget2 = qVar6.D) == null) {
                return;
            }
            sideNavigationMenuBarWidget2.post(new Runnable(this) { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.i
                public final /* synthetic */ DoDigitalMenuFragment b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    SideNavigationMenuBarWidget sideNavigationMenuBarWidget6;
                    SideNavigationMenuBarWidget sideNavigationMenuBarWidget7;
                    int i4 = i3;
                    in.swiggy.android.widget.grid.rxcards.view.di.b bVar2 = bVar;
                    DoDigitalMenuFragment doDigitalMenuFragment = this.b;
                    switch (i4) {
                        case 0:
                            q qVar7 = doDigitalMenuFragment.c0;
                            if (qVar7 != null && (sideNavigationMenuBarWidget6 = qVar7.D) != null) {
                                sideNavigationMenuBarWidget6.h(((in.swiggy.android.dodigitalmenu.manager.e) bVar2).b);
                                break;
                            }
                            break;
                        default:
                            q qVar8 = doDigitalMenuFragment.c0;
                            if (qVar8 != null && (sideNavigationMenuBarWidget7 = qVar8.D) != null) {
                                sideNavigationMenuBarWidget7.h(((in.swiggy.android.dodigitalmenu.manager.e) bVar2).b);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (bVar instanceof in.swiggy.android.dodigitalmenu.manager.c) {
            q qVar7 = this.c0;
            if (qVar7 == null || (sideNavigationMenuBarWidget = qVar7.D) == null) {
                return;
            }
            boolean z = ((in.swiggy.android.dodigitalmenu.manager.c) bVar).b;
            m1 m1Var = sideNavigationMenuBarWidget.f83234i;
            if (!z) {
                RecyclerView recyclerView = m1Var.x;
                recyclerView.getClass();
                androidx.compose.ui.contentcapture.b.i(recyclerView, m1Var.w);
                if (sideNavigationMenuBarWidget.f83229d) {
                    in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.b bVar2 = sideNavigationMenuBarWidget.f83228c;
                    if (bVar2 != null) {
                        m1Var.x.o0(bVar2);
                    }
                    sideNavigationMenuBarWidget.f83229d = false;
                    return;
                }
                return;
            }
            RecyclerView recyclerView2 = m1Var.x;
            recyclerView2.getClass();
            androidx.compose.ui.contentcapture.b.a(recyclerView2, m1Var.w);
            if (sideNavigationMenuBarWidget.f83229d) {
                return;
            }
            if (sideNavigationMenuBarWidget.f83228c == null) {
                sideNavigationMenuBarWidget.f83228c = new in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.b();
            }
            RecyclerView recyclerView3 = m1Var.x;
            in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.b bVar3 = sideNavigationMenuBarWidget.f83228c;
            bVar3.getClass();
            recyclerView3.k(bVar3);
            sideNavigationMenuBarWidget.f83229d = true;
            return;
        }
        if (!(bVar instanceof in.swiggy.android.dodigitalmenu.manager.h)) {
            if (bVar instanceof in.swiggy.android.dodigitalmenu.manager.a) {
                F1(((in.swiggy.android.dodigitalmenu.manager.a) bVar).b);
                return;
            }
            return;
        }
        Bundle arguments = getArguments();
        String str6 = "";
        if (arguments == null || (string = arguments.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID)) == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID)) != null) {
            str6 = string2;
        }
        in.swiggy.android.dodigitalmenu.manager.h hVar = (in.swiggy.android.dodigitalmenu.manager.h) bVar;
        String str7 = hVar.b;
        String str8 = hVar.f45937c;
        DigitalMenuAction$TablePinAction$PinState digitalMenuAction$TablePinAction$PinState = hVar.f45938d;
        String str9 = ((e0) u1()).i3;
        FragmentManager fragmentManagerJ = in.swiggy.android.dodineoutwidgets.di.a.J(this);
        if ((fragmentManagerJ != null ? fragmentManagerJ.findFragmentByTag("TablePinBottomSheetFragment") : null) == null) {
            TablePinBottomSheetFragment tablePinBottomSheetFragment = new TablePinBottomSheetFragment();
            kotlin.reflect.k[] kVarArr = TablePinBottomSheetFragment.X;
            tablePinBottomSheetFragment.R.C(tablePinBottomSheetFragment, kVarArr[3], str9);
            tablePinBottomSheetFragment.O.C(tablePinBottomSheetFragment, kVarArr[0], str7);
            int i4 = 4;
            tablePinBottomSheetFragment.S.C(tablePinBottomSheetFragment, kVarArr[4], string);
            tablePinBottomSheetFragment.T.C(tablePinBottomSheetFragment, kVarArr[5], str6);
            int i5 = k.f46200a[digitalMenuAction$TablePinAction$PinState.ordinal()];
            if (i5 == 1) {
                str = "show";
            } else {
                if (i5 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                str = "enter";
            }
            tablePinBottomSheetFragment.Q.C(tablePinBottomSheetFragment, kVarArr[2], str);
            if (digitalMenuAction$TablePinAction$PinState == DigitalMenuAction$TablePinAction$PinState.ENTER_PIN) {
                tablePinBottomSheetFragment.P.C(tablePinBottomSheetFragment, kVarArr[1], str8);
            }
            tablePinBottomSheetFragment.U = new b(this, i4);
            in.swiggy.android.dodineoutwidgets.di.a.M(tablePinBottomSheetFragment, fragmentManagerJ, "TablePinBottomSheetFragment", false);
        }
    }
}
