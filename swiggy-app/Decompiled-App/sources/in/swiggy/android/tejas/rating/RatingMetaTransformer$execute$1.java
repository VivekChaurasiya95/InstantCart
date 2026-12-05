package in.swiggy.android.tejas.rating;

import com.swiggy.sf.foundation.gateway.v1.RatingsMetaInfoResponseV2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.rating.RatingMetaTransformer$execute$1", f = "RatingMetaTransformer.kt", l = {29, 33, 36}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/rating/b;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class RatingMetaTransformer$execute$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {
    final /* synthetic */ RatingsMetaInfoResponseV2 $parameters;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingMetaTransformer$execute$1(RatingsMetaInfoResponseV2 ratingsMetaInfoResponseV2, f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.$parameters = ratingsMetaInfoResponseV2;
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        RatingMetaTransformer$execute$1 ratingMetaTransformer$execute$1 = new RatingMetaTransformer$execute$1(this.$parameters, this.this$0, dVar);
        ratingMetaTransformer$execute$1.L$0 = obj;
        return ratingMetaTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RatingMetaTransformer$execute$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (r0.emit(r2, r8) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        if (r0.emit(r9, r8) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        if (r0.emit(r9, r8) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0082, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2) {
            } else if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        } else {
            l.b(obj);
            if (this.$parameters.getStatus_code() == 0) {
                b bVarC = this.this$0.c(this.$parameters);
                if (bVarC != null) {
                    in.swiggy.android.tejas.h hVar2 = new in.swiggy.android.tejas.h(6, (Integer) null, bVarC);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 1;
                } else {
                    in.swiggy.android.tejas.g gVarA = in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.tejas.commons.error.g(7, null, null, null), null, null, 30);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                }
            } else {
                in.swiggy.android.tejas.g gVarA2 = in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.tejas.commons.error.g(5, null, null, this.$parameters.getStatus_message()), null, null, 30);
                this.L$0 = null;
                this.label = 3;
            }
        }
        return Unit.f87273a;
    }
}
