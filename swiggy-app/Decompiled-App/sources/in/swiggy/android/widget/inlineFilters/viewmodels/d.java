package in.swiggy.android.widget.inlineFilters.viewmodels;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73598a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.facets.model.d f73599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.facets.model.e f73600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f73601e;

    public /* synthetic */ d(g gVar, in.swiggy.android.tejas.feature.listing.facets.model.e eVar, in.swiggy.android.tejas.feature.listing.facets.model.d dVar, int i2) {
        this.f73598a = 2;
        this.b = gVar;
        this.f73600d = eVar;
        this.f73599c = dVar;
        this.f73601e = i2;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v14 java.lang.Object, still in use, count: 2, list:
          (r7v14 java.lang.Object) from 0x0056: PHI (r7 I:??) = (r7v11 java.lang.Object), (r7v14 java.lang.Object) binds: [B:14:0x0055, B:62:0x0056] A[DONT_GENERATE, DONT_INLINE]
          (r7v14 java.lang.Object) from 0x0040: CHECK_CAST (in.swiggy.android.tejas.feature.listing.facets.model.Facet) (r7v14 java.lang.Object)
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
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.inlineFilters.viewmodels.d.invoke():java.lang.Object");
    }

    public /* synthetic */ d(g gVar, in.swiggy.android.tejas.feature.listing.facets.model.d dVar, in.swiggy.android.tejas.feature.listing.facets.model.e eVar, int i2, int i3) {
        this.f73598a = i3;
        this.b = gVar;
        this.f73599c = dVar;
        this.f73600d = eVar;
        this.f73601e = i2;
    }
}
