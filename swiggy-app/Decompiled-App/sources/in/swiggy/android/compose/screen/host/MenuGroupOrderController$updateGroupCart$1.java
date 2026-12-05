package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuGroupOrderController$updateGroupCart$1", f = "MenuGroupOrderController.kt", l = {531, 549}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuGroupOrderController$updateGroupCart$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34447a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oc f34449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f34450e;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuGroupOrderController$updateGroupCart$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuGroupOrderController$updateGroupCart$1$1", f = "MenuGroupOrderController.kt", l = {539}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34451a;
        public final /* synthetic */ oc b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(oc ocVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = ocVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f34451a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.f34451a = 1;
                if (oc.a(this.b, false, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuGroupOrderController$updateGroupCart$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuGroupOrderController$updateGroupCart$1$2", f = "MenuGroupOrderController.kt", l = {546}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34452a;
        public final /* synthetic */ oc b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(oc ocVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = ocVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f34452a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.f34452a = 1;
                if (oc.a(this.b, true, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuGroupOrderController$updateGroupCart$1$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuGroupOrderController$updateGroupCart$1$3", f = "MenuGroupOrderController.kt", l = {551, 552}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/grouporder/data/models/b;", "response", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34453a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ oc f34454c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(oc ocVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f34454c = ocVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.f34454c, dVar);
            anonymousClass3.b = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
        
            if (in.swiggy.android.compose.screen.host.oc.d(r2, r7, false) == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
        
            if (in.swiggy.android.compose.screen.host.oc.b(r2, r7) == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f34453a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                boolean z = fVar instanceof in.swiggy.android.tejas.h;
                oc ocVar = this.f34454c;
                if (z) {
                    in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c();
                    this.b = null;
                    this.f34453a = 1;
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.commons.error.s sVarA = ((in.swiggy.android.tejas.g) fVar).a();
                    this.b = null;
                    this.f34453a = 2;
                }
            } else {
                if (i2 != 1 && i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuGroupOrderController$updateGroupCart$1$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuGroupOrderController$updateGroupCart$1$4", f = "MenuGroupOrderController.kt", l = {556}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass4 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34455a;
        public final /* synthetic */ oc b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(oc ocVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = ocVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass4(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f34455a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.f34455a = 1;
                if (oc.a(this.b, true, this) == coroutineSingletons) {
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
    public MenuGroupOrderController$updateGroupCart$1(oc ocVar, long j2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34449d = ocVar;
        this.f34450e = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuGroupOrderController$updateGroupCart$1 menuGroupOrderController$updateGroupCart$1 = new MenuGroupOrderController$updateGroupCart$1(this.f34449d, this.f34450e, dVar);
        menuGroupOrderController$updateGroupCart$1.f34448c = obj;
        return menuGroupOrderController$updateGroupCart$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuGroupOrderController$updateGroupCart$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        oc ocVar = this.f34449d;
        in.swiggy.grouporder.m mVar = ocVar.b;
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f34448c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.u1 u1Var = ocVar.r;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.f34448c = d0Var;
            this.b = 1;
            if (kotlinx.coroutines.n.l(this.f34450e, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = this.f34447a;
            kotlin.l.b(obj);
        }
        ocVar.u = str;
        if (ocVar.v) {
            ocVar.r = kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass4(ocVar, null), 3);
        }
        return Unit.f87273a;
        if (!mVar.f84535k.b && StringsKt.T(mVar.q)) {
            if (ocVar.v) {
                ocVar.r = kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass1(ocVar, null), 3);
            }
            return Unit.f87273a;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = ocVar.i().getCart();
        in.swiggy.android.repositories.cart.impl.c cVar = cart instanceof in.swiggy.android.repositories.cart.impl.c ? (in.swiggy.android.repositories.cart.impl.c) cart : null;
        List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> list = cVar != null ? cVar.I0().mCartItems : null;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        in.swiggy.grouporder.data.models.f fVarH = mVar.h(list);
        String string = fVarH.toString();
        if (string.equals(ocVar.u)) {
            if (ocVar.v) {
                ocVar.r = kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(ocVar, null), 3);
            }
            return Unit.f87273a;
        }
        kotlinx.coroutines.flow.g gVarB = ocVar.f35339e.b(fVarH);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(ocVar, null);
        this.f34448c = d0Var;
        this.f34447a = string;
        this.b = 2;
        if (kotlinx.coroutines.flow.i.h(gVarB, anonymousClass3, this) != coroutineSingletons) {
            str = string;
            ocVar.u = str;
            if (ocVar.v) {
                ocVar.r = kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass4(ocVar, null), 3);
            }
            return Unit.f87273a;
        }
        return coroutineSingletons;
    }
}
