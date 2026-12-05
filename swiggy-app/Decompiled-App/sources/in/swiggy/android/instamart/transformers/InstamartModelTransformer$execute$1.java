package in.swiggy.android.instamart.transformers;

import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import defpackage.e;
import in.swiggy.android.tejas.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.instamart.transformers.InstamartModelTransformer$execute$1", f = "InstamartModelTransformer.kt", l = {53}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartModelTransformer$execute$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54150a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f54151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EvaluatePageResponse f54152d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartModelTransformer$execute$1(b bVar, EvaluatePageResponse evaluatePageResponse, d dVar) {
        super(2, dVar);
        this.f54151c = bVar;
        this.f54152d = evaluatePageResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        InstamartModelTransformer$execute$1 instamartModelTransformer$execute$1 = new InstamartModelTransformer$execute$1(this.f54151c, this.f54152d, dVar);
        instamartModelTransformer$execute$1.b = obj;
        return instamartModelTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartModelTransformer$execute$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f54150a;
        if (i2 == 0) {
            l.b(obj);
            f.a aVar = f.Companion;
            b bVar = this.f54151c;
            Object objTransform = bVar.f54154a.transform(this.f54152d);
            objTransform.getClass();
            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) objTransform;
            if (lVar.i().isEmpty()) {
                bVar.b.a("instamart_empty_cards", bVar.f54155c.b(true));
            }
            in.swiggy.android.tejas.h hVarB = f.a.b(aVar, lVar, null, 6);
            this.b = null;
            this.f54150a = 1;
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
