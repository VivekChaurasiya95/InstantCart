package in.swiggy.android.imCart.view;

import android.app.Dialog;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.d;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.analytics.newrelic.b;
import in.swiggy.android.apputils.c;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.imCart.databinding.h;
import in.swiggy.android.imCart.j0;
import in.swiggy.android.imCart.n0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/imCart/view/LocationChangeFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/d", "instamart-cart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class LocationChangeFragment extends DialogFragment implements TraceFieldInterface {
    public b N;
    public in.swiggy.android.analytics.interfaces.a O;
    public Map P;
    public String Q;
    public AppType R = AppType.Swiggy;
    public boolean S;
    public boolean T;
    public h U;
    public Function0 V;
    public Function0 W;

    public static Unit u1(LocationChangeFragment locationChangeFragment) {
        Window window;
        WindowManager windowManager;
        Display defaultDisplay;
        super.onStart();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        FragmentActivity activity = locationChangeFragment.getActivity();
        if (activity != null && (windowManager = activity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        Dialog dialog = locationChangeFragment.getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout((int) (((double) displayMetrics.widthPixels) * 0.87d), -2);
            window.setBackgroundDrawableResource(j0.transparent);
        }
        b bVar = locationChangeFragment.N;
        if (bVar != null) {
            bVar.a("location_change_clear_cart_popup_shown", locationChangeFragment.x1());
        }
        in.swiggy.android.analytics.interfaces.a aVar = locationChangeFragment.O;
        if (aVar != null) {
            aVar.a(locationChangeFragment.w1("clear-cart-popup-shown"));
        }
        return Unit.f87273a;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle arguments;
        TraceMachine.startTracing("LocationChangeFragment");
        try {
            TraceMachine.enterMethod(null, "LocationChangeFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "LocationChangeFragment#onCreate", null);
        }
        super.onCreate(bundle);
        if (bundle != null && (arguments = getArguments()) != null && arguments.getBoolean("dismiss_on_recreation")) {
            setShowsDialog(false);
            dismissAllowingStateLoss();
        }
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(null, "LocationChangeFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "LocationChangeFragment#onCreateView", null);
        }
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), c.e(6, null, this.T ? BusinessLine.Instamart : BusinessLine.Food)));
        int i2 = h.z;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        h hVar = (h) z.s(layoutInflaterCloneInContext, n0.location_change_dialog_layout, viewGroup, false, null);
        hVar.getClass();
        this.U = hVar;
        View view = v1().f10142e;
        view.getClass();
        TraceMachine.exitMethod();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            u1(this);
        } catch (WindowManager.BadTokenException unused) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        } catch (IllegalStateException unused2) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        v1().x.setButtonType(ButtonType.Primary);
        final int i2 = 0;
        v1().w.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.imCart.view.a
            public final /* synthetic */ LocationChangeFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                LocationChangeFragment locationChangeFragment = this.b;
                switch (i3) {
                    case 0:
                        b bVar = locationChangeFragment.N;
                        if (bVar != null) {
                            bVar.a("location_change_clear_cart_popup_clear_cart_click", locationChangeFragment.x1());
                        }
                        in.swiggy.android.analytics.interfaces.a aVar = locationChangeFragment.O;
                        if (aVar != null) {
                            aVar.d(locationChangeFragment.w1("clear_cart_click"));
                        }
                        Function0 function0 = locationChangeFragment.W;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        locationChangeFragment.dismissAllowingStateLoss();
                        break;
                    default:
                        b bVar2 = locationChangeFragment.N;
                        if (bVar2 != null) {
                            bVar2.a("location_change_clear_cart_popup_go_back_click", locationChangeFragment.x1());
                        }
                        in.swiggy.android.analytics.interfaces.a aVar2 = locationChangeFragment.O;
                        if (aVar2 != null) {
                            aVar2.d(locationChangeFragment.w1("back_click"));
                        }
                        locationChangeFragment.dismissAllowingStateLoss();
                        Function0 function1 = locationChangeFragment.V;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                }
            }
        });
        v1().x.setButtonType(ButtonType.Secondary);
        final int i3 = 1;
        v1().x.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.imCart.view.a
            public final /* synthetic */ LocationChangeFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i3;
                LocationChangeFragment locationChangeFragment = this.b;
                switch (i4) {
                    case 0:
                        b bVar = locationChangeFragment.N;
                        if (bVar != null) {
                            bVar.a("location_change_clear_cart_popup_clear_cart_click", locationChangeFragment.x1());
                        }
                        in.swiggy.android.analytics.interfaces.a aVar = locationChangeFragment.O;
                        if (aVar != null) {
                            aVar.d(locationChangeFragment.w1("clear_cart_click"));
                        }
                        Function0 function0 = locationChangeFragment.W;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        locationChangeFragment.dismissAllowingStateLoss();
                        break;
                    default:
                        b bVar2 = locationChangeFragment.N;
                        if (bVar2 != null) {
                            bVar2.a("location_change_clear_cart_popup_go_back_click", locationChangeFragment.x1());
                        }
                        in.swiggy.android.analytics.interfaces.a aVar2 = locationChangeFragment.O;
                        if (aVar2 != null) {
                            aVar2.d(locationChangeFragment.w1("back_click"));
                        }
                        locationChangeFragment.dismissAllowingStateLoss();
                        Function0 function1 = locationChangeFragment.V;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                }
            }
        });
        v1().x.setVisibility((d.c0(this.R) || this.S) ? 8 : 0);
        if (d.c0(this.R) || this.S) {
            NormalButton normalButton = v1().w;
            ViewGroup.LayoutParams layoutParams = v1().w.getLayoutParams();
            layoutParams.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(0);
            normalButton.setLayoutParams(layoutParams);
        }
    }

    public final h v1() {
        h hVar = this.U;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
        throw null;
    }

    public final in.swiggy.android.analytics.gtm.c w1(String str) {
        in.swiggy.android.analytics.interfaces.a aVar = this.O;
        if (aVar != null) {
            return aVar.s("location_change_popup", "clear-cart-popup-shown", str, 9999, "-", x1());
        }
        return null;
    }

    public final MapBuilder x1() {
        MapBuilder mapBuilder = new MapBuilder();
        String str = this.Q;
        if (str != null) {
        }
        Map map = this.P;
        if (map != null) {
            mapBuilder.putAll(map);
        }
        return mapBuilder.b();
    }
}
