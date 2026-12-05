package in.swiggy.android.dash.feedback;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.fragment.DataBindingFragment;
import in.swiggy.android.dash.databinding.n;
import in.swiggy.android.dash.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/dash/feedback/FeedbackFragment;", "Lin/swiggy/android/commonsui/ui/fragment/DataBindingFragment;", "Lin/swiggy/android/dash/databinding/n;", "Lin/swiggy/android/dash/feedback/b;", "Lin/swiggy/android/dash/fragment/behavior/b;", "", "<init>", "()V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FeedbackFragment extends DataBindingFragment<n, b> implements in.swiggy.android.dash.fragment.behavior.b, in.swiggy.android.dash.fragment.behavior.a {
    public b P;
    public int Q;
    public final int R = f.white100;
    public final int S = 16;
    public int T;

    @Override // in.swiggy.android.dash.fragment.behavior.b
    /* JADX INFO: renamed from: U0, reason: from getter */
    public final int getQ() {
        return this.Q;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    public final void W0(int i2) {
        this.Q = i2;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    /* JADX INFO: renamed from: i1, reason: from getter */
    public final int getR() {
        return this.R;
    }

    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Context context = getContext();
        if (context != null) {
            if (!(context instanceof FragmentActivity)) {
                context = null;
            }
            if (context != null) {
                ((Activity) context).getWindow().setSoftInputMode(this.T);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Context context = getContext();
        if (context != null) {
            if (!(context instanceof FragmentActivity)) {
                context = null;
            }
            if (context != null) {
                Activity activity = (Activity) context;
                this.T = activity.getWindow().getAttributes().softInputMode;
                activity.getWindow().setSoftInputMode(this.S);
            }
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final int u1() {
        return i.fragment_feedback;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final Object v1() {
        b bVar = this.P;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("feedbackViewModel");
        throw null;
    }
}
