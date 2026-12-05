package in.swiggy.android.track.v4.data.orderitemscallout.transformer;

import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.superbutton.transformer.a f66567a;
    public final GridPaddingTransformer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsTransformer f66568c;

    public a(in.swiggy.android.tejas.feature.superbutton.transformer.a aVar, GridPaddingTransformer gridPaddingTransformer, AnalyticsTransformer analyticsTransformer) {
        this.f66567a = aVar;
        this.b = gridPaddingTransformer;
        this.f66568c = analyticsTransformer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v14, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.util.ArrayList] */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 in.swiggy.android.track.v4.data.orderitemscallout.model.c, still in use, count: 2, list:
          (r4v1 in.swiggy.android.track.v4.data.orderitemscallout.model.c) from 0x0147: MOVE (r20v0 in.swiggy.android.track.v4.data.orderitemscallout.model.c) = (r4v1 in.swiggy.android.track.v4.data.orderitemscallout.model.c) (LINE:328)
          (r4v1 in.swiggy.android.track.v4.data.orderitemscallout.model.c) from 0x005a: PHI (r4v7 in.swiggy.android.track.v4.data.orderitemscallout.model.c) = 
          (r4v1 in.swiggy.android.track.v4.data.orderitemscallout.model.c)
          (r4v8 in.swiggy.android.track.v4.data.orderitemscallout.model.c)
         binds: [B:15:0x0049, B:44:0x012e] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final java.lang.Object transform(java.lang.Object r41) {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.track.v4.data.orderitemscallout.transformer.a.transform(java.lang.Object):java.lang.Object");
    }
}
