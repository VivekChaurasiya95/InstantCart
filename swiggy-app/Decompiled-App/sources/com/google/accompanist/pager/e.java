package com.google.accompanist.pager;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.f1;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.u;
import androidx.compose.foundation.lazy.v;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements f1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.work.impl.model.e f16595h = com.google.android.gms.dynamite.f.z0(PagerState$Companion$Saver$1.b, PagerState$Companion$Saver$2.b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f16596a;
    public final h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f16598d = t.h(new Function0<Integer>() { // from class: com.google.accompanist.pager.PagerState$pageCount$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(this.b.f16596a.i().n);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a0 f16599e = t.h(new Function0<Float>() { // from class: com.google.accompanist.pager.PagerState$currentPageOffset$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object objPrevious;
            e eVar = this.b;
            List list = eVar.f16596a.i().f4270k;
            ListIterator listIterator = list.listIterator(list.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (((v) objPrevious).f4273a != eVar.h());
            v vVar = (v) objPrevious;
            return Float.valueOf(vVar != null ? r.c((-vVar.o) / vVar.p, -1.0f, 1.0f) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1 f16600f = t.p(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h1 f16601g = t.p(null);

    public e(int i2) {
        this.f16596a = new d0(i2, 2, 0);
        this.b = t.p(Integer.valueOf(i2));
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean a() {
        return this.f16596a.f3764j.a();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final Object c(MutatePriority mutatePriority, Function2 function2, kotlin.coroutines.d dVar) {
        Object objC = this.f16596a.c(mutatePriority, function2, dVar);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final float e(float f2) {
        return this.f16596a.f3764j.e(f2);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a4 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:65:0x012c, B:66:0x013a, B:68:0x0140, B:72:0x014d, B:74:0x0151, B:76:0x0155, B:48:0x00cb, B:49:0x00da, B:51:0x00e0, B:55:0x00ed, B:57:0x00f1, B:60:0x0105, B:62:0x010e, B:28:0x005f, B:40:0x0098, B:42:0x00a4, B:45:0x00b4, B:32:0x0068, B:35:0x0084, B:37:0x0089, B:36:0x0087), top: B:85:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:65:0x012c, B:66:0x013a, B:68:0x0140, B:72:0x014d, B:74:0x0151, B:76:0x0155, B:48:0x00cb, B:49:0x00da, B:51:0x00e0, B:55:0x00ed, B:57:0x00f1, B:60:0x0105, B:62:0x010e, B:28:0x005f, B:40:0x0098, B:42:0x00a4, B:45:0x00b4, B:32:0x0068, B:35:0x0084, B:37:0x0089, B:36:0x0087), top: B:85:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cb A[Catch: all -> 0x0034, PHI: r9 r10
  0x00cb: PHI (r9v8 'this' com.google.accompanist.pager.e) = (r9v6 'this' com.google.accompanist.pager.e), (r9v12 'this' com.google.accompanist.pager.e) binds: [B:46:0x00c7, B:24:0x0050] A[DONT_GENERATE, DONT_INLINE]
  0x00cb: PHI (r10v6 int) = (r10v3 int), (r10v10 int) binds: [B:46:0x00c7, B:24:0x0050] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:65:0x012c, B:66:0x013a, B:68:0x0140, B:72:0x014d, B:74:0x0151, B:76:0x0155, B:48:0x00cb, B:49:0x00da, B:51:0x00e0, B:55:0x00ed, B:57:0x00f1, B:60:0x0105, B:62:0x010e, B:28:0x005f, B:40:0x0098, B:42:0x00a4, B:45:0x00b4, B:32:0x0068, B:35:0x0084, B:37:0x0089, B:36:0x0087), top: B:85:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:65:0x012c, B:66:0x013a, B:68:0x0140, B:72:0x014d, B:74:0x0151, B:76:0x0155, B:48:0x00cb, B:49:0x00da, B:51:0x00e0, B:55:0x00ed, B:57:0x00f1, B:60:0x0105, B:62:0x010e, B:28:0x005f, B:40:0x0098, B:42:0x00a4, B:45:0x00b4, B:32:0x0068, B:35:0x0084, B:37:0x0089, B:36:0x0087), top: B:85:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:65:0x012c, B:66:0x013a, B:68:0x0140, B:72:0x014d, B:74:0x0151, B:76:0x0155, B:48:0x00cb, B:49:0x00da, B:51:0x00e0, B:55:0x00ed, B:57:0x00f1, B:60:0x0105, B:62:0x010e, B:28:0x005f, B:40:0x0098, B:42:0x00a4, B:45:0x00b4, B:32:0x0068, B:35:0x0084, B:37:0x0089, B:36:0x0087), top: B:85:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    /* JADX WARN: Code duplicated, block: B:60:0x0105 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:65:0x012c, B:66:0x013a, B:68:0x0140, B:72:0x014d, B:74:0x0151, B:76:0x0155, B:48:0x00cb, B:49:0x00da, B:51:0x00e0, B:55:0x00ed, B:57:0x00f1, B:60:0x0105, B:62:0x010e, B:28:0x005f, B:40:0x0098, B:42:0x00a4, B:45:0x00b4, B:32:0x0068, B:35:0x0084, B:37:0x0089, B:36:0x0087), top: B:85:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x010e A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:65:0x012c, B:66:0x013a, B:68:0x0140, B:72:0x014d, B:74:0x0151, B:76:0x0155, B:48:0x00cb, B:49:0x00da, B:51:0x00e0, B:55:0x00ed, B:57:0x00f1, B:60:0x0105, B:62:0x010e, B:28:0x005f, B:40:0x0098, B:42:0x00a4, B:45:0x00b4, B:32:0x0068, B:35:0x0084, B:37:0x0089, B:36:0x0087), top: B:85:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x012b  */
    /* JADX WARN: Code duplicated, block: B:65:0x012c A[Catch: all -> 0x0034, PHI: r0 r9 r10
  0x012c: PHI (r0v14 int) = (r0v9 int), (r0v17 int) binds: [B:63:0x0129, B:19:0x0040] A[DONT_GENERATE, DONT_INLINE]
  0x012c: PHI (r9v13 'this' com.google.accompanist.pager.e) = (r9v8 'this' com.google.accompanist.pager.e), (r9v16 'this' com.google.accompanist.pager.e) binds: [B:63:0x0129, B:19:0x0040] A[DONT_GENERATE, DONT_INLINE]
  0x012c: PHI (r10v11 int) = (r10v6 int), (r10v13 int) binds: [B:63:0x0129, B:19:0x0040] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:65:0x012c, B:66:0x013a, B:68:0x0140, B:72:0x014d, B:74:0x0151, B:76:0x0155, B:48:0x00cb, B:49:0x00da, B:51:0x00e0, B:55:0x00ed, B:57:0x00f1, B:60:0x0105, B:62:0x010e, B:28:0x005f, B:40:0x0098, B:42:0x00a4, B:45:0x00b4, B:32:0x0068, B:35:0x0084, B:37:0x0089, B:36:0x0087), top: B:85:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0140 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:65:0x012c, B:66:0x013a, B:68:0x0140, B:72:0x014d, B:74:0x0151, B:76:0x0155, B:48:0x00cb, B:49:0x00da, B:51:0x00e0, B:55:0x00ed, B:57:0x00f1, B:60:0x0105, B:62:0x010e, B:28:0x005f, B:40:0x0098, B:42:0x00a4, B:45:0x00b4, B:32:0x0068, B:35:0x0084, B:37:0x0089, B:36:0x0087), top: B:85:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0151 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:65:0x012c, B:66:0x013a, B:68:0x0140, B:72:0x014d, B:74:0x0151, B:76:0x0155, B:48:0x00cb, B:49:0x00da, B:51:0x00e0, B:55:0x00ed, B:57:0x00f1, B:60:0x0105, B:62:0x010e, B:28:0x005f, B:40:0x0098, B:42:0x00a4, B:45:0x00b4, B:32:0x0068, B:35:0x0084, B:37:0x0089, B:36:0x0087), top: B:85:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:90:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0166, code lost:
    
        if (r0.f(r10, r11, r1) == r2) goto L78;
     */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(int i2, ContinuationImpl continuationImpl) throws Throwable {
        PagerState$animateScrollToPage$2 pagerState$animateScrollToPage$2;
        d0 d0Var;
        PagerState$animateScrollToPage$3 pagerState$animateScrollToPage$3;
        d0 d0Var2;
        d0 d0Var3;
        List list;
        Iterator it;
        Object next;
        v vVar;
        int i3;
        int iB;
        int iB2;
        Iterator it2;
        Object next2;
        v vVar2;
        int i4;
        d0 d0Var4 = this.f16596a;
        if (continuationImpl instanceof PagerState$animateScrollToPage$2) {
            pagerState$animateScrollToPage$2 = (PagerState$animateScrollToPage$2) continuationImpl;
            int i5 = pagerState$animateScrollToPage$2.f16592f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                pagerState$animateScrollToPage$2.f16592f = i5 - Integer.MIN_VALUE;
            } else {
                pagerState$animateScrollToPage$2 = new PagerState$animateScrollToPage$2(this, continuationImpl);
            }
        } else {
            pagerState$animateScrollToPage$2 = new PagerState$animateScrollToPage$2(this, continuationImpl);
        }
        Object obj = pagerState$animateScrollToPage$2.f16590d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            switch (pagerState$animateScrollToPage$2.f16592f) {
                case 0:
                    l.b(obj);
                    if (i2 < 0) {
                        kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "page[", "] must be >= 0"));
                        return null;
                    }
                    ((w2) this.f16600f).setValue(new Integer(i2));
                    int iA = d0Var4.f3759e.a();
                    if (Math.abs(i2 - iA) > 3) {
                        int i6 = i2 > iA ? i2 - 3 : i2 + 3;
                        pagerState$animateScrollToPage$2.f16588a = this;
                        pagerState$animateScrollToPage$2.b = i2;
                        pagerState$animateScrollToPage$2.f16592f = 1;
                        if (d0Var4.k(i6, 0, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (Math.abs(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) <= 0.005f) {
                        d0Var2 = this.f16596a;
                        pagerState$animateScrollToPage$2.f16588a = this;
                        pagerState$animateScrollToPage$2.f16592f = 2;
                        androidx.work.impl.model.e eVar = d0.y;
                        if (d0Var2.f(i2, 0, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                        }
                        ((w2) this.f16600f).setValue(null);
                        return Unit.f87273a;
                    }
                    d0Var = this.f16596a;
                    pagerState$animateScrollToPage$3 = new PagerState$animateScrollToPage$3(2, null);
                    pagerState$animateScrollToPage$2.f16588a = this;
                    pagerState$animateScrollToPage$2.b = i2;
                    pagerState$animateScrollToPage$2.f16592f = 3;
                    if (d0Var.c(MutatePriority.Default, pagerState$animateScrollToPage$3, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                        d0Var3 = this.f16596a;
                        list = d0Var3.i().f4270k;
                        it = list.iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            vVar = (v) next;
                            if (vVar != null) {
                                iB2 = kotlin.math.c.b(vVar.p * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                pagerState$animateScrollToPage$2.f16588a = this;
                                pagerState$animateScrollToPage$2.f16592f = 4;
                                if (d0Var3.f(i2, iB2, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                                }
                                ((w2) this.f16600f).setValue(null);
                                return Unit.f87273a;
                            }
                            if (!list.isEmpty()) {
                                i3 = ((v) CollectionsKt.U(list)).p;
                                iB = kotlin.math.c.b(i3 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                pagerState$animateScrollToPage$2.f16588a = this;
                                pagerState$animateScrollToPage$2.b = i2;
                                pagerState$animateScrollToPage$2.f16589c = i3;
                                pagerState$animateScrollToPage$2.f16592f = 5;
                                if (d0Var3.f(i2, iB, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                                    it2 = this.f16596a.i().f4270k.iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                        } else {
                                            next2 = null;
                                        }
                                        vVar2 = (v) next2;
                                        if (vVar2 != null && (i4 = vVar2.p) != i3) {
                                            d0 d0Var5 = this.f16596a;
                                            int iB3 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                            pagerState$animateScrollToPage$2.f16588a = this;
                                            pagerState$animateScrollToPage$2.f16592f = 6;
                                        }
                                        break;
                                    } while (((v) next2).f4273a != i2);
                                    vVar2 = (v) next2;
                                    if (vVar2 != null) {
                                        d0 d0Var6 = this.f16596a;
                                        int iB4 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        pagerState$animateScrollToPage$2.f16588a = this;
                                        pagerState$animateScrollToPage$2.f16592f = 6;
                                    }
                                    break;
                                }
                            }
                            ((w2) this.f16600f).setValue(null);
                            return Unit.f87273a;
                        } while (((v) next).f4273a != i2);
                        vVar = (v) next;
                        if (vVar != null) {
                            iB2 = kotlin.math.c.b(vVar.p * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            pagerState$animateScrollToPage$2.f16588a = this;
                            pagerState$animateScrollToPage$2.f16592f = 4;
                            if (d0Var3.f(i2, iB2, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                            }
                            ((w2) this.f16600f).setValue(null);
                            return Unit.f87273a;
                        }
                        if (!list.isEmpty()) {
                            i3 = ((v) CollectionsKt.U(list)).p;
                            iB = kotlin.math.c.b(i3 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            pagerState$animateScrollToPage$2.f16588a = this;
                            pagerState$animateScrollToPage$2.b = i2;
                            pagerState$animateScrollToPage$2.f16589c = i3;
                            pagerState$animateScrollToPage$2.f16592f = 5;
                            if (d0Var3.f(i2, iB, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                                it2 = this.f16596a.i().f4270k.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                    } else {
                                        next2 = null;
                                    }
                                    vVar2 = (v) next2;
                                    if (vVar2 != null) {
                                        d0 d0Var7 = this.f16596a;
                                        int iB5 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        pagerState$animateScrollToPage$2.f16588a = this;
                                        pagerState$animateScrollToPage$2.f16592f = 6;
                                    }
                                    break;
                                } while (((v) next2).f4273a != i2);
                                vVar2 = (v) next2;
                                if (vVar2 != null) {
                                    d0 d0Var8 = this.f16596a;
                                    int iB6 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    pagerState$animateScrollToPage$2.f16588a = this;
                                    pagerState$animateScrollToPage$2.f16592f = 6;
                                }
                                break;
                            }
                        }
                        ((w2) this.f16600f).setValue(null);
                        return Unit.f87273a;
                    }
                    return coroutineSingletons;
                case 1:
                    i2 = pagerState$animateScrollToPage$2.b;
                    this = pagerState$animateScrollToPage$2.f16588a;
                    l.b(obj);
                    if (Math.abs(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) <= 0.005f) {
                        d0Var2 = this.f16596a;
                        pagerState$animateScrollToPage$2.f16588a = this;
                        pagerState$animateScrollToPage$2.f16592f = 2;
                        androidx.work.impl.model.e eVar2 = d0.y;
                        if (d0Var2.f(i2, 0, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                        }
                        ((w2) this.f16600f).setValue(null);
                        return Unit.f87273a;
                    }
                    d0Var = this.f16596a;
                    pagerState$animateScrollToPage$3 = new PagerState$animateScrollToPage$3(2, null);
                    pagerState$animateScrollToPage$2.f16588a = this;
                    pagerState$animateScrollToPage$2.b = i2;
                    pagerState$animateScrollToPage$2.f16592f = 3;
                    if (d0Var.c(MutatePriority.Default, pagerState$animateScrollToPage$3, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                        d0Var3 = this.f16596a;
                        list = d0Var3.i().f4270k;
                        it = list.iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            vVar = (v) next;
                            if (vVar != null) {
                                iB2 = kotlin.math.c.b(vVar.p * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                pagerState$animateScrollToPage$2.f16588a = this;
                                pagerState$animateScrollToPage$2.f16592f = 4;
                                if (d0Var3.f(i2, iB2, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                                }
                                ((w2) this.f16600f).setValue(null);
                                return Unit.f87273a;
                            }
                            if (!list.isEmpty()) {
                                i3 = ((v) CollectionsKt.U(list)).p;
                                iB = kotlin.math.c.b(i3 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                pagerState$animateScrollToPage$2.f16588a = this;
                                pagerState$animateScrollToPage$2.b = i2;
                                pagerState$animateScrollToPage$2.f16589c = i3;
                                pagerState$animateScrollToPage$2.f16592f = 5;
                                if (d0Var3.f(i2, iB, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                                    it2 = this.f16596a.i().f4270k.iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                        } else {
                                            next2 = null;
                                        }
                                        vVar2 = (v) next2;
                                        if (vVar2 != null) {
                                            d0 d0Var9 = this.f16596a;
                                            int iB7 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                            pagerState$animateScrollToPage$2.f16588a = this;
                                            pagerState$animateScrollToPage$2.f16592f = 6;
                                        }
                                        break;
                                    } while (((v) next2).f4273a != i2);
                                    vVar2 = (v) next2;
                                    if (vVar2 != null) {
                                        d0 d0Var10 = this.f16596a;
                                        int iB8 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        pagerState$animateScrollToPage$2.f16588a = this;
                                        pagerState$animateScrollToPage$2.f16592f = 6;
                                    }
                                    break;
                                }
                            }
                            ((w2) this.f16600f).setValue(null);
                            return Unit.f87273a;
                        } while (((v) next).f4273a != i2);
                        vVar = (v) next;
                        if (vVar != null) {
                            iB2 = kotlin.math.c.b(vVar.p * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            pagerState$animateScrollToPage$2.f16588a = this;
                            pagerState$animateScrollToPage$2.f16592f = 4;
                            if (d0Var3.f(i2, iB2, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                            }
                            ((w2) this.f16600f).setValue(null);
                            return Unit.f87273a;
                        }
                        if (!list.isEmpty()) {
                            i3 = ((v) CollectionsKt.U(list)).p;
                            iB = kotlin.math.c.b(i3 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            pagerState$animateScrollToPage$2.f16588a = this;
                            pagerState$animateScrollToPage$2.b = i2;
                            pagerState$animateScrollToPage$2.f16589c = i3;
                            pagerState$animateScrollToPage$2.f16592f = 5;
                            if (d0Var3.f(i2, iB, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                                it2 = this.f16596a.i().f4270k.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                    } else {
                                        next2 = null;
                                    }
                                    vVar2 = (v) next2;
                                    if (vVar2 != null) {
                                        d0 d0Var11 = this.f16596a;
                                        int iB9 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        pagerState$animateScrollToPage$2.f16588a = this;
                                        pagerState$animateScrollToPage$2.f16592f = 6;
                                    }
                                    break;
                                } while (((v) next2).f4273a != i2);
                                vVar2 = (v) next2;
                                if (vVar2 != null) {
                                    d0 d0Var12 = this.f16596a;
                                    int iB10 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    pagerState$animateScrollToPage$2.f16588a = this;
                                    pagerState$animateScrollToPage$2.f16592f = 6;
                                }
                                break;
                            }
                        }
                        ((w2) this.f16600f).setValue(null);
                        return Unit.f87273a;
                    }
                    return coroutineSingletons;
                case 2:
                case 4:
                case 6:
                    this = pagerState$animateScrollToPage$2.f16588a;
                    l.b(obj);
                    ((w2) this.f16600f).setValue(null);
                    return Unit.f87273a;
                case 3:
                    int i7 = pagerState$animateScrollToPage$2.b;
                    e eVar3 = pagerState$animateScrollToPage$2.f16588a;
                    try {
                        l.b(obj);
                        i2 = i7;
                        this = eVar3;
                        d0Var3 = this.f16596a;
                        list = d0Var3.i().f4270k;
                        it = list.iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            vVar = (v) next;
                            if (vVar != null) {
                                iB2 = kotlin.math.c.b(vVar.p * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                pagerState$animateScrollToPage$2.f16588a = this;
                                pagerState$animateScrollToPage$2.f16592f = 4;
                                if (d0Var3.f(i2, iB2, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                ((w2) this.f16600f).setValue(null);
                                return Unit.f87273a;
                            }
                            if (!list.isEmpty()) {
                                i3 = ((v) CollectionsKt.U(list)).p;
                                iB = kotlin.math.c.b(i3 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                pagerState$animateScrollToPage$2.f16588a = this;
                                pagerState$animateScrollToPage$2.b = i2;
                                pagerState$animateScrollToPage$2.f16589c = i3;
                                pagerState$animateScrollToPage$2.f16592f = 5;
                                if (d0Var3.f(i2, iB, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                                    it2 = this.f16596a.i().f4270k.iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                        } else {
                                            next2 = null;
                                        }
                                        vVar2 = (v) next2;
                                        if (vVar2 != null) {
                                            d0 d0Var13 = this.f16596a;
                                            int iB11 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                            pagerState$animateScrollToPage$2.f16588a = this;
                                            pagerState$animateScrollToPage$2.f16592f = 6;
                                        }
                                        break;
                                    } while (((v) next2).f4273a != i2);
                                    vVar2 = (v) next2;
                                    if (vVar2 != null) {
                                        d0 d0Var14 = this.f16596a;
                                        int iB12 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        pagerState$animateScrollToPage$2.f16588a = this;
                                        pagerState$animateScrollToPage$2.f16592f = 6;
                                    }
                                    break;
                                }
                                return coroutineSingletons;
                            }
                            ((w2) this.f16600f).setValue(null);
                            return Unit.f87273a;
                        } while (((v) next).f4273a != i2);
                        vVar = (v) next;
                        if (vVar != null) {
                            iB2 = kotlin.math.c.b(vVar.p * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            pagerState$animateScrollToPage$2.f16588a = this;
                            pagerState$animateScrollToPage$2.f16592f = 4;
                            if (d0Var3.f(i2, iB2, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            ((w2) this.f16600f).setValue(null);
                            return Unit.f87273a;
                        }
                        if (!list.isEmpty()) {
                            i3 = ((v) CollectionsKt.U(list)).p;
                            iB = kotlin.math.c.b(i3 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            pagerState$animateScrollToPage$2.f16588a = this;
                            pagerState$animateScrollToPage$2.b = i2;
                            pagerState$animateScrollToPage$2.f16589c = i3;
                            pagerState$animateScrollToPage$2.f16592f = 5;
                            if (d0Var3.f(i2, iB, pagerState$animateScrollToPage$2) == coroutineSingletons) {
                                it2 = this.f16596a.i().f4270k.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                    } else {
                                        next2 = null;
                                    }
                                    vVar2 = (v) next2;
                                    if (vVar2 != null) {
                                        d0 d0Var15 = this.f16596a;
                                        int iB13 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        pagerState$animateScrollToPage$2.f16588a = this;
                                        pagerState$animateScrollToPage$2.f16592f = 6;
                                    }
                                    break;
                                } while (((v) next2).f4273a != i2);
                                vVar2 = (v) next2;
                                if (vVar2 != null) {
                                    d0 d0Var16 = this.f16596a;
                                    int iB14 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    pagerState$animateScrollToPage$2.f16588a = this;
                                    pagerState$animateScrollToPage$2.f16592f = 6;
                                }
                                break;
                            }
                            return coroutineSingletons;
                        }
                        ((w2) this.f16600f).setValue(null);
                        return Unit.f87273a;
                    } catch (Throwable th) {
                        th = th;
                        this = eVar3;
                        ((w2) this.f16600f).setValue(null);
                        throw th;
                    }
                case 5:
                    int i8 = pagerState$animateScrollToPage$2.f16589c;
                    i2 = pagerState$animateScrollToPage$2.b;
                    e eVar4 = pagerState$animateScrollToPage$2.f16588a;
                    try {
                        l.b(obj);
                        i3 = i8;
                        this = eVar4;
                        it2 = this.f16596a.i().f4270k.iterator();
                        do {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                            } else {
                                next2 = null;
                            }
                            vVar2 = (v) next2;
                            if (vVar2 != null) {
                                d0 d0Var17 = this.f16596a;
                                int iB15 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                pagerState$animateScrollToPage$2.f16588a = this;
                                pagerState$animateScrollToPage$2.f16592f = 6;
                                break;
                            }
                            ((w2) this.f16600f).setValue(null);
                            return Unit.f87273a;
                        } while (((v) next2).f4273a != i2);
                        vVar2 = (v) next2;
                        if (vVar2 != null) {
                            d0 d0Var18 = this.f16596a;
                            int iB16 = kotlin.math.c.b(i4 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            pagerState$animateScrollToPage$2.f16588a = this;
                            pagerState$animateScrollToPage$2.f16592f = 6;
                            break;
                        }
                        ((w2) this.f16600f).setValue(null);
                        return Unit.f87273a;
                    } catch (Throwable th2) {
                        th = th2;
                        this = eVar4;
                        ((w2) this.f16600f).setValue(null);
                        throw th;
                    }
                default:
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final v g() {
        Object obj;
        u uVarI = this.f16596a.i();
        List list = uVarI.f4270k;
        int i2 = uVarI.f4272m;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                v vVar = (v) next;
                int iMin = Math.min(vVar.o + vVar.p, i2 - this.f16597c) - Math.max(vVar.o, 0);
                do {
                    Object next2 = it.next();
                    v vVar2 = (v) next2;
                    int iMin2 = Math.min(vVar2.o + vVar2.p, i2 - this.f16597c) - Math.max(vVar2.o, 0);
                    if (iMin < iMin2) {
                        next = next2;
                        iMin = iMin2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (v) obj;
    }

    public final int h() {
        return ((Number) ((w2) this.b).getValue()).intValue();
    }

    public final String toString() {
        return "PagerState(pageCount=" + ((Number) this.f16598d.getValue()).intValue() + ", currentPage=" + h() + ", currentPageOffset=" + ((Number) this.f16599e.getValue()).floatValue() + ')';
    }
}
