package in.swiggy.android.dodigitalmenu.transformers;

import com.swiggy.gandalf.widgets.v2.Response;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.transformers.DineoutDigitalMenuModelTransformer$execute$1", f = "DineoutDigitalMenuModelTransformer.kt", l = {24}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutDigitalMenuModelTransformer$execute$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46060a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f46061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Response f46062d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutDigitalMenuModelTransformer$execute$1(b bVar, Response response, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46061c = bVar;
        this.f46062d = response;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutDigitalMenuModelTransformer$execute$1 dineoutDigitalMenuModelTransformer$execute$1 = new DineoutDigitalMenuModelTransformer$execute$1(this.f46061c, this.f46062d, dVar);
        dineoutDigitalMenuModelTransformer$execute$1.b = obj;
        return dineoutDigitalMenuModelTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutDigitalMenuModelTransformer$execute$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46060a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.f.a aVar = in.swiggy.android.tejas.f.Companion;
            Object objTransform = this.f46061c.b.transform(this.f46062d);
            objTransform.getClass();
            in.swiggy.android.tejas.h hVarB = in.swiggy.android.tejas.f.a.b(aVar, (in.swiggy.android.tejas.feature.listing.l) objTransform, null, 6);
            this.b = null;
            this.f46060a = 1;
            if (hVar.emit(hVarB, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
