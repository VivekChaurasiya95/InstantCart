package in.swiggy.android.commonapp_kit.feature.home.recordpermission;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.fragment.app.FragmentActivity;
import coil3.disk.a;
import in.swiggy.android.activities.l;
import in.swiggy.android.commonapp_kit.d;
import in.swiggy.android.commonapp_kit.databinding.f;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.commonsui.ui.fragment.i;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/commonapp_kit/feature/home/recordpermission/RecordPermissionDialog;", "Lin/swiggy/android/commonsui/ui/fragment/CustomDialogV4;", "<init>", "()V", "commonapp-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RecordPermissionDialog extends CustomDialogV4 {
    public i V;

    /* JADX INFO: renamed from: in.swiggy.android.commonapp_kit.feature.home.recordpermission.RecordPermissionDialog$onCreate$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RecordPermissionDialog recordPermissionDialog = (RecordPermissionDialog) this.receiver;
            recordPermissionDialog.dismiss();
            Function0 function0 = recordPermissionDialog.S;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f87273a;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.CustomDialogV4, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        i iVar = new i(v1(), new AnonymousClass1(0, this, RecordPermissionDialog.class, "closeDialog", "closeDialog()V", 0));
        this.V = iVar;
        iVar.f32453m.observe(this, new l(2, new a(this, 26)));
    }

    @Override // in.swiggy.android.commonsui.ui.base.SwiggyBaseDialogFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Resources.Theme themeK0;
        layoutInflater.getClass();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("themeType") : null;
        ThemeType themeType = serializable instanceof ThemeType ? (ThemeType) serializable : null;
        if (themeType == null) {
            themeType = ThemeType.DEFAULT;
        }
        FragmentActivity activity = getActivity();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        themeType.getClass();
        if (themeType == ThemeType.DEFAULT) {
            themeK0 = new ContextThemeWrapper(contextRequireContext, q.Theme_Swiggy_Storefront_Light).getTheme();
            themeK0.getClass();
        } else {
            themeK0 = u.k0(themeType, contextRequireContext);
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, themeK0));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.CustomDialogV4, in.swiggy.android.commonsui.ui.base.SwiggyBaseDialogFragment
    public final View u1(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        layoutInflater.getClass();
        z zVarD = h.d(layoutInflater, d.record_permission_dialog, viewGroup, false, null);
        zVarD.getClass();
        f fVar = (f) zVarD;
        i iVar = this.V;
        if (iVar == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        fVar.N(225, iVar);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return fVar.f10142e;
    }
}
