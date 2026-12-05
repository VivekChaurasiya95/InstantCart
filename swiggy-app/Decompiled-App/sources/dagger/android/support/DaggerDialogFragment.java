package dagger.android.support;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import com.google.android.gms.dynamite.f;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import dagger.android.b;
import dagger.android.c;
import dagger.android.d;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public abstract class DaggerDialogFragment extends DialogFragment implements d, TraceFieldInterface {
    public c N;

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public final void _nr_setTrace(Trace trace) {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        f.t0(this);
        super.onAttach(context);
    }

    @Override // dagger.android.d
    public final b t() {
        return this.N;
    }
}
