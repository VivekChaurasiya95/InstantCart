package in.swiggy.android.nux.fragments;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Patterns;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import androidx.activity.f0;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.base.fragments.arch.NetworkComponentBaseFragment;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.mvvm.lifecycle.c;
import in.swiggy.android.nux.databinding.c0;
import in.swiggy.android.nux.g;
import in.swiggy.android.nux.loginsignup.e0;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.permission.e;
import in.swiggy.android.permission.j;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/nux/fragments/V2SignUpFragment;", "Lin/swiggy/android/base/fragments/arch/NetworkComponentBaseFragment;", "Lin/swiggy/android/nux/loginsignup/e0;", "Lin/swiggy/android/nux/databinding/c0;", "<init>", "()V", "in/swiggy/android/nux/fragments/b", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class V2SignUpFragment extends NetworkComponentBaseFragment<e0, c0> {
    public static final /* synthetic */ int c1 = 0;
    public final e C0;

    public V2SignUpFragment() {
        super(g.v2_fragment_sign_up, q.a(e0.class));
        this.C0 = new e(this, z.c("android.permission.GET_ACCOUNTS"));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "V2SignUpFragment";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            ((e0) u1()).l4(arguments);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        AppType appTypeA = ((d) v1()).a();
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

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment, in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((c0) t1()).D.requestFocus();
        Context context = getF30397e();
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        final int i2 = 1;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(((c0) t1()).D, 1);
        }
        final int i3 = 0;
        this.C0.f62156f.observe(getViewLifecycleOwner(), new c(2, new Function1(this) { // from class: in.swiggy.android.nux.fragments.a
            public final /* synthetic */ V2SignUpFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                V2SignUpFragment v2SignUpFragment = this.b;
                switch (i4) {
                    case 0:
                        j jVar = (j) obj;
                        int i5 = V2SignUpFragment.c1;
                        e0 e0Var = (e0) v2SignUpFragment.u1();
                        jVar.getClass();
                        e0Var.getClass();
                        if (jVar instanceof in.swiggy.android.permission.g) {
                            LoginSignupServices loginSignupServices = e0Var.I;
                            ObservableField observableField = e0Var.Z;
                            loginSignupServices.getClass();
                            observableField.getClass();
                            try {
                                if (Build.VERSION.SDK_INT < 26) {
                                    Pattern pattern = Patterns.EMAIL_ADDRESS;
                                    Account[] accounts = AccountManager.get(loginSignupServices.f60999l.getActivity()).getAccounts();
                                    accounts.getClass();
                                    for (Account account : accounts) {
                                        if (pattern.matcher(account.name).matches()) {
                                            observableField.f(account.name);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                w.l("LoginSignupServices", th);
                            }
                        }
                        break;
                    default:
                        int i6 = V2SignUpFragment.c1;
                        if (((Boolean) obj).booleanValue()) {
                            v2SignUpFragment.C0.f62154d.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        ((e0) u1()).d2.observe(getViewLifecycleOwner(), new c(2, new Function1(this) { // from class: in.swiggy.android.nux.fragments.a
            public final /* synthetic */ V2SignUpFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i2;
                V2SignUpFragment v2SignUpFragment = this.b;
                switch (i4) {
                    case 0:
                        j jVar = (j) obj;
                        int i5 = V2SignUpFragment.c1;
                        e0 e0Var = (e0) v2SignUpFragment.u1();
                        jVar.getClass();
                        e0Var.getClass();
                        if (jVar instanceof in.swiggy.android.permission.g) {
                            LoginSignupServices loginSignupServices = e0Var.I;
                            ObservableField observableField = e0Var.Z;
                            loginSignupServices.getClass();
                            observableField.getClass();
                            try {
                                if (Build.VERSION.SDK_INT < 26) {
                                    Pattern pattern = Patterns.EMAIL_ADDRESS;
                                    Account[] accounts = AccountManager.get(loginSignupServices.f60999l.getActivity()).getAccounts();
                                    accounts.getClass();
                                    for (Account account : accounts) {
                                        if (pattern.matcher(account.name).matches()) {
                                            observableField.f(account.name);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                w.l("LoginSignupServices", th);
                            }
                        }
                        break;
                    default:
                        int i6 = V2SignUpFragment.c1;
                        if (((Boolean) obj).booleanValue()) {
                            v2SignUpFragment.C0.f62154d.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        ((c0) t1()).E.requestFocus();
        LinearLayout linearLayout = ((c0) t1()).w;
        linearLayout.getClass();
        f0 f0Var = new f0(linearLayout, 20);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(linearLayout, f0Var);
    }
}
