package androidx.compose.foundation.gestures;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", l = {1079}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)F"}, k = 3, mv = {2, 1, 0})
final class DefaultFlingBehavior$performFling$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Float>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$FloatRef f3056a;
    public androidx.compose.animation.core.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f3058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f3059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f3060f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultFlingBehavior$performFling$2(float f2, j jVar, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f3058d = f2;
        this.f3059e = jVar;
        this.f3060f = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DefaultFlingBehavior$performFling$2(this.f3058d, this.f3059e, this.f3060f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultFlingBehavior$performFling$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f2;
        androidx.compose.animation.core.j jVar;
        Ref$FloatRef ref$FloatRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f3057c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            f2 = this.f3058d;
            if (Math.abs(f2) > 1.0f) {
                Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
                ref$FloatRef2.f87426a = f2;
                Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
                androidx.compose.animation.core.j jVarA = com.facebook.appevents.f.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 28);
                try {
                    j jVar2 = this.f3059e;
                    androidx.compose.animation.core.u uVar = jVar2.f3362a;
                    androidx.compose.foundation.i iVar = new androidx.compose.foundation.i(ref$FloatRef3, this.f3060f, ref$FloatRef2, jVar2);
                    this.f3056a = ref$FloatRef2;
                    this.b = jVarA;
                    this.f3057c = 1;
                    if (androidx.compose.animation.core.r.e(jVarA, uVar, false, iVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ref$FloatRef = ref$FloatRef2;
                    f2 = ref$FloatRef.f87426a;
                } catch (CancellationException unused) {
                    jVar = jVarA;
                    ref$FloatRef = ref$FloatRef2;
                    ref$FloatRef.f87426a = ((Number) jVar.b()).floatValue();
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jVar = this.b;
            ref$FloatRef = this.f3056a;
            try {
                kotlin.l.b(obj);
            } catch (CancellationException unused2) {
                ref$FloatRef.f87426a = ((Number) jVar.b()).floatValue();
            }
            f2 = ref$FloatRef.f87426a;
        }
        return new Float(f2);
    }
}
