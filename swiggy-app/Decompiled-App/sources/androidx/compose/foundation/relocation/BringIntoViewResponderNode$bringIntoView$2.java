package androidx.compose.foundation.relocation;

import androidx.appcompat.app.w;
import androidx.compose.foundation.gestures.i;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.m;
import kotlin.k;
import kotlin.l;
import kotlin.ranges.IntRange;
import kotlin.ranges.r;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2", f = "BringIntoViewResponder.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlinx/coroutines/g1;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlinx/coroutines/g1;"}, k = 3, mv = {2, 1, 0})
final class BringIntoViewResponderNode$bringIntoView$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super g1>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4460a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.node.g1 f4461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f4462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f4463e;

    /* JADX INFO: renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$1", f = "BringIntoViewResponder.kt", l = {183}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4464a;
        public final /* synthetic */ g b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.node.g1 f4465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function0 f4466d;

        /* JADX INFO: renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        final /* synthetic */ class C00021 extends FunctionReferenceImpl implements Function0<androidx.compose.ui.geometry.c> {
            public final /* synthetic */ g b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ androidx.compose.ui.node.g1 f4467c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Function0 f4468d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00021(g gVar, androidx.compose.ui.node.g1 g1Var, Function0 function0) {
                super(0, m.class, "localRect", "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                this.b = gVar;
                this.f4467c = g1Var;
                this.f4468d = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return g.a1(this.b, this.f4467c, this.f4468d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(g gVar, androidx.compose.ui.node.g1 g1Var, Function0 function0, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = gVar;
            this.f4465c = g1Var;
            this.f4466d = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f4465c, this.f4466d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objS;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f4464a;
            if (i2 == 0) {
                l.b(obj);
                g gVar = this.b;
                i iVar = gVar.o;
                C00021 c00021 = new C00021(gVar, this.f4465c, this.f4466d);
                this.f4464a = 1;
                iVar.getClass();
                androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) c00021.invoke();
                if (cVar == null || i.c1(iVar, cVar, 0L, 0L, 3)) {
                    objS = Unit.f87273a;
                } else {
                    kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(this));
                    mVar.t();
                    androidx.compose.foundation.gestures.f fVar = new androidx.compose.foundation.gestures.f(c00021, mVar);
                    w wVar = iVar.t;
                    androidx.compose.runtime.collection.c cVar2 = (androidx.compose.runtime.collection.c) wVar.f330a;
                    androidx.compose.ui.geometry.c cVar3 = (androidx.compose.ui.geometry.c) c00021.invoke();
                    if (cVar3 == null) {
                        k kVar = Result.b;
                        mVar.resumeWith(Unit.f87273a);
                    } else {
                        mVar.v(new androidx.activity.compose.i(7, wVar, fVar));
                        IntRange intRangeK = r.k(0, cVar2.f6311c);
                        int i3 = intRangeK.f87487a;
                        int i4 = intRangeK.b;
                        if (i3 > i4) {
                            cVar2.a(0, fVar);
                            break;
                        }
                        while (true) {
                            androidx.compose.ui.geometry.c cVar4 = (androidx.compose.ui.geometry.c) ((C00021) ((androidx.compose.foundation.gestures.f) cVar2.f6310a[i4]).f3350a).invoke();
                            if (cVar4 != null) {
                                androidx.compose.ui.geometry.c cVarE = cVar3.e(cVar4);
                                if (!cVarE.equals(cVar3)) {
                                    if (!cVarE.equals(cVar4)) {
                                        CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                        int i5 = cVar2.f6311c - 1;
                                        if (i5 <= i4) {
                                            while (true) {
                                                ((androidx.compose.foundation.gestures.f) cVar2.f6310a[i4]).b.b(cancellationException);
                                                if (i5 == i4) {
                                                    break;
                                                }
                                                i5++;
                                            }
                                        }
                                    }
                                } else {
                                    cVar2.a(i4 + 1, fVar);
                                    break;
                                }
                            }
                            if (i4 == i3) {
                                cVar2.a(0, fVar);
                                break;
                            }
                            i4--;
                        }
                        if (!iVar.w) {
                            iVar.d1(0L);
                        }
                    }
                    objS = mVar.s();
                    if (objS != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        objS = Unit.f87273a;
                    }
                }
                if (objS == coroutineSingletons) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$2", f = "BringIntoViewResponder.kt", l = {191}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4469a;
        public final /* synthetic */ g b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f f4470c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(g gVar, f fVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = gVar;
            this.f4470c = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.b, this.f4470c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f4469a;
            if (i2 == 0) {
                l.b(obj);
                this.f4469a = 1;
                if (androidx.compose.ui.relocation.b.a(this.b, this.f4470c, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BringIntoViewResponderNode$bringIntoView$2(g gVar, androidx.compose.ui.node.g1 g1Var, Function0 function0, f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f4461c = g1Var;
        this.f4462d = function0;
        this.f4463e = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        BringIntoViewResponderNode$bringIntoView$2 bringIntoViewResponderNode$bringIntoView$2 = new BringIntoViewResponderNode$bringIntoView$2(this.b, this.f4461c, this.f4462d, this.f4463e, dVar);
        bringIntoViewResponderNode$bringIntoView$2.f4460a = obj;
        return bringIntoViewResponderNode$bringIntoView$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BringIntoViewResponderNode$bringIntoView$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        d0 d0Var = (d0) this.f4460a;
        androidx.compose.ui.node.g1 g1Var = this.f4461c;
        Function0 function0 = this.f4462d;
        g gVar = this.b;
        n.w(d0Var, null, null, new AnonymousClass1(gVar, g1Var, function0, null), 3);
        return n.w(d0Var, null, null, new AnonymousClass2(gVar, this.f4463e, null), 3);
    }
}
