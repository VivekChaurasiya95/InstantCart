package in.swiggy.android.accounts.servicelines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29641a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f29642c;

    public /* synthetic */ g(i iVar, r rVar, int i2) {
        this.f29641a = i2;
        this.b = iVar;
        this.f29642c = rVar;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x017e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0183  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v24 java.lang.Object, still in use, count: 2, list:
          (r2v24 java.lang.Object) from 0x017a: PHI (r2 I:??) = (r2v21 java.lang.Object), (r2v24 java.lang.Object) binds: [B:37:0x0178, B:115:0x017a] A[DONT_GENERATE, DONT_INLINE]
          (r2v24 java.lang.Object) from 0x0169: CHECK_CAST (in.swiggy.android.tejas.feature.order.history.model.a) (r2v24 java.lang.Object)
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
    public final java.lang.Object invoke(java.lang.Object r88) {
        /*
            Method dump skipped, instruction units count: 936
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.accounts.servicelines.g.invoke(java.lang.Object):java.lang.Object");
    }
}
