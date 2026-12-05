package in.swiggy.android.mvvm.aarch;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.mvvm.utils.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u00052\u00020\u00062\u00020\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/mvvm/aarch/MvvmFragment;", "Lin/swiggy/android/mvvm/aarch/a;", "VM", "Landroidx/databinding/z;", "VB", "Landroidx/fragment/app/Fragment;", "Ldagger/android/d;", "Lin/swiggy/android/mvvm/injection/a;", "mvvm"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public abstract class MvvmFragment extends Fragment implements dagger.android.d, in.swiggy.android.mvvm.injection.a, TraceFieldInterface {
    public static final /* synthetic */ k[] U;
    public final int N;
    public dagger.android.c O;
    public j9 P;
    public javax.inject.a Q;
    public final Lazy R;
    public final kotlin.properties.d S;
    public Trace T;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MvvmFragment.class, CLConstants.CRED_TYPE_BINDING, "getBinding()Landroidx/databinding/ViewDataBinding;", 0);
        q.f87457a.getClass();
        U = new k[]{propertyReference1Impl};
    }

    public MvvmFragment(int i2, kotlin.jvm.internal.f fVar) {
        super(i2);
        this.N = i2;
        e eVar = new e(this, fVar, this);
        Lazy lazy = p.f32020a;
        this.R = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) eVar);
        U[0].getClass();
        h hVar = new h(this);
        if (hVar instanceof h) {
            this.S = new in.swiggy.android.mvvm.utils.a(hVar.f57958a, null);
        } else {
            androidx.work.impl.model.p.j();
            throw null;
        }
    }

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public final void _nr_setTrace(Trace trace) {
        try {
            this.T = trace;
        } catch (Exception unused) {
        }
    }

    @Override // in.swiggy.android.mvvm.injection.a
    /* JADX INFO: renamed from: c0, reason: from getter */
    public final j9 getN() {
        return this.P;
    }

    @Override // in.swiggy.android.mvvm.injection.a
    public final void f1(j9 j9Var) {
        this.P = j9Var;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        u1().K3(i2, i3, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        context.getClass();
        j9 j9Var = this.P;
        if (j9Var == null || !j9Var.a(this)) {
            com.google.android.gms.dynamite.f.t0(this);
        }
        super.onAttach(context);
        u1().L3();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("MvvmFragment");
        try {
            TraceMachine.enterMethod(this.T, "MvvmFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "MvvmFragment#onCreate", null);
        }
        super.onCreate(bundle);
        u1().getClass();
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        u1().onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        u1().M3();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        u1().N3();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        u1().O3();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i2, strArr, iArr);
        u1().getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        u1().P3();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        u1().getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        u1().Q3();
    }

    @Override // dagger.android.d
    public final dagger.android.b t() {
        dagger.android.c cVar = this.O;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("androidInjector");
        throw null;
    }

    public final z t1() {
        return (z) this.S.getValue(this, U[0]);
    }

    public final a u1() {
        return (a) this.R.getF87262a();
    }
}
