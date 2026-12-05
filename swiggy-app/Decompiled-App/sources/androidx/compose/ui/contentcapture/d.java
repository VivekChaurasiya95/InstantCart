package androidx.compose.ui.contentcapture;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.View;
import android.view.autofill.AutofillId;
import androidx.collection.b0;
import androidx.collection.p;
import androidx.collection.p0;
import androidx.collection.q;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.e2;
import androidx.compose.ui.platform.u;
import androidx.compose.ui.semantics.a0;
import androidx.compose.ui.semantics.k;
import androidx.compose.ui.semantics.m;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.h;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.x0;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.l;

/* JADX INFO: loaded from: classes.dex */
public final class d implements DefaultLifecycleObserver, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f6897a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f6898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f6899d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6900e = 100;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AndroidContentCaptureManager$TranslateStatus f6901f = AndroidContentCaptureManager$TranslateStatus.SHOW_ORIGINAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6902g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f6903h = l.a(1, 6, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b0 f6904i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f6905j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b0 f6906k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e2 f6907l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6908m;
    public final a n;

    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.ui.contentcapture.a] */
    public d(u uVar, Function0 function0) {
        this.f6897a = uVar;
        this.b = function0;
        new Handler(Looper.getMainLooper());
        b0 b0Var = q.f2187a;
        b0Var.getClass();
        this.f6904i = b0Var;
        this.f6906k = new b0();
        this.f6907l = new e2(uVar.getSemanticsOwner().a(), b0Var);
        this.n = new Runnable() { // from class: androidx.compose.ui.contentcapture.a
            /* JADX WARN: Code duplicated, block: B:18:0x0071  */
            @Override // java.lang.Runnable
            public final void run() {
                int i2;
                d dVar = this.f6895a;
                boolean zE = dVar.e();
                u uVar2 = dVar.f6897a;
                if (zE) {
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        uVar2.u(true);
                        b0 b0Var2 = dVar.f6906k;
                        int[] iArr = b0Var2.b;
                        long[] jArr = b0Var2.f2178a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i3 = 0;
                            while (true) {
                                long j2 = jArr[i3];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                                    int i5 = 0;
                                    while (i5 < i4) {
                                        if ((255 & j2) < 128) {
                                            int i6 = iArr[(i3 << 3) + i5];
                                            if (!dVar.d().a(i6)) {
                                                dVar.f6899d.add(new e(i6, dVar.f6905j, ContentCaptureEventType.VIEW_DISAPPEAR, null));
                                                dVar.f6903h.g(Unit.f87273a);
                                            }
                                        }
                                        j2 >>= 8;
                                        i5++;
                                        i3 = i3;
                                    }
                                    int i7 = i3;
                                    if (i4 != 8) {
                                        break;
                                    } else {
                                        i2 = i7;
                                    }
                                } else {
                                    i2 = i3;
                                }
                                if (i2 == length) {
                                    break;
                                } else {
                                    i3 = i2 + 1;
                                }
                            }
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        try {
                            dVar.j(uVar2.getSemanticsOwner().a(), dVar.f6907l);
                            Trace.endSection();
                            dVar.b(dVar.d());
                            dVar.n();
                            dVar.f6908m = false;
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046 A[PHI: r2
  0x0046: PHI (r2v3 kotlinx.coroutines.channels.a) = (r2v1 kotlinx.coroutines.channels.a), (r2v2 kotlinx.coroutines.channels.a), (r2v5 kotlinx.coroutines.channels.a) binds: [B:16:0x0039, B:30:0x0082, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0051 A[PHI: r2 r8
  0x0051: PHI (r2v2 kotlinx.coroutines.channels.a) = (r2v3 kotlinx.coroutines.channels.a), (r2v4 kotlinx.coroutines.channels.a) binds: [B:18:0x004e, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x0051: PHI (r8v3 java.lang.Object) = (r8v10 java.lang.Object), (r8v1 java.lang.Object) binds: [B:18:0x004e, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0082 -> B:17:0x0046). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1 r0 = (androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1) r0
            int r1 = r0.f6893d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6893d = r1
            goto L18
        L13:
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1 r0 = new androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f6893d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlinx.coroutines.channels.a r2 = r0.f6891a
            kotlin.l.b(r8)
            goto L46
        L2c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r7)
            r7 = 0
            return r7
        L33:
            kotlinx.coroutines.channels.a r2 = r0.f6891a
            kotlin.l.b(r8)
            goto L51
        L39:
            kotlin.l.b(r8)
            kotlinx.coroutines.channels.b r8 = r7.f6903h
            r8.getClass()
            kotlinx.coroutines.channels.a r2 = new kotlinx.coroutines.channels.a
            r2.<init>(r8)
        L46:
            r0.f6891a = r2
            r0.f6893d = r4
            java.lang.Object r8 = r2.b(r0)
            if (r8 != r1) goto L51
            goto L84
        L51:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L85
            r2.c()
            boolean r8 = r7.e()
            if (r8 == 0) goto L65
            r7.f()
        L65:
            androidx.compose.ui.platform.u r8 = r7.f6897a
            android.os.Handler r8 = r8.getHandler()
            boolean r5 = r7.f6908m
            if (r5 != 0) goto L78
            if (r8 == 0) goto L78
            r7.f6908m = r4
            androidx.compose.ui.contentcapture.a r5 = r7.n
            r8.post(r5)
        L78:
            r0.f6891a = r2
            r0.f6893d = r3
            long r5 = r7.f6900e
            java.lang.Object r8 = kotlinx.coroutines.n.l(r5, r0)
            if (r8 != r1) goto L46
        L84:
            return r1
        L85:
            kotlin.Unit r7 = kotlin.Unit.f87273a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.contentcapture.d.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7 A[LOOP:2: B:21:0x006f->B:39:0x00c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x015e A[LOOP:4: B:45:0x00e5->B:70:0x015e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x00d0 A[EDGE_INSN: B:90:0x00d0->B:41:0x00d0 BREAK  A[LOOP:2: B:21:0x006f->B:39:0x00c7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0164 A[EDGE_INSN: B:96:0x0164->B:71:0x0164 BREAK  A[LOOP:4: B:45:0x00e5->B:70:0x015e], SYNTHETIC] */
    public final void b(p pVar) {
        int[] iArr;
        int[] iArr2;
        long j2;
        char c2;
        long j3;
        int i2;
        int i3;
        long j4;
        long j5;
        p pVar2 = pVar;
        int[] iArr3 = pVar2.b;
        long[] jArr = pVar2.f2178a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j6 = jArr[i4];
            char c3 = 7;
            long j7 = -9187201950435737472L;
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8;
                int i6 = 8 - ((~(i4 - length)) >>> 31);
                int i7 = 0;
                while (i7 < i6) {
                    if ((j6 & 255) < 128) {
                        int i8 = iArr3[(i4 << 3) + i7];
                        c2 = c3;
                        e2 e2Var = (e2) this.f6906k.b(i8);
                        androidx.compose.ui.semantics.u uVar = (androidx.compose.ui.semantics.u) pVar2.b(i8);
                        t tVar = uVar != null ? uVar.f8251a : null;
                        if (tVar == null) {
                            throw androidx.camera.camera2.internal.l.A("no value for specified key");
                        }
                        j3 = j7;
                        int i9 = tVar.f8250f;
                        n nVar = tVar.f8248d;
                        p0 p0Var = nVar.f8241a;
                        if (e2Var == null) {
                            Object[] objArr = p0Var.b;
                            long[] jArr2 = p0Var.f2182a;
                            int length2 = jArr2.length - 2;
                            iArr2 = iArr3;
                            if (length2 >= 0) {
                                int i10 = i5;
                                int i11 = 0;
                                while (true) {
                                    long j8 = jArr2[i11];
                                    j2 = j6;
                                    if ((((~j8) << c2) & j8 & j3) != j3) {
                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                        for (int i13 = 0; i13 < i12; i13++) {
                                            if ((j8 & 255) < 128) {
                                                j5 = j8;
                                                a0 a0Var = (a0) objArr[(i11 << 3) + i13];
                                                a0 a0Var2 = w.C;
                                                if (Intrinsics.e(a0Var, a0Var2)) {
                                                    List list = (List) o.e(nVar, a0Var2);
                                                    k(i9, String.valueOf(list != null ? (h) CollectionsKt.firstOrNull(list) : null));
                                                }
                                            } else {
                                                j5 = j8;
                                            }
                                            j8 = j5 >> i10;
                                        }
                                        if (i12 != i10) {
                                            break;
                                        }
                                        if (i11 != length2) {
                                            break;
                                        }
                                        i11++;
                                        j6 = j2;
                                        i10 = 8;
                                    } else if (i11 != length2) {
                                        break;
                                        break;
                                    } else {
                                        i11++;
                                        j6 = j2;
                                        i10 = 8;
                                    }
                                }
                            } else {
                                j2 = j6;
                            }
                        } else {
                            iArr2 = iArr3;
                            j2 = j6;
                            Object[] objArr2 = p0Var.b;
                            long[] jArr3 = p0Var.f2182a;
                            int length3 = jArr3.length - 2;
                            if (length3 >= 0) {
                                long[] jArr4 = jArr3;
                                int i14 = 0;
                                while (true) {
                                    long j9 = jArr4[i14];
                                    long[] jArr5 = jArr4;
                                    i2 = i7;
                                    if ((((~j9) << c2) & j9 & j3) != j3) {
                                        int i15 = 8 - ((~(i14 - length3)) >>> 31);
                                        int i16 = 0;
                                        while (i16 < i15) {
                                            if ((j9 & 255) < 128) {
                                                j4 = j9;
                                                a0 a0Var3 = (a0) objArr2[(i14 << 3) + i16];
                                                a0 a0Var4 = w.C;
                                                if (Intrinsics.e(a0Var3, a0Var4)) {
                                                    List list2 = (List) o.e(e2Var.f8035a, a0Var4);
                                                    h hVar = list2 != null ? (h) CollectionsKt.firstOrNull(list2) : null;
                                                    List list3 = (List) o.e(nVar, a0Var4);
                                                    h hVar2 = list3 != null ? (h) CollectionsKt.firstOrNull(list3) : null;
                                                    if (!Intrinsics.e(hVar, hVar2)) {
                                                        k(i9, String.valueOf(hVar2));
                                                    }
                                                }
                                            } else {
                                                j4 = j9;
                                            }
                                            i16++;
                                            j9 = j4 >> 8;
                                        }
                                        if (i15 != 8) {
                                            break;
                                        }
                                        if (i14 != length3) {
                                            break;
                                        }
                                        i14++;
                                        i7 = i2;
                                        jArr4 = jArr5;
                                    } else if (i14 != length3) {
                                        break;
                                        break;
                                    } else {
                                        i14++;
                                        i7 = i2;
                                        jArr4 = jArr5;
                                    }
                                }
                            }
                            i3 = 8;
                        }
                        i2 = i7;
                        i3 = 8;
                    } else {
                        iArr2 = iArr3;
                        j2 = j6;
                        c2 = c3;
                        j3 = j7;
                        i2 = i7;
                        i3 = i5;
                    }
                    j6 = j2 >> i3;
                    i7 = i2 + 1;
                    i5 = i3;
                    c3 = c2;
                    j7 = j3;
                    iArr3 = iArr2;
                    pVar2 = pVar;
                }
                iArr = iArr3;
                if (i6 != i5) {
                    return;
                }
            } else {
                iArr = iArr3;
            }
            if (i4 == length) {
                return;
            }
            i4++;
            pVar2 = pVar;
            iArr3 = iArr;
        }
    }

    public final void c(t tVar, Function2 function2) {
        tVar.getClass();
        List listJ = t.j(4, tVar);
        int size = listJ.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = listJ.get(i3);
            if (d().a(((t) obj).f8250f)) {
                function2.invoke(Integer.valueOf(i2), obj);
                i2++;
            }
        }
    }

    public final p d() {
        if (this.f6902g) {
            this.f6902g = false;
            this.f6904i = o.a(this.f6897a.getSemanticsOwner(), AndroidContentCaptureManager$currentSemanticsNodes$1.b);
            this.f6905j = System.currentTimeMillis();
        }
        return this.f6904i;
    }

    public final boolean e() {
        return this.f6898c != null;
    }

    public final void f() {
        f fVar = this.f6898c;
        if (fVar != null && Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.f6899d;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = (e) arrayList.get(i2);
                int i3 = c.f6896a[eVar.c().ordinal()];
                if (i3 == 1) {
                    com.google.android.gms.auth.api.signin.internal.h hVarB = eVar.b();
                    if (hVarB != null) {
                        ((androidx.compose.ui.platform.coreshims.a) fVar).d(hVarB.n0());
                    }
                } else {
                    if (i3 != 2) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    androidx.compose.ui.platform.coreshims.a aVar = (androidx.compose.ui.platform.coreshims.a) fVar;
                    AutofillId autofillIdB = aVar.b(eVar.a());
                    if (autofillIdB != null) {
                        aVar.e(autofillIdB);
                    }
                }
            }
            ((androidx.compose.ui.platform.coreshims.a) fVar).a();
            arrayList.clear();
        }
    }

    public final void g() {
        androidx.compose.ui.semantics.a aVar;
        Function0 function0;
        this.f6901f = AndroidContentCaptureManager$TranslateStatus.SHOW_ORIGINAL;
        p pVarD = d();
        Object[] objArr = pVarD.f2179c;
        long[] jArr = pVarD.f2178a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        n nVar = ((androidx.compose.ui.semantics.u) objArr[(i2 << 3) + i4]).f8251a.f8248d;
                        if (o.e(nVar, w.E) != null && (aVar = (androidx.compose.ui.semantics.a) o.e(nVar, m.n)) != null && (function0 = (Function0) aVar.b) != null) {
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void h() {
        androidx.compose.ui.semantics.a aVar;
        Function1 function1;
        this.f6901f = AndroidContentCaptureManager$TranslateStatus.SHOW_ORIGINAL;
        p pVarD = d();
        Object[] objArr = pVarD.f2179c;
        long[] jArr = pVarD.f2178a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        n nVar = ((androidx.compose.ui.semantics.u) objArr[(i2 << 3) + i4]).f8251a.f8248d;
                        if (Intrinsics.e(o.e(nVar, w.E), Boolean.TRUE) && (aVar = (androidx.compose.ui.semantics.a) o.e(nVar, m.f8240m)) != null && (function1 = (Function1) aVar.b) != null) {
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void i() {
        androidx.compose.ui.semantics.a aVar;
        Function1 function1;
        this.f6901f = AndroidContentCaptureManager$TranslateStatus.SHOW_TRANSLATED;
        p pVarD = d();
        Object[] objArr = pVarD.f2179c;
        long[] jArr = pVarD.f2178a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        n nVar = ((androidx.compose.ui.semantics.u) objArr[(i2 << 3) + i4]).f8251a.f8248d;
                        if (Intrinsics.e(o.e(nVar, w.E), Boolean.FALSE) && (aVar = (androidx.compose.ui.semantics.a) o.e(nVar, m.f8240m)) != null && (function1 = (Function1) aVar.b) != null) {
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void j(t tVar, final e2 e2Var) {
        c(tVar, new Function2<Integer, t, Unit>() { // from class: androidx.compose.ui.contentcapture.AndroidContentCaptureManager$sendContentCaptureAppearEvents$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int iIntValue = ((Number) obj).intValue();
                t tVar2 = (t) obj2;
                if (!e2Var.b.c(tVar2.f8250f)) {
                    d dVar = this;
                    dVar.l(iIntValue, tVar2);
                    dVar.f6903h.g(Unit.f87273a);
                }
                return Unit.f87273a;
            }
        });
        List listJ = t.j(4, tVar);
        int size = listJ.size();
        for (int i2 = 0; i2 < size; i2++) {
            t tVar2 = (t) listJ.get(i2);
            p pVarD = d();
            int i3 = tVar2.f8250f;
            if (pVarD.a(i3)) {
                b0 b0Var = this.f6906k;
                if (b0Var.a(i3)) {
                    Object objB = b0Var.b(i3);
                    if (objB == null) {
                        throw androidx.camera.camera2.internal.l.A("node not present in pruned tree before this change");
                    }
                    j(tVar2, (e2) objB);
                } else {
                    continue;
                }
            }
        }
    }

    public final void k(int i2, String str) {
        f fVar;
        if (Build.VERSION.SDK_INT >= 29 && (fVar = this.f6898c) != null) {
            androidx.compose.ui.platform.coreshims.a aVar = (androidx.compose.ui.platform.coreshims.a) fVar;
            AutofillId autofillIdB = aVar.b(i2);
            if (autofillIdB == null) {
                throw androidx.camera.camera2.internal.l.A("Invalid content capture ID");
            }
            aVar.f(autofillIdB, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:77:0x015f  */
    public final void l(int i2, t tVar) {
        androidx.compose.ui.semantics.a aVar;
        Function1 function1;
        androidx.compose.ui.autofill.t tVarR;
        AutofillId autofillIdJ;
        androidx.compose.ui.geometry.c cVarA;
        com.google.android.gms.auth.api.signin.internal.h hVar;
        String strH0;
        Function1 function2;
        if (e()) {
            n nVar = tVar.f8248d;
            Boolean bool = (Boolean) o.e(nVar, w.E);
            if (this.f6901f == AndroidContentCaptureManager$TranslateStatus.SHOW_ORIGINAL && Intrinsics.e(bool, Boolean.TRUE)) {
                androidx.compose.ui.semantics.a aVar2 = (androidx.compose.ui.semantics.a) o.e(nVar, m.f8240m);
                if (aVar2 != null && (function2 = (Function1) aVar2.b) != null) {
                }
            } else if (this.f6901f == AndroidContentCaptureManager$TranslateStatus.SHOW_TRANSLATED && Intrinsics.e(bool, Boolean.FALSE) && (aVar = (androidx.compose.ui.semantics.a) o.e(nVar, m.f8240m)) != null && (function1 = (Function1) aVar.b) != null) {
            }
            int i3 = tVar.f8250f;
            f fVar = this.f6898c;
            if (fVar == null || Build.VERSION.SDK_INT < 29 || (tVarR = com.facebook.appevents.internal.e.r(this.f6897a)) == null) {
                hVar = null;
            } else {
                t tVarL = tVar.l();
                int i4 = tVar.f8250f;
                if (tVarL != null) {
                    autofillIdJ = ((androidx.compose.ui.platform.coreshims.a) fVar).b(tVarL.f8250f);
                    if (autofillIdJ == null) {
                        hVar = null;
                    }
                } else {
                    autofillIdJ = tVarR.j();
                }
                com.google.android.gms.auth.api.signin.internal.h hVarC = ((androidx.compose.ui.platform.coreshims.a) fVar).c(autofillIdJ, i4);
                if (hVarC == null) {
                    hVar = null;
                } else {
                    n nVar2 = tVar.f8248d;
                    if (nVar2.f8241a.c(w.L)) {
                        hVar = null;
                    } else {
                        Bundle bundleL = hVarC.L();
                        if (bundleL != null) {
                            bundleL.putLong("android.view.contentcapture.EventTimestamp", this.f6905j);
                            bundleL.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i2);
                        }
                        String str = (String) o.e(nVar2, w.A);
                        if (str != null) {
                            hVarC.i0(i4, str);
                        }
                        if (((Boolean) o.e(nVar2, w.n)) != null) {
                            hVarC.f0("android.widget.ViewGroup");
                        }
                        List list = (List) o.e(nVar2, w.C);
                        if (list != null) {
                            hVarC.f0("android.widget.TextView");
                            hVarC.j0(androidx.compose.ui.util.a.b(list, "\n", null, 62));
                        }
                        h hVar2 = (h) o.e(nVar2, w.G);
                        if (hVar2 != null) {
                            hVarC.f0("android.widget.EditText");
                            hVarC.j0(hVar2);
                        }
                        List list2 = (List) o.e(nVar2, w.f8255a);
                        if (list2 != null) {
                            hVarC.g0(androidx.compose.ui.util.a.b(list2, "\n", null, 62));
                        }
                        k kVar = (k) o.e(nVar2, w.z);
                        if (kVar != null && (strH0 = com.facebook.appevents.c.H0(kVar.f8227a)) != null) {
                            hVarC.f0(strH0);
                        }
                        x0 x0VarZ = com.facebook.appevents.c.z(nVar2);
                        if (x0VarZ != null) {
                            w0 w0Var = x0VarZ.f8700a;
                            b1 b1Var = w0Var.b;
                            androidx.compose.ui.unit.d dVar = w0Var.f8689g;
                            hVarC.l0(dVar.s0() * dVar.l0() * androidx.compose.ui.unit.o.c(b1Var.f8379a.b));
                        }
                        g1 g1VarD = tVar.d();
                        if (g1VarD == null) {
                            cVarA = androidx.compose.ui.geometry.c.f6992e;
                        } else {
                            g1 g1Var = g1VarD.h1().n ? g1VarD : null;
                            if (g1Var != null) {
                                cVarA = tVar.a(g1Var);
                            } else {
                                cVarA = androidx.compose.ui.geometry.c.f6992e;
                            }
                        }
                        float f2 = cVarA.f6993a;
                        float f3 = cVarA.b;
                        hVarC.h0((int) f2, (int) f3, (int) (cVarA.f6994c - f2), (int) (cVarA.f6995d - f3));
                        hVar = hVarC;
                    }
                }
            }
            if (hVar != null) {
                this.f6899d.add(new e(i3, this.f6905j, ContentCaptureEventType.VIEW_APPEAR, hVar));
            }
            c(tVar, new Function2<Integer, t, Unit>() { // from class: androidx.compose.ui.contentcapture.AndroidContentCaptureManager$updateBuffersOnAppeared$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    this.b.l(((Number) obj).intValue(), (t) obj2);
                    return Unit.f87273a;
                }
            });
        }
    }

    public final void m(t tVar) {
        if (e()) {
            this.f6899d.add(new e(tVar.f8250f, this.f6905j, ContentCaptureEventType.VIEW_DISAPPEAR, null));
            List listJ = t.j(4, tVar);
            int size = listJ.size();
            for (int i2 = 0; i2 < size; i2++) {
                m((t) listJ.get(i2));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005b A[LOOP:0: B:5:0x0017->B:15:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[EDGE_INSN: B:19:0x005e->B:16:0x005e BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005b], SYNTHETIC] */
    public final void n() {
        b0 b0Var = this.f6906k;
        b0Var.c();
        p pVarD = d();
        int[] iArr = pVarD.b;
        Object[] objArr = pVarD.f2179c;
        long[] jArr = pVarD.f2178a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            int i5 = (i2 << 3) + i4;
                            b0Var.i(iArr[i5], new e2(((androidx.compose.ui.semantics.u) objArr[i5]).f8251a, d()));
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    } else if (i2 != length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.f6907l = new e2(this.f6897a.getSemanticsOwner().a(), d());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        this.f6898c = (f) this.b.invoke();
        l(-1, this.f6897a.getSemanticsOwner().a());
        f();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        m(this.f6897a.getSemanticsOwner().a());
        f();
        this.f6898c = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.f6897a.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.n);
        this.f6898c = null;
    }
}
