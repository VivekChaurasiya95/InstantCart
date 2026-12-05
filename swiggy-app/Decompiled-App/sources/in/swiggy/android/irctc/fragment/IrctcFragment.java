package in.swiggy.android.irctc.fragment;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.work.impl.l;
import defpackage.e;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.arch.f;
import in.swiggy.android.feature.landing.service.g;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.gridsectionfactory.prefetch.PreFetchMapKey;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.t;
import in.swiggy.dls.componentkit.basecrouton.ui.j;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001\bB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lin/swiggy/android/irctc/fragment/IrctcFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/irctc/fragment/d;", "Lin/swiggy/android/databinding/h0;", "Lin/swiggy/android/apputils/interfaces/b;", "Lin/swiggy/android/commonsui/ui/arch/f;", "<init>", "()V", "in/swiggy/android/widget/rxcards/viewmodels/rig/h", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IrctcFragment extends BaseFragment implements in.swiggy.android.apputils.interfaces.b, f {
    public static final /* synthetic */ int c1 = 0;
    public p A0;
    public l C0;
    public g c0;
    public in.swiggy.android.discovery.services.a p0;

    /* JADX INFO: renamed from: in.swiggy.android.irctc.fragment.IrctcFragment$onViewCreated$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.irctc.fragment.IrctcFragment$onViewCreated$3", f = "IrctcFragment.kt", l = {118}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55264a;

        public AnonymousClass3(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return IrctcFragment.this.new AnonymousClass3(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f55264a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                IrctcFragment irctcFragment = IrctcFragment.this;
                q0 q0Var = ((d) irctcFragment.u1()).U7;
                in.swiggy.android.foodcart.fragments.d dVar = new in.swiggy.android.foodcart.fragments.d(irctcFragment, 9);
                this.f55264a = 1;
                if (q0Var.collect(dVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            androidx.work.impl.model.p.e();
            return null;
        }
    }

    public IrctcFragment() {
        super(t.fragment_irctc, q.a(d.class));
    }

    @Override // in.swiggy.android.apputils.interfaces.b
    public final String a1() {
        return ((d) u1()).Y1;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "IrctcFragment";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.f
    public final boolean m() {
        k0 k0Var = ((d) u1()).N3;
        return k0Var != null && k0Var.i();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        g gVar = this.c0;
        if (gVar == null) {
            Intrinsics.l("landingCollectionFragmentService");
            throw null;
        }
        in.swiggy.android.discovery.services.a aVar = this.p0;
        if (aVar == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(this, gVar, aVar);
        aVar2.Q(((d) u1()).d4);
        aVar2.P(((d) u1()).B6);
        p pVar = this.A0;
        if (pVar == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        aVar2.O(pVar.f());
        int i2 = 2;
        ((d) u1()).P.observe(getViewLifecycleOwner(), new in.swiggy.android.imOverlay.ui.c(i2, new a(this, 0)));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new IrctcFragment$subscribeToVegToggleStatus$1(this, null), 3);
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass3(null), 3);
        k0 k0Var = ((d) u1()).N3;
        if (k0Var != null) {
            q0 q0Var = k0Var.x1;
            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            new j(q0Var, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), getViewLifecycleOwner().getLifecycle(), new a(this, 1));
            q0 q0Var2 = k0Var.A1;
            LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
            viewLifecycleOwner3.getClass();
            new j(q0Var2, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), getViewLifecycleOwner().getLifecycle(), new a(this, i2));
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment
    public final void x1(View view) {
        view.getClass();
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return;
        }
        LayoutInflater.Factory activity = getActivity();
        in.swiggy.android.commonsui.interfaces.a aVar = activity instanceof in.swiggy.android.commonsui.interfaces.a ? (in.swiggy.android.commonsui.interfaces.a) activity : null;
        in.swiggy.android.commonsui.rv.c cVarD = aVar != null ? aVar.D() : null;
        if (cVarD != null) {
            l lVar = this.C0;
            if (lVar == null) {
                Intrinsics.l("preFetchViewMappingRegistry");
                throw null;
            }
            cVarD.e(new HashMap(lVar.c(PreFetchMapKey.IRCTC_LAUNCH)));
            cVarD.f(viewGroup, BusinessLine.Food);
        }
    }
}
