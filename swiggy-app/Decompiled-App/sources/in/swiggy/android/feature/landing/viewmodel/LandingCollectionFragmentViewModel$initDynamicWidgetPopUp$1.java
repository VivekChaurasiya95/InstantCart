package in.swiggy.android.feature.landing.viewmodel;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.landing.viewmodel.LandingCollectionFragmentViewModel$initDynamicWidgetPopUp$1", f = "LandingCollectionFragmentViewModel.kt", l = {1404}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionFragmentViewModel$initDynamicWidgetPopUp$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f49326a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.pageconfig.f f49327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f49328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f49329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f49330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u f49331g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionFragmentViewModel$initDynamicWidgetPopUp$1(List list, u uVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f49330f = list;
        this.f49331g = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionFragmentViewModel$initDynamicWidgetPopUp$1(this.f49330f, this.f49331g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionFragmentViewModel$initDynamicWidgetPopUp$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    /* JADX WARN: Code duplicated, block: B:17:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x003d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:? A[LOOP:0: B:9:0x002c->B:28:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0057 -> B:18:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x006d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.f49329e
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L16
            int r1 = r8.f49328d
            in.swiggy.android.tejas.feature.home.model.pageconfig.f r4 = r8.f49327c
            java.util.Iterator r5 = r8.b
            in.swiggy.android.feature.landing.viewmodel.u r6 = r8.f49326a
            kotlin.l.b(r9)
            goto L5a
        L16:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            return r2
        L1c:
            kotlin.l.b(r9)
            java.util.List r9 = r8.f49330f
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
            r1 = 0
            in.swiggy.android.feature.landing.viewmodel.u r4 = r8.f49331g
            r5 = r9
            r6 = r4
        L2c:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L73
            java.lang.Object r9 = r5.next()
            r4 = r9
            in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig r4 = (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig) r4
            boolean r9 = r4 instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.f
            if (r9 == 0) goto L2c
            r9 = r4
            in.swiggy.android.tejas.feature.home.model.pageconfig.f r9 = (in.swiggy.android.tejas.feature.home.model.pageconfig.f) r9
            java.lang.String r7 = r6.Y1
            r9.y(r7)
            in.swiggy.android.fragments.dynamicwidget.k r7 = r6.s4
            if (r7 == 0) goto L6d
            r8.f49326a = r6
            r8.b = r5
            r8.f49327c = r9
            r8.f49328d = r1
            r8.f49329e = r3
            java.lang.Object r9 = r7.a(r9, r8)
            if (r9 != r0) goto L5a
            return r0
        L5a:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L2c
            in.swiggy.android.feature.landing.navigation.b r9 = new in.swiggy.android.feature.landing.navigation.b
            in.swiggy.android.tejas.feature.home.model.pageconfig.f r4 = (in.swiggy.android.tejas.feature.home.model.pageconfig.f) r4
            r9.<init>(r4)
            r6.h4(r9)
            goto L2c
        L6d:
            java.lang.String r8 = "dynamicWidgetDataManger"
            kotlin.jvm.internal.Intrinsics.l(r8)
            throw r2
        L73:
            kotlin.Unit r8 = kotlin.Unit.f87273a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.feature.landing.viewmodel.LandingCollectionFragmentViewModel$initDynamicWidgetPopUp$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
