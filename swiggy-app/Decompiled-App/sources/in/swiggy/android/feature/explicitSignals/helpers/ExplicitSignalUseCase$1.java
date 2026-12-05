package in.swiggy.android.feature.explicitSignals.helpers;

import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.h;
import in.swiggy.android.widget.rxcards.kit.contracts.g;
import in.swiggy.android.widget.rxcards.viewmodels.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.explicitSignals.helpers.ExplicitSignalUseCase$1", f = "ExplicitSignalUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/apputils/models/d;", "response", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class ExplicitSignalUseCase$1 extends SuspendLambda implements Function2<f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48655a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplicitSignalUseCase$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ExplicitSignalUseCase$1 explicitSignalUseCase$1 = new ExplicitSignalUseCase$1(this.b, dVar);
        explicitSignalUseCase$1.f48655a = obj;
        return explicitSignalUseCase$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ExplicitSignalUseCase$1) create((f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        f fVar = (f) this.f48655a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        boolean z = fVar instanceof h;
        d dVar = this.b;
        if (z) {
            in.swiggy.android.apputils.models.d dVar2 = (in.swiggy.android.apputils.models.d) ((h) fVar).c();
            dVar2.getClass();
            boolean z2 = dVar2.f30365c;
            String str = dVar2.f30364a;
            int i2 = 0;
            if (!z2) {
                for (Object obj2 : dVar.k()) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj2;
                    if ((aVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.d) && Intrinsics.e(str, ((in.swiggy.android.feature.explicitSignals.viewmodels.d) aVar).f48687a.getData().mId)) {
                        dVar.h(i2, str);
                        break;
                    }
                    if (aVar instanceof g) {
                        p pVar = (p) ((g) aVar);
                        if (Intrinsics.e(str, pVar.f78003h.mId)) {
                            pVar.Y0(null);
                            break;
                        }
                    }
                    i2 = i3;
                }
            } else if (!Intrinsics.e(dVar.f48667e, "collection-hidden")) {
                for (Object obj3 : dVar.k()) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) obj3;
                    if (aVar2 instanceof g) {
                        g gVar = (g) aVar2;
                        if (Intrinsics.e(str, ((p) gVar).f78003h.mId)) {
                            dVar.e(gVar);
                            break;
                        }
                    }
                    i2 = i4;
                }
            }
        } else if (fVar instanceof in.swiggy.android.tejas.g) {
            in.swiggy.android.tejas.g gVar2 = (in.swiggy.android.tejas.g) fVar;
            if (gVar2.d() instanceof in.swiggy.android.apputils.models.d) {
                Object objD = gVar2.d();
                objD.getClass();
                in.swiggy.android.apputils.models.d dVar3 = (in.swiggy.android.apputils.models.d) objD;
                s sVarA = gVar2.a();
                for (in.swiggy.android.mvvm.base.a aVar3 : dVar.k()) {
                    if (aVar3 instanceof g) {
                        p pVar2 = (p) ((g) aVar3);
                        if (Intrinsics.e(dVar3.f30364a, pVar2.f78003h.mId)) {
                            pVar2.Y0(sVarA);
                            break;
                        }
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}
