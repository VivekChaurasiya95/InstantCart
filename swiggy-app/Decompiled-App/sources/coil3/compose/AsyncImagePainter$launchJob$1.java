package coil3.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.compose.AsyncImagePainter$launchJob$1", f = "AsyncImagePainter.kt", l = {234, 238}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AsyncImagePainter$launchJob$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f13454a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f13455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f13456d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncImagePainter$launchJob$1(i iVar, c cVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f13455c = iVar;
        this.f13456d = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AsyncImagePainter$launchJob$1(this.f13455c, this.f13456d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AsyncImagePainter$launchJob$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r7 == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        i iVar;
        h hVar;
        coil3.request.i iVar2;
        h eVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        i iVar3 = this.f13455c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            l lVar = iVar3.q;
            c cVar = this.f13456d;
            if (lVar != null) {
                coil3.request.f fVarK = i.k(iVar3, cVar.b, true);
                coil3.o oVar = cVar.f13473a;
                this.b = 1;
                obj = lVar.a(oVar, fVarK, this);
            } else {
                coil3.request.f fVarK2 = i.k(iVar3, cVar.b, false);
                coil3.o oVar2 = cVar.f13473a;
                this.f13454a = iVar3;
                this.b = 2;
                obj = oVar2.b(fVarK2, this);
                if (obj != coroutineSingletons) {
                    iVar = iVar3;
                    iVar2 = (coil3.request.i) obj;
                    iVar.getClass();
                    if (iVar2 instanceof coil3.request.n) {
                        coil3.request.n nVar = (coil3.request.n) iVar2;
                        eVar = new g(in.swiggy.android.instamart_widgets.di.b.m(nVar.f13839a, nVar.b.f13807a, iVar.p), nVar);
                    } else {
                        if (iVar2 instanceof coil3.request.b) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        coil3.request.b bVar = (coil3.request.b) iVar2;
                        coil3.j jVar = bVar.f13773a;
                        eVar = new e(jVar != null ? in.swiggy.android.instamart_widgets.di.b.m(jVar, bVar.b.f13807a, iVar.p) : null, bVar);
                    }
                    hVar = eVar;
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            hVar = (h) obj;
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iVar = this.f13454a;
            kotlin.l.b(obj);
            iVar2 = (coil3.request.i) obj;
            iVar.getClass();
            if (iVar2 instanceof coil3.request.n) {
                coil3.request.n nVar2 = (coil3.request.n) iVar2;
                eVar = new g(in.swiggy.android.instamart_widgets.di.b.m(nVar2.f13839a, nVar2.b.f13807a, iVar.p), nVar2);
            } else {
                if (iVar2 instanceof coil3.request.b) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                coil3.request.b bVar2 = (coil3.request.b) iVar2;
                coil3.j jVar2 = bVar2.f13773a;
                eVar = new e(jVar2 != null ? in.swiggy.android.instamart_widgets.di.b.m(jVar2, bVar2.b.f13807a, iVar.p) : null, bVar2);
            }
            hVar = eVar;
        }
        i.l(iVar3, hVar);
        return Unit.f87273a;
    }
}
