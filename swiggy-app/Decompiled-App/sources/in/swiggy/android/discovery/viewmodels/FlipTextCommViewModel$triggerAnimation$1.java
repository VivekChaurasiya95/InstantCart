package in.swiggy.android.discovery.viewmodels;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.viewmodels.FlipTextCommViewModel$triggerAnimation$1", f = "FlipTextCommViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FlipTextCommViewModel$triggerAnimation$1 extends SuspendLambda implements Function2<String, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f43241a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlipTextCommViewModel$triggerAnimation$1(v vVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f43241a = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FlipTextCommViewModel$triggerAnimation$1(this.f43241a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlipTextCommViewModel$triggerAnimation$1) create((String) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        v vVar = this.f43241a;
        ArrayList arrayList = vVar.f43312j;
        ArrayList arrayList2 = vVar.f43311i;
        if (arrayList2.size() > 1) {
            vVar.z++;
            if (arrayList2.size() <= vVar.z) {
                vVar.z = 0;
            }
            Object obj2 = arrayList2.get(vVar.z);
            obj2.getClass();
            Object obj3 = arrayList.get(vVar.z);
            obj3.getClass();
            vVar.f43310h.f(vVar.R3((CTA) obj3, (String) obj2));
            vVar.f43309g.f(arrayList.get(vVar.z));
        }
        return Unit.f87273a;
    }
}
