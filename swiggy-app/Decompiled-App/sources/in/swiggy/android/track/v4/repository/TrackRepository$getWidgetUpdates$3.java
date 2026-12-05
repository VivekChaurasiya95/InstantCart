package in.swiggy.android.track.v4.repository;

import in.swiggy.android.track.v4.viewmodels.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.repository.TrackRepository$getWidgetUpdates$3", f = "TrackRepository.kt", l = {176, 183, 196, 219, 229, 244}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/track/v4/repository/i;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class TrackRepository$getWidgetUpdates$3 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.h f66942a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f66943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f66944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f66945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f66946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TrackOrderType f66947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k f66948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f66949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f66950j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ k f66951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ k f66952l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackRepository$getWidgetUpdates$3(boolean z, j jVar, String str, TrackOrderType trackOrderType, k kVar, boolean z2, String str2, k kVar2, k kVar3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f66944d = z;
        this.f66945e = jVar;
        this.f66946f = str;
        this.f66947g = trackOrderType;
        this.f66948h = kVar;
        this.f66949i = z2;
        this.f66950j = str2;
        this.f66951k = kVar2;
        this.f66952l = kVar3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackRepository$getWidgetUpdates$3 trackRepository$getWidgetUpdates$3 = new TrackRepository$getWidgetUpdates$3(this.f66944d, this.f66945e, this.f66946f, this.f66947g, this.f66948h, this.f66949i, this.f66950j, this.f66951k, this.f66952l, dVar);
        trackRepository$getWidgetUpdates$3.f66943c = obj;
        return trackRepository$getWidgetUpdates$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackRepository$getWidgetUpdates$3) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0054 A[PHI: r14
  0x0054: PHI (r14v4 kotlinx.coroutines.flow.h) = (r14v1 kotlinx.coroutines.flow.h), (r14v5 kotlinx.coroutines.flow.h) binds: [B:86:0x023e, B:18:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0095  */
    /* JADX WARN: Code duplicated, block: B:26:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d7 A[PHI: r0 r14
  0x00d7: PHI (r0v9 java.lang.Object) = (r0v2 java.lang.Object), (r0v42 java.lang.Object) binds: [B:10:0x0031, B:27:0x00d3] A[DONT_GENERATE, DONT_INLINE]
  0x00d7: PHI (r14v3 kotlinx.coroutines.flow.h) = (r14v0 kotlinx.coroutines.flow.h), (r14v4 kotlinx.coroutines.flow.h) binds: [B:10:0x0031, B:27:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0111  */
    /* JADX WARN: Code duplicated, block: B:39:0x0115  */
    /* JADX WARN: Code duplicated, block: B:42:0x013b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0156  */
    /* JADX WARN: Code duplicated, block: B:50:0x0162  */
    /* JADX WARN: Code duplicated, block: B:51:0x016b  */
    /* JADX WARN: Code duplicated, block: B:57:0x017c  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01fe A[LOOP:3: B:77:0x01f8->B:79:0x01fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x021f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x016e A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x023e -> B:19:0x0054). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.track.v4.repository.TrackRepository$getWidgetUpdates$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
