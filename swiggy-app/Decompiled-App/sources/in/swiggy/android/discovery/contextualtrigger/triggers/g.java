package in.swiggy.android.discovery.contextualtrigger.triggers;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41739a = 0;
    public Object b;

    public g(in.swiggy.android.discovery.pageskeleton.datamanager.b bVar) {
        bVar.getClass();
        this.b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v5 java.lang.Object, still in use, count: 2, list:
          (r1v5 java.lang.Object) from 0x002f: PHI (r1 I:??) = (r1v2 java.lang.Object), (r1v5 java.lang.Object) binds: [B:12:0x002e, B:27:0x002f] A[DONT_GENERATE, DONT_INLINE]
          (r1v5 java.lang.Object) from 0x0027: CHECK_CAST (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) (r1v5 java.lang.Object)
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
    public final java.util.List a() {
        /*
            r3 = this;
            int r0 = r3.f41739a
            switch(r0) {
                case 0: goto L48;
                default: goto L5;
            }
        L5:
            java.lang.Object r3 = r3.b
            in.swiggy.android.discovery.pageskeleton.datamanager.b r3 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) r3
            in.swiggy.android.discovery.datamanager.c r3 = (in.swiggy.android.discovery.datamanager.c) r3
            in.swiggy.android.tejas.feature.discovery.pageskeleton.model.i r3 = r3.j()
            java.util.List r3 = r3.g()
            r0 = 0
            if (r3 == 0) goto L38
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L1c:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r3.next()
            r2 = r1
            in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity r2 = (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) r2
            boolean r2 = r2 instanceof in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.ContextualTriggerGroupedEntity
            if (r2 == 0) goto L1c
            goto L2f
        L2e:
            r1 = r0
        L2f:
            in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity r1 = (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) r1
            if (r1 == 0) goto L38
            java.lang.Object r3 = r1.getData()
            goto L39
        L38:
            r3 = r0
        L39:
            boolean r1 = r3 instanceof in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.GroupedContextualTrigger
            if (r1 == 0) goto L40
            in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.GroupedContextualTrigger r3 = (in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.GroupedContextualTrigger) r3
            goto L41
        L40:
            r3 = r0
        L41:
            if (r3 == 0) goto L47
            java.util.List r0 = r3.getContextualTriggers()
        L47:
            return r0
        L48:
            java.lang.Object r3 = r3.b
            java.util.List r3 = (java.util.List) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.contextualtrigger.triggers.g.a():java.util.List");
    }

    public final void b(List list) {
        switch (this.f41739a) {
            case 0:
                this.b = list;
                break;
        }
    }

    public /* synthetic */ g() {
    }

    private final void c(List list) {
    }
}
