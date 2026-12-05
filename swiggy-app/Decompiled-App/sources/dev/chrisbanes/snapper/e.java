package dev.chrisbanes.snapper;

import androidx.compose.animation.core.h;
import androidx.compose.animation.core.i;
import androidx.compose.animation.core.j;
import androidx.compose.animation.core.u;
import androidx.compose.foundation.gestures.c0;
import androidx.compose.foundation.gestures.v0;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.v;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.l;
import kotlin.ranges.r;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f27395a;
    public final u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f27396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.jvm.functions.c f27397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f27398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1 f27399f;

    public e(b bVar, u uVar, i iVar, kotlin.jvm.functions.c cVar) {
        uVar.getClass();
        iVar.getClass();
        Function1 function1 = f.b;
        this.f27395a = bVar;
        this.b = uVar;
        this.f27396c = iVar;
        this.f27397d = cVar;
        this.f27398e = function1;
        this.f27399f = t.p(null);
    }

    public static final boolean b(e eVar, h hVar, c cVar, int i2, Function1 function1) {
        int iB;
        int i3;
        int i4;
        v vVar = cVar.f27393a;
        float fFloatValue = ((Number) hVar.b()).floatValue();
        b bVar = eVar.f27395a;
        if (fFloatValue <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || (i4 = vVar.f4273a) < i2) {
            iB = (fFloatValue >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || (i3 = vVar.f4273a) > i2 - 1) ? 0 : bVar.b(i3 + 1);
        } else {
            iB = bVar.b(i4);
        }
        if (iB == 0) {
            return false;
        }
        function1.invoke(Float.valueOf(iB));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d6  */
    @Override // androidx.compose.foundation.gestures.c0
    public final Object a(androidx.compose.foundation.gestures.h1 h1Var, float f2, kotlin.coroutines.d dVar) {
        float f3;
        Object obj;
        int iD;
        int iD2;
        v vVar;
        int i2;
        int iIntValue;
        b bVar = this.f27395a;
        d0 d0Var = bVar.f27390a;
        d0 d0Var2 = bVar.f27390a;
        v vVar2 = (v) CollectionsKt.firstOrNull(d0Var.i().f4270k);
        if (vVar2 == null || ((vVar2.f4273a <= 0 && vVar2.o >= 0) || !bVar.a())) {
            return new Float(f2);
        }
        float fFloatValue = ((Number) this.f27398e.invoke(bVar)).floatValue();
        if (fFloatValue <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            com.google.gson.internal.c.t("Distance returned by maximumFlingDistance should be greater than 0");
            return null;
        }
        c cVarD = bVar.d();
        if (cVarD == null) {
            return new Float(f2);
        }
        u uVar = this.b;
        uVar.getClass();
        c cVarD2 = bVar.d();
        if (cVarD2 == null) {
            iD2 = -1;
        } else {
            v vVar3 = cVarD2.f27393a;
            float fC = bVar.c();
            if (fC > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                int i3 = vVar3.f4273a;
                int iB = bVar.b(i3);
                int i4 = i3 + 1;
                int iB2 = bVar.b(i4);
                if (Math.abs(f2) < 0.5f) {
                    if (Math.abs(iB) >= Math.abs(iB2)) {
                        i3 = i4;
                    }
                    iD2 = r.d(i3, 0, d0Var2.i().n - 1);
                } else {
                    float fC2 = r.c(androidx.compose.animation.core.c.b(uVar, f2), -fFloatValue, fFloatValue);
                    if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f3 = fC2 + iB2;
                        if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            f3 = 0.0f;
                        }
                    } else {
                        f3 = fC2 + iB;
                        if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            f3 = 0.0f;
                        }
                    }
                    double d2 = f3;
                    obj = null;
                    double d3 = fC;
                    iD = r.d(kotlin.math.c.a((d2 / d3) - (((double) iB) / d3)) + i3, 0, d0Var2.i().n - 1);
                }
                vVar = cVarD.f27393a;
                if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    i2 = vVar.f4273a + 1;
                } else {
                    i2 = vVar.f4273a;
                }
                iIntValue = ((Number) this.f27397d.invoke(bVar, new Integer(i2), new Integer(iD))).intValue();
                if (iIntValue < 0 && iIntValue < d0Var2.i().n) {
                    return d(h1Var, iIntValue, f2, (ContinuationImpl) dVar);
                }
                com.google.gson.internal.c.t("Failed requirement.");
                return obj;
            }
            iD2 = vVar3.f4273a;
        }
        iD = iD2;
        obj = null;
        vVar = cVarD.f27393a;
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            i2 = vVar.f4273a + 1;
        } else {
            i2 = vVar.f4273a;
        }
        iIntValue = ((Number) this.f27397d.invoke(bVar, new Integer(i2), new Integer(iD))).intValue();
        if (iIntValue < 0) {
        }
        com.google.gson.internal.c.t("Failed requirement.");
        return obj;
    }

    public final float c(float f2) {
        v vVar;
        b bVar = this.f27395a;
        return ((f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || ((vVar = (v) CollectionsKt.firstOrNull(bVar.f27390a.i().f4270k)) != null && (vVar.f4273a > 0 || vVar.o < 0))) && (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || bVar.a())) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(androidx.compose.foundation.gestures.h1 h1Var, int i2, float f2, ContinuationImpl continuationImpl) throws Throwable {
        SnapperFlingBehavior$flingToIndex$1 snapperFlingBehavior$flingToIndex$1;
        SnapperFlingBehavior$flingToIndex$1 snapperFlingBehavior$flingToIndex$2;
        e eVar;
        androidx.compose.foundation.gestures.h1 h1Var2;
        int i3;
        float f3;
        e eVar2;
        androidx.compose.foundation.gestures.h1 h1Var3;
        int i4;
        float fFloatValue;
        c cVarD;
        e eVar3;
        if (continuationImpl instanceof SnapperFlingBehavior$flingToIndex$1) {
            snapperFlingBehavior$flingToIndex$1 = (SnapperFlingBehavior$flingToIndex$1) continuationImpl;
            int i5 = snapperFlingBehavior$flingToIndex$1.f27372g;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                snapperFlingBehavior$flingToIndex$1.f27372g = i5 - Integer.MIN_VALUE;
            } else {
                snapperFlingBehavior$flingToIndex$1 = new SnapperFlingBehavior$flingToIndex$1(this, continuationImpl);
            }
        } else {
            snapperFlingBehavior$flingToIndex$1 = new SnapperFlingBehavior$flingToIndex$1(this, continuationImpl);
        }
        SnapperFlingBehavior$flingToIndex$1 snapperFlingBehavior$flingToIndex$3 = snapperFlingBehavior$flingToIndex$1;
        Object objE = snapperFlingBehavior$flingToIndex$3.f27370e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = snapperFlingBehavior$flingToIndex$3.f27372g;
        if (i6 != 0) {
            if (i6 == 1) {
                f3 = snapperFlingBehavior$flingToIndex$3.f27369d;
                i3 = snapperFlingBehavior$flingToIndex$3.f27368c;
                h1Var2 = snapperFlingBehavior$flingToIndex$3.b;
                eVar = snapperFlingBehavior$flingToIndex$3.f27367a;
                l.b(objE);
                snapperFlingBehavior$flingToIndex$2 = snapperFlingBehavior$flingToIndex$3;
            } else {
                if (i6 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                eVar3 = snapperFlingBehavior$flingToIndex$3.f27367a;
                l.b(objE);
            }
            fFloatValue = ((Number) objE).floatValue();
            eVar2 = eVar3;
            return new Float(eVar2.c(fFloatValue));
        }
        l.b(objE);
        b bVar = this.f27395a;
        c cVarD2 = bVar.d();
        if (cVarD2 == null) {
            return new Float(f2);
        }
        v vVar = cVarD2.f27393a;
        int i7 = vVar.f4273a;
        if (i7 == i2 && bVar.b(i7) == 0) {
            return new Float(c(f2));
        }
        if (Math.abs(f2) >= 0.5f) {
            float fB = androidx.compose.animation.core.c.b(this.b, f2);
            int i8 = vVar.f4273a;
            if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fB >= bVar.b(i8 + 1) : fB <= bVar.b(i8)) {
                snapperFlingBehavior$flingToIndex$3.f27367a = this;
                snapperFlingBehavior$flingToIndex$3.b = h1Var;
                snapperFlingBehavior$flingToIndex$3.f27368c = i2;
                snapperFlingBehavior$flingToIndex$3.f27369d = f2;
                snapperFlingBehavior$flingToIndex$3.f27372g = 1;
                snapperFlingBehavior$flingToIndex$2 = snapperFlingBehavior$flingToIndex$3;
                objE = e(h1Var, cVarD2, i2, f2, true, snapperFlingBehavior$flingToIndex$2);
                if (objE != coroutineSingletons) {
                    eVar = this;
                    h1Var2 = h1Var;
                    i3 = i2;
                    f3 = f2;
                }
            }
            return coroutineSingletons;
        }
        eVar2 = this;
        h1Var3 = h1Var;
        i4 = i2;
        fFloatValue = f2;
        snapperFlingBehavior$flingToIndex$2 = snapperFlingBehavior$flingToIndex$3;
        f3 = fFloatValue;
        cVarD = eVar2.f27395a.d();
        if (cVarD == null) {
            return new Float(f3);
        }
        if (cVarD.f27393a.f4273a == i4 || eVar2.f27395a.b(i4) != 0) {
            snapperFlingBehavior$flingToIndex$2.f27367a = eVar2;
            snapperFlingBehavior$flingToIndex$2.b = null;
            snapperFlingBehavior$flingToIndex$2.f27372g = 2;
            objE = eVar2.f(h1Var3, cVarD, i4, fFloatValue, snapperFlingBehavior$flingToIndex$2);
            if (objE != coroutineSingletons) {
                eVar3 = eVar2;
                fFloatValue = ((Number) objE).floatValue();
                eVar2 = eVar3;
            }
            return coroutineSingletons;
        }
        return new Float(eVar2.c(fFloatValue));
        eVar2 = eVar;
        h1Var3 = h1Var2;
        i4 = i3;
        fFloatValue = ((Number) objE).floatValue();
        cVarD = eVar2.f27395a.d();
        if (cVarD == null) {
            return new Float(f3);
        }
        if (cVarD.f27393a.f4273a == i4) {
        }
        snapperFlingBehavior$flingToIndex$2.f27367a = eVar2;
        snapperFlingBehavior$flingToIndex$2.b = null;
        snapperFlingBehavior$flingToIndex$2.f27372g = 2;
        objE = eVar2.f(h1Var3, cVarD, i4, fFloatValue, snapperFlingBehavior$flingToIndex$2);
        if (objE != coroutineSingletons) {
            eVar3 = eVar2;
            fFloatValue = ((Number) objE).floatValue();
            eVar2 = eVar3;
            return new Float(eVar2.c(fFloatValue));
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object e(final v0 v0Var, c cVar, final int i2, float f2, boolean z, ContinuationImpl continuationImpl) throws Throwable {
        SnapperFlingBehavior$performDecayFling$1 snapperFlingBehavior$performDecayFling$1;
        final Ref$FloatRef ref$FloatRef;
        e eVar;
        Throwable th;
        if (continuationImpl instanceof SnapperFlingBehavior$performDecayFling$1) {
            snapperFlingBehavior$performDecayFling$1 = (SnapperFlingBehavior$performDecayFling$1) continuationImpl;
            int i3 = snapperFlingBehavior$performDecayFling$1.f27376e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapperFlingBehavior$performDecayFling$1.f27376e = i3 - Integer.MIN_VALUE;
            } else {
                snapperFlingBehavior$performDecayFling$1 = new SnapperFlingBehavior$performDecayFling$1(this, continuationImpl);
            }
        } else {
            snapperFlingBehavior$performDecayFling$1 = new SnapperFlingBehavior$performDecayFling$1(this, continuationImpl);
        }
        SnapperFlingBehavior$performDecayFling$1 snapperFlingBehavior$performDecayFling$2 = snapperFlingBehavior$performDecayFling$1;
        Object obj = snapperFlingBehavior$performDecayFling$2.f27374c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = snapperFlingBehavior$performDecayFling$2.f27376e;
        if (i4 != 0) {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Ref$FloatRef ref$FloatRef2 = snapperFlingBehavior$performDecayFling$2.b;
            e eVar2 = snapperFlingBehavior$performDecayFling$2.f27373a;
            try {
                l.b(obj);
                ref$FloatRef = ref$FloatRef2;
                this = eVar2;
                this.g(null);
                return new Float(ref$FloatRef.f87426a);
            } catch (Throwable th2) {
                th = th2;
                eVar = eVar2;
                eVar.g(null);
                throw th;
            }
        }
        l.b(obj);
        int i5 = cVar.f27393a.f4273a;
        if (i5 == i2 && this.f27395a.b(i5) == 0) {
            return new Float(c(f2));
        }
        ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.f87426a = f2;
        final Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
        final boolean z2 = z && Math.abs(i2 - cVar.f27393a.f4273a) >= 2;
        try {
            g(new Integer(i2));
            j jVarA = com.facebook.appevents.f.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 28);
            u uVar = this.b;
            Function1<h, Unit> function1 = new Function1<h, Unit>() { // from class: dev.chrisbanes.snapper.SnapperFlingBehavior$performDecayFling$4

                /* JADX INFO: renamed from: dev.chrisbanes.snapper.SnapperFlingBehavior$performDecayFling$4$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Float, Float> {
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Float.valueOf(((v0) this.receiver).a(((Number) obj).floatValue()));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    h hVar = (h) obj2;
                    hVar.getClass();
                    h1 h1Var = hVar.f2551i;
                    w2 w2Var = (w2) hVar.f2547e;
                    float fFloatValue = ((Number) w2Var.getValue()).floatValue();
                    Ref$FloatRef ref$FloatRef4 = ref$FloatRef3;
                    float f3 = fFloatValue - ref$FloatRef4.f87426a;
                    float fA = v0Var.a(f3);
                    ref$FloatRef4.f87426a = ((Number) w2Var.getValue()).floatValue();
                    ref$FloatRef.f87426a = ((Number) hVar.b()).floatValue();
                    if (Math.abs(f3 - fA) > 0.5f) {
                        hVar.a();
                    }
                    e eVar3 = this;
                    c cVarD = eVar3.f27395a.d();
                    if (cVarD == null) {
                        hVar.a();
                    } else {
                        v vVar = cVarD.f27393a;
                        boolean zBooleanValue = ((Boolean) ((w2) h1Var).getValue()).booleanValue();
                        int i6 = i2;
                        if (zBooleanValue && z2) {
                            if (((Number) hVar.b()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && vVar.f4273a == i6 - 1) {
                                hVar.a();
                            } else if (((Number) hVar.b()).floatValue() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && vVar.f4273a == i6) {
                                hVar.a();
                            }
                        }
                        if (((Boolean) ((w2) h1Var).getValue()).booleanValue() && e.b(eVar3, hVar, cVarD, i6, new AnonymousClass1(1, v0Var, v0.class, "scrollBy", "scrollBy(F)F", 0))) {
                            hVar.a();
                        }
                    }
                    return Unit.f87273a;
                }
            };
            snapperFlingBehavior$performDecayFling$2.f27373a = this;
            snapperFlingBehavior$performDecayFling$2.b = ref$FloatRef;
            snapperFlingBehavior$performDecayFling$2.f27376e = 1;
            if (androidx.compose.animation.core.r.e(jVarA, uVar, false, function1, snapperFlingBehavior$performDecayFling$2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            this.g(null);
            return new Float(ref$FloatRef.f87426a);
        } catch (Throwable th3) {
            eVar = this;
            th = th3;
            eVar.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object f(final v0 v0Var, c cVar, final int i2, float f2, ContinuationImpl continuationImpl) throws Throwable {
        SnapperFlingBehavior$performSpringFling$1 snapperFlingBehavior$performSpringFling$1;
        e eVar;
        Throwable th;
        Ref$FloatRef ref$FloatRef;
        if (continuationImpl instanceof SnapperFlingBehavior$performSpringFling$1) {
            snapperFlingBehavior$performSpringFling$1 = (SnapperFlingBehavior$performSpringFling$1) continuationImpl;
            int i3 = snapperFlingBehavior$performSpringFling$1.f27385e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapperFlingBehavior$performSpringFling$1.f27385e = i3 - Integer.MIN_VALUE;
            } else {
                snapperFlingBehavior$performSpringFling$1 = new SnapperFlingBehavior$performSpringFling$1(this, continuationImpl);
            }
        } else {
            snapperFlingBehavior$performSpringFling$1 = new SnapperFlingBehavior$performSpringFling$1(this, continuationImpl);
        }
        SnapperFlingBehavior$performSpringFling$1 snapperFlingBehavior$performSpringFling$2 = snapperFlingBehavior$performSpringFling$1;
        Object obj = snapperFlingBehavior$performSpringFling$2.f27383c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = snapperFlingBehavior$performSpringFling$2.f27385e;
        if (i4 != 0) {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Ref$FloatRef ref$FloatRef2 = snapperFlingBehavior$performSpringFling$2.b;
            e eVar2 = snapperFlingBehavior$performSpringFling$2.f27382a;
            try {
                l.b(obj);
                ref$FloatRef = ref$FloatRef2;
                this = eVar2;
                this.g(null);
                return new Float(ref$FloatRef.f87426a);
            } catch (Throwable th2) {
                th = th2;
                eVar = eVar2;
                eVar.g(null);
                throw th;
            }
        }
        l.b(obj);
        final Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
        int i5 = cVar.f27393a.f4273a;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if ((i2 > i5 && f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) || (i2 <= i5 && f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
            f3 = f2;
        }
        ref$FloatRef3.f87426a = f3;
        final Ref$FloatRef ref$FloatRef4 = new Ref$FloatRef();
        try {
            g(new Integer(i2));
            j jVarA = com.facebook.appevents.f.a(ref$FloatRef4.f87426a, ref$FloatRef3.f87426a, 28);
            Float f4 = new Float(this.f27395a.b(i2));
            i iVar = this.f27396c;
            Function1<h, Unit> function1 = new Function1<h, Unit>() { // from class: dev.chrisbanes.snapper.SnapperFlingBehavior$performSpringFling$3

                /* JADX INFO: renamed from: dev.chrisbanes.snapper.SnapperFlingBehavior$performSpringFling$3$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Float, Float> {
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Float.valueOf(((v0) this.receiver).a(((Number) obj).floatValue()));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    h hVar = (h) obj2;
                    hVar.getClass();
                    w2 w2Var = (w2) hVar.f2547e;
                    float fFloatValue = ((Number) w2Var.getValue()).floatValue();
                    Ref$FloatRef ref$FloatRef5 = ref$FloatRef4;
                    float f5 = fFloatValue - ref$FloatRef5.f87426a;
                    float fA = v0Var.a(f5);
                    ref$FloatRef5.f87426a = ((Number) w2Var.getValue()).floatValue();
                    ref$FloatRef3.f87426a = ((Number) hVar.b()).floatValue();
                    e eVar3 = this;
                    c cVarD = eVar3.f27395a.d();
                    if (cVarD == null) {
                        hVar.a();
                    } else {
                        if (e.b(eVar3, hVar, cVarD, i2, new AnonymousClass1(1, v0Var, v0.class, "scrollBy", "scrollBy(F)F", 0)) || Math.abs(f5 - fA) > 0.5f) {
                            hVar.a();
                        }
                    }
                    return Unit.f87273a;
                }
            };
            ref$FloatRef = ref$FloatRef3;
            snapperFlingBehavior$performSpringFling$2.f27382a = this;
            snapperFlingBehavior$performSpringFling$2.b = ref$FloatRef;
            snapperFlingBehavior$performSpringFling$2.f27385e = 1;
            if (androidx.compose.animation.core.r.g(jVarA, f4, iVar, false, function1, snapperFlingBehavior$performSpringFling$2, 4) == coroutineSingletons) {
                return coroutineSingletons;
            }
            this.g(null);
            return new Float(ref$FloatRef.f87426a);
        } catch (Throwable th3) {
            eVar = this;
            th = th3;
            eVar.g(null);
            throw th;
        }
    }

    public final void g(Integer num) {
        ((w2) this.f27399f).setValue(num);
    }
}
