package androidx.compose.foundation.pager;

import androidx.compose.animation.core.w1;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.f1;
import androidx.compose.foundation.lazy.layout.a1;
import androidx.compose.foundation.lazy.layout.c1;
import androidx.compose.foundation.lazy.layout.z0;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.q2;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f0 implements f1 {
    public final z0 A;
    public final h1 B;
    public final h1 C;
    public final h1 D;
    public final h1 E;
    public final h1 F;
    public final h1 G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4368a;
    public z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f4369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.view.c f4370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4376j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.foundation.gestures.l f4377k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4378l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h1 f4379m;
    public androidx.compose.ui.unit.d n;
    public int o;
    public final androidx.compose.foundation.interaction.l p;
    public final g1 q;
    public final g1 r;
    public final androidx.compose.runtime.a0 s;
    public final androidx.compose.runtime.a0 t;
    public final c1 u;
    public final o v;
    public final f.b w;
    public final androidx.compose.foundation.lazy.layout.d x;
    public final h1 y;
    public final e0 z;

    public f0(float f2, int i2) {
        double d2 = f2;
        if (-0.5d > d2 || d2 > 0.5d) {
            androidx.compose.foundation.internal.a.a("currentPageOffsetFraction " + f2 + " is not within the range -0.5 to 0.5");
        }
        this.f4369c = androidx.compose.runtime.t.p(new androidx.compose.ui.geometry.b(0L));
        this.f4370d = new androidx.camera.view.c(i2, f2, this);
        this.f4371e = i2;
        this.f4373g = Long.MAX_VALUE;
        final int i3 = 0;
        this.f4377k = new androidx.compose.foundation.gestures.l(new Function1(this) { // from class: androidx.compose.foundation.pager.c0
            public final /* synthetic */ f0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Long] */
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
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                z zVar;
                int i4 = i3;
                z zVar2 = null;
                f0 f0Var = this.b;
                switch (i4) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jL = in.swiggy.android.widgetlist.menufooter.di.a.l(f0Var);
                        float f3 = f0Var.f4375i + fFloatValue;
                        long jC = kotlin.math.c.c(f3);
                        f0Var.f4375i = f3 - jC;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j2 = jL + jC;
                            long jF = kotlin.ranges.r.f(j2, f0Var.f4374h, f0Var.f4373g);
                            ?? r0 = j2 != jF;
                            long j3 = jF - jL;
                            float f4 = j3;
                            f0Var.f4376j = f4;
                            long jAbs = Math.abs(j3);
                            float fP = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            if (jAbs != 0) {
                                ((w2) f0Var.F).setValue(Boolean.valueOf(f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                                ((w2) f0Var.G).setValue(Boolean.valueOf(f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                            }
                            int i5 = (int) j3;
                            int i6 = -i5;
                            z zVarD = ((z) ((w2) f0Var.f4379m).getValue()).d(i6);
                            if (zVarD == null || (zVar = f0Var.b) == null) {
                                zVar2 = zVarD;
                            } else {
                                z zVarD2 = zVar.d(i6);
                                if (zVarD2 != null) {
                                    f0Var.b = zVarD2;
                                    zVar2 = zVarD;
                                }
                            }
                            if (zVar2 != null) {
                                f0Var.h(zVar2, f0Var.f4368a, true);
                                androidx.compose.foundation.lazy.layout.r.j(f0Var.B);
                            } else {
                                androidx.camera.view.c cVar = f0Var.f4370d;
                                f0 f0Var2 = (f0) cVar.b;
                                q2 q2Var = (q2) cVar.f1978d;
                                if (f0Var2.p() != 0) {
                                    fP = i5 / f0Var2.p();
                                }
                                q2Var.j(q2Var.i() + fP);
                                androidx.compose.ui.node.f0 f0Var3 = (androidx.compose.ui.node.f0) ((w2) f0Var.y).getValue();
                                if (f0Var3 != null) {
                                    f0Var3.k();
                                }
                            }
                            if (r0 != false) {
                                ValueOf = Long.valueOf(j3);
                            }
                            fFloatValue = ValueOf.floatValue();
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        a1 a1Var = (a1) obj;
                        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
                        Function1 function1E = fVarD != null ? fVarD.e() : null;
                        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
                        try {
                            a1Var.a(f0Var.f4371e);
                            return Unit.f87273a;
                        } finally {
                            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                        }
                }
            }
        });
        final int i4 = 1;
        this.f4378l = true;
        this.f4379m = androidx.compose.runtime.t.o(k0.b, w0.f6820c);
        this.n = k0.f4397a;
        this.p = new androidx.compose.foundation.interaction.l();
        this.q = androidx.compose.runtime.j.p(-1);
        this.r = androidx.compose.runtime.j.p(i2);
        w0 w0Var = w0.f6823f;
        this.s = androidx.compose.runtime.t.g(w0Var, new d(this, 2));
        this.t = androidx.compose.runtime.t.g(w0Var, new d(this, 3));
        c1 c1Var = new c1(new Function1(this) { // from class: androidx.compose.foundation.pager.c0
            public final /* synthetic */ f0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Long] */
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
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                z zVar;
                int i5 = i4;
                z zVar2 = null;
                f0 f0Var = this.b;
                switch (i5) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jL = in.swiggy.android.widgetlist.menufooter.di.a.l(f0Var);
                        float f3 = f0Var.f4375i + fFloatValue;
                        long jC = kotlin.math.c.c(f3);
                        f0Var.f4375i = f3 - jC;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j2 = jL + jC;
                            long jF = kotlin.ranges.r.f(j2, f0Var.f4374h, f0Var.f4373g);
                            ?? r0 = j2 != jF;
                            long j3 = jF - jL;
                            float f4 = j3;
                            f0Var.f4376j = f4;
                            long jAbs = Math.abs(j3);
                            float fP = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            if (jAbs != 0) {
                                ((w2) f0Var.F).setValue(Boolean.valueOf(f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                                ((w2) f0Var.G).setValue(Boolean.valueOf(f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                            }
                            int i6 = (int) j3;
                            int i7 = -i6;
                            z zVarD = ((z) ((w2) f0Var.f4379m).getValue()).d(i7);
                            if (zVarD == null || (zVar = f0Var.b) == null) {
                                zVar2 = zVarD;
                            } else {
                                z zVarD2 = zVar.d(i7);
                                if (zVarD2 != null) {
                                    f0Var.b = zVarD2;
                                    zVar2 = zVarD;
                                }
                            }
                            if (zVar2 != null) {
                                f0Var.h(zVar2, f0Var.f4368a, true);
                                androidx.compose.foundation.lazy.layout.r.j(f0Var.B);
                            } else {
                                androidx.camera.view.c cVar = f0Var.f4370d;
                                f0 f0Var2 = (f0) cVar.b;
                                q2 q2Var = (q2) cVar.f1978d;
                                if (f0Var2.p() != 0) {
                                    fP = i6 / f0Var2.p();
                                }
                                q2Var.j(q2Var.i() + fP);
                                androidx.compose.ui.node.f0 f0Var3 = (androidx.compose.ui.node.f0) ((w2) f0Var.y).getValue();
                                if (f0Var3 != null) {
                                    f0Var3.k();
                                }
                            }
                            if (r0 != false) {
                                ValueOf = Long.valueOf(j3);
                            }
                            fFloatValue = ValueOf.floatValue();
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        a1 a1Var = (a1) obj;
                        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
                        Function1 function1E = fVarD != null ? fVarD.e() : null;
                        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
                        try {
                            a1Var.a(f0Var.f4371e);
                            return Unit.f87273a;
                        } finally {
                            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                        }
                }
            }
        });
        this.u = c1Var;
        this.v = new o(new d0(this), c1Var, new d(this, 4));
        this.w = new f.b(13);
        this.x = new androidx.compose.foundation.lazy.layout.d();
        this.y = androidx.compose.runtime.t.p(null);
        this.z = new e0(this);
        androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15);
        this.A = new z0();
        this.B = androidx.compose.foundation.lazy.layout.r.f();
        this.C = androidx.compose.foundation.lazy.layout.r.f();
        Boolean bool = Boolean.FALSE;
        this.D = androidx.compose.runtime.t.p(bool);
        this.E = androidx.compose.runtime.t.p(bool);
        this.F = androidx.compose.runtime.t.p(bool);
        this.G = androidx.compose.runtime.t.p(bool);
    }

    public static /* synthetic */ Object g(f0 f0Var, int i2, w1 w1Var, SuspendLambda suspendLambda, int i3) {
        androidx.compose.animation.core.i iVarH = w1Var;
        if ((i3 & 4) != 0) {
            iVarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
        }
        return f0Var.f(i2, iVarH, suspendLambda);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r9.c(r7, r8, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object t(f0 f0Var, MutatePriority mutatePriority, Function2 function2, kotlin.coroutines.d dVar) {
        PagerState$scroll$1 pagerState$scroll$1;
        Function2 function3;
        if (dVar instanceof PagerState$scroll$1) {
            pagerState$scroll$1 = (PagerState$scroll$1) dVar;
            int i2 = pagerState$scroll$1.f4344f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pagerState$scroll$1.f4344f = i2 - Integer.MIN_VALUE;
            } else {
                pagerState$scroll$1 = new PagerState$scroll$1(f0Var, dVar);
            }
        } else {
            pagerState$scroll$1 = new PagerState$scroll$1(f0Var, dVar);
        }
        Object obj = pagerState$scroll$1.f4342d;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = pagerState$scroll$1.f4344f;
        if (i3 == 0) {
            kotlin.l.b(obj);
            pagerState$scroll$1.f4340a = f0Var;
            pagerState$scroll$1.b = mutatePriority;
            pagerState$scroll$1.f4341c = (SuspendLambda) function2;
            pagerState$scroll$1.f4344f = 1;
            function3 = function2;
            if (f0Var.i(pagerState$scroll$1) != obj2) {
            }
            return obj2;
        }
        if (i3 == 1) {
            Function2 function4 = (Function2) pagerState$scroll$1.f4341c;
            mutatePriority = pagerState$scroll$1.b;
            f0Var = pagerState$scroll$1.f4340a;
            kotlin.l.b(obj);
            function3 = function4;
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f0Var = pagerState$scroll$1.f4340a;
            kotlin.l.b(obj);
        }
        ((s2) f0Var.q).j(-1);
        return Unit.f87273a;
        if (!f0Var.f4377k.a()) {
            ((s2) f0Var.r).j(f0Var.f4370d.d());
        }
        androidx.compose.foundation.gestures.l lVar = f0Var.f4377k;
        pagerState$scroll$1.f4340a = f0Var;
        pagerState$scroll$1.b = null;
        pagerState$scroll$1.f4341c = null;
        pagerState$scroll$1.f4344f = 2;
    }

    public static Object u(f0 f0Var, int i2, SuspendLambda suspendLambda) {
        f0Var.getClass();
        Object objC = f0Var.c(MutatePriority.Default, new PagerState$scrollToPage$2(f0Var, i2, null), suspendLambda);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean a() {
        return this.f4377k.a();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean b() {
        return ((Boolean) ((w2) this.E).getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final Object c(MutatePriority mutatePriority, Function2 function2, kotlin.coroutines.d dVar) {
        return t(this, mutatePriority, function2, dVar);
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean d() {
        return ((Boolean) ((w2) this.D).getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final float e(float f2) {
        return this.f4377k.e(f2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        if (c(androidx.compose.foundation.MutatePriority.Default, r6, r0) == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(int i2, androidx.compose.animation.core.i iVar, ContinuationImpl continuationImpl) {
        PagerState$animateScrollToPage$1 pagerState$animateScrollToPage$1;
        if (continuationImpl instanceof PagerState$animateScrollToPage$1) {
            pagerState$animateScrollToPage$1 = (PagerState$animateScrollToPage$1) continuationImpl;
            int i3 = pagerState$animateScrollToPage$1.f4333e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pagerState$animateScrollToPage$1.f4333e = i3 - Integer.MIN_VALUE;
            } else {
                pagerState$animateScrollToPage$1 = new PagerState$animateScrollToPage$1(this, continuationImpl);
            }
        } else {
            pagerState$animateScrollToPage$1 = new PagerState$animateScrollToPage$1(this, continuationImpl);
        }
        Object obj = pagerState$animateScrollToPage$1.f4331c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = pagerState$animateScrollToPage$1.f4333e;
        if (i4 != 0) {
            if (i4 == 1) {
                i2 = pagerState$animateScrollToPage$1.f4330a;
                iVar = pagerState$animateScrollToPage$1.b;
                kotlin.l.b(obj);
            } else {
                if (i4 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if ((i2 == this.f4370d.d() && k() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) || n() == 0) {
            return Unit.f87273a;
        }
        pagerState$animateScrollToPage$1.b = iVar;
        pagerState$animateScrollToPage$1.f4330a = i2;
        pagerState$animateScrollToPage$1.f4333e = 1;
        if (i(pagerState$animateScrollToPage$1) != obj2) {
        }
        return obj2;
        Function2 pagerState$animateScrollToPage$3 = new PagerState$animateScrollToPage$3(this, j(i2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO * p(), iVar, null);
        pagerState$animateScrollToPage$1.b = null;
        pagerState$animateScrollToPage$1.f4333e = 2;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x011f A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:47:0x00cd, B:50:0x00d6, B:53:0x00e3, B:55:0x00ef, B:67:0x012a, B:61:0x011f, B:58:0x0107), top: B:82:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0125  */
    /* JADX WARN: Code duplicated, block: B:64:0x0126  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void h(z zVar, boolean z, boolean z2) {
        List list = zVar.f4439a;
        int i2 = zVar.f4449l;
        i iVar = zVar.f4446i;
        i iVar2 = zVar.f4447j;
        float f2 = zVar.f4448k;
        this.u.f3952e = list.size();
        int i3 = zVar.b;
        this.o = zVar.f4440c + i3;
        if (!z && this.f4368a) {
            this.b = zVar;
            return;
        }
        boolean z3 = true;
        if (z) {
            this.f4368a = true;
        }
        o oVar = this.v;
        boolean z4 = this.f4378l;
        androidx.camera.view.c cVar = this.f4370d;
        if (z2) {
            ((q2) cVar.f1978d).j(f2);
        } else {
            cVar.getClass();
            cVar.f1979e = iVar2 != null ? iVar2.f4386d : null;
            if (cVar.f1976a || !list.isEmpty()) {
                cVar.f1976a = true;
                int i4 = iVar2 != null ? iVar2.f4384a : 0;
                ((s2) ((g1) cVar.f1977c)).j(i4);
                ((androidx.compose.foundation.lazy.layout.w0) cVar.f1980f).b(i4);
                ((q2) cVar.f1978d).j(f2);
            }
            if (z4) {
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = oVar.q;
                aVar.f73383c = zVar;
                aVar.f73384d = oVar.p;
                oVar.k(aVar);
            }
        }
        ((w2) this.f4379m).setValue(zVar);
        ((w2) this.D).setValue(Boolean.valueOf(zVar.f4450m));
        ((w2) this.E).setValue(Boolean.valueOf(((iVar != null ? iVar.f4384a : 0) == 0 && i2 == 0) ? false : true));
        if (iVar != null) {
            this.f4371e = iVar.f4384a;
        }
        this.f4372f = i2;
        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
        if (z4) {
            try {
                if (zVar.f4445h < n() && Math.abs(this.f4376j) > 0.5f) {
                    float f3 = this.f4376j;
                    if (m().f4442e == Orientation.Vertical) {
                        if (Math.signum(f3) != Math.signum(-Float.intBitsToFloat((int) (r() & 4294967295L)))) {
                            if (s()) {
                                z3 = false;
                            }
                        }
                    } else if (Math.signum(f3) != Math.signum(-Float.intBitsToFloat((int) (r() >> 32)))) {
                        if (s()) {
                            z3 = false;
                        }
                    }
                    if (z3) {
                        float f4 = this.f4376j;
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = oVar.q;
                        aVar2.f73383c = zVar;
                        aVar2.f73384d = oVar.p;
                        oVar.j(aVar2, -f4);
                    }
                }
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                throw th;
            }
        }
        androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
        this.f4373g = k0.a(zVar, n());
        n();
        int iE = (int) (zVar.f4442e == Orientation.Horizontal ? zVar.e() >> 32 : zVar.e() & 4294967295L);
        long jD = kotlin.ranges.r.d(zVar.n.a(iE, i3, -zVar.f4443f, zVar.f4441d), 0, iE);
        long j2 = this.f4373g;
        if (jD > j2) {
            jD = j2;
        }
        this.f4374h = jD;
    }

    public final Object i(ContinuationImpl continuationImpl) {
        if (((w2) this.f4379m).getValue() != k0.b) {
            return Unit.f87273a;
        }
        Object objR = this.x.r(continuationImpl);
        return objR == CoroutineSingletons.COROUTINE_SUSPENDED ? objR : Unit.f87273a;
    }

    public final int j(int i2) {
        if (n() > 0) {
            return kotlin.ranges.r.d(i2, 0, n() - 1);
        }
        return 0;
    }

    public final float k() {
        return ((q2) this.f4370d.f1978d).i();
    }

    public final boolean l() {
        return ((Boolean) ((w2) this.F).getValue()).booleanValue();
    }

    public final z m() {
        return (z) ((w2) this.f4379m).getValue();
    }

    public abstract int n();

    public final int o() {
        return ((z) ((w2) this.f4379m).getValue()).b;
    }

    public final int p() {
        return ((z) ((w2) this.f4379m).getValue()).f4440c + o();
    }

    public final int q() {
        return ((Number) this.s.getValue()).intValue();
    }

    public final long r() {
        return ((androidx.compose.ui.geometry.b) ((w2) this.f4369c).getValue()).f6991a;
    }

    public final boolean s() {
        return ((int) Float.intBitsToFloat((int) (r() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (r() & 4294967295L))) == 0;
    }

    public final void v(int i2, float f2, boolean z) {
        androidx.camera.view.c cVar = this.f4370d;
        int iD = cVar.d();
        q2 q2Var = (q2) cVar.f1978d;
        if (iD != i2 || q2Var.i() != f2) {
            this.v.m();
        }
        ((s2) ((g1) cVar.f1977c)).j(i2);
        ((androidx.compose.foundation.lazy.layout.w0) cVar.f1980f).b(i2);
        q2Var.j(f2);
        cVar.f1979e = null;
        if (!z) {
            androidx.compose.foundation.lazy.layout.r.j(this.C);
            return;
        }
        androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) ((w2) this.y).getValue();
        if (f0Var != null) {
            f0Var.k();
        }
    }
}
