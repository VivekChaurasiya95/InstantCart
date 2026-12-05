package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.tracing.Trace;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w extends Fragment implements TraceFieldInterface {
    public final LinkedHashSet N = new LinkedHashSet();

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public final void _nr_setTrace(Trace trace) {
    }

    public void t1(q qVar) {
        this.N.add(qVar);
    }
}
