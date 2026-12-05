package in.swiggy.address.v5.ui.common;

import androidx.compose.runtime.g1;
import com.appsflyer.attribution.RequestError;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.common.VerticalFlipTextKt$VerticalFlipText$1$1", f = "VerticalFlipText.kt", l = {RequestError.NO_DEV_KEY}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VerticalFlipTextKt$VerticalFlipText$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29017a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f29018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f29019d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalFlipTextKt$VerticalFlipText$1$1(int i2, List list, g1 g1Var, d dVar) {
        super(2, dVar);
        this.b = i2;
        this.f29018c = list;
        this.f29019d = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new VerticalFlipTextKt$VerticalFlipText$1$1(this.b, this.f29018c, this.f29019d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VerticalFlipTextKt$VerticalFlipText$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:12:0x0023). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.f29017a
            r2 = 1
            if (r1 == 0) goto L14
            if (r1 != r2) goto Ld
            kotlin.l.b(r6)
            goto L23
        Ld:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r5)
            r5 = 0
            return r5
        L14:
            kotlin.l.b(r6)
        L17:
            int r6 = r5.b
            long r3 = (long) r6
            r5.f29017a = r2
            java.lang.Object r6 = kotlinx.coroutines.n.l(r3, r5)
            if (r6 != r0) goto L23
            return r0
        L23:
            androidx.compose.runtime.g1 r6 = r5.f29019d
            androidx.compose.runtime.s2 r6 = (androidx.compose.runtime.s2) r6
            int r1 = r6.i()
            int r1 = r1 + r2
            java.util.List r3 = r5.f29018c
            int r3 = r3.size()
            int r1 = r1 % r3
            r6.j(r1)
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.address.v5.ui.common.VerticalFlipTextKt$VerticalFlipText$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
