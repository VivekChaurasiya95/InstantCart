package in.swiggy.android.imPdp.viewmodels;

import in.swiggy.android.instamart_base.product.InstamartProduct;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52928a = 1;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InstamartProduct f52929c;

    public /* synthetic */ p(u uVar, InstamartProduct instamartProduct) {
        this.b = uVar;
        this.f52929c = instamartProduct;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0298  */
    /* JADX WARN: Code duplicated, block: B:125:0x029d  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:128:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:130:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x0211  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v13 java.lang.Object, still in use, count: 2, list:
          (r6v13 java.lang.Object) from 0x01e4: PHI (r6 I:??) = (r6v3 java.lang.Object), (r6v13 java.lang.Object) binds: [B:75:0x01e3, B:136:0x01e4] A[DONT_GENERATE, DONT_INLINE]
          (r6v13 java.lang.Object) from 0x01d8: CHECK_CAST (in.swiggy.android.instamart_base.product.CalloutInfo) (r6v13 java.lang.Object)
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
            Method dump skipped, instruction units count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.imPdp.viewmodels.p.invoke():java.lang.Object");
    }

    public /* synthetic */ p(InstamartProduct instamartProduct, u uVar) {
        this.f52929c = instamartProduct;
        this.b = uVar;
    }
}
