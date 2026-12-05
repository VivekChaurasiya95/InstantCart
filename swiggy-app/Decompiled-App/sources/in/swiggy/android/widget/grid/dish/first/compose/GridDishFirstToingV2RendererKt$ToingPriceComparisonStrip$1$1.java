package in.swiggy.android.widget.grid.dish.first.compose;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.y2;
import com.google.mlkit.genai.common.GenAiException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.dish.first.compose.GridDishFirstToingV2RendererKt$ToingPriceComparisonStrip$1$1", f = "GridDishFirstToingV2Renderer.kt", l = {493, 500, GenAiException.ErrorCode.NOT_ENOUGH_DISK_SPACE, 506, 507, 515, 515}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GridDishFirstToingV2RendererKt$ToingPriceComparisonStrip$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71846a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Throwable f71847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f71848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.f0 f71849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f71850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f71851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y2 f71852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g1 f71853i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridDishFirstToingV2RendererKt$ToingPriceComparisonStrip$1$1(in.swiggy.android.widget.grid.dish.first.compose.kit.f0 f0Var, androidx.compose.animation.core.b bVar, float f2, y2 y2Var, g1 g1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f71849e = f0Var;
        this.f71850f = bVar;
        this.f71851g = f2;
        this.f71852h = y2Var;
        this.f71853i = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GridDishFirstToingV2RendererKt$ToingPriceComparisonStrip$1$1(this.f71849e, this.f71850f, this.f71851g, this.f71852h, this.f71853i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GridDishFirstToingV2RendererKt$ToingPriceComparisonStrip$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042 A[PHI: r2 r4 r9 r13 r16
  0x0042: PHI (r2v7 long) = (r2v6 long), (r2v11 long) binds: [B:15:0x003f, B:54:0x0102] A[DONT_GENERATE, DONT_INLINE]
  0x0042: PHI (r4v6 int) = (r4v5 int), (r4v11 int) binds: [B:15:0x003f, B:54:0x0102] A[DONT_GENERATE, DONT_INLINE]
  0x0042: PHI (r9v1 int) = (r9v0 int), (r9v6 int) binds: [B:15:0x003f, B:54:0x0102] A[DONT_GENERATE, DONT_INLINE]
  0x0042: PHI (r13v2 int) = (r13v1 int), (r13v3 int) binds: [B:15:0x003f, B:54:0x0102] A[DONT_GENERATE, DONT_INLINE]
  0x0042: PHI (r16v2 int) = (r16v1 int), (r16v3 int) binds: [B:15:0x003f, B:54:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:61:0x012a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0138  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ad A[EXC_TOP_SPLITTER, PHI: r1 r2 r4 r9
  0x00ad: PHI (r1v11 int) = (r1v0 int), (r1v15 int) binds: [B:21:0x0056, B:42:0x00a9] A[DONT_GENERATE, DONT_INLINE]
  0x00ad: PHI (r2v12 long) = (r2v4 long), (r2v16 long) binds: [B:21:0x0056, B:42:0x00a9] A[DONT_GENERATE, DONT_INLINE]
  0x00ad: PHI (r4v12 int) = (r4v3 int), (r4v16 int) binds: [B:21:0x0056, B:42:0x00a9] A[DONT_GENERATE, DONT_INLINE]
  0x00ad: PHI (r9v7 int) = (r9v0 int), (r9v8 int) binds: [B:21:0x0056, B:42:0x00a9] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x012a -> B:62:0x012d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.grid.dish.first.compose.GridDishFirstToingV2RendererKt$ToingPriceComparisonStrip$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
