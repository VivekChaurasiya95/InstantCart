package in.swiggy.android.dash.expandedImage;

import android.content.Context;
import android.os.Bundle;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.fragment.DataBindingFragment;
import in.swiggy.android.dash.databinding.j;
import in.swiggy.android.dash.i;
import in.swiggy.android.widget.grid.rxcards.view.di.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/dash/expandedImage/ExpandedImageFragment;", "Lin/swiggy/android/commonsui/ui/fragment/DataBindingFragment;", "Lin/swiggy/android/dash/databinding/j;", "Lin/swiggy/android/dash/expandedImage/a;", "Lin/swiggy/android/commonsui/ui/fragment/j;", "<init>", "()V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExpandedImageFragment extends DataBindingFragment<j, a> implements in.swiggy.android.commonsui.ui.fragment.j {
    public a P;
    public int Q;

    @Override // in.swiggy.android.commonsui.ui.fragment.j
    public final boolean onBackPress() {
        b.A(this.Q, getActivity());
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getF30397e();
        if (context != null) {
            this.Q = b.A(context.getColor(f.black100), getActivity());
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final int u1() {
        return i.fragment_expanded_image;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final Object v1() {
        a aVar = this.P;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("expandedImageFragmentViewModel");
        throw null;
    }
}
