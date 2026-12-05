package com.amazon.identity.auth.device.interactive;

import android.annotation.SuppressLint;
import android.app.Fragment;
import android.os.Bundle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import i.b;
import i.d;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"NewApi"})
@Instrumented
public final class WorkflowFragment extends Fragment implements d, TraceFieldInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f14824a = new b(this);

    @Override // i.d
    public final b a() {
        return this.f14824a;
    }

    @Override // i.d
    public final Object b() {
        return getActivity();
    }

    @Override // i.d
    public final Object h(Bundle bundle) {
        return getFragmentManager().getFragment(bundle, "wrappedFragment");
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        TraceMachine.startTracing("WorkflowFragment");
        try {
            TraceMachine.enterMethod(null, "WorkflowFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "WorkflowFragment#onCreate", null);
        }
        super.onCreate(bundle);
        b bVar = this.f14824a;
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

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        b bVar = this.f14824a;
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
