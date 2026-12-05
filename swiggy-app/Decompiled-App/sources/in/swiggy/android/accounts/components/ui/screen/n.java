package in.swiggy.android.accounts.components.ui.screen;

import androidx.compose.foundation.lazy.d0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29560a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f29561c;

    public /* synthetic */ n(d0 d0Var, int i2, int i3) {
        this.f29560a = i3;
        this.b = d0Var;
        this.f29561c = i2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 java.lang.Object, still in use, count: 2, list:
          (r0v7 java.lang.Object) from 0x006a: PHI (r0 I:??) = (r0v4 java.lang.Object), (r0v7 java.lang.Object) binds: [B:25:0x0069, B:41:0x006a] A[DONT_GENERATE, DONT_INLINE]
          (r0v7 java.lang.Object) from 0x0062: CHECK_CAST (androidx.compose.foundation.lazy.v) (r0v7 java.lang.Object)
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
            r6 = this;
            int r0 = r6.f29560a
            r1 = 1
            r2 = 0
            r3 = 0
            int r4 = r6.f29561c
            androidx.compose.foundation.lazy.d0 r6 = r6.b
            switch(r0) {
                case 0: goto L75;
                case 1: goto L4b;
                default: goto Lc;
            }
        Lc:
            androidx.compose.foundation.lazy.u r6 = r6.i()
            int r0 = r6.f4272m
            int r5 = r6.f4271l
            int r0 = r0 - r5
            java.util.List r5 = r6.f4270k
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r5)
            androidx.compose.foundation.lazy.v r5 = (androidx.compose.foundation.lazy.v) r5
            if (r5 == 0) goto L28
            int r3 = r5.p
            int r6 = r6.q
            int r3 = r3 + r6
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L28:
            if (r3 == 0) goto L2e
            int r2 = r3.intValue()
        L2e:
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r4 > r1) goto L33
            goto L46
        L33:
            if (r0 <= 0) goto L44
            if (r2 > 0) goto L38
            goto L44
        L38:
            float r0 = (float) r0
            int r2 = r2 * r4
            float r1 = (float) r2
            float r0 = r0 / r1
            float r1 = (float) r4
            float r1 = r6 / r1
            float r6 = kotlin.ranges.r.c(r0, r1, r6)
            goto L46
        L44:
            float r0 = (float) r4
            float r6 = r6 / r0
        L46:
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            return r6
        L4b:
            androidx.compose.foundation.lazy.u r6 = r6.i()
            java.util.List r6 = r6.f4270k
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L57:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r6.next()
            r1 = r0
            androidx.compose.foundation.lazy.v r1 = (androidx.compose.foundation.lazy.v) r1
            int r1 = r1.f4273a
            if (r1 != r4) goto L57
            goto L6a
        L69:
            r0 = r3
        L6a:
            androidx.compose.foundation.lazy.v r0 = (androidx.compose.foundation.lazy.v) r0
            if (r0 == 0) goto L74
            int r6 = r0.p
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
        L74:
            return r3
        L75:
            androidx.compose.foundation.lazy.z r6 = r6.f3759e
            int r0 = r6.a()
            if (r0 > r1) goto L8b
            int r0 = r6.a()
            if (r0 != r1) goto L8a
            int r6 = r6.b()
            if (r6 < r4) goto L8a
            goto L8b
        L8a:
            r1 = r2
        L8b:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.accounts.components.ui.screen.n.invoke():java.lang.Object");
    }
}
