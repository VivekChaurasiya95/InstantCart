package com.amazon.identity.auth.device.interactive;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import i.b;
import i.d;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public final class WorkflowSupportFragment extends Fragment implements d, TraceFieldInterface {
    public final b N = new b(this);

    @Override // i.d
    public final b a() {
        return this.N;
    }

    @Override // i.d
    public final Object h(Bundle bundle) {
        return getFragmentManager().getFragment(bundle, "wrappedFragment");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        TraceMachine.startTracing("WorkflowSupportFragment");
        try {
            TraceMachine.enterMethod(null, "WorkflowSupportFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "WorkflowSupportFragment#onCreate", null);
        }
        super.onCreate(bundle);
        b bVar = this.N;
        bVar.getClass();
        if (bundle != null && (bundle2 = bundle.getBundle(b.f27496f)) != null) {
            String string = bundle2.getString("interactiveStateId");
            if (string != null) {
                Objects.toString(bVar.f27500e);
                bVar.f27500e = UUID.fromString(string);
            }
            ArrayList parcelableArrayList = bundle2.getParcelableArrayList("requestRecords");
            if (parcelableArrayList != null) {
                bVar.f27498c.addAll(parcelableArrayList);
            }
        }
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        b bVar = this.N;
        if (bVar.f27498c.size() > 0) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("interactiveStateId", bVar.f27500e.toString());
            bundle2.putParcelableArrayList("requestRecords", new ArrayList<>(bVar.f27498c));
            bundle.putBundle(b.f27496f, bundle2);
            Objects.toString(bVar.f27500e);
        }
        super.onSaveInstanceState(bundle);
    }
}
