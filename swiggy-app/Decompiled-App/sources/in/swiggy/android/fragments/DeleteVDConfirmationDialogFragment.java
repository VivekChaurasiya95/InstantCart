package in.swiggy.android.fragments;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import in.swiggy.android.activities.l;
import in.swiggy.android.commonapp.databinding.p4;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseDialogFragment;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/fragments/DeleteVDConfirmationDialogFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseDialogFragment;", "Lin/swiggy/android/mvvm/viewmodels/address/c;", "Lin/swiggy/android/commonapp/databinding/p4;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DeleteVDConfirmationDialogFragment extends BaseDialogFragment<in.swiggy.android.mvvm.viewmodels.address.c, p4> {
    public static final /* synthetic */ int C0 = 0;
    public Function0 A0;
    public Function0 p0;

    public DeleteVDConfirmationDialogFragment() {
        super(in.swiggy.android.commonapp.i.layout_delete_voice_recording_confirmation, q.a(in.swiggy.android.mvvm.viewmodels.address.c.class));
        this.p0 = new in.swiggy.android.food.pmm.g(6);
        this.A0 = new in.swiggy.android.food.pmm.g(7);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Function0 function0 = this.p0;
        Function0 function1 = this.A0;
        if (function0 == null || function1 == null) {
            return;
        }
        ((in.swiggy.android.mvvm.viewmodels.address.c) v1()).T3(function0, function1);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseDialogFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Serializable serializable;
        layoutInflater.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle arguments = getArguments();
            if (arguments == null || (serializable = (BusinessLine) arguments.getSerializable("extra_business_line", BusinessLine.class)) == null) {
                serializable = BusinessLine.Food;
            }
        } else {
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (serializable = arguments2.getSerializable("extra_business_line")) == null) {
                serializable = BusinessLine.Food;
            }
        }
        serializable.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new androidx.appcompat.view.d(getActivity(), in.swiggy.android.apputils.c.i(8, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.mvvm.viewmodels.address.c) v1()).R3()).a(), (BusinessLine) serializable)));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        setCancelable(false);
        ((in.swiggy.android.mvvm.viewmodels.address.c) v1()).S3().observe(getViewLifecycleOwner(), new l(24, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 2)));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseDialogFragment
    /* JADX INFO: renamed from: y1 */
    public final boolean getY() {
        return false;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseDialogFragment
    public final void z1(Window window) {
        window.setBackgroundDrawableResource(in.swiggy.android.mxn.j.rounded_dialog_12dp);
    }
}
