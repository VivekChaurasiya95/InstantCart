package in.swiggy.android.track.addressUpdate.handlers;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.ui.arch.BaseDialogFragment;
import in.swiggy.android.track.i;
import in.swiggy.android.track.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/track/addressUpdate/handlers/AddressChangeConfirmDialogFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseDialogFragment;", "Lin/swiggy/android/track/addressUpdate/handlers/b;", "Lin/swiggy/android/track/databinding/c;", "<init>", "()V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressChangeConfirmDialogFragment extends BaseDialogFragment<b, in.swiggy.android.track.databinding.c> {
    public static final /* synthetic */ int A0 = 0;
    public in.swiggy.android.commons.utils.a p0;

    public AddressChangeConfirmDialogFragment() {
        super(k.fragment_address_change_confirm_dialog, q.a(b.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseDialogFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        in.swiggy.android.commons.utils.a aVar = this.p0;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, in.swiggy.android.apputils.c.f(6, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null)));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((b) v1()).f66187g.observe(getViewLifecycleOwner(), new m(new in.swiggy.android.swiggylynx.webchromeclient.a(this, 10)));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseDialogFragment
    /* JADX INFO: renamed from: x1 */
    public final int getZ() {
        return i.background_border_transparent_rad_20dp;
    }
}
