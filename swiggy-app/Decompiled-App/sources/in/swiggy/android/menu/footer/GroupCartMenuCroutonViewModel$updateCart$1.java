package in.swiggy.android.menu.footer;

import androidx.work.impl.model.p;
import defpackage.e;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$updateCart$1", f = "GroupCartMenuCroutonViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GroupCartMenuCroutonViewModel$updateCart$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f55778a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f55779c;

    /* JADX INFO: renamed from: in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$updateCart$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$updateCart$1$1", f = "GroupCartMenuCroutonViewModel.kt", l = {449, 454}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List f55780a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b f55781c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f55782d;

        /* JADX INFO: renamed from: in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$updateCart$1$1$1, reason: invalid class name and collision with other inner class name */
        @c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$updateCart$1$1$1", f = "GroupCartMenuCroutonViewModel.kt", l = {457, 461}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/grouporder/data/models/b;", "groupCartResponse", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
        final class C00931 extends SuspendLambda implements Function2<f, d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f55783a;
            public /* synthetic */ Object b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ b f55784c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ in.swiggy.grouporder.data.models.f f55785d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00931(b bVar, in.swiggy.grouporder.data.models.f fVar, d dVar) {
                super(2, dVar);
                this.f55784c = bVar;
                this.f55785d = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object obj, d dVar) {
                C00931 c00931 = new C00931(this.f55784c, this.f55785d, dVar);
                c00931.b = obj;
                return c00931;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00931) create((f) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
            
                if (in.swiggy.android.menu.footer.b.R3(r7, r9, r8) == r1) goto L20;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
            
                if (r7.W3(r9, false, r8) == r1) goto L20;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                f fVar = (f) this.b;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f55783a;
                in.swiggy.grouporder.data.models.f fVar2 = this.f55785d;
                b bVar = this.f55784c;
                if (i2 == 0) {
                    l.b(obj);
                    if (fVar instanceof g) {
                        s sVarA = ((g) fVar).a();
                        this.b = null;
                        this.f55783a = 1;
                    } else {
                        if (!(fVar instanceof h)) {
                            p.j();
                            return null;
                        }
                        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((h) fVar).c();
                        this.b = null;
                        this.f55783a = 2;
                    }
                    return coroutineSingletons;
                }
                if (i2 == 1) {
                    l.b(obj);
                    bVar.B = fVar2;
                } else {
                    if (i2 != 2) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                    bVar.B = fVar2;
                }
                b.S3(bVar, ((Number) bVar.E.getF87262a()).longValue());
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j2, b bVar, d dVar) {
            super(2, dVar);
            this.f55781c = bVar;
            this.f55782d = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f55782d, this.f55781c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x008a, code lost:
        
            if (kotlinx.coroutines.flow.i.h(r1, r3, r8) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            List list;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.b;
            b bVar = this.f55781c;
            if (i2 != 0) {
                if (i2 == 1) {
                    list = this.f55780a;
                    l.b(obj);
                } else {
                    if (i2 != 2) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    List list2 = this.f55780a;
                    l.b(obj);
                }
                return Unit.f87273a;
            }
            l.b(obj);
            u1 u1Var = bVar.y;
            if (u1Var != null) {
                u1Var.e(null);
            }
            b.T3(bVar);
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = bVar.f55798k.getCart();
            cart.getClass();
            List list3 = ((in.swiggy.android.repositories.cart.impl.c) cart).I0().mCartItems;
            if (list3 == null) {
                list3 = EmptyList.f87280a;
            }
            list = list3;
            this.f55780a = list;
            this.b = 1;
            if (n.l(this.f55782d, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
            in.swiggy.grouporder.data.models.f fVarH = bVar.f55791d.h(list);
            if (Intrinsics.e(m.t().c(fVarH), m.t().c(bVar.B))) {
                b.S3(bVar, ((Number) bVar.E.getF87262a()).longValue());
            } else {
                kotlinx.coroutines.flow.g gVarB = bVar.f55797j.b(fVarH);
                C00931 c00931 = new C00931(bVar, fVarH, null);
                this.f55780a = null;
                this.b = 2;
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCartMenuCroutonViewModel$updateCart$1(long j2, b bVar, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f55779c = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        GroupCartMenuCroutonViewModel$updateCart$1 groupCartMenuCroutonViewModel$updateCart$1 = new GroupCartMenuCroutonViewModel$updateCart$1(this.f55779c, this.b, dVar);
        groupCartMenuCroutonViewModel$updateCart$1.f55778a = obj;
        return groupCartMenuCroutonViewModel$updateCart$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupCartMenuCroutonViewModel$updateCart$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f55778a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        long j2 = this.f55779c;
        b bVar = this.b;
        bVar.x = n.w(d0Var, null, null, new AnonymousClass1(j2, bVar, null), 3);
        return Unit.f87273a;
    }
}
