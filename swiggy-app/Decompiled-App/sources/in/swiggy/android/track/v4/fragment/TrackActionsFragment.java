package in.swiggy.android.track.v4.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.core.view.p2;
import androidx.core.view.x0;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import dagger.android.support.DaggerFragment;
import in.swiggy.android.apputils.u;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dagger.a6;
import in.swiggy.android.track.v4.data.trackactions.o;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.track.v4.viewmodels.TrackActionsFragmentViewModel$fetchTrackActions$$inlined$ioScope$1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/track/v4/fragment/TrackActionsFragment;", "Ldagger/android/support/DaggerFragment;", "<init>", "()V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackActionsFragment extends DaggerFragment {
    public a6 O;
    public in.swiggy.android.track.v4.deeplink.impl.f P;
    public in.swiggy.android.commons.utils.a Q;
    public in.swiggy.android.navigation.a R;
    public in.swiggy.android.track.v4.service.d S;
    public final Lazy T;
    public final ViewModelLazy U;
    public boolean V;

    public TrackActionsFragment() {
        f fVar = new f(this, q.a(in.swiggy.android.track.v4.viewmodels.i.class), this);
        Lazy lazy = p.f32020a;
        this.T = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) fVar);
        this.U = new ViewModelLazy(q.a(in.swiggy.android.track.viewmodels.b.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.track.v4.fragment.TrackActionsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.track.v4.fragment.TrackActionsFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.track.v4.fragment.TrackActionsFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        TrackOrderType trackOrderType;
        String string;
        Object failure;
        super.onCreate(bundle);
        in.swiggy.android.track.v4.service.d dVar = this.S;
        if (dVar == null) {
            Intrinsics.l("trackActivityService");
            throw null;
        }
        dVar.f67149j = "order_info_and_instructions";
        Bundle arguments = getArguments();
        String string2 = arguments != null ? arguments.getString("orderId") : null;
        if (string2 == null) {
            string2 = "";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("orderType")) == null) {
            trackOrderType = TrackOrderType.FOOD;
        } else {
            try {
                kotlin.k kVar = Result.b;
                failure = TrackOrderType.valueOf(string);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            trackOrderType = (TrackOrderType) failure;
            if (trackOrderType == null) {
                trackOrderType = TrackOrderType.FOOD;
            }
        }
        in.swiggy.android.track.v4.viewmodels.i iVarT1 = t1();
        iVarT1.getClass();
        trackOrderType.getClass();
        if (iVarT1.f67511l.getValue() instanceof o) {
            iVarT1.v = string2;
            iVarT1.w = trackOrderType;
            n.w(ViewModelKt.getViewModelScope(iVarT1), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new TrackActionsFragmentViewModel$fetchTrackActions$$inlined$ioScope$1(iVarT1, null), 2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(n2.f8101a);
        composeView.setContent(new androidx.compose.runtime.internal.f(new e(this, 0), true, -25656701));
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        p2 p2VarH = x0.h(requireActivity().getWindow().getDecorView());
        if (p2VarH != null) {
            p2VarH.a(this.V);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        p2 p2VarH = x0.h(requireActivity().getWindow().getDecorView());
        if (p2VarH != null) {
            p2VarH.a(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        p2 p2VarH = x0.h(requireActivity().getWindow().getDecorView());
        if (p2VarH != null) {
            this.V = p2VarH.f9986a.B();
        }
        t1().q.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new c(this, 0)));
        t1().u.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new c(this, 2)));
        t1().s.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new c(this, 3)));
        ((in.swiggy.android.track.viewmodels.b) this.U.getF87262a()).n.observe(getViewLifecycleOwner(), new in.swiggy.android.imOverlay.ui.c(14, new c(this, 4)));
        t1().f67504e.f66852a.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new c(this, 5)));
    }

    public final in.swiggy.android.track.v4.viewmodels.i t1() {
        return (in.swiggy.android.track.v4.viewmodels.i) this.T.getF87262a();
    }

    public final void u1(String str) {
        Drawable drawable = requireContext().getDrawable(in.swiggy.dls.componentkit.f.ic_warning_triangle_filled);
        if (drawable != null) {
            drawable.setTint(requireContext().getColor(in.swiggy.android.dls.g.red1));
        } else {
            drawable = null;
        }
        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) (drawable != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, null) : null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 3000L, false, (in.swiggy.android.dls.a) null, 84);
        View viewRequireView = requireView();
        viewRequireView.getClass();
        in.swiggy.dls.componentkit.snackbar.helpers.c.e(viewRequireView, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28).c();
    }

    public final void v1(String str) {
        Drawable drawable = requireContext().getDrawable(u.green_tick_circular);
        if (drawable == null) {
            return;
        }
        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 3000L, false, (in.swiggy.android.dls.a) null, 84);
        View viewRequireView = requireView();
        viewRequireView.getClass();
        in.swiggy.dls.componentkit.snackbar.helpers.c.e(viewRequireView, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28).c();
    }
}
