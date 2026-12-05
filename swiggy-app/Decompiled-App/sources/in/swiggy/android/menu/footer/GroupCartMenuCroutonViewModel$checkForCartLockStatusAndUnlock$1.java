package in.swiggy.android.menu.footer;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.grouporder.data.models.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1", f = "GroupCartMenuCroutonViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GroupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f55755a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1$1", f = "GroupCartMenuCroutonViewModel.kt", l = {197}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55756a;
        public final /* synthetic */ b b;

        /* JADX INFO: renamed from: in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1$1$1, reason: invalid class name and collision with other inner class name */
        @c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1$1$1", f = "GroupCartMenuCroutonViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/grouporder/data/models/b;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
        final class C00921 extends SuspendLambda implements Function2<f, d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f55757a;
            public final /* synthetic */ b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00921(b bVar, d dVar) {
                super(2, dVar);
                this.b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object obj, d dVar) {
                C00921 c00921 = new C00921(this.b, dVar);
                c00921.f55757a = obj;
                return c00921;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00921) create((f) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                f fVar = (f) this.f55757a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                l.b(obj);
                if (!(fVar instanceof g)) {
                    if (!(fVar instanceof h)) {
                        p.j();
                        return null;
                    }
                    this.b.f55791d.f84536l.f(false);
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, d dVar) {
            super(2, dVar);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f55756a;
            if (i2 == 0) {
                l.b(obj);
                b bVar = this.b;
                String str = bVar.f55791d.q;
                String str2 = bVar.f55792e.f84377f;
                if (str2 == null) {
                    str2 = "";
                }
                kotlinx.coroutines.flow.g gVarB = bVar.f55796i.b(new e(str2, str));
                C00921 c00921 = new C00921(bVar, null);
                this.f55756a = 1;
                if (i.h(gVarB, c00921, this) == coroutineSingletons) {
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
    public GroupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1(b bVar, d dVar) {
        super(2, dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        GroupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1 groupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1 = new GroupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1(this.b, dVar);
        groupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1.f55755a = obj;
        return groupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f55755a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        b bVar = this.b;
        bVar.v = n.w(d0Var, null, null, new AnonymousClass1(bVar, null), 3);
        return Unit.f87273a;
    }
}
