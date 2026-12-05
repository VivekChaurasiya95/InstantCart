package in.swiggy.android.fragments.scenesOnboarding;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.i0;
import androidx.compose.ui.graphics.layer.m;
import androidx.fragment.app.FragmentActivity;
import com.google.android.play.core.splitinstall.o;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFullScreenDialogFragment;
import in.swiggy.android.databinding.n0;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.fragments.j;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.t;
import in.swiggy.android.x;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/fragments/scenesOnboarding/ScenesOnboardingDialogFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFullScreenDialogFragment;", "Lin/swiggy/android/fragments/scenesOnboarding/d;", "Lin/swiggy/android/databinding/n0;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/d", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScenesOnboardingDialogFragment extends BaseFullScreenDialogFragment<d, n0> {
    public final e Z;
    public final e c0;
    public d0 p0;
    public static final /* synthetic */ k[] C0 = {new MutablePropertyReference1Impl(ScenesOnboardingDialogFragment.class, "screenName", "getScreenName()Ljava/lang/String;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, ScenesOnboardingDialogFragment.class, "businessLine", "getBusinessLine()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", 0)};
    public static final in.swiggy.android.commonapp.navigator.d A0 = new in.swiggy.android.commonapp.navigator.d(21);

    public ScenesOnboardingDialogFragment() {
        super(t.fragment_scenes_onboarding_dialog, q.a(d.class));
        this.Z = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.c0 = in.swiggy.android.instamart_widgets.di.a.f(this);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFullScreenDialogFragment, in.swiggy.android.mvvm.aarch.MvvmDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        super.onCreateDialog(bundle);
        Dialog dialog = new Dialog(requireContext(), x.ScenesOnboardDialogStyle);
        dialog.requestWindowFeature(1);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: in.swiggy.android.fragments.scenesOnboarding.b
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                in.swiggy.android.commonapp.navigator.d dVar = ScenesOnboardingDialogFragment.A0;
                return i2 == 4;
            }
        });
        return dialog;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFullScreenDialogFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), x.ScenesOnboardDialogStyle));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFullScreenDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        i0 onBackPressedDispatcher;
        view.getClass();
        super.onViewCreated(view, bundle);
        ((n0) u1()).x.a0(((d) v1()).S3());
        final int i2 = 0;
        ((d) v1()).S3().R3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(28, new Function1(this) { // from class: in.swiggy.android.fragments.scenesOnboarding.a
            public final /* synthetic */ ScenesOnboardingDialogFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                ScenesOnboardingDialogFragment scenesOnboardingDialogFragment = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.commonapp.navigator.d dVar = ScenesOnboardingDialogFragment.A0;
                        d dVar2 = (d) scenesOnboardingDialogFragment.v1();
                        String str = dVar2.f51526e;
                        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
                        com.swiggy.gandalf.widgets.v2.h.A("-", str);
                        dVar2.t.f(false);
                        dVar2.s.f(false);
                        dVar2.w.clear();
                        dVar2.W3(ApiSource.PullToRefresh);
                        break;
                    default:
                        in.swiggy.android.commonapp.navigator.d dVar3 = ScenesOnboardingDialogFragment.A0;
                        if (((Boolean) obj).booleanValue()) {
                            scenesOnboardingDialogFragment.getParentFragmentManager().setFragmentResult("ScenesOnboardingDialogFragmentResult", com.facebook.appevents.cloudbridge.c.g(new Pair("action", "continue")));
                            scenesOnboardingDialogFragment.dismissAllowingStateLoss();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        FragmentActivity activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            o.u(onBackPressedDispatcher, getViewLifecycleOwner(), new j(5));
        }
        final int i3 = 1;
        ((d) v1()).T3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(28, new Function1(this) { // from class: in.swiggy.android.fragments.scenesOnboarding.a
            public final /* synthetic */ ScenesOnboardingDialogFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                ScenesOnboardingDialogFragment scenesOnboardingDialogFragment = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonapp.navigator.d dVar = ScenesOnboardingDialogFragment.A0;
                        d dVar2 = (d) scenesOnboardingDialogFragment.v1();
                        String str = dVar2.f51526e;
                        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
                        com.swiggy.gandalf.widgets.v2.h.A("-", str);
                        dVar2.t.f(false);
                        dVar2.s.f(false);
                        dVar2.w.clear();
                        dVar2.W3(ApiSource.PullToRefresh);
                        break;
                    default:
                        in.swiggy.android.commonapp.navigator.d dVar3 = ScenesOnboardingDialogFragment.A0;
                        if (((Boolean) obj).booleanValue()) {
                            scenesOnboardingDialogFragment.getParentFragmentManager().setFragmentResult("ScenesOnboardingDialogFragmentResult", com.facebook.appevents.cloudbridge.c.g(new Pair("action", "continue")));
                            scenesOnboardingDialogFragment.dismissAllowingStateLoss();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        ((n0) u1()).y.setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, 9));
        ((n0) u1()).z.o(new in.swiggy.android.discovery.fragmentcallback.a(this, 4));
        ((d) v1()).U3().z(new androidx.databinding.b(this, 23));
        ((d) v1()).X3();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmDialogFragment
    public final void w1() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(-1));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            k[] kVarArr = C0;
            k kVar = kVarArr[1];
            e eVar = this.c0;
            if (((BusinessLine) eVar.getValue(this, kVar)) == BusinessLine.Events) {
                d0 d0Var = this.p0;
                if (d0Var != null) {
                    m.h(dialog2, d0Var.e((BusinessLine) eVar.getValue(this, kVarArr[1]), null, (String) this.Z.getValue(this, kVarArr[0])));
                } else {
                    Intrinsics.l("themeManager");
                    throw null;
                }
            }
        }
    }
}
