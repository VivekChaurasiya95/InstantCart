package in.swiggy.android.nux.login;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.activity.i0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.FragmentActivity;
import com.wibmo.threeds2.sdk.ui.l;
import in.swiggy.android.base.fragments.arch.NetworkComponentBaseFragment;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.usecases.a1;
import in.swiggy.android.nux.databinding.n;
import in.swiggy.android.nux.services.LoginSignupServices;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/nux/login/LoginFragment;", "Lin/swiggy/android/base/fragments/arch/NetworkComponentBaseFragment;", "Lin/swiggy/android/nux/login/f;", "Lin/swiggy/android/nux/databinding/n;", "Lin/swiggy/android/nux/onboarding/utility/a;", "<init>", "()V", "in/swiggy/android/dovoucher/di/a", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LoginFragment extends NetworkComponentBaseFragment<f, n> implements in.swiggy.android.nux.onboarding.utility.a {
    public static final /* synthetic */ int e1 = 0;
    public final /* synthetic */ in.swiggy.android.nux.onboarding.utility.c C0;
    public org.jose4j.jwa.e c1;

    public LoginFragment() {
        super(in.swiggy.android.nux.g.fragment_login, q.a(f.class));
        this.C0 = new in.swiggy.android.nux.onboarding.utility.c();
    }

    @Override // in.swiggy.android.nux.onboarding.utility.a
    public final void C0(in.swiggy.android.nux.services.b bVar) {
        this.C0.f60910c = bVar;
    }

    @Override // in.swiggy.android.nux.onboarding.utility.a
    public final void Z(Activity activity) {
        this.C0.Z(activity);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "LoginFragment";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((f) u1()).l4(getArguments());
        this.C0.a(this, new in.swiggy.android.menupage.service.a(this, 29));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((f) u1()).L).a();
        appTypeA.getClass();
        if (BusinessLine.Instamart == null || com.bumptech.glide.d.c0(appTypeA)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = com.bumptech.glide.d.h0(appTypeA) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        f fVar;
        ObservableArrayList observableArrayList;
        org.jose4j.jwa.e eVar = this.c1;
        if (eVar != null) {
            n nVar = (n) eVar.b;
            a aVar = (a) eVar.f90186c;
            if (aVar != null) {
                nVar.f10142e.getViewTreeObserver().removeOnGlobalLayoutListener(aVar);
            }
            eVar.f90186c = null;
            a1 a1Var = (a1) eVar.f90187d;
            if (a1Var != null && (fVar = nVar.M) != null && (observableArrayList = fVar.p1) != null) {
                observableArrayList.c(a1Var);
            }
            eVar.f90187d = null;
        }
        this.c1 = null;
        super.onDestroyView();
    }

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment, in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        FragmentActivity activity2;
        i0 onBackPressedDispatcher;
        Intent intent;
        ObservableArrayList observableArrayList;
        view.getClass();
        f fVar = (f) u1();
        n nVar = (n) t1();
        fVar.getClass();
        nVar.getClass();
        LoginSignupServices loginSignupServices = fVar.I;
        loginSignupServices.getClass();
        loginSignupServices.t = nVar;
        this.c1 = new org.jose4j.jwa.e((n) t1());
        super.onViewCreated(view, bundle);
        final org.jose4j.jwa.e eVar = this.c1;
        if (eVar != null) {
            n nVar2 = (n) eVar.b;
            nVar2.z.setOnFocusChangeListener(new in.swiggy.android.docamerapaybill.fragments.g(eVar, 6));
            nVar2.z.addTextChangedListener(new l(eVar, 4));
            a1 a1Var = new a1(eVar, 5);
            eVar.f90187d = a1Var;
            f fVar2 = nVar2.M;
            if (fVar2 != null && (observableArrayList = fVar2.p1) != null) {
                observableArrayList.a(a1Var);
            }
            nVar2.C.setOnClickListener(new in.swiggy.android.dogallery.ui.a(eVar, 22));
            final Rect rect = new Rect();
            final int[] iArr = new int[2];
            eVar.f90186c = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: in.swiggy.android.nux.login.a
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    org.jose4j.jwa.e eVar2 = eVar;
                    View view2 = ((n) eVar2.b).f10142e;
                    Rect rect2 = rect;
                    view2.getWindowVisibleDisplayFrame(rect2);
                    n nVar3 = (n) eVar2.b;
                    ConstraintLayout constraintLayout = nVar3.x;
                    int[] iArr2 = iArr;
                    constraintLayout.getLocationOnScreen(iArr2);
                    int i2 = iArr2[1];
                    ConstraintLayout constraintLayout2 = nVar3.x;
                    int iMax = Math.max(0, (constraintLayout2.getHeight() + i2) - rect2.bottom);
                    if (constraintLayout2.getPaddingBottom() != iMax) {
                        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), constraintLayout2.getPaddingRight(), iMax);
                    }
                }
            };
            nVar2.f10142e.getViewTreeObserver().addOnGlobalLayoutListener((a) eVar.f90186c);
        }
        FragmentActivity activity3 = getActivity();
        if (!Intrinsics.e((activity3 == null || (intent = activity3.getIntent()) == null) ? null : Boolean.valueOf(intent.getBooleanExtra("enforce_login", false)), Boolean.TRUE) || (activity = getActivity()) == null || (activity2 = getActivity()) == null || (onBackPressedDispatcher = activity2.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.b(((f) u1()).R, activity);
    }

    @Override // in.swiggy.android.nux.onboarding.utility.a
    public final void v0(in.swiggy.android.nux.services.a aVar) {
        this.C0.f60911d = aVar;
    }
}
