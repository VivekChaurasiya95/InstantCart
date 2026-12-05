package in.swiggy.android.track.v4.fragment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.track.v4.viewmodels.r;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/track/v4/fragment/TrackQuickActionHalfCardFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/track/v4/viewmodels/r;", "Lin/swiggy/android/track/databinding/i;", "<init>", "()V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackQuickActionHalfCardFragment extends BaseBottomSheetDialogFragment<r, in.swiggy.android.track.databinding.i> {
    public static final /* synthetic */ int f2 = 0;
    public final ViewModelLazy Z1;
    public in.swiggy.android.track.v4.navigation.b a2;
    public in.swiggy.android.track.v4.service.d b2;
    public in.swiggy.android.track.v4.repository.e c2;
    public in.swiggy.android.track.v4.deeplink.impl.f d2;
    public in.swiggy.dls.componentkit.snackbar.helpers.e e2;

    public TrackQuickActionHalfCardFragment() {
        super(in.swiggy.android.track.k.fragment_track_quick_action_half_card, q.a(r.class));
        this.Z1 = new ViewModelLazy(q.a(in.swiggy.android.track.viewmodels.b.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.track.v4.fragment.TrackQuickActionHalfCardFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.track.v4.fragment.TrackQuickActionHalfCardFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.track.v4.fragment.TrackQuickActionHalfCardFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        });
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        in.swiggy.android.track.v4.repository.e eVar = this.c2;
        if (eVar == null) {
            Intrinsics.l("trackOrderIdRepository");
            throw null;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), androidx.camera.core.impl.utils.executor.i.T(eVar.b, null)));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        in.swiggy.android.dodineoutwidgets.di.a.L(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        int i2 = 0;
        ((r) E1()).f67619m.f(Integer.valueOf(this.P ? 4 : 0));
        in.swiggy.android.track.v4.navigation.b bVar = this.a2;
        if (bVar == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        bVar.f66852a.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new m(this, i2)));
        ((in.swiggy.android.track.viewmodels.b) this.Z1.getF87262a()).f67852m.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new m(this, 1)));
        ((r) E1()).s.observe(this, new in.swiggy.android.imOverlay.ui.c(15, new m(this, 2)));
    }
}
