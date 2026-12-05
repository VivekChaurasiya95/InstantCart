package in.swiggy.android.widget.stacked.widget.compose.factory;

import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.widget.stacked.widget.compose.kit.StackedTabLoadState;
import in.swiggy.android.widget.stacked.widget.compose.kit.q;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.w1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.stacked.widget.compose.factory.StackedWidgetComposeViewModel$loadTabIfRequired$1", f = "StackedWidgetComposeViewModel.kt", l = {513}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class StackedWidgetComposeViewModel$loadTabIfRequired$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78351a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f78352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f78353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f78354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f78355f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedWidgetComposeViewModel$loadTabIfRequired$1(d dVar, g gVar, String str, String str2, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f78352c = dVar;
        this.f78353d = gVar;
        this.f78354e = str;
        this.f78355f = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        StackedWidgetComposeViewModel$loadTabIfRequired$1 stackedWidgetComposeViewModel$loadTabIfRequired$1 = new StackedWidgetComposeViewModel$loadTabIfRequired$1(this.f78352c, this.f78353d, this.f78354e, this.f78355f, dVar);
        stackedWidgetComposeViewModel$loadTabIfRequired$1.b = obj;
        return stackedWidgetComposeViewModel$loadTabIfRequired$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StackedWidgetComposeViewModel$loadTabIfRequired$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b3 A[Catch: all -> 0x001e, CancellationException -> 0x0021, Exception -> 0x00e2, TryCatch #3 {CancellationException -> 0x0021, Exception -> 0x00e2, blocks: (B:5:0x001a, B:17:0x0045, B:19:0x004b, B:21:0x0055, B:24:0x005b, B:26:0x0061, B:27:0x006c, B:29:0x0072, B:31:0x007a, B:32:0x007e, B:35:0x0088, B:37:0x00a6, B:39:0x00b3, B:40:0x00b9, B:41:0x00bf, B:43:0x00c3, B:47:0x00dc, B:48:0x00e1, B:14:0x002d), top: B:60:0x0016, outer: #2 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GridEntity gridEntity;
        in.swiggy.android.widget.stacked.widget.compose.kit.d dVarG;
        List listI;
        d dVar = this.f78352c;
        q0 q0Var = dVar.E;
        w1 w1Var = dVar.B;
        LinkedHashSet linkedHashSet = dVar.A;
        LinkedHashMap linkedHashMap = dVar.z;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f78351a;
        String str = this.f78354e;
        try {
            try {
                if (i2 == 0) {
                    l.b(obj);
                    z zVarR0 = dVar.n.R0();
                    StackedWidgetComposeViewModel$loadTabIfRequired$1$response$1 stackedWidgetComposeViewModel$loadTabIfRequired$1$response$1 = new StackedWidgetComposeViewModel$loadTabIfRequired$1$response$1(dVar, this.f78355f, null);
                    this.b = d0Var;
                    this.f78351a = 1;
                    obj = n.D(zVarR0, stackedWidgetComposeViewModel$loadTabIfRequired$1$response$1, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                if (fVar instanceof h) {
                    Object objC = ((h) fVar).c();
                    in.swiggy.android.tejas.feature.listing.l lVar = objC instanceof in.swiggy.android.tejas.feature.listing.l ? (in.swiggy.android.tejas.feature.listing.l) objC : null;
                    if (lVar == null || (listI = lVar.i()) == null) {
                        gridEntity = null;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listI) {
                            if (obj2 instanceof GridEntity) {
                                arrayList.add(obj2);
                            }
                        }
                        gridEntity = (GridEntity) CollectionsKt.firstOrNull(arrayList);
                    }
                    if (gridEntity == null || (dVarG = d.g(dVar, g.a(this.f78353d, null, gridEntity.getData().getWidgetItem(), gridEntity.getData().getLayout(), 505), str)) == null) {
                        linkedHashMap.put(str, StackedTabLoadState.ERROR);
                    } else {
                        dVar.x.put(str, dVarG);
                        if (((StackedTabLoadState) linkedHashMap.remove(str)) == null) {
                            linkedHashMap.put(str, StackedTabLoadState.ERROR);
                        }
                    }
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    linkedHashMap.put(str, StackedTabLoadState.ERROR);
                }
                linkedHashSet.remove(str);
                if (w1Var.a()) {
                    q qVarH = dVar.h();
                    q0Var.getClass();
                    q0Var.l(null, qVarH);
                }
            } catch (CancellationException e2) {
                throw e2;
            } catch (Exception unused) {
                linkedHashMap.put(str, StackedTabLoadState.ERROR);
                linkedHashSet.remove(str);
                if (w1Var.a()) {
                }
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            linkedHashSet.remove(str);
            if (w1Var.a()) {
                q qVarH2 = dVar.h();
                q0Var.getClass();
                q0Var.l(null, qVarH2);
            }
            throw th;
        }
    }
}
