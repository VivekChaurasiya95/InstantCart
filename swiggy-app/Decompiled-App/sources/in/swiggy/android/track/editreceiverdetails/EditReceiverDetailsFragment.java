package in.swiggy.android.track.editreceiverdetails;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.f;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commonsui.ui.arch.BaseDialogFragment;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.track.databinding.e;
import in.swiggy.android.track.k;
import in.swiggy.android.track.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/EditReceiverDetailsFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseDialogFragment;", "Lin/swiggy/android/track/editreceiverdetails/viewmodel/b;", "Lin/swiggy/android/track/databinding/e;", "<init>", "()V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EditReceiverDetailsFragment extends BaseDialogFragment<in.swiggy.android.track.editreceiverdetails.viewmodel.b, e> {
    public static final /* synthetic */ int C1 = 0;
    public in.swiggy.android.commons.utils.a A0;
    public final androidx.activity.result.b A1;
    public final Lazy C0;
    public in.swiggy.dls.componentkit.snackbar.helpers.e c1;
    public Function1 e1;
    public boolean g1;
    public l p0;
    public boolean p1;
    public final in.swiggy.android.permission.e x1;
    public final androidx.activity.result.b y1;

    public EditReceiverDetailsFragment() {
        super(k.fragment_edit_receiver_details, q.a(in.swiggy.android.track.editreceiverdetails.viewmodel.b.class));
        this.C0 = LazyKt.lazy(new b(this, 0));
        this.x1 = new in.swiggy.android.permission.e(this, z.c("android.permission.READ_CONTACTS"));
        int i2 = 2;
        androidx.activity.result.b bVarRegisterForActivityResult = registerForActivityResult(new androidx.activity.result.contract.k(i2), new androidx.activity.compose.d(this, 6));
        bVarRegisterForActivityResult.getClass();
        this.y1 = bVarRegisterForActivityResult;
        androidx.activity.result.b bVarRegisterForActivityResult2 = registerForActivityResult(new androidx.activity.result.contract.k(i2), new in.swiggy.address.formV2.d(2));
        bVarRegisterForActivityResult2.getClass();
        this.A1 = bVarRegisterForActivityResult2;
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, o.BottomSheetDialogStyle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseDialogFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        in.swiggy.android.commons.utils.a aVar = this.A0;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, in.swiggy.android.apputils.c.f(6, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null)));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.c1;
        if (eVar != null) {
            eVar.b();
        }
        this.c1 = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        boolean z = this.g1;
        if (!this.p1) {
            this.p1 = true;
            Function1 function1 = this.e1;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
            }
        }
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Bundle arguments = getArguments();
        int i2 = 0;
        if (arguments != null) {
            String string = arguments.getString("name");
            String string2 = arguments.getString(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
            String string3 = arguments.getString("orderId");
            ref$ObjectRef.f87429a = arguments.getString(EditReceiverDetailsProcessor.KEY_ADDRESS_TAG);
            in.swiggy.android.track.editreceiverdetails.viewmodel.b.Y3((in.swiggy.android.track.editreceiverdetails.viewmodel.b) v1(), string, string2, string3, (String) ref$ObjectRef.f87429a, arguments.getString(EditReceiverDetailsProcessor.KEY_ADDRESS_ID), arguments.getString("screen_name"), arguments.getBoolean("cta_enabled", false));
        }
        ((e) u1()).w.setContent(new f(new a(this, ref$ObjectRef, i2), true, 1788664205));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new EditReceiverDetailsFragment$registerListenerForNavigationCallback$1(this, null), 3);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new EditReceiverDetailsFragment$observePermissionRequests$1(this, null), 3);
        this.x1.d().observe(getViewLifecycleOwner(), new in.swiggy.android.imOverlay.ui.c(12, new in.swiggy.android.swiggylynx.webchromeclient.a(this, 13)));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseDialogFragment
    /* JADX INFO: renamed from: y1 */
    public final boolean getY() {
        return false;
    }
}
