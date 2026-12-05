package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class zza extends Fragment implements l, TraceFieldInterface {
    public static final WeakHashMap b = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.snapshots.x f20686a = new androidx.compose.runtime.snapshots.x();

    public static zza a(Activity activity) {
        zza zzaVar;
        WeakHashMap weakHashMap = b;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (zzaVar = (zza) weakReference.get()) != null) {
            return zzaVar;
        }
        try {
            zza zzaVar2 = (zza) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (zzaVar2 == null || zzaVar2.isRemoving()) {
                zzaVar2 = new zza();
                activity.getFragmentManager().beginTransaction().add(zzaVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(zzaVar2));
            return zzaVar2;
        } catch (ClassCastException e2) {
            kotlinx.io.a.l("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    @Override // com.google.android.gms.common.api.internal.l
    public final k P(Class cls, String str) {
        return (k) cls.cast(((Map) this.f20686a.b).get(str));
    }

    @Override // com.google.android.gms.common.api.internal.l
    public final Activity Y0() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f20686a.b).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).getClass();
        }
    }

    @Override // com.google.android.gms.common.api.internal.l
    public final void g(String str, k kVar) {
        this.f20686a.l(str, kVar);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        Iterator it = ((Map) this.f20686a.b).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).c(i2, i3, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("zza");
        try {
            TraceMachine.enterMethod(null, "zza#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "zza#onCreate", null);
        }
        super.onCreate(bundle);
        this.f20686a.m(bundle);
        TraceMachine.exitMethod();
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        androidx.compose.runtime.snapshots.x xVar = this.f20686a;
        xVar.f6788a = 5;
        Iterator it = ((Map) xVar.b).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        androidx.compose.runtime.snapshots.x xVar = this.f20686a;
        xVar.f6788a = 3;
        Iterator it = ((Map) xVar.b).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).e();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f20686a.n(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        androidx.compose.runtime.snapshots.x xVar = this.f20686a;
        xVar.f6788a = 2;
        Iterator it = ((Map) xVar.b).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).g();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        androidx.compose.runtime.snapshots.x xVar = this.f20686a;
        xVar.f6788a = 4;
        Iterator it = ((Map) xVar.b).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).h();
        }
    }
}
