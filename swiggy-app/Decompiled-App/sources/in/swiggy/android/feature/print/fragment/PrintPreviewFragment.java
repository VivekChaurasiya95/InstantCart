package in.swiggy.android.feature.print.fragment;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.analytics.interfaces.a;
import in.swiggy.android.apputils.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.feature.print.viewmodels.z;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.print.t;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/feature/print/fragment/PrintPreviewFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/feature/print/viewmodels/z;", "Lin/swiggy/android/print/databinding/c;", "<init>", "()V", "in/swiggy/android/widgetlist/menufooter/di/a", "instamart-print"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PrintPreviewFragment extends BaseFragment {
    public static final /* synthetic */ int A0 = 0;
    public k c0;
    public a p0;

    public PrintPreviewFragment() {
        super(t.fragment_print, q.a(z.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        k kVar = this.c0;
        if (kVar == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        Bundle arguments = getArguments();
        kVar.f54095e = arguments != null ? arguments.getString("storeId") : null;
        ((z) u1()).f57508a = getArguments();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), c.e(6, null, BusinessLine.Instamart)));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        a aVar = this.p0;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        if (aVar != null) {
            aVar.p(aVar.v(9999, "store-menu-print-customize-instamart", "-", "-", p0.e(new Pair("bl", "IM"))));
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }
}
