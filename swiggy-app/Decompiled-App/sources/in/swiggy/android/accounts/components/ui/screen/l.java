package in.swiggy.android.accounts.components.ui.screen;

import androidx.compose.foundation.lazy.d0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29554a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f29555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f29556d;

    public /* synthetic */ l(d0 d0Var, float f2, int i2, int i3) {
        this.f29554a = i3;
        this.b = d0Var;
        this.f29555c = f2;
        this.f29556d = i2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v9 java.lang.Object, still in use, count: 2, list:
          (r13v9 java.lang.Object) from 0x0033: PHI (r13 I:??) = (r13v3 java.lang.Object), (r13v9 java.lang.Object) binds: [B:10:0x0032, B:19:0x0033] A[DONT_GENERATE, DONT_INLINE]
          (r13v9 java.lang.Object) from 0x002b: CHECK_CAST (androidx.compose.foundation.lazy.v) (r13v9 java.lang.Object)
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
    public final java.lang.Object invoke(java.lang.Object r13) {
        /*
            r12 = this;
            int r0 = r12.f29554a
            int r1 = r12.f29556d
            float r2 = r12.f29555c
            androidx.compose.foundation.lazy.d0 r12 = r12.b
            switch(r0) {
                case 0: goto L9d;
                default: goto Lb;
            }
        Lb:
            r3 = r13
            androidx.compose.ui.node.h0 r3 = (androidx.compose.ui.node.h0) r3
            r3.getClass()
            r3.a()
            androidx.compose.foundation.lazy.u r12 = r12.i()
            java.util.List r12 = r12.f4270k
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L20:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L32
            java.lang.Object r13 = r12.next()
            r0 = r13
            androidx.compose.foundation.lazy.v r0 = (androidx.compose.foundation.lazy.v) r0
            int r0 = r0.f4273a
            if (r0 != r1) goto L20
            goto L33
        L32:
            r13 = 0
        L33:
            androidx.compose.foundation.lazy.v r13 = (androidx.compose.foundation.lazy.v) r13
            if (r13 != 0) goto L3a
            kotlin.Unit r12 = kotlin.Unit.f87273a
            goto L9c
        L3a:
            int r12 = r13.o
            float r12 = (float) r12
            float r13 = r12 + r2
            long r0 = androidx.compose.ui.graphics.a0.f7009e
            androidx.compose.ui.graphics.a0 r4 = new androidx.compose.ui.graphics.a0
            r4.<init>(r0)
            r0 = 4293980405(0xfff0f0f5, double:2.121508202E-314)
            long r0 = androidx.compose.ui.graphics.i0.c(r0)
            androidx.compose.ui.graphics.a0 r5 = new androidx.compose.ui.graphics.a0
            r5.<init>(r0)
            androidx.compose.ui.graphics.a0[] r0 = new androidx.compose.ui.graphics.a0[]{r4, r5}
            java.util.List r0 = kotlin.collections.a0.j(r0)
            r1 = 8
            androidx.compose.ui.graphics.m0 r4 = com.moengage.pushbase.a.W(r0, r12, r13, r1)
            r13 = 0
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            long r0 = (long) r13
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r12 = (long) r12
            r5 = 32
            long r0 = r0 << r5
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r12 & r6
            long r12 = r12 | r0
            androidx.compose.ui.graphics.drawscope.b r0 = r3.f7814a
            long r0 = r0.h()
            long r0 = r0 >> r5
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r8 = (long) r2
            long r0 = r0 << r5
            long r5 = r8 & r6
            long r7 = r0 | r5
            r10 = 0
            r11 = 120(0x78, float:1.68E-43)
            r9 = 0
            r5 = r12
            androidx.compose.ui.graphics.drawscope.d.A(r3, r4, r5, r7, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f87273a
        L9c:
            return r12
        L9d:
            androidx.compose.ui.draw.d r13 = (androidx.compose.ui.draw.d) r13
            r13.getClass()
            in.swiggy.android.accounts.components.ui.screen.l r0 = new in.swiggy.android.accounts.components.ui.screen.l
            r3 = 1
            r0.<init>(r12, r2, r1, r3)
            androidx.appcompat.app.w r12 = r13.b(r0)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.accounts.components.ui.screen.l.invoke(java.lang.Object):java.lang.Object");
    }
}
