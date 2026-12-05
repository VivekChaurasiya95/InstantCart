package in.swiggy.android.menupage.subpages.progressiveprofiling.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonapp.databinding.m;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.menupage.j;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/menupage/subpages/progressiveprofiling/fragment/ProgressiveProfilingMenuBottomSheetFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/menupage/subpages/progressiveprofiling/fragment/c;", "Lin/swiggy/android/commonapp/databinding/m;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ProgressiveProfilingMenuBottomSheetFragment extends BaseBottomSheetDialogFragment<c, m> {
    public final in.swiggy.android.commonapp.navigator.a Z1;
    public final in.swiggy.android.commonapp.navigator.a a2;
    public final in.swiggy.android.commonapp.navigator.a b2;
    public final in.swiggy.android.commonapp.navigator.a c2;
    public static final /* synthetic */ k[] e2 = {new MutablePropertyReference1Impl(ProgressiveProfilingMenuBottomSheetFragment.class, "banner", "getBanner()Lin/swiggy/android/tejas/feature/home/model/progressivebanner/Banner;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, ProgressiveProfilingMenuBottomSheetFragment.class, "screenName", "getScreenName()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(ProgressiveProfilingMenuBottomSheetFragment.class, "widgetId", "getWidgetId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(ProgressiveProfilingMenuBottomSheetFragment.class, "identifier", "getIdentifier()Ljava/lang/String;", 0)};
    public static final in.swiggy.android.commonapp.navigator.a d2 = new in.swiggy.android.commonapp.navigator.a(27);

    public ProgressiveProfilingMenuBottomSheetFragment() {
        super(j.bottom_sheet_progressive_profiling_menu, q.a(c.class));
        this.Z1 = new in.swiggy.android.commonapp.navigator.a(28);
        this.a2 = new in.swiggy.android.commonapp.navigator.a(28);
        this.b2 = new in.swiggy.android.commonapp.navigator.a(28);
        this.c2 = new in.swiggy.android.commonapp.navigator.a(28);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        c cVar = (c) E1();
        in.swiggy.android.analytics.interfaces.a aVar = cVar.f56670f;
        e eVar = cVar.f56677m;
        k[] kVarArr = c.A;
        cVar.f56670f.d(aVar.i((String) eVar.getValue(cVar, kVarArr[1]), "click-half-card-filter-options", (String) cVar.n.getValue(cVar, kVarArr[2]), "-", "-", p0.i(new Pair("option_value", cVar.x), new Pair(LogCategory.CONTEXT, (String) cVar.o.getValue(cVar, kVarArr[3])))));
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Dialog dialog;
        Window window;
        view.getClass();
        super.onViewCreated(view, bundle);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(lifecycleScope, kotlinx.coroutines.internal.m.f88127a, null, new ProgressiveProfilingMenuBottomSheetFragment$listenToVmEvents$1(this, null), 2);
        Context f30397e = getF30397e();
        if (f30397e == null || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setStatusBarColor(f30397e.getColor(f.transparent));
    }
}
