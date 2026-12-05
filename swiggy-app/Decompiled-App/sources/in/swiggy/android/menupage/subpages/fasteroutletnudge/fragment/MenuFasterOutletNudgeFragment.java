package in.swiggy.android.menupage.subpages.fasteroutletnudge.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonapp.navigator.d;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.menupage.databinding.i;
import in.swiggy.android.menupage.j;
import in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.ktor.client.plugins.api.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/menupage/subpages/fasteroutletnudge/fragment/MenuFasterOutletNudgeFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/menupage/subpages/fasteroutletnudge/viewmodel/a;", "Lin/swiggy/android/menupage/databinding/i;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/d", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuFasterOutletNudgeFragment extends BaseBottomSheetDialogFragment<a, i> {
    public static final d c2;
    public static final /* synthetic */ k[] d2;
    public final in.swiggy.android.commonapp.navigator.a Z1;
    public in.swiggy.android.menucommons.intefaces.d a2;
    public in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a b2;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(MenuFasterOutletNudgeFragment.class, "bundle", "getBundle()Lin/swiggy/android/tejas/feature/menu/header/model/FasterOutletNudgeBundle;", 0);
        q.f87457a.getClass();
        d2 = new k[]{mutablePropertyReference1Impl};
        c2 = new d(26);
    }

    public MenuFasterOutletNudgeFragment() {
        super(j.fragment_menu_faster_outlet_nudge, q.a(a.class));
        this.Z1 = new in.swiggy.android.commonapp.navigator.a(28);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        a aVar = (a) E1();
        if (!aVar.u) {
            in.swiggy.android.analytics.interfaces.a aVarK = aVar.k();
            Restaurant restaurant = aVar.n;
            aVar.k().d(aVarK.q("menu", "click-dismiss-nudge-change-outlet", restaurant != null ? restaurant.mId : null, "-", aVar.R3()));
        }
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Dialog dialog;
        Window window;
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.menucommons.intefaces.d dVar = this.a2;
        if (dVar == null) {
            Intrinsics.l("mOnOutletClickListener");
            throw null;
        }
        in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a aVar = this.b2;
        if (aVar == null) {
            Intrinsics.l("componentService");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        new c(dVar, aVar, viewLifecycleOwner).X(((a) E1()).f56602g);
        Context context = getContext();
        if (context == null || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setStatusBarColor(context.getColor(f.transparent));
    }
}
