package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", l = {215, 415}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "Lkotlinx/coroutines/flow/h;", "downstream", "", "<anonymous>", "(Lkotlinx/coroutines/d0;Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class FlowKt__DelayKt$debounceInternal$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.channels.e f87797a;
    public Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ref$LongRef f87798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ kotlinx.coroutines.d0 f87800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ h f87801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.grid.open.item.v4.compose.o f87802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f87803h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1(in.swiggy.android.widget.grid.open.item.v4.compose.o oVar, g gVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f87802g = oVar;
        this.f87803h = gVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(this.f87802g, this.f87803h, (kotlin.coroutines.d) obj3);
        flowKt__DelayKt$debounceInternal$1.f87800e = (kotlinx.coroutines.d0) obj;
        flowKt__DelayKt$debounceInternal$1.f87801f = (h) obj2;
        return flowKt__DelayKt$debounceInternal$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    /* JADX WARN: Code duplicated, block: B:27:0x0095 A[PHI: r4 r9 r10
  0x0095: PHI (r4v2 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r4v4 kotlin.jvm.internal.Ref$ObjectRef)
  (r4v5 kotlin.jvm.internal.Ref$ObjectRef)
  (r4v5 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:26:0x0092, B:15:0x005f, B:18:0x0077] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r9v3 kotlinx.coroutines.channels.e) = (r9v14 kotlinx.coroutines.channels.e), (r9v15 kotlinx.coroutines.channels.e), (r9v15 kotlinx.coroutines.channels.e) binds: [B:26:0x0092, B:15:0x005f, B:18:0x0077] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r10v2 kotlin.jvm.internal.Ref$LongRef) = 
  (r10v4 kotlin.jvm.internal.Ref$LongRef)
  (r10v6 kotlin.jvm.internal.Ref$LongRef)
  (r10v6 kotlin.jvm.internal.Ref$LongRef)
 binds: [B:26:0x0092, B:15:0x005f, B:18:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
