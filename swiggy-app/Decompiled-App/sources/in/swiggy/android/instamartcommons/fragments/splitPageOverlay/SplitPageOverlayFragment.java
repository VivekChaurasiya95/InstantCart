package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.activity.i0;
import androidx.appcompat.app.v;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o0;
import androidx.core.view.o2;
import androidx.core.view.x0;
import androidx.databinding.z;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.r;
import in.swiggy.android.commonapp.databinding.h7;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.bottomhalfcards.l;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mndutils.navigation.w4;
import in.swiggy.android.mndutils.navigation.x4;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/instamartcommons/fragments/splitPageOverlay/SplitPageOverlayFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/instamartcommons/fragments/splitPageOverlay/h;", "Lin/swiggy/android/instamartcommons/databinding/c;", "Lin/swiggy/android/commonapp/interfaces/a;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", "instamart-commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SplitPageOverlayFragment extends BaseFragment implements in.swiggy.android.commonapp.interfaces.a {
    public static final in.swiggy.android.commonapp.navigator.e W1;
    public static final /* synthetic */ k[] X1;
    public static final String Y1;
    public float A0;
    public dagger.a A1;
    public boolean C0;
    public dagger.a C1;
    public dagger.a T1;
    public dagger.a U1;
    public final Lazy V1;
    public final in.swiggy.android.commonapp.navigator.a c0;
    public boolean c1;
    public boolean e1;
    public final int g1;
    public float p0;
    public final Lazy p1;
    public dagger.a x1;
    public dagger.a y1;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SplitPageOverlayFragment.class, "bundle", "getBundle()Lin/swiggy/android/instamartcommons/fragments/splitPageOverlay/SplitPageOverlayBundle;", 0);
        q.f87457a.getClass();
        X1 = new k[]{mutablePropertyReference1Impl};
        W1 = new in.swiggy.android.commonapp.navigator.e(24);
        Y1 = q.a(SplitPageOverlayFragment.class).f();
    }

    public SplitPageOverlayFragment() {
        super(in.swiggy.android.instamartcommons.e.fragment_split_page_overlay, q.a(h.class));
        this.c0 = in.swiggy.android.instamart_widgets.di.a.g(this);
        this.g1 = 500;
        this.p1 = LazyKt.lazy(new in.swiggy.android.instamart_base.product.a(26));
        this.V1 = LazyKt.lazy(new in.swiggy.android.instamart_widgets.pdp.infocard.d(this, 7));
    }

    public final in.swiggy.android.instamartcommons.databinding.k A1() {
        z zVar = (z) ((in.swiggy.android.instamartcommons.databinding.c) t1()).C.b;
        if (zVar instanceof in.swiggy.android.instamartcommons.databinding.k) {
            return (in.swiggy.android.instamartcommons.databinding.k) zVar;
        }
        return null;
    }

    public final void B1() {
        FragmentActivity activity;
        Window window;
        com.facebook.appevents.cloudbridge.c m2Var;
        if (((h) u1()).Z3() && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            v vVar = new v(window.getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i2 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.Y(false);
        }
        dagger.a aVar = this.x1;
        if (aVar == null) {
            Intrinsics.l("instamartFavoriteService");
            throw null;
        }
        ((in.swiggy.android.widget.instamart.item.kit.helpers.k) aVar.get()).a(true);
        View view = ((in.swiggy.android.instamartcommons.databinding.c) t1()).x;
        view.getClass();
        androidx.work.impl.utils.a.g(view, 8, true);
        ((in.swiggy.android.instamartcommons.databinding.c) t1()).A.animate().translationY(((in.swiggy.android.instamartcommons.databinding.c) t1()).A.getHeight()).setDuration(200L).withEndAction(new in.swiggy.android.imOverlay.ui.b(this, 1)).start();
    }

    public final VelocityTracker C1() {
        return (VelocityTracker) this.p1.getF87262a();
    }

    public final void D1(RecyclerView... recyclerViewArr) {
        LinearLayoutCompat linearLayoutCompat = ((in.swiggy.android.instamartcommons.databinding.c) t1()).A;
        linearLayoutCompat.getClass();
        int i2 = 0;
        b bVar = new b(this, linearLayoutCompat, i2);
        int length = recyclerViewArr.length;
        while (i2 < length) {
            RecyclerView recyclerView = recyclerViewArr[i2];
            recyclerView.setOverScrollMode(2);
            recyclerView.setOnTouchListener(bVar);
            i2++;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        String f55071h;
        SplitPageOverlayBundle splitPageOverlayBundle = (SplitPageOverlayBundle) this.c0.getValue(this, X1[0]);
        return (splitPageOverlayBundle == null || (f55071h = splitPageOverlayBundle.getF55071h()) == null) ? "" : f55071h;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        r rVar = new r();
        rVar.B(250L);
        rVar.D(new DecelerateInterpolator());
        setEnterTransition(rVar);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1().recycle();
        ((h) u1()).R1();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        dagger.a aVar = this.x1;
        if (aVar != null) {
            ((in.swiggy.android.widget.instamart.item.kit.helpers.k) aVar.get()).a(false);
        } else {
            Intrinsics.l("instamartFavoriteService");
            throw null;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        i0 onBackPressedDispatcher;
        h7 h7Var;
        View view2;
        FragmentActivity activity;
        Window window;
        com.facebook.appevents.cloudbridge.c m2Var;
        view.getClass();
        super.onViewCreated(view, bundle);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        if (com.facebook.appevents.c.E(contextRequireContext)) {
            Integer numV = b0.V(getResources().getDisplayMetrics().widthPixels);
            if (numV != null) {
                int iIntValue = numV.intValue();
                ViewGroup.LayoutParams layoutParams = ((in.swiggy.android.instamartcommons.databinding.c) t1()).A.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.width = iIntValue;
                    layoutParams2.gravity = 81;
                    ((in.swiggy.android.instamartcommons.databinding.c) t1()).A.setLayoutParams(layoutParams2);
                    ((h) u1()).d4();
                }
            }
        } else {
            Context context = getF30397e();
            Object applicationContext = context != null ? context.getApplicationContext() : null;
            if ((applicationContext instanceof l ? (l) applicationContext : null) != null && in.swiggy.android.discovery.viewmodels.l.z(getResources().getConfiguration().smallestScreenWidthDp)) {
                ViewGroup.LayoutParams layoutParams3 = ((in.swiggy.android.instamartcommons.databinding.c) t1()).A.getLayoutParams();
                FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    Context contextRequireContext2 = requireContext();
                    contextRequireContext2.getClass();
                    layoutParams4.width = in.swiggy.android.discovery.viewmodels.l.t(contextRequireContext2);
                    layoutParams4.gravity = 81;
                    ((in.swiggy.android.instamartcommons.databinding.c) t1()).A.setLayoutParams(layoutParams4);
                    ((h) u1()).d4();
                }
            }
        }
        View view3 = ((in.swiggy.android.instamartcommons.databinding.c) t1()).y.f10142e;
        view3.getClass();
        view3.post(new in.swiggy.android.imPdp.views.g(6, this, view3));
        ((h) u1()).b4();
        ((h) u1()).a4();
        int i2 = 14;
        ((in.swiggy.android.instamartcommons.databinding.c) t1()).w.setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, i2));
        View view4 = ((in.swiggy.android.instamartcommons.databinding.c) t1()).x;
        view4.getClass();
        h0.s(view4);
        int i3 = 1;
        if (((h) u1()).Z3() && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            v vVar = new v(window.getDecorView());
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i4 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i4 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.Y(true);
            View view5 = ((in.swiggy.android.instamartcommons.databinding.c) t1()).z;
            in.swiggy.android.docamerapaybill.fragments.a aVar = new in.swiggy.android.docamerapaybill.fragments.a(22);
            WeakHashMap weakHashMap = x0.f10008a;
            o0.m(view5, aVar);
        }
        LinearLayoutCompat linearLayoutCompat = ((in.swiggy.android.instamartcommons.databinding.c) t1()).A;
        linearLayoutCompat.getClass();
        linearLayoutCompat.setOnTouchListener(new b(this, linearLayoutCompat, i3));
        in.swiggy.android.instamartcommons.databinding.k kVarA1 = A1();
        if (kVarA1 != null && (h7Var = kVarA1.z) != null && (view2 = h7Var.f10142e) != null) {
            view2.setOnTouchListener(new in.swiggy.android.a(8));
        }
        ((in.swiggy.android.instamartcommons.databinding.c) t1()).C.o(new a(this, i3));
        ((in.swiggy.android.instamartcommons.databinding.c) t1()).D.o(new a(this, 2));
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (onBackPressedDispatcher = activity2.getOnBackPressedDispatcher()) != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            onBackPressedDispatcher.b(new androidx.activity.compose.internal.b(this, i2), viewLifecycleOwner);
        }
        dagger.a aVar2 = this.A1;
        if (aVar2 == null) {
            Intrinsics.l("discoveryNavigatorService");
            throw null;
        }
        Object obj = aVar2.get();
        obj.getClass();
        x4 x4Var = (x4) obj;
        dagger.a aVar3 = this.C1;
        if (aVar3 == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        Object obj2 = aVar3.get();
        obj2.getClass();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        w4 w4Var = new w4(x4Var, (in.swiggy.android.discovery.services.a) obj2, viewLifecycleOwner2, null);
        w4Var.e(((h) u1()).S3());
        dagger.a aVar4 = this.T1;
        if (aVar4 != null) {
            w4Var.d(((p) aVar4.get()).f());
        } else {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
    }
}
