package coil.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import coil.size.Precision;
import coil.size.Scale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.compose.AsyncImagePainter$onRemembered$1", f = "AsyncImagePainter.kt", l = {246}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 6, 0})
final class AsyncImagePainter$onRemembered$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13015a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: coil.compose.AsyncImagePainter$onRemembered$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "coil.compose.AsyncImagePainter$onRemembered$1$2", f = "AsyncImagePainter.kt", l = {245}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcoil/request/k;", "it", "Lcoil/compose/g;", "<anonymous>", "(Lcoil/request/k;)Lcoil/compose/g;"}, k = 3, mv = {1, 6, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<coil.request.k, kotlin.coroutines.d<? super g>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j f13016a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ j f13017c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(j jVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f13017c = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.f13017c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((coil.request.k) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            j jVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.b;
            if (i2 == 0) {
                kotlin.l.b(obj);
                j jVar2 = this.f13017c;
                coil.g gVar = (coil.g) ((w2) jVar2.t).getValue();
                coil.request.k kVar = (coil.request.k) ((w2) jVar2.s).getValue();
                coil.request.i iVarA = coil.request.k.a(kVar);
                iVarA.f13341d = new i.c(jVar2, 18);
                iVarA.h();
                coil.request.c cVar = kVar.E;
                if (cVar.f13329a == null) {
                    iVarA.v = new i(jVar2);
                    iVarA.h();
                }
                if (cVar.b == null) {
                    androidx.compose.ui.layout.p pVar = jVar2.o;
                    int i3 = s.b;
                    iVarA.w = Intrinsics.e(pVar, androidx.compose.ui.layout.o.b) ? true : Intrinsics.e(pVar, androidx.compose.ui.layout.o.f7682e) ? Scale.FIT : Scale.FILL;
                }
                if (cVar.f13331d != Precision.EXACT) {
                    iVarA.f13345h = Precision.INEXACT;
                }
                coil.request.k kVarB = iVarA.b();
                this.f13016a = jVar2;
                this.b = 1;
                Object objC = gVar.c(kVarB, this);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objC;
                jVar = jVar2;
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jVar = this.f13016a;
                kotlin.l.b(obj);
            }
            coil.request.l lVar = (coil.request.l) obj;
            Function1 function1 = j.u;
            jVar.getClass();
            if (lVar instanceof coil.request.s) {
                coil.request.s sVar = (coil.request.s) lVar;
                return new f(jVar.k(sVar.f13379a), sVar);
            }
            if (!(lVar instanceof coil.request.e)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            coil.request.e eVar = (coil.request.e) lVar;
            Drawable drawable = eVar.f13335a;
            return new d(drawable != null ? jVar.k(drawable) : null, eVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncImagePainter$onRemembered$1(j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AsyncImagePainter$onRemembered$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AsyncImagePainter$onRemembered$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f13015a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            final j jVar = this.b;
            kotlinx.coroutines.flow.internal.i iVarP = kotlinx.coroutines.flow.i.p(new AnonymousClass2(jVar, null), t.y(new Function0<coil.request.k>() { // from class: coil.compose.AsyncImagePainter$onRemembered$1.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return (coil.request.k) ((w2) jVar.s).getValue();
                }
            }));
            in.swiggy.android.compose.instamart.print.composable.p pVar = new in.swiggy.android.compose.instamart.print.composable.p(jVar, 2);
            this.f13015a = 1;
            if (iVarP.collect(pVar, this) == coroutineSingletons) {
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
