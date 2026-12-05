package androidx.compose.ui.platform;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class a3 implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.concurrent.futures.q f7998a;
    public final /* synthetic */ androidx.compose.runtime.p1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.d2 f7999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f8000d;

    public a3(androidx.concurrent.futures.q qVar, androidx.compose.runtime.p1 p1Var, androidx.compose.runtime.d2 d2Var, Ref$ObjectRef ref$ObjectRef) {
        this.f7998a = qVar;
        this.b = p1Var;
        this.f7999c = d2Var;
        this.f8000d = ref$ObjectRef;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        boolean z;
        kotlinx.coroutines.l lVarC = null;
        switch (z2.f8180a[event.ordinal()]) {
            case 1:
                kotlinx.coroutines.n.w(this.f7998a, null, CoroutineStart.UNDISPATCHED, new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(this.f8000d, this.f7999c, lifecycleOwner, this, null), 1);
                return;
            case 2:
                androidx.compose.runtime.p1 p1Var = this.b;
                if (p1Var != null) {
                    androidx.compose.runtime.t0 t0Var = p1Var.b;
                    synchronized (t0Var.b) {
                        try {
                            synchronized (t0Var.b) {
                                z = t0Var.f6798a;
                            }
                            if (!z) {
                                ArrayList arrayList = (ArrayList) t0Var.f6799c;
                                t0Var.f6799c = (ArrayList) t0Var.f6800d;
                                t0Var.f6800d = arrayList;
                                t0Var.f6798a = true;
                                int size = arrayList.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    kotlin.coroutines.d dVar = (kotlin.coroutines.d) arrayList.get(i2);
                                    kotlin.k kVar = Result.b;
                                    dVar.resumeWith(Unit.f87273a);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                androidx.compose.runtime.d2 d2Var = this.f7999c;
                synchronized (d2Var.f6430c) {
                    if (d2Var.t) {
                        d2Var.t = false;
                        lVarC = d2Var.C();
                    }
                    break;
                }
                if (lVarC != null) {
                    kotlin.k kVar2 = Result.b;
                    ((kotlinx.coroutines.m) lVarC).resumeWith(Unit.f87273a);
                    return;
                }
                return;
            case 3:
                androidx.compose.runtime.d2 d2Var2 = this.f7999c;
                synchronized (d2Var2.f6430c) {
                    d2Var2.t = true;
                }
                return;
            case 4:
                this.f7999c.A();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                androidx.work.impl.model.p.j();
                return;
        }
    }
}
