package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.u;
import androidx.compose.foundation.gestures.v0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", l = {134, 150}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/compose/foundation/gestures/snapping/a;", "", "Landroidx/compose/animation/core/k;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/compose/foundation/gestures/snapping/a;"}, k = 3, mv = {2, 1, 0})
final class SnapFlingBehavior$fling$result$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$FloatRef f3434a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f3435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f3436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f3437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0 f3438f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapFlingBehavior$fling$result$1(f fVar, float f2, Function1 function1, v0 v0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f3435c = fVar;
        this.f3436d = f2;
        this.f3437e = function1;
        this.f3438f = v0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SnapFlingBehavior$fling$result$1(this.f3435c, this.f3436d, this.f3437e, this.f3438f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnapFlingBehavior$fling$result$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.compose.foundation.gestures.snapping.e] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Ref$FloatRef ref$FloatRef;
        Object objB;
        f fVar = this.f3435c;
        i iVar = fVar.f3458a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        final int i3 = 1;
        final Function1 function1 = this.f3437e;
        if (i2 == 0) {
            l.b(obj);
            u uVar = fVar.b;
            float f2 = this.f3436d;
            float fB = iVar.b(f2, androidx.compose.animation.core.c.b(uVar, f2));
            if (Float.isNaN(fB)) {
                androidx.compose.foundation.internal.a.c("calculateApproachOffset returned NaN. Please use a valid value.");
            }
            ref$FloatRef = new Ref$FloatRef();
            float fSignum = Math.signum(f2) * Math.abs(fB);
            ref$FloatRef.f87426a = fSignum;
            function1.invoke(new Float(fSignum));
            float f3 = ref$FloatRef.f87426a;
            final int i4 = 0;
            ?? r4 = new Function1() { // from class: androidx.compose.foundation.gestures.snapping.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = i4;
                    Function1 function2 = function1;
                    Ref$FloatRef ref$FloatRef2 = ref$FloatRef;
                    float fFloatValue = ((Float) obj2).floatValue();
                    switch (i5) {
                        case 0:
                            float f4 = ref$FloatRef2.f87426a - fFloatValue;
                            ref$FloatRef2.f87426a = f4;
                            function2.invoke(Float.valueOf(f4));
                            break;
                        default:
                            float f5 = ref$FloatRef2.f87426a - fFloatValue;
                            ref$FloatRef2.f87426a = f5;
                            function2.invoke(Float.valueOf(f5));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            this.f3434a = ref$FloatRef;
            this.b = 1;
            objB = f.b(fVar, this.f3438f, f3, this.f3436d, r4, this);
            if (objB != coroutineSingletons) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Ref$FloatRef ref$FloatRef2 = this.f3434a;
        l.b(obj);
        ref$FloatRef = ref$FloatRef2;
        objB = obj;
        androidx.compose.animation.core.j jVar = (androidx.compose.animation.core.j) objB;
        float fA = iVar.a(((Number) jVar.b()).floatValue());
        if (Float.isNaN(fA)) {
            androidx.compose.foundation.internal.a.c("calculateSnapOffset returned NaN. Please use a valid value.");
        }
        ref$FloatRef.f87426a = fA;
        androidx.compose.animation.core.j jVarH = com.facebook.appevents.f.h(jVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 30);
        androidx.compose.animation.core.i iVar2 = fVar.f3459c;
        Function1 function2 = new Function1() { // from class: androidx.compose.foundation.gestures.snapping.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = i3;
                Function1 function3 = function1;
                Ref$FloatRef ref$FloatRef3 = ref$FloatRef;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (i5) {
                    case 0:
                        float f4 = ref$FloatRef3.f87426a - fFloatValue;
                        ref$FloatRef3.f87426a = f4;
                        function3.invoke(Float.valueOf(f4));
                        break;
                    default:
                        float f5 = ref$FloatRef3.f87426a - fFloatValue;
                        ref$FloatRef3.f87426a = f5;
                        function3.invoke(Float.valueOf(f5));
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.f3434a = null;
        this.b = 2;
        Object objB2 = h.b(this.f3438f, fA, fA, jVarH, iVar2, function2, this);
        return objB2 == coroutineSingletons ? coroutineSingletons : objB2;
    }
}
