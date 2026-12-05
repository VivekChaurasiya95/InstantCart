package in.swiggy.android.config;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.config.FirebaseConfig$updateInMemoryConfigValue$1", f = "FirebaseConfig.kt", l = {287}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FirebaseConfig$updateInMemoryConfigValue$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39037a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f39038c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirebaseConfig$updateInMemoryConfigValue$1(c cVar, LinkedHashMap linkedHashMap, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f39038c = linkedHashMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FirebaseConfig$updateInMemoryConfigValue$1(this.b, this.f39038c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirebaseConfig$updateInMemoryConfigValue$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f39037a;
        if (i2 == 0) {
            l.b(obj);
            IFeatureFlags iFeatureFlags = (IFeatureFlags) this.b.f39043d.get();
            this.f39037a = 1;
            if (iFeatureFlags.setValues(this.f39038c, this) == coroutineSingletons) {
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
