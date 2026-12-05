package androidx.compose.foundation;

import com.newrelic.agent.android.harvest.type.HarvestErrorCodes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2", f = "BasicMarquee.kt", l = {413}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class MarqueeModifierNode$runAnimation$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2945a;
    public final /* synthetic */ r1 b;

    /* JADX INFO: renamed from: androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2", f = "BasicMarquee.kt", l = {427, in.swiggy.android.tejas.r.ERROR_CODE_THROTTLE, 433, 433}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "contentWithSpacingWidth", ""}, k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements Function2<Float, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.compose.animation.core.i f2946a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f2947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ r1 f2948d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(r1 r1Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f2948d = r1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f2948d, dVar);
            anonymousClass2.f2947c = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Float) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00bb, code lost:
        
            if (r7.f(r0, r17) == r8) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Float f2;
            androidx.compose.animation.core.i iVar;
            Object objC;
            r1 r1Var = this.f2948d;
            androidx.compose.animation.core.b bVar = r1Var.x;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.b;
            try {
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    f2 = (Float) this.f2947c;
                    if (f2 == null) {
                        return Unit.f87273a;
                    }
                    float fFloatValue = f2.floatValue();
                    androidx.compose.animation.core.f0 f0VarD = androidx.compose.animation.core.c.d(2, (HarvestErrorCodes.NSURLErrorSecureConnectionFailed + r1Var.o) * (-1), new androidx.compose.animation.core.w1((int) Math.ceil(fFloatValue / (Math.abs(androidx.compose.ui.node.k.j(r1Var).z.v0(r1Var.p)) / 1000.0f)), 1200, androidx.compose.animation.core.a0.f2464d), null);
                    Float f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.f2947c = f2;
                    this.f2946a = f0VarD;
                    this.b = 1;
                    if (bVar.f(f3, this) != coroutineSingletons) {
                        iVar = f0VarD;
                    }
                    return coroutineSingletons;
                }
                if (i2 == 1) {
                    androidx.compose.animation.core.i iVar2 = this.f2946a;
                    Float f4 = (Float) this.f2947c;
                    kotlin.l.b(obj);
                    iVar = iVar2;
                    f2 = f4;
                } else if (i2 == 2) {
                    kotlin.l.b(obj);
                    objC = obj;
                    Float f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.b = 3;
                } else {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th = (Throwable) this.f2947c;
                        kotlin.l.b(obj);
                        throw th;
                    }
                    kotlin.l.b(obj);
                }
                return Unit.f87273a;
                androidx.compose.animation.core.b bVar2 = r1Var.x;
                this.f2947c = null;
                this.f2946a = null;
                this.b = 2;
                objC = androidx.compose.animation.core.b.c(bVar2, f2, iVar, null, null, this, 12);
                if (objC != coroutineSingletons) {
                    Float f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.b = 3;
                }
            } catch (Throwable th2) {
                Float f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f2947c = th2;
                this.f2946a = null;
                this.b = 4;
                if (bVar.f(f7, this) != coroutineSingletons) {
                    throw th2;
                }
            }
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarqueeModifierNode$runAnimation$2(r1 r1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = r1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MarqueeModifierNode$runAnimation$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MarqueeModifierNode$runAnimation$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f2945a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            r1 r1Var = this.b;
            kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new androidx.activity.e(r1Var, 4));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(r1Var, null);
            this.f2945a = 1;
            if (kotlinx.coroutines.flow.i.h(f0VarY, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
