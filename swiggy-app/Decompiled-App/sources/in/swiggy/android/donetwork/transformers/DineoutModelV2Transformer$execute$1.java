package in.swiggy.android.donetwork.transformers;

import com.swiggy.gandalf.widgets.v2.Response;
import defpackage.e;
import in.swiggy.android.tejas.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.donetwork.transformers.DineoutModelV2Transformer$execute$1", f = "DineoutModelV2Transformer.kt", l = {29}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutModelV2Transformer$execute$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47214a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f47215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Response f47216d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutModelV2Transformer$execute$1(c cVar, Response response, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47215c = cVar;
        this.f47216d = response;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutModelV2Transformer$execute$1 dineoutModelV2Transformer$execute$1 = new DineoutModelV2Transformer$execute$1(this.f47215c, this.f47216d, dVar);
        dineoutModelV2Transformer$execute$1.b = obj;
        return dineoutModelV2Transformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutModelV2Transformer$execute$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47214a;
        if (i2 == 0) {
            l.b(obj);
            f.a aVar = f.Companion;
            Object objTransform = this.f47215c.f47218a.transform(this.f47216d);
            objTransform.getClass();
            in.swiggy.android.tejas.h hVarB = f.a.b(aVar, (in.swiggy.android.tejas.feature.listing.l) objTransform, null, 6);
            this.b = null;
            this.f47214a = 1;
            if (hVar.emit(hVarB, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
