package in.swiggy.android.searchsuggestion;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64163a;
    public final /* synthetic */ g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f64164c;

    public /* synthetic */ b0(g0 g0Var, String str, int i2) {
        this.f64163a = i2;
        this.b = g0Var;
        this.f64164c = str;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0285  */
    /* JADX WARN: Code duplicated, block: B:123:0x028f  */
    /* JADX WARN: Code duplicated, block: B:125:0x029e  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:175:0x02a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x02a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:? A[LOOP:7: B:121:0x0289->B:179:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v16 java.lang.Object, still in use, count: 2, list:
          (r5v16 java.lang.Object) from 0x0055: PHI (r5 I:??) = (r5v12 java.lang.Object), (r5v16 java.lang.Object) binds: [B:17:0x0054, B:144:0x0055] A[DONT_GENERATE, DONT_INLINE]
          (r5v16 java.lang.Object) from 0x0047: CHECK_CAST (in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity) (r5v16 java.lang.Object)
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
    public final java.lang.Object invoke(java.lang.Object r31) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.searchsuggestion.b0.invoke(java.lang.Object):java.lang.Object");
    }
}
