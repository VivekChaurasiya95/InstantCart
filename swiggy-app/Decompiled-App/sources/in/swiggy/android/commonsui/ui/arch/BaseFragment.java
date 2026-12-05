package in.swiggy.android.commonsui.ui.arch;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.compose.foundation.w;
import androidx.compose.runtime.l0;
import androidx.databinding.h;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.swiperefreshlayout.widget.i;
import in.swiggy.android.commons.breadcrumb.model.n;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.model.AsyncLayoutType;
import in.swiggy.android.commonsui.ui.fragment.CustomDialog;
import in.swiggy.android.commonsui.view.j;
import in.swiggy.android.commonsui.view.l;
import in.swiggy.android.mvvm.aarch.MvvmFragment;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u00062\u00020\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/mvvm/aarch/a;", "VM", "Landroidx/databinding/z;", "VB", "Lin/swiggy/android/mvvm/aarch/MvvmFragment;", "Lin/swiggy/android/commonsui/view/j;", "Lin/swiggy/android/perfkit/jankstats/f;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BaseFragment extends MvvmFragment implements j, in.swiggy.android.perfkit.jankstats.f {
    public static final /* synthetic */ int Z = 0;
    public final g V;
    public final Lazy W;
    public in.swiggy.android.commons.utils.a X;
    public dagger.a Y;

    public BaseFragment(int i2, kotlin.jvm.internal.f fVar) {
        g gVar = new g();
        super(i2, fVar);
        this.V = gVar;
        this.W = LazyKt.lazy(new l0(this, 1));
    }

    public String j() {
        return "BaseFragment";
    }

    @Override // in.swiggy.android.commonsui.view.j
    public final void m1(l lVar) {
        this.V.m1(lVar);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dagger.a aVar = this.Y;
        if (aVar == null) {
            Intrinsics.l("breadcrumbLogger");
            throw null;
        }
        in.swiggy.android.commons.breadcrumb.a aVar2 = (in.swiggy.android.commons.breadcrumb.a) aVar.get();
        String simpleName = getClass().getSimpleName();
        aVar2.getClass();
        aVar2.b(new n(simpleName, "onCreate"));
    }

    @Override // androidx.fragment.app.Fragment
    public final Animation onCreateAnimation(int i2, boolean z, int i3) {
        Animation animationOnCreateAnimation = super.onCreateAnimation(i2, z, i3);
        if (animationOnCreateAnimation == null && i3 != 0) {
            animationOnCreateAnimation = AnimationUtils.loadAnimation(getContext(), i3);
        }
        if (animationOnCreateAnimation != null) {
            View view = getView();
            if (view != null) {
                view.setLayerType(2, null);
            }
            animationOnCreateAnimation.setAnimationListener(new i(this, 3));
        }
        return animationOnCreateAnimation;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Lazy lazy = this.W;
        View view = h.d(layoutInflater, this.N, viewGroup, false, (androidx.databinding.g) lazy.getF87262a()).f10142e;
        view.setTag(in.swiggy.android.commonsui.ui.j.tag_data_binding, (androidx.databinding.g) lazy.getF87262a());
        return view;
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dagger.a aVar = this.Y;
        if (aVar == null) {
            Intrinsics.l("breadcrumbLogger");
            throw null;
        }
        in.swiggy.android.commons.breadcrumb.a aVar2 = (in.swiggy.android.commons.breadcrumb.a) aVar.get();
        String simpleName = getClass().getSimpleName();
        aVar2.getClass();
        aVar2.b(new n(simpleName, "onDestroy"));
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        dagger.a aVar = this.Y;
        if (aVar == null) {
            Intrinsics.l("breadcrumbLogger");
            throw null;
        }
        in.swiggy.android.commons.breadcrumb.a aVar2 = (in.swiggy.android.commons.breadcrumb.a) aVar.get();
        String simpleName = getClass().getSimpleName();
        aVar2.getClass();
        aVar2.b(new n(simpleName, "onPause"));
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        dagger.a aVar = this.Y;
        if (aVar == null) {
            Intrinsics.l("breadcrumbLogger");
            throw null;
        }
        in.swiggy.android.commons.breadcrumb.a aVar2 = (in.swiggy.android.commons.breadcrumb.a) aVar.get();
        String simpleName = getClass().getSimpleName();
        aVar2.getClass();
        aVar2.b(new n(simpleName, "onResume"));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        HashMap map;
        in.swiggy.android.commonsui.rv.c cVarD;
        view.getClass();
        super.onViewCreated(view, bundle);
        Lifecycle lifecycle = getViewLifecycleOwner().getLifecycle();
        g gVar = this.V;
        com.google.android.play.core.appupdate.b.I(lifecycle, gVar);
        x1(view);
        u1().f57508a = getArguments();
        BusinessLine businessLineY1 = y1();
        LayoutInflater.Factory activity = getActivity();
        if (activity != null && (map = (HashMap) w1().get(AsyncLayoutType.LAUNCH)) != null) {
            in.swiggy.android.commonsui.interfaces.a aVar = activity instanceof in.swiggy.android.commonsui.interfaces.a ? (in.swiggy.android.commonsui.interfaces.a) activity : null;
            if (aVar != null && (cVarD = aVar.D()) != null) {
                View view2 = t1().f10142e;
                view2.getClass();
                in.swiggy.android.commonsui.rv.g.e(cVarD.f32344a, map, (ViewGroup) view2, businessLineY1);
            }
        }
        u1().init();
        gVar.b = t1().f10142e;
        u1().f57509c.observe(getViewLifecycleOwner(), new m(new in.swiggy.android.analytics.newrelic.h(6)));
        u1().b.observe(getViewLifecycleOwner(), new m(new w(this, 19)));
        t1().N(225, u1());
        t1().j();
    }

    public final in.swiggy.android.commons.utils.a v1() {
        in.swiggy.android.commons.utils.a aVar = this.X;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public HashMap w1() {
        return new HashMap();
    }

    public void x1(View view) {
        view.getClass();
    }

    public BusinessLine y1() {
        return null;
    }

    public final void z1(String str, String str2, String str3, Function0 function0) {
        FragmentManager fragmentManager;
        CustomDialog customDialogU = in.swiggy.android.commonapp.navigator.a.u(1, str, str2, null, null, str3, ((in.swiggy.android.dependencyconfig.d) v1()).a(), BusinessLine.Food);
        try {
            Fragment parentFragment = getParentFragment();
            if (parentFragment == null || (fragmentManager = parentFragment.getFragmentManager()) == null) {
                return;
            }
            in.swiggy.android.dodineoutwidgets.di.a.M(customDialogU, fragmentManager, "sessionExpiredDialogTag", false);
            customDialogU.y1(new in.swiggy.android.accounts.components.ui.screen.d(4, function0));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("sessionExpiredDialogTag", e2);
        }
    }
}
