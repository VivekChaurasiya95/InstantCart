package in.swiggy.android.mxn.feature.habitforming;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.habitforming.FoodDiscoverMilestonesViewModel$startSequentialAnimation$1", f = "FoodDiscoverMilestonesViewModel.kt", l = {486}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FoodDiscoverMilestonesViewModel$startSequentialAnimation$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58873a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f58875d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoverMilestonesViewModel$startSequentialAnimation$1(b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f58875d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodDiscoverMilestonesViewModel$startSequentialAnimation$1(this.f58875d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoverMilestonesViewModel$startSequentialAnimation$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    /* JADX WARN: Code duplicated, block: B:14:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002f -> B:15:0x0043). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0040 -> B:15:0x0043). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x0045
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.f58874c
            r2 = 0
            r3 = 0
            r4 = 1
            in.swiggy.android.mxn.feature.habitforming.b r5 = r9.f58875d
            if (r1 == 0) goto L1b
            if (r1 != r4) goto L15
            int r1 = r9.b
            int r6 = r9.f58873a
            kotlin.l.b(r10)
            goto L43
        L15:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r9)
            return r2
        L1b:
            kotlin.l.b(r10)
            r5.getClass()
            int r10 = r5.f58887k
            r1 = r10
            r6 = r3
        L25:
            if (r6 >= r1) goto L45
            java.util.ArrayList r10 = r5.f58886j
            java.lang.Object r10 = kotlin.collections.CollectionsKt.W(r6, r10)
            in.swiggy.android.mxn.feature.habitforming.p r10 = (in.swiggy.android.mxn.feature.habitforming.p) r10
            if (r10 == 0) goto L43
            r5.V3(r10)
            r9.f58873a = r6
            r9.b = r1
            r9.f58874c = r4
            r7 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r10 = kotlinx.coroutines.n.l(r7, r9)
            if (r10 != r0) goto L43
            return r0
        L43:
            int r6 = r6 + r4
            goto L25
        L45:
            java.util.ArrayList r9 = r5.f58886j
            java.lang.Object r9 = r9.get(r3)
            r9.getClass()
            in.swiggy.android.mxn.feature.habitforming.p r9 = (in.swiggy.android.mxn.feature.habitforming.p) r9
            r5.V3(r9)
            android.content.SharedPreferences r9 = r5.r
            if (r9 == 0) goto L67
            android.content.SharedPreferences$Editor r9 = r9.edit()
            java.lang.String r10 = "milestone_animation_shown"
            android.content.SharedPreferences$Editor r9 = r9.putBoolean(r10, r4)
            r9.apply()
            kotlin.Unit r9 = kotlin.Unit.f87273a
            return r9
        L67:
            java.lang.String r9 = "sharedPreferences"
            kotlin.jvm.internal.Intrinsics.l(r9)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.mxn.feature.habitforming.FoodDiscoverMilestonesViewModel$startSequentialAnimation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
