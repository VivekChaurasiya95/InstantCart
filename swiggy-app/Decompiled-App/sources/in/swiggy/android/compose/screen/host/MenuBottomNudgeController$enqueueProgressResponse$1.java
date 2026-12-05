package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuBottomNudgeController$enqueueProgressResponse$1", f = "MenuBottomNudgeController.kt", l = {514}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuBottomNudgeController$enqueueProgressResponse$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34093a;
    public final /* synthetic */ rg b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z7 f34094c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuBottomNudgeController$enqueueProgressResponse$1(rg rgVar, z7 z7Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = rgVar;
        this.f34094c = z7Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuBottomNudgeController$enqueueProgressResponse$1(this.b, this.f34094c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuBottomNudgeController$enqueueProgressResponse$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0029 -> B:13:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.f34093a
            r2 = 0
            in.swiggy.android.compose.screen.host.z7 r3 = r6.f34094c
            r4 = 1
            if (r1 == 0) goto L16
            if (r1 != r4) goto L10
            kotlin.l.b(r7)
            goto L2c
        L10:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r6)
            return r2
        L16:
            kotlin.l.b(r7)
            in.swiggy.android.compose.screen.host.rg r7 = r6.b
        L1b:
            if (r7 == 0) goto L31
            in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant r1 = r7.f35531a
            in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails r5 = r7.b
            in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails r7 = r7.f35532c
            r6.f34093a = r4
            java.lang.Object r7 = in.swiggy.android.compose.screen.host.z7.a(r3, r1, r5, r7, r6)
            if (r7 != r0) goto L2c
            return r0
        L2c:
            in.swiggy.android.compose.screen.host.rg r7 = r3.t
            r3.t = r2
            goto L1b
        L31:
            kotlin.Unit r6 = kotlin.Unit.f87273a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.screen.host.MenuBottomNudgeController$enqueueProgressResponse$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
