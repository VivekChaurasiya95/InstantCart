package androidx.activity.compose;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.view.SurfaceView;
import android.view.View;
import androidx.activity.i0;
import androidx.collection.p0;
import androidx.collection.q0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.a0;
import androidx.compose.foundation.gestures.b0;
import androidx.compose.foundation.gestures.i1;
import androidx.compose.foundation.gestures.j1;
import androidx.compose.foundation.gestures.r1;
import androidx.compose.foundation.layout.x1;
import androidx.compose.foundation.layout.y2;
import androidx.compose.foundation.lazy.grid.x;
import androidx.compose.foundation.lazy.layout.l1;
import androidx.compose.foundation.lazy.layout.m1;
import androidx.compose.foundation.text.k1;
import androidx.compose.foundation.text.o1;
import androidx.compose.foundation.text.o2;
import androidx.compose.foundation.text.p2;
import androidx.compose.foundation.text.t0;
import androidx.compose.foundation.u0;
import androidx.compose.runtime.Recomposer$State;
import androidx.compose.runtime.d2;
import androidx.compose.runtime.f1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w2;
import androidx.compose.ui.graphics.o0;
import androidx.compose.ui.graphics.w;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.text.r0;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.text.v;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.x0;
import androidx.compose.ui.text.y0;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.navigation3.ViewModelStoreNavEntryDecorator;
import androidx.navigation.c0;
import androidx.navigation.g0;
import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.MatchResult;
import kotlinx.coroutines.t;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f138a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f139c;

    public /* synthetic */ i(p2 p2Var, androidx.compose.ui.text.f fVar, k1 k1Var) {
        this.f138a = 20;
        this.b = fVar;
        this.f139c = k1Var;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x027d  */
    /* JADX WARN: Code duplicated, block: B:237:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x013a A[LOOP:1: B:52:0x0105->B:62:0x013a, LOOP_END] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        x0 x0Var;
        androidx.compose.ui.graphics.l lVarI;
        w0 w0Var;
        y0 y0VarB;
        y0 y0VarB2;
        y0 y0VarB3;
        int i2 = this.f138a;
        int i3 = 8;
        float fMin = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Throwable th = null;
        s0VarD = null;
        s0 s0VarD = null;
        boolean z = false;
        switch (i2) {
            case 0:
                androidx.activity.compose.internal.c cVar = (androidx.activity.compose.internal.c) this.b;
                n nVar = (n) this.f139c;
                androidx.navigationevent.c cVar2 = cVar.f142a;
                if (cVar2 != null) {
                    androidx.navigationevent.c.a(cVar2, nVar.b);
                } else {
                    i0 i0Var = cVar.b;
                    if (i0Var == null) {
                        defpackage.e.f("Unreachable");
                        return null;
                    }
                    i0Var.a(nVar.f151a);
                }
                return new l(z ? 1 : 0, cVar, nVar);
            case 1:
                ((androidx.compose.foundation.interaction.l) this.b).b((androidx.compose.foundation.interaction.m) this.f139c);
                return Unit.f87273a;
            case 2:
                Function1 function1 = (Function1) this.b;
                androidx.compose.foundation.h hVar = (androidx.compose.foundation.h) this.f139c;
                SurfaceView surfaceView = new SurfaceView((Context) obj);
                function1.invoke(hVar);
                surfaceView.getHolder().addCallback(hVar);
                return surfaceView;
            case 3:
                o0 o0Var = (o0) this.b;
                w wVar = (w) this.f139c;
                h0 h0Var = (h0) obj;
                h0Var.a();
                androidx.compose.ui.graphics.drawscope.d.i0(h0Var, o0Var.f7199c, wVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                return Unit.f87273a;
            case 4:
                androidx.compose.ui.input.indirect.b bVar = (androidx.compose.ui.input.indirect.b) this.b;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f139c;
                z = ref$BooleanRef.f87424a || ((u0) obj).f0(bVar);
                ref$BooleanRef.f87424a = z;
                return Boolean.valueOf(!z);
            case 5:
                androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) this.b;
                Ref$BooleanRef ref$BooleanRef2 = (Ref$BooleanRef) this.f139c;
                boolean z2 = ref$BooleanRef2.f87424a || ((u0) obj).F(qVar);
                ref$BooleanRef2.f87424a = z2;
                return Boolean.valueOf(!z2);
            case 6:
                ((androidx.compose.foundation.interaction.l) this.b).b((androidx.compose.foundation.interaction.k) this.f139c);
                return Unit.f87273a;
            case 7:
                ((androidx.compose.runtime.collection.c) ((androidx.appcompat.app.w) this.b).f330a).j((androidx.compose.foundation.gestures.f) this.f139c);
                return Unit.f87273a;
            case 8:
                androidx.compose.material.o oVar = (androidx.compose.material.o) this.b;
                b0 b0Var = (b0) this.f139c;
                long j2 = ((androidx.compose.foundation.gestures.r) obj).f3417a;
                long jH = b0Var.O ? androidx.compose.ui.geometry.b.h(j2, -1.0f) : androidx.compose.ui.geometry.b.h(j2, 1.0f);
                Orientation orientation = b0Var.K;
                kotlin.jvm.functions.c cVar3 = a0.f3338a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (orientation == Orientation.Vertical ? jH & 4294967295L : jH >> 32));
                androidx.compose.material.q qVar2 = oVar.f5792a;
                androidx.compose.material.n nVar2 = qVar2.n;
                float fE = qVar2.e(fIntBitsToFloat);
                androidx.compose.material.q qVar3 = nVar2.f5767a;
                qVar3.f5864j.j(fE);
                qVar3.f5865k.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return Unit.f87273a;
            case 9:
                i1 i1Var = (i1) this.b;
                j1 j1Var = (j1) this.f139c;
                androidx.compose.foundation.gestures.r rVar = (androidx.compose.foundation.gestures.r) obj;
                float f2 = rVar.b ? -1.0f : 1.0f;
                long j3 = rVar.f3417a;
                i1Var.a(1, androidx.compose.ui.geometry.b.h(j1Var.f3376d == Orientation.Horizontal ? androidx.compose.ui.geometry.b.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j3, 1) : androidx.compose.ui.geometry.b.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j3, 2), f2));
                return Unit.f87273a;
            case 10:
                r1 r1Var = (r1) this.b;
                Function1 function2 = (Function1) this.f139c;
                ((Long) obj).getClass();
                float f3 = r1Var.f3425e;
                r1Var.f3425e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                function2.invoke(Float.valueOf(f3));
                return Unit.f87273a;
            case 11:
                x1 x1Var = (x1) this.b;
                t1 t1Var = (t1) this.f139c;
                s1 s1Var = (s1) obj;
                long j4 = ((androidx.compose.ui.unit.k) x1Var.o.invoke(s1Var)).f8732a;
                if (x1Var.p) {
                    s1.m(s1Var, t1Var, (int) (j4 >> 32), (int) (j4 & 4294967295L));
                } else {
                    s1.y(s1Var, t1Var, (int) (j4 >> 32), (int) (j4 & 4294967295L), null, 12);
                }
                return Unit.f87273a;
            case 12:
                y2 y2Var = (y2) this.b;
                View view = (View) this.f139c;
                y2Var.a(view);
                return new l(5, y2Var, view);
            case 13:
                x xVar = (x) this.b;
                androidx.compose.foundation.lazy.grid.l lVar = (androidx.compose.foundation.lazy.grid.l) this.f139c;
                androidx.compose.foundation.lazy.grid.w wVarB = xVar.b(((Integer) obj).intValue());
                int i4 = wVarB.f3871a;
                List list = wVarB.b;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size; i6++) {
                    int i7 = (int) ((androidx.compose.foundation.lazy.grid.b) list.get(i6)).f3789a;
                    arrayList.add(new Pair(Integer.valueOf(i4), new androidx.compose.ui.unit.b(lVar.a(i5, i7))));
                    i4++;
                    i5 += i7;
                }
                return arrayList;
            case 14:
                androidx.compose.foundation.lazy.grid.l lVar2 = (androidx.compose.foundation.lazy.grid.l) this.b;
                androidx.compose.foundation.lazy.grid.k kVar = (androidx.compose.foundation.lazy.grid.k) this.f139c;
                int iIntValue = ((Integer) obj).intValue();
                x xVar2 = (x) lVar2.f3829f;
                int i8 = xVar2.f3879i;
                int iE = xVar2.e(iIntValue);
                return kVar.J(iIntValue, 0, iE, kVar.f3819e, lVar2.a(0, iE));
            case 15:
                androidx.compose.foundation.lazy.layout.c cVar4 = (androidx.compose.foundation.lazy.layout.c) this.b;
                androidx.compose.foundation.lazy.layout.d dVar = (androidx.compose.foundation.lazy.layout.d) this.f139c;
                androidx.compose.ui.spatial.d dVar2 = cVar4.o;
                if (dVar2 != null) {
                    dVar2.b();
                }
                cVar4.o = null;
                t tVar = dVar.f3954c;
                if (tVar != null) {
                    tVar.W(Unit.f87273a);
                }
                dVar.f3954c = null;
                return Unit.f87273a;
            case 16:
                m1 m1Var = (m1) this.b;
                Object obj2 = this.f139c;
                m1Var.f4031c.i(obj2);
                return new l1(m1Var, obj2);
            case 17:
                return new m1((androidx.compose.runtime.saveable.f) this.b, (Map) obj, (androidx.compose.runtime.saveable.c) this.f139c);
            case 18:
                s1 s1Var2 = (s1) obj;
                ArrayList arrayListL = t0.l((List) this.b, (Function0) ((androidx.compose.foundation.text.l1) this.f139c).b);
                if (arrayListL != null) {
                    int size2 = arrayListL.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        Pair pair = (Pair) arrayListL.get(i9);
                        t1 t1Var2 = (t1) pair.f87263a;
                        Function0 function0 = (Function0) pair.b;
                        s1.i(s1Var2, t1Var2, function0 != null ? ((androidx.compose.ui.unit.k) function0.invoke()).f8732a : 0L);
                    }
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                p2 p2Var = (p2) this.b;
                androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) this.f139c;
                androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                androidx.compose.ui.text.h hVar2 = p2Var.b;
                h1 h1Var = p2Var.f5016a;
                x0 x0Var2 = (x0) ((w2) h1Var).getValue();
                if (Intrinsics.e(hVar2, (x0Var2 == null || (w0Var = x0Var2.f8700a) == null) ? null : w0Var.f8684a) && (x0Var = (x0) ((w2) h1Var).getValue()) != null) {
                    androidx.compose.ui.text.x xVar3 = x0Var.b;
                    androidx.compose.ui.text.f fVarC = p2.c(fVar, x0Var);
                    if (fVarC == null) {
                        lVarI = null;
                    } else {
                        int i10 = fVarC.f8401c;
                        int i11 = fVarC.b;
                        lVarI = x0Var.i(i11, i10);
                        androidx.compose.ui.geometry.c cVarB = x0Var.b(i11);
                        int i12 = i10 - 1;
                        androidx.compose.ui.geometry.c cVarB2 = x0Var.b(i12);
                        if (xVar3.d(i11) == xVar3.d(i12)) {
                            fMin = Math.min(cVarB2.f6993a, cVarB.f6993a);
                        }
                        lVarI.n(((((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(cVarB.b)) & 4294967295L)) ^ (-9223372034707292160L));
                    }
                } else {
                    lVarI = null;
                }
                o2 o2Var = lVarI != null ? new o2(lVarI) : null;
                if (o2Var != null) {
                    w0Var2.y(o2Var);
                    w0Var2.d(true);
                }
                return Unit.f87273a;
            case 20:
                androidx.compose.ui.text.f fVar2 = (androidx.compose.ui.text.f) this.b;
                g1 g1Var = ((k1) this.f139c).b;
                o1 o1Var = (o1) obj;
                v vVar = (v) fVar2.f8400a;
                y0 y0VarB4 = vVar.b();
                s0 s0Var = y0VarB4 != null ? y0VarB4.f8706a : null;
                s0 s0VarD2 = ((((s2) g1Var).i() & 1) == 0 || (y0VarB3 = vVar.b()) == null) ? null : y0VarB3.b;
                if (s0Var != null) {
                    s0VarD2 = s0Var.d(s0VarD2);
                }
                s0 s0VarD3 = ((((s2) g1Var).i() & 2) == 0 || (y0VarB2 = vVar.b()) == null) ? null : y0VarB2.f8707c;
                if (s0VarD2 != null) {
                    s0VarD3 = s0VarD2.d(s0VarD3);
                }
                int i13 = 4;
                if ((((s2) g1Var).i() & 4) != 0 && (y0VarB = vVar.b()) != null) {
                    s0VarD = y0VarB.f8708d;
                }
                if (s0VarD3 != null) {
                    s0VarD = s0VarD3.d(s0VarD);
                }
                Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
                androidx.compose.ui.text.h hVar3 = o1Var.f5002a;
                androidx.compose.foundation.i iVar = new androidx.compose.foundation.i(i13, ref$BooleanRef3, fVar2, s0VarD);
                hVar3.getClass();
                androidx.compose.ui.text.d dVar3 = new androidx.compose.ui.text.d(hVar3);
                dVar3.d(iVar);
                o1Var.b = dVar3.j();
                return Unit.f87273a;
            case 21:
                List list2 = (List) this.b;
                List list3 = (List) this.f139c;
                s1 s1Var3 = (s1) obj;
                if (list2 != null) {
                    int size3 = list2.size();
                    for (int i14 = 0; i14 < size3; i14++) {
                        Pair pair2 = (Pair) list2.get(i14);
                        s1.i(s1Var3, (t1) pair2.f87263a, ((androidx.compose.ui.unit.k) pair2.b).f8732a);
                    }
                }
                if (list3 != null) {
                    int size4 = list3.size();
                    for (int i15 = 0; i15 < size4; i15++) {
                        Pair pair3 = (Pair) list3.get(i15);
                        t1 t1Var3 = (t1) pair3.f87263a;
                        Function0 function3 = (Function0) pair3.b;
                        s1.i(s1Var3, t1Var3, function3 != null ? ((androidx.compose.ui.unit.k) function3.invoke()).f8732a : 0L);
                    }
                }
                return Unit.f87273a;
            case 22:
                Ref$IntRef ref$IntRef = (Ref$IntRef) this.b;
                Ref$IntRef ref$IntRef2 = (Ref$IntRef) this.f139c;
                MatchResult matchResult = (MatchResult) obj;
                if (ref$IntRef.f87427a == -1) {
                    ref$IntRef.f87427a = matchResult.b().f87487a;
                }
                ref$IntRef2.f87427a = matchResult.b().b + 1;
                return "";
            case 23:
                ((f1) this.b).f(obj, (kotlinx.coroutines.channels.p) this.f139c);
                return Unit.f87273a;
            case 24:
                Set set = (Set) this.b;
                f1 f1Var = (f1) this.f139c;
                if (set.contains(obj)) {
                    p0 p0Var = f1Var.b;
                    q0 q0Var = f1Var.f6522d;
                    Object objG = p0Var.g(obj);
                    if (objG != null) {
                        if (objG instanceof q0) {
                            q0 q0Var2 = (q0) objG;
                            Object[] objArr = q0Var2.b;
                            long[] jArr = q0Var2.f2188a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i16 = 0;
                                while (true) {
                                    long j5 = jArr[i16];
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i17 = 8 - ((~(i16 - length)) >>> 31);
                                        for (int i18 = 0; i18 < i17; i18++) {
                                            if ((255 & j5) < 128) {
                                                q0Var.a((kotlinx.coroutines.channels.p) objArr[(i16 << 3) + i18]);
                                            }
                                            j5 >>= 8;
                                        }
                                        if (i17 == 8) {
                                            if (i16 != length) {
                                                i16++;
                                            }
                                        }
                                    } else if (i16 != length) {
                                        i16++;
                                    }
                                }
                            }
                        } else {
                            q0Var.a((kotlinx.coroutines.channels.p) objG);
                        }
                    }
                }
                return Unit.f87273a;
            case 25:
                d2 d2Var = (d2) this.b;
                Throwable th2 = (Throwable) this.f139c;
                Throwable th3 = (Throwable) obj;
                synchronized (d2Var.f6430c) {
                    if (th2 != null) {
                        if (th3 != null) {
                            try {
                                Throwable th4 = th3 instanceof CancellationException ? null : th3;
                                if (th4 != null) {
                                    kotlin.e.a(th2, th4);
                                }
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                        th = th2;
                    }
                    d2Var.f6432e = th;
                    d2Var.u.k(Recomposer$State.ShutDown);
                }
                return Unit.f87273a;
            case 26:
                androidx.navigation3.runtime.serialization.a aVar = (androidx.navigation3.runtime.serialization.a) this.b;
                androidx.savedstate.serialization.d dVar4 = (androidx.savedstate.serialization.d) this.f139c;
                Bundle bundle = (Bundle) obj;
                bundle.getClass();
                dVar4.getClass();
                return new androidx.savedstate.serialization.f(bundle, dVar4).D(aVar);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Parcel parcel = (Parcel) this.b;
                ClassLoader classLoader = (ClassLoader) this.f139c;
                ((Integer) obj).intValue();
                return parcel.readValue(classLoader);
            case 28:
                return ViewModelStoreNavEntryDecorator._init_$lambda$0((Function0) this.b, (ViewModelStore) this.f139c, obj);
            default:
                androidx.navigation.a0 a0Var = (androidx.navigation.a0) this.b;
                androidx.navigation.internal.h hVar4 = ((androidx.navigation.q) this.f139c).b;
                androidx.navigation.i0 i0Var2 = (androidx.navigation.i0) obj;
                i0Var2.getClass();
                g0 g0Var = i0Var2.f10995a;
                g0Var.f10981f = 0;
                g0Var.f10982g = 0;
                if (a0Var instanceof c0) {
                    int i19 = androidx.navigation.a0.f10942f;
                    for (androidx.navigation.a0 a0Var2 : kotlin.sequences.q.c(new r0(i3), a0Var)) {
                        androidx.navigation.a0 a0VarG = hVar4.g();
                        if (Intrinsics.e(a0Var2, a0VarG != null ? a0VarG.f10944c : null)) {
                        }
                    }
                    int i20 = c0.f10949h;
                    i0Var2.f10997d = com.facebook.appevents.cloudbridge.c.n(hVar4.h()).b.f11041e;
                    i0Var2.f10998e = true;
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ i(int i2, Object obj, Object obj2) {
        this.f138a = i2;
        this.b = obj;
        this.f139c = obj2;
    }
}
