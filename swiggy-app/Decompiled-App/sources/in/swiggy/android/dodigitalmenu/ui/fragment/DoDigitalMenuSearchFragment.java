package in.swiggy.android.dodigitalmenu.ui.fragment;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.v;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.compose.addbutton.u;
import in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1;
import in.swiggy.android.dodigitalmenu.viewmodel.n;
import in.swiggy.android.dodigitalmenu.viewmodel.o;
import in.swiggy.android.dodigitalmenu.viewmodel.r;
import io.reactivex.BackpressureStrategy;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/dodigitalmenu/ui/fragment/DoDigitalMenuSearchFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Companion", "in/swiggy/android/dodigitalmenu/ui/fragment/l", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class DoDigitalMenuSearchFragment extends Fragment implements TraceFieldInterface {

    @NotNull
    public static final l Companion = new l();
    public dagger.b N;
    public in.swiggy.android.dodigitalmenu.mapper.c O;
    public in.swiggy.android.commons.utils.a P;
    public in.swiggy.dls.dodigitalmenu.databinding.g Q;
    public r R;
    public final g S = new g(this, 3);

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        com.google.android.gms.dynamite.f.t0(this);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("DoDigitalMenuSearchFragment");
        try {
            TraceMachine.enterMethod(null, "DoDigitalMenuSearchFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "DoDigitalMenuSearchFragment#onCreate", null);
        }
        super.onCreate(bundle);
        g gVar = this.S;
        in.swiggy.android.dodigitalmenu.mapper.c cVar = this.O;
        if (cVar == null) {
            Intrinsics.l("digitalMenuDataHolder");
            throw null;
        }
        this.R = new r(gVar, cVar);
        dagger.b bVar = this.N;
        if (bVar == null) {
            Intrinsics.l("searchViewModelMembersInjector");
            throw null;
        }
        bVar.injectMembers(t1());
        r rVarT1 = t1();
        ObservableField observableField = rVarT1.r;
        UUID.randomUUID().toString().getClass();
        ObservableField observableField2 = rVarT1.f46486l;
        io.reactivex.internal.disposables.a aVar = rVarT1.f46482h;
        if (aVar == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        in.swiggy.android.commonsui.extensions.b bVar2 = new in.swiggy.android.commonsui.extensions.b(observableField2, 1);
        BackpressureStrategy backpressureStrategy = BackpressureStrategy.BUFFER;
        int i2 = io.reactivex.d.f86431a;
        io.reactivex.internal.functions.d.b(backpressureStrategy, "mode is null");
        aVar.b(new io.reactivex.internal.operators.flowable.d(bVar2, backpressureStrategy).e(300L).p(io.reactivex.android.schedulers.b.a()).i(io.reactivex.android.schedulers.b.a()).l(new o(0, new n(rVarT1, 0)), new o(1, new u(21))));
        observableField2.z(rVarT1.A);
        CharSequence charSequence = (CharSequence) observableField.b;
        if (charSequence == null || charSequence.length() == 0) {
            in.swiggy.android.mvvm.services.k kVar = rVarT1.f46481g;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            observableField.f(kVar.getString(in.swiggy.dls.dodigitalmenu.f.menu_dm_search_query_hint));
        }
        if (!rVarT1.f46479e.f45943a.isEmpty()) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(rVarT1), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DoDigitalMenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1(null, rVarT1), 2);
        }
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.facebook.appevents.cloudbridge.c m2Var;
        String string;
        try {
            TraceMachine.enterMethod(null, "DoDigitalMenuSearchFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "DoDigitalMenuSearchFragment#onCreateView", null);
        }
        layoutInflater.getClass();
        r rVarT1 = t1();
        Bundle arguments = getArguments();
        String str = "THEME_DEFAULT";
        if (arguments != null) {
            String string2 = arguments.getString(CollectionLinkProcessor.THEME);
            if (string2 == null) {
                string2 = "THEME_DEFAULT";
            }
            rVarT1.f46480f = string2;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string = arguments2.getString(CollectionLinkProcessor.THEME)) != null) {
            str = string;
        }
        in.swiggy.android.commons.utils.a aVar = this.P;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(requireContext(), in.swiggy.android.apputils.c.b(str, ((in.swiggy.android.dependencyconfig.d) aVar).a())));
        FragmentActivity activity = getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        View decorView = window != null ? window.getDecorView() : null;
        if (window != null && decorView != null) {
            v vVar = new v(decorView);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i2 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.B();
            m2Var.Z(true);
        }
        z zVarD = androidx.databinding.h.d(layoutInflaterCloneInContext, in.swiggy.dls.dodigitalmenu.d.fragment_digital_menu_search, viewGroup, false, null);
        zVarD.getClass();
        in.swiggy.dls.dodigitalmenu.databinding.g gVar = (in.swiggy.dls.dodigitalmenu.databinding.g) zVarD;
        this.Q = gVar;
        gVar.Z(t1());
        in.swiggy.dls.dodigitalmenu.databinding.g gVar2 = this.Q;
        if (gVar2 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        gVar2.J(getViewLifecycleOwner());
        in.swiggy.dls.dodigitalmenu.databinding.g gVar3 = this.Q;
        if (gVar3 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        View view = gVar3.f10142e;
        view.getClass();
        TraceMachine.exitMethod();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.dls.dodigitalmenu.databinding.g gVar = this.Q;
        if (gVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        gVar.z.setLayoutManager(new LinearLayoutManager(requireContext()));
        in.swiggy.dls.dodigitalmenu.databinding.g gVar2 = this.Q;
        if (gVar2 != null) {
            gVar2.y.post(new a(this, 5));
        } else {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
    }

    public final r t1() {
        r rVar = this.R;
        if (rVar != null) {
            return rVar;
        }
        Intrinsics.l("searchViewModel");
        throw null;
    }
}
