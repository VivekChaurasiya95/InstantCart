package in.swiggy.android.feature.filters.viewmodel;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48788a = 0;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.activityservices.impl.d f48789c;

    public /* synthetic */ g(in.swiggy.android.activityservices.impl.d dVar, h hVar) {
        this.f48789c = dVar;
        this.b = hVar;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v14 java.lang.Object, still in use, count: 2, list:
          (r6v14 java.lang.Object) from 0x014c: PHI (r6 I:??) = (r6v5 java.lang.Object), (r6v14 java.lang.Object) binds: [B:69:0x014b, B:132:0x014c] A[DONT_GENERATE, DONT_INLINE]
          (r6v14 java.lang.Object) from 0x013c: CHECK_CAST (in.swiggy.android.tejas.oldapi.models.listing.b) (r6v14 java.lang.Object)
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
            Method dump skipped, instruction units count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.feature.filters.viewmodel.g.invoke():java.lang.Object");
    }

    public /* synthetic */ g(h hVar, in.swiggy.android.activityservices.impl.d dVar) {
        this.b = hVar;
        this.f48789c = dVar;
    }
}
