package com.google.android.gms.common.api.internal;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class zzd extends Fragment implements l, TraceFieldInterface {
    public static final WeakHashMap O = new WeakHashMap();
    public final androidx.compose.runtime.snapshots.x N = new androidx.compose.runtime.snapshots.x();

    @Override // com.google.android.gms.common.api.internal.l
    public final k P(Class cls, String str) {
        return (k) cls.cast(((Map) this.N.b).get(str));
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.N.b).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).getClass();
        }
    }

    @Override // com.google.android.gms.common.api.internal.l
    public final void g(String str, k kVar) {
        this.N.l(str, kVar);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        Iterator it = ((Map) this.N.b).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).c(i2, i3, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("zzd");
        try {
            TraceMachine.enterMethod(null, "zzd#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "zzd#onCreate", null);
        }
        super.onCreate(bundle);
        this.N.m(bundle);
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        androidx.compose.runtime.snapshots.x xVar = this.N;
        xVar.f6788a = 5;
        Iterator it = ((Map) xVar.b).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).getClass();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        androidx.compose.runtime.snapshots.x xVar = this.N;
        xVar.f6788a = 3;
        Iterator it = ((Map) xVar.b).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).e();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.N.n(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        androidx.compose.runtime.snapshots.x xVar = this.N;
        xVar.f6788a = 2;
        Iterator it = ((Map) xVar.b).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        androidx.compose.runtime.snapshots.x xVar = this.N;
        xVar.f6788a = 4;
        Iterator it = ((Map) xVar.b).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).h();
        }
    }
}
