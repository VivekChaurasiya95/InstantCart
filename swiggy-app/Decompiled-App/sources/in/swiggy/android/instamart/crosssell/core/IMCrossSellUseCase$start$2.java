package in.swiggy.android.instamart.crosssell.core;

import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.instamart_base.product.Variation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.crosssell.core.IMCrossSellUseCase$start$2", f = "IMCrossSellUseCase.kt", l = {82}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMCrossSellUseCase$start$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53474a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f53475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f53476d;

    /* JADX INFO: renamed from: in.swiggy.android.instamart.crosssell.core.IMCrossSellUseCase$start$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.crosssell.core.IMCrossSellUseCase$start$2$1", f = "IMCrossSellUseCase.kt", l = {83}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/operations/i;", "operation", "", "<anonymous>", "(Lin/swiggy/android/imCart/operations/i;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<i, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f53477a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ e f53478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function0 f53479d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, Function0 function0, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f53478c = eVar;
            this.f53479d = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f53478c, this.f53479d, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((i) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0066  */
        /* JADX WARN: Code duplicated, block: B:55:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:57:0x00b0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar;
            in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar2;
            Object objEmit;
            String str;
            String str2;
            Variation variation;
            String str3;
            l lVar;
            Variation variation2;
            String str4;
            i iVar = (i) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f53477a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                boolean zBooleanValue = ((Boolean) this.f53479d.invoke()).booleanValue();
                this.b = null;
                this.f53477a = 1;
                e eVar = this.f53478c;
                eVar.getClass();
                in.swiggy.android.imCart.operations.f fVar = iVar instanceof in.swiggy.android.imCart.operations.f ? (in.swiggy.android.imCart.operations.f) iVar : null;
                if (fVar == null || (lVar = fVar.b) == null || (variation2 = lVar.f52274c) == null || !variation2.isSwitchItem() || (str4 = fVar.f52426g) == null) {
                    cVar = null;
                } else {
                    in.swiggy.android.widget.im.cross.sell.compose.factory.b bVar = eVar.f53500e;
                    bVar.getClass();
                    in.swiggy.android.widget.im.cross.sell.compose.factory.a aVar = (in.swiggy.android.widget.im.cross.sell.compose.factory.a) bVar.f73463a.get(str4);
                    if (aVar != null) {
                        cVar = (in.swiggy.android.widget.instamart.item.kit.interfaces.c) aVar.f73462c.invoke();
                    } else {
                        cVar = null;
                    }
                }
                boolean z = (fVar == null || (str3 = fVar.f52426g) == null || !str3.equals(eVar.f53504i)) ? false : true;
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar3 = eVar.f53505j;
                if (fVar != null) {
                    String str5 = fVar.f52426g;
                    l lVar2 = fVar.b;
                    boolean z2 = (lVar2 == null || (variation = lVar2.f52274c) == null || !variation.isSwitchItem()) ? false : true;
                    boolean z3 = fVar.f52424e;
                    if (!z2 || !z3 || zBooleanValue || !Intrinsics.e(str5, eVar.f53508m) || cVar == null || cVar != eVar.f53507l || !cVar.c()) {
                        cVar2 = eVar.f53507l;
                        if (cVar2 != null) {
                            cVar2.a();
                        }
                        eVar.f53507l = null;
                        eVar.f53508m = null;
                    }
                } else {
                    cVar2 = eVar.f53507l;
                    if (cVar2 != null) {
                        cVar2.a();
                    }
                    eVar.f53507l = null;
                    eVar.f53508m = null;
                }
                if (fVar != null) {
                    boolean z4 = fVar.f52424e;
                    if (zBooleanValue) {
                        if (cVar != null) {
                            cVar.a();
                        }
                        objEmit = Unit.f87273a;
                    } else {
                        u1 u1Var = eVar.f53506k;
                        if (u1Var != null) {
                            u1Var.e(null);
                        }
                        eVar.f53506k = null;
                        if (!z4 || cVar == null || (z && !(cVar3 == cVar && cVar.c()))) {
                            if (!z4 && cVar != null) {
                                cVar.a();
                            }
                            eVar.f53507l = null;
                            eVar.f53508m = null;
                        } else {
                            cVar.d();
                            eVar.f53507l = cVar;
                            eVar.f53508m = fVar.f52426g;
                        }
                        eVar.f53506k = n.w((d0) eVar.n.getF87262a(), null, null, new IMCrossSellCoordinator$cartUpdated$2(eVar, iVar, cVar, null), 3);
                        objEmit = Unit.f87273a;
                    }
                } else {
                    boolean z5 = iVar instanceof in.swiggy.android.imCart.operations.e;
                    if (z5) {
                        in.swiggy.android.imCart.operations.e eVar2 = z5 ? (in.swiggy.android.imCart.operations.e) iVar : null;
                        String str6 = "";
                        if (eVar2 == null || (str = eVar2.f52420e) == null) {
                            str = "";
                        }
                        in.swiggy.android.imCart.operations.e eVar3 = z5 ? (in.swiggy.android.imCart.operations.e) iVar : null;
                        if (eVar3 != null && (str2 = eVar3.f52417a) != null) {
                            str6 = str2;
                        }
                        objEmit = eVar.b(str, str6, false, this);
                        if (objEmit != coroutineSingletons) {
                            objEmit = Unit.f87273a;
                        }
                        if (objEmit != coroutineSingletons) {
                            objEmit = Unit.f87273a;
                        }
                    } else {
                        u1 u1Var2 = eVar.f53506k;
                        if (u1Var2 != null) {
                            u1Var2.e(null);
                        }
                        eVar.f53504i = null;
                        eVar.f53505j = null;
                        objEmit = eVar.f53502g.emit(b.f53492a, this);
                        if (objEmit != coroutineSingletons) {
                            objEmit = Unit.f87273a;
                        }
                        if (objEmit != coroutineSingletons) {
                            objEmit = Unit.f87273a;
                        }
                    }
                }
                if (objEmit == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCrossSellUseCase$start$2(g gVar, e eVar, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f53475c = eVar;
        this.f53476d = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMCrossSellUseCase$start$2(this.b, this.f53475c, this.f53476d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMCrossSellUseCase$start$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53474a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            j0 j0VarX = this.b.b.x();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f53475c, this.f53476d, null);
            this.f53474a = 1;
            if (kotlinx.coroutines.flow.i.h(j0VarX, anonymousClass1, this) == coroutineSingletons) {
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
