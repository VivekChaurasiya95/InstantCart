package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.camera.core.CameraControl$OperationCanceledException;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1091a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1093d;

    public /* synthetic */ h(int i2, Object obj, Object obj2, Object obj3) {
        this.f1091a = i2;
        this.b = obj;
        this.f1092c = obj2;
        this.f1093d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v35, types: [androidx.camera.camera2.internal.p, androidx.camera.camera2.internal.y1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        Rational rational;
        final long jX;
        androidx.camera.core.internal.b bVarE;
        switch (this.f1091a) {
            case 0:
                q qVar = (q) this.b;
                Executor executor = (Executor) this.f1092c;
                androidx.camera.core.impl.j jVar = (androidx.camera.core.impl.j) this.f1093d;
                n nVar = qVar.z;
                ((HashSet) nVar.b).add(jVar);
                ((ArrayMap) nVar.f1148c).put(jVar, executor);
                return;
            case 1:
                a1 a1Var = (a1) this.b;
                AtomicReference atomicReference = (AtomicReference) this.f1092c;
                androidx.concurrent.futures.j jVar2 = (androidx.concurrent.futures.j) this.f1093d;
                in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
                a1Var.f917d.a(System.currentTimeMillis() + 3000, (androidx.camera.core.t0) atomicReference.get());
                jVar2.b(null);
                return;
            case 2:
                final a2 a2Var = (a2) this.b;
                androidx.concurrent.futures.j jVar3 = (androidx.concurrent.futures.j) this.f1092c;
                androidx.camera.core.y yVar = (androidx.camera.core.y) this.f1093d;
                if (!a2Var.f921d) {
                    jVar3.d(new CameraControl$OperationCanceledException("Camera is not active."));
                    return;
                }
                Rect rectP = a2Var.f919a.f1174i.f1221e.p();
                if (a2Var.f922e != null) {
                    rational = a2Var.f922e;
                } else {
                    Rect rectP2 = a2Var.f919a.f1174i.f1221e.p();
                    rational = new Rational(rectP2.width(), rectP2.height());
                }
                List list = (List) yVar.f1954c;
                Integer num = (Integer) a2Var.f919a.f1170e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
                List listD = a2Var.d(list, num == null ? 0 : num.intValue(), rational, rectP, 1);
                List list2 = (List) yVar.f1955d;
                Integer num2 = (Integer) a2Var.f919a.f1170e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
                List listD2 = a2Var.d(list2, num2 == null ? 0 : num2.intValue(), rational, rectP, 2);
                List list3 = (List) yVar.f1956e;
                Integer num3 = (Integer) a2Var.f919a.f1170e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
                List listD3 = a2Var.d(list3, num3 == null ? 0 : num3.intValue(), rational, rectP, 4);
                if (listD.isEmpty() && listD2.isEmpty() && listD3.isEmpty()) {
                    jVar3.d(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
                    return;
                }
                ((HashSet) a2Var.f919a.b.b).remove(a2Var.n);
                androidx.concurrent.futures.j jVar4 = a2Var.r;
                if (jVar4 != null) {
                    jVar4.d(new CameraControl$OperationCanceledException("Cancelled by another startFocusAndMetering()"));
                    a2Var.r = null;
                }
                ((HashSet) a2Var.f919a.b.b).remove(null);
                ScheduledFuture scheduledFuture = a2Var.f926i;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    a2Var.f926i = null;
                }
                a2Var.r = jVar3;
                MeteringRectangle[] meteringRectangleArr = a2.u;
                MeteringRectangle[] meteringRectangleArr2 = (MeteringRectangle[]) listD.toArray(meteringRectangleArr);
                MeteringRectangle[] meteringRectangleArr3 = (MeteringRectangle[]) listD2.toArray(meteringRectangleArr);
                MeteringRectangle[] meteringRectangleArr4 = (MeteringRectangle[]) listD3.toArray(meteringRectangleArr);
                androidx.camera.core.impl.utils.executor.d dVar = a2Var.f920c;
                q qVar2 = a2Var.f919a;
                ((HashSet) qVar2.b.b).remove(a2Var.n);
                ScheduledFuture scheduledFuture2 = a2Var.f926i;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                    a2Var.f926i = null;
                }
                ScheduledFuture scheduledFuture3 = a2Var.f927j;
                if (scheduledFuture3 != null) {
                    scheduledFuture3.cancel(true);
                    a2Var.f927j = null;
                }
                a2Var.o = meteringRectangleArr2;
                a2Var.p = meteringRectangleArr3;
                a2Var.q = meteringRectangleArr4;
                if (meteringRectangleArr2.length > 0) {
                    a2Var.f924g = true;
                    a2Var.f929l = false;
                    jX = qVar2.x();
                    a2Var.g(true);
                } else {
                    a2Var.f924g = false;
                    a2Var.f929l = true;
                    jX = qVar2.x();
                }
                a2Var.f925h = 0;
                final boolean z = qVar2.r(1) == 1;
                ?? r4 = new p() { // from class: androidx.camera.camera2.internal.y1
                    @Override // androidx.camera.camera2.internal.p
                    public final boolean a(TotalCaptureResult totalCaptureResult) {
                        a2 a2Var2 = a2Var;
                        a2Var2.getClass();
                        Integer num4 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                        if (a2Var2.o.length > 0) {
                            if (!z || num4 == null) {
                                a2Var2.f929l = true;
                            } else if (a2Var2.f925h.intValue() == 3 && (num4.intValue() == 4 || num4.intValue() == 5)) {
                                a2Var2.f929l = true;
                            }
                        }
                        if (!a2Var2.f929l || !q.u(totalCaptureResult, jX)) {
                            if (!a2Var2.f925h.equals(num4) && num4 != null) {
                                a2Var2.f925h = num4;
                            }
                            return false;
                        }
                        ScheduledFuture scheduledFuture4 = a2Var2.f927j;
                        if (scheduledFuture4 != null) {
                            scheduledFuture4.cancel(true);
                            a2Var2.f927j = null;
                        }
                        androidx.concurrent.futures.j jVar5 = a2Var2.r;
                        if (jVar5 != null) {
                            jVar5.b(new androidx.camera.core.z0(1));
                            a2Var2.r = null;
                        }
                        return true;
                    }
                };
                a2Var.n = r4;
                qVar2.m(r4);
                long j2 = a2Var.f928k + 1;
                a2Var.f928k = j2;
                v1 v1Var = new v1(a2Var, j2, 2);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                a2Var.f927j = dVar.schedule(v1Var, 5000L, timeUnit);
                long j3 = yVar.b;
                if (j3 > 0) {
                    a2Var.f926i = dVar.schedule(new v1(a2Var, j2, 3), j3, timeUnit);
                    return;
                }
                return;
            default:
                s2 s2Var = (s2) this.b;
                androidx.concurrent.futures.j jVar5 = (androidx.concurrent.futures.j) this.f1092c;
                androidx.camera.core.internal.b bVar = (androidx.camera.core.internal.b) this.f1093d;
                if (s2Var.f1222f) {
                    s2Var.f1221e.e(bVar.f1648a, jVar5);
                    s2Var.f1218a.x();
                    return;
                }
                synchronized (s2Var.f1219c) {
                    s2Var.f1219c.g(1.0f);
                    bVarE = androidx.camera.core.internal.b.e(s2Var.f1219c);
                    break;
                }
                s2Var.a(bVarE);
                jVar5.d(new CameraControl$OperationCanceledException("Camera is not active."));
                return;
        }
    }
}
