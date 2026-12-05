package in.swiggy.android.imPdp.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpFragmentViewModel$prefetchRightItems$1", f = "IMPdpFragmentViewModel.kt", l = {600}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMPdpFragmentViewModel$prefetchRightItems$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52785a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f52786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f52787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f52788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f52789f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpFragmentViewModel$prefetchRightItems$1(h hVar, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f52788e = hVar;
        this.f52789f = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMPdpFragmentViewModel$prefetchRightItems$1(this.f52788e, this.f52789f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpFragmentViewModel$prefetchRightItems$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX WARN: Code duplicated, block: B:13:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0039 -> B:14:0x003c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x004c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.f52787d
            r2 = 0
            in.swiggy.android.imPdp.viewmodels.h r3 = r9.f52788e
            r4 = 1
            if (r1 == 0) goto L1c
            if (r1 != r4) goto L16
            int r1 = r9.f52786c
            int r5 = r9.b
            int r6 = r9.f52785a
            kotlin.l.b(r10)
            goto L3c
        L16:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r9)
            return r2
        L1c:
            kotlin.l.b(r10)
            int r10 = r3.f52872j
            int r10 = r10 + r4
            r1 = 0
            r6 = r10
            r5 = r1
        L25:
            int r10 = r9.f52789f
            if (r5 >= r10) goto L68
            int r1 = r6 + r5
            r9.f52785a = r6
            r9.b = r5
            r9.f52786c = r1
            r9.f52787d = r4
            r7 = 300(0x12c, double:1.48E-321)
            java.lang.Object r10 = kotlinx.coroutines.n.l(r7, r9)
            if (r10 != r0) goto L3c
            return r0
        L3c:
            androidx.databinding.ObservableArrayList r10 = r3.f52867e
            java.lang.Object r10 = kotlin.collections.CollectionsKt.W(r1, r10)
            boolean r1 = r10 instanceof in.swiggy.android.imPdp.viewmodels.u
            if (r1 == 0) goto L49
            in.swiggy.android.imPdp.viewmodels.u r10 = (in.swiggy.android.imPdp.viewmodels.u) r10
            goto L4a
        L49:
            r10 = r2
        L4a:
            if (r10 == 0) goto L66
            in.swiggy.android.tejas.feature.listing.l r1 = r10.O3
            if (r1 != 0) goto L66
            boolean r1 = r10.P4
            if (r1 == 0) goto L55
            goto L66
        L55:
            kotlinx.coroutines.u1 r1 = r10.j2
            if (r1 == 0) goto L60
            boolean r1 = r1.a()
            if (r1 != r4) goto L60
            goto L66
        L60:
            r10.P4 = r4
            r1 = 3
            in.swiggy.android.imPdp.viewmodels.u.F4(r10, r1)
        L66:
            int r5 = r5 + r4
            goto L25
        L68:
            kotlin.Unit r9 = kotlin.Unit.f87273a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.imPdp.viewmodels.IMPdpFragmentViewModel$prefetchRightItems$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
