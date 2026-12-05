package in.swiggy.android.header_widget;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51782a;
    public final /* synthetic */ String b;

    public /* synthetic */ c(in.swiggy.android.services.appdebuglogs.a aVar, String str) {
        this.f51782a = 11;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x015a  */
    /* JADX WARN: Code duplicated, block: B:64:0x015e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0162  */
    /* JADX WARN: Code duplicated, block: B:67:0x0166  */
    /* JADX WARN: Code duplicated, block: B:72:0x016e  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v27 java.lang.Object, still in use, count: 2, list:
          (r2v27 java.lang.Object) from 0x0149: PHI (r2 I:??) = (r2v22 java.lang.Object), (r2v27 java.lang.Object) binds: [B:51:0x0148, B:151:0x0149] A[DONT_GENERATE, DONT_INLINE]
          (r2v27 java.lang.Object) from 0x0141: CHECK_CAST (in.swiggy.android.widget.discovery.facets.compose.kit.c) (r2v27 java.lang.Object)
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
    public final java.lang.Object invoke(java.lang.Object r36) {
        /*
            Method dump skipped, instruction units count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.header_widget.c.invoke(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ c(String str, int i2) {
        this.f51782a = i2;
        this.b = str;
    }

    public /* synthetic */ c(String str, in.swiggy.android.searchlandingkit.db.a aVar) {
        this.f51782a = 9;
        this.b = str;
    }
}
