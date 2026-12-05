package com.swiggy.android.dw.state;

import com.google.android.exoplayer2.util.r;
import com.swiggy.android.dw.schema.model.v2.l;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26321a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f26325f;

    public c(l lVar, com.swiggy.android.dw.schema.model.v2.state.c cVar, r rVar, d0 d0Var, Ref$ObjectRef ref$ObjectRef, q0 q0Var) {
        this.f26321a = 0;
        this.b = lVar;
        this.f26322c = cVar;
        this.f26323d = rVar;
        this.f26324e = ref$ObjectRef;
        this.f26325f = q0Var;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x039c  */
    /* JADX WARN: Code duplicated, block: B:165:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:166:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:254:0x05be  */
    /* JADX WARN: Code duplicated, block: B:255:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:270:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:326:0x078f  */
    /* JADX WARN: Code duplicated, block: B:327:0x0794  */
    /* JADX WARN: Code duplicated, block: B:424:0x09fa  */
    /* JADX WARN: Code duplicated, block: B:464:0x0ab5  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v87 java.lang.Object, still in use, count: 2, list:
          (r3v87 java.lang.Object) from 0x05ba: PHI (r3 I:??) = (r3v84 java.lang.Object), (r3v87 java.lang.Object) binds: [B:251:0x05b9, B:558:0x05ba] A[DONT_GENERATE, DONT_INLINE]
          (r3v87 java.lang.Object) from 0x05b0: CHECK_CAST (in.swiggy.android.tejas.feature.listing.facets.model.n) (r3v87 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kotlinx.coroutines.flow.h
    public final java.lang.Object emit(java.lang.Object r30, kotlin.coroutines.d r31) {
        /*
            Method dump skipped, instruction units count: 3232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.android.dw.state.c.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f26321a = i2;
        this.b = obj;
        this.f26322c = obj2;
        this.f26323d = obj3;
        this.f26324e = obj4;
        this.f26325f = obj5;
    }
}
