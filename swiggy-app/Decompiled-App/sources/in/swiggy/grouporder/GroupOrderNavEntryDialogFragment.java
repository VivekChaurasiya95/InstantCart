package in.swiggy.grouporder;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import in.swiggy.android.dagger.j9;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/grouporder/GroupOrderNavEntryDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Lin/swiggy/android/mvvm/injection/a;", "<init>", "()V", "grouporder"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public abstract class GroupOrderNavEntryDialogFragment extends DialogFragment implements in.swiggy.android.mvvm.injection.a, TraceFieldInterface {
    public j9 N;

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public final void _nr_setTrace(Trace trace) {
    }

    @Override // in.swiggy.android.mvvm.injection.a
    /* JADX INFO: renamed from: c0, reason: from getter */
    public final j9 getN() {
        return this.N;
    }

    @Override // in.swiggy.android.mvvm.injection.a
    public final void f1(j9 j9Var) {
        this.N = j9Var;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        j9 j9Var = this.N;
        if (j9Var == null || !j9Var.a(this)) {
            com.google.android.gms.dynamite.f.t0(this);
        }
        super.onAttach(context);
    }
}
