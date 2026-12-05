package in.swiggy.android.accounts.servicelines;

import in.swiggy.android.tejas.oldapi.models.order.Order;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29643a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Order f29644c;

    public /* synthetic */ h(i iVar, Order order, int i2) {
        this.f29643a = i2;
        this.b = iVar;
        this.f29644c = order;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0121  */
    /* JADX WARN: Code duplicated, block: B:33:0x0126  */
    /* JADX WARN: Code duplicated, block: B:36:0x012b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0131  */
    /* JADX WARN: Code duplicated, block: B:40:0x0148  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v14 java.lang.Object, still in use, count: 2, list:
          (r1v14 java.lang.Object) from 0x011d: PHI (r1 I:??) = (r1v6 java.lang.Object), (r1v14 java.lang.Object) binds: [B:29:0x011c, B:58:0x011d] A[DONT_GENERATE, DONT_INLINE]
          (r1v14 java.lang.Object) from 0x0113: CHECK_CAST (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h$b) (r1v14 java.lang.Object)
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
    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
        /*
            Method dump skipped, instruction units count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.accounts.servicelines.h.invoke():java.lang.Object");
    }

    public /* synthetic */ h(Order order, i iVar, int i2) {
        this.f29643a = i2;
        this.f29644c = order;
        this.b = iVar;
    }
}
