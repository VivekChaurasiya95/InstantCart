package in.swiggy.android.track.deliveryInstructions;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66280a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f66280a = i2;
        this.b = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v12 in.swiggy.android.composer.feature.deliveryInstructions.data.e, still in use, count: 2, list:
          (r8v12 in.swiggy.android.composer.feature.deliveryInstructions.data.e) from 0x008b: IGET (r8v12 in.swiggy.android.composer.feature.deliveryInstructions.data.e) A[WRAPPED] (LINE:140) in.swiggy.android.composer.feature.deliveryInstructions.data.e.a java.lang.String
          (r8v12 in.swiggy.android.composer.feature.deliveryInstructions.data.e) from 0x0095: PHI (r8 I:??) = 
          (r8v7 in.swiggy.android.composer.feature.deliveryInstructions.data.e)
          (r8v12 in.swiggy.android.composer.feature.deliveryInstructions.data.e)
         binds: [B:32:0x0094, B:64:0x0095] A[DONT_GENERATE, DONT_INLINE]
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
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.track.deliveryInstructions.a.invoke():java.lang.Object");
    }
}
