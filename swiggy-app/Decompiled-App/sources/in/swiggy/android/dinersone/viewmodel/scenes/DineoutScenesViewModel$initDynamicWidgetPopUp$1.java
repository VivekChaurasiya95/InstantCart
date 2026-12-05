package in.swiggy.android.dinersone.viewmodel.scenes;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dinersone.viewmodel.scenes.DineoutScenesViewModel$initDynamicWidgetPopUp$1", f = "DineoutScenesViewModel.kt", l = {693}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutScenesViewModel$initDynamicWidgetPopUp$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f41585a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.pageconfig.f f41586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f41589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f41590g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutScenesViewModel$initDynamicWidgetPopUp$1(i iVar, List list, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f41589f = list;
        this.f41590g = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DineoutScenesViewModel$initDynamicWidgetPopUp$1(this.f41590g, this.f41589f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutScenesViewModel$initDynamicWidgetPopUp$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX WARN: Code duplicated, block: B:15:0x004a  */
    /* JADX WARN: Code duplicated, block: B:17:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0077  */
    /* JADX WARN: Code duplicated, block: B:26:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:? A[LOOP:0: B:9:0x002d->B:28:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0058 -> B:18:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0077
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.f41588e
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L17
            int r1 = r11.f41587d
            in.swiggy.android.tejas.feature.home.model.pageconfig.f r5 = r11.f41586c
            java.util.Iterator r6 = r11.b
            in.swiggy.android.dinersone.viewmodel.scenes.i r7 = r11.f41585a
            kotlin.l.b(r12)
            goto L5b
        L17:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r11)
            return r2
        L1d:
            kotlin.l.b(r12)
            java.util.List r12 = r11.f41589f
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
            in.swiggy.android.dinersone.viewmodel.scenes.i r1 = r11.f41590g
            r6 = r12
            r7 = r1
            r1 = r4
        L2d:
            boolean r12 = r6.hasNext()
            if (r12 == 0) goto L7d
            java.lang.Object r12 = r6.next()
            r5 = r12
            in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig r5 = (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig) r5
            boolean r12 = r5 instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.f
            if (r12 == 0) goto L2d
            r12 = r5
            in.swiggy.android.tejas.feature.home.model.pageconfig.f r12 = (in.swiggy.android.tejas.feature.home.model.pageconfig.f) r12
            java.lang.String r8 = r7.f41619d
            r12.y(r8)
            in.swiggy.android.fragments.dynamicwidget.k r8 = r7.Z
            if (r8 == 0) goto L77
            r11.f41585a = r7
            r11.b = r6
            r11.f41586c = r12
            r11.f41587d = r1
            r11.f41588e = r3
            java.lang.Object r12 = r8.a(r12, r11)
            if (r12 != r0) goto L5b
            return r0
        L5b:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L2d
            androidx.lifecycle.MediatorLiveData r12 = r7.y
            in.swiggy.android.commons.utils.l r8 = new in.swiggy.android.commons.utils.l
            in.swiggy.android.mndutils.navigation.d r9 = new in.swiggy.android.mndutils.navigation.d
            in.swiggy.android.tejas.feature.home.model.pageconfig.f r5 = (in.swiggy.android.tejas.feature.home.model.pageconfig.f) r5
            in.swiggy.android.commons.utils.imageutil.BusinessLine r10 = in.swiggy.android.commons.utils.imageutil.BusinessLine.Events
            r9.<init>(r5, r10, r4)
            r8.<init>(r9)
            r12.setValue(r8)
            goto L2d
        L77:
            java.lang.String r11 = "dynamicWidgetDataManger"
            kotlin.jvm.internal.Intrinsics.l(r11)
            throw r2
        L7d:
            kotlin.Unit r11 = kotlin.Unit.f87273a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.dinersone.viewmodel.scenes.DineoutScenesViewModel$initDynamicWidgetPopUp$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
