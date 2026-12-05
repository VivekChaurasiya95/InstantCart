package in.swiggy.android.widget.grid.compose;

import androidx.compose.runtime.u2;
import androidx.compose.runtime.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.compose.GridRowRendererKt$GridRow$6$1", f = "GridRowRenderer.kt", l = {226, 229, 232}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GridRowRendererKt$GridRow$6$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71459a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f71460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f71461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f71462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f71463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f71464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f71465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f71466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ y2 f71467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f71468k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f71469l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ u2 f71470m;
    public final /* synthetic */ y2 n;
    public final /* synthetic */ y2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridRowRendererKt$GridRow$6$1(j1 j1Var, int i2, androidx.compose.foundation.lazy.d0 d0Var, boolean z, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, y2 y2Var, androidx.compose.runtime.h1 h1Var3, androidx.compose.runtime.h1 h1Var4, u2 u2Var, y2 y2Var2, y2 y2Var3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f71461d = j1Var;
        this.f71462e = i2;
        this.f71463f = d0Var;
        this.f71464g = z;
        this.f71465h = h1Var;
        this.f71466i = h1Var2;
        this.f71467j = y2Var;
        this.f71468k = h1Var3;
        this.f71469l = h1Var4;
        this.f71470m = u2Var;
        this.n = y2Var2;
        this.o = y2Var3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GridRowRendererKt$GridRow$6$1(this.f71461d, this.f71462e, this.f71463f, this.f71464g, this.f71465h, this.f71466i, this.f71467j, this.f71468k, this.f71469l, this.f71470m, this.n, this.o, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GridRowRendererKt$GridRow$6$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b0 A[PHI: r10 r15
  0x00b0: PHI (r10v4 long) = (r10v1 long), (r10v3 long), (r10v5 long), (r10v5 long) binds: [B:32:0x009e, B:37:0x00af, B:42:0x00c5, B:48:0x00f1] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r15v27 int) = (r15v3 int), (r15v26 int), (r15v28 int), (r15v28 int) binds: [B:32:0x009e, B:37:0x00af, B:42:0x00c5, B:48:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd A[PHI: r10 r15
  0x00bd: PHI (r10v5 long) = (r10v4 long), (r10v7 long) binds: [B:39:0x00ba, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x00bd: PHI (r15v28 int) = (r15v27 int), (r15v29 int) binds: [B:39:0x00ba, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c5 -> B:38:0x00b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00f1 -> B:38:0x00b0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.grid.compose.GridRowRendererKt$GridRow$6$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
