package in.swiggy.android.discovery.offer.halfcard;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.DialogFragment;
import com.google.android.gms.dynamite.f;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;
import in.swiggy.android.track.o;
import kotlin.Metadata;
import kotlin.Unit;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/discovery/offer/halfcard/OfferHalfCardFragment;", "Landroidx/fragment/app/DialogFragment;", "Lin/swiggy/android/mvvm/injection/a;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class OfferHalfCardFragment extends DialogFragment implements in.swiggy.android.mvvm.injection.a, TraceFieldInterface {
    public OfferHalfCardInfo N;
    public final h1 O = t.p(new a(""));
    public j9 P;

    public static Unit u1(OfferHalfCardFragment offerHalfCardFragment) {
        super.dismissAllowingStateLoss();
        return Unit.f87273a;
    }

    public static Unit v1(OfferHalfCardFragment offerHalfCardFragment) {
        super.onStart();
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.mvvm.injection.a
    /* JADX INFO: renamed from: c0, reason: from getter */
    public final j9 getP() {
        return this.P;
    }

    @Override // in.swiggy.android.mvvm.injection.a
    public final void f1(j9 j9Var) {
        this.P = j9Var;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        j9 j9Var = this.P;
        if (j9Var == null || !j9Var.a(this)) {
            f.t0(this);
        }
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("OfferHalfCardFragment");
        try {
            TraceMachine.enterMethod(null, "OfferHalfCardFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "OfferHalfCardFragment#onCreate", null);
        }
        super.onCreate(bundle);
        setStyle(0, o.BottomSheetDialogStyle);
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(null, "OfferHalfCardFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "OfferHalfCardFragment#onCreateView", null);
        }
        layoutInflater.getClass();
        Bundle arguments = getArguments();
        this.N = arguments != null ? (OfferHalfCardInfo) arguments.getParcelable("offer_data") : null;
        String string = getString(m.coupon_copy);
        string.getClass();
        ((w2) this.O).setValue(new a(string));
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new androidx.compose.runtime.internal.f(new b(this, 0), true, 468040041));
        TraceMachine.exitMethod();
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        in.swiggy.android.dodineoutwidgets.di.a.r(this, new c(this, 0));
    }
}
