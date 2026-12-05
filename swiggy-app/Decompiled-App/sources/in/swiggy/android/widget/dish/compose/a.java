package in.swiggy.android.widget.dish.compose;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70734a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y b;

    public /* synthetic */ a(in.swiggy.android.widget.compose.kit.y yVar, int i2) {
        this.f70734a = i2;
        this.b = yVar;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0164  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v26 java.lang.Object, still in use, count: 2, list:
          (r0v26 java.lang.Object) from 0x0160: PHI (r0 I:??) = (r0v23 java.lang.Object), (r0v26 java.lang.Object) binds: [B:46:0x015f, B:86:0x0160] A[DONT_GENERATE, DONT_INLINE]
          (r0v26 java.lang.Object) from 0x0150: CHECK_CAST (java.lang.String) (r0v26 java.lang.Object)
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
    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.dish.compose.a.invoke(java.lang.Object):java.lang.Object");
    }
}
