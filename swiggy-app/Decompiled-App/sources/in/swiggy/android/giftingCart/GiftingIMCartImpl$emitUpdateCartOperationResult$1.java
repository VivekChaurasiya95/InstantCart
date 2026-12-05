package in.swiggy.android.giftingCart;

import androidx.work.impl.model.p;
import in.swiggy.android.giftingCartKit.models.GiftingItemType;
import in.swiggy.android.imCart.k;
import in.swiggy.android.imCart.m;
import in.swiggy.android.imCart.operations.h;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.giftingCart.GiftingIMCartImpl$emitUpdateCartOperationResult$1", f = "GiftingIMCartImpl.kt", l = {284, 286, 303, 311, 324}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftingIMCartImpl$emitUpdateCartOperationResult$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51614a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f51615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f51616d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingIMCartImpl$emitUpdateCartOperationResult$1(i iVar, o oVar, g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f51615c = oVar;
        this.f51616d = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftingIMCartImpl$emitUpdateCartOperationResult$1(this.b, this.f51615c, this.f51616d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftingIMCartImpl$emitUpdateCartOperationResult$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (r1.emit(in.swiggy.android.imCart.l.f52373a, r23) == r6) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
    
        if (r1.emit(r0, r23) == r6) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x010d, code lost:
    
        if (r0.emit(r11, r23) == r6) goto L74;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        g gVar = this.f51616d;
        j0 j0Var = gVar.p;
        e eVar = gVar.f51664g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51614a;
        i iVar = this.b;
        if (i2 != 0) {
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3 || i2 == 4) {
                    l.b(obj);
                    j0 j0Var2 = gVar.f51670m;
                    this.f51614a = 5;
                } else if (i2 != 5) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            l.b(obj);
            return Unit.f87273a;
        }
        l.b(obj);
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.f;
        String str = z ? ((in.swiggy.android.imCart.operations.f) iVar).f52423d : null;
        String itemId = z ? ((in.swiggy.android.imCart.operations.f) iVar).b.f52274c.getItemId() : null;
        o oVar = this.f51615c;
        if (!(oVar instanceof in.swiggy.android.imCart.listeners.c)) {
            if ((oVar instanceof in.swiggy.android.imCart.listeners.i) || Intrinsics.e(oVar, in.swiggy.android.imCart.listeners.d.f52376c)) {
                if ((oVar instanceof in.swiggy.android.imCart.listeners.d) && z) {
                    gVar.x.g(iVar);
                }
                if (z) {
                    in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) iVar;
                    e.b(gVar.f51664g, fVar.b.f52274c.getItemId(), GiftingItemType.INSTAMART, null, 0, 24);
                    in.swiggy.android.imCart.data.l lVar = fVar.b;
                    int i3 = fVar.f52422c;
                    this.f51614a = 3;
                    if (g.f(gVar, lVar, i3, str, itemId, this) != coroutineSingletons) {
                        j0 j0Var3 = gVar.f51670m;
                        this.f51614a = 5;
                    }
                } else {
                    if (iVar instanceof in.swiggy.android.imCart.operations.d) {
                        this.f51614a = 4;
                        if (j0Var.emit(k.f52372a, this) != coroutineSingletons) {
                        }
                    } else if (iVar instanceof in.swiggy.android.imCart.operations.e) {
                        if (eVar.d() != null && eVar.d() == GiftingItemType.INSTAMART) {
                            eVar.g(1, ((in.swiggy.android.imCart.operations.e) iVar).b);
                        }
                    } else if (!(iVar instanceof in.swiggy.android.imCart.operations.g) && !(iVar instanceof in.swiggy.android.imCart.operations.b) && !(iVar instanceof in.swiggy.android.imCart.operations.c) && !(iVar instanceof h)) {
                        p.j();
                        return null;
                    }
                    j0 j0Var4 = gVar.f51670m;
                    this.f51614a = 5;
                }
                return coroutineSingletons;
            }
            if (!(oVar instanceof in.swiggy.android.imCart.listeners.h)) {
                p.j();
                return null;
            }
            return Unit.f87273a;
        }
        in.swiggy.android.imCart.listeners.c cVar = (in.swiggy.android.imCart.listeners.c) oVar;
        if (cVar.f52375d) {
            this.f51614a = 1;
        } else {
            m mVar = new m(cVar.f52374c, str, itemId);
            this.f51614a = 2;
        }
    }
}
