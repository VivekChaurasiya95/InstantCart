package in.swiggy.android.menu.footer;

import androidx.work.impl.model.p;
import defpackage.e;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$pollGroupCart$1$1$1$1", f = "GroupCartMenuCroutonViewModel.kt", l = {224, 227}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/grouporder/data/models/b;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class GroupCartMenuCroutonViewModel$pollGroupCart$1$1$1$1 extends SuspendLambda implements Function2<f, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55769a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f55770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f55771d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCartMenuCroutonViewModel$pollGroupCart$1$1$1$1(b bVar, d0 d0Var, d dVar) {
        super(2, dVar);
        this.f55770c = bVar;
        this.f55771d = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        GroupCartMenuCroutonViewModel$pollGroupCart$1$1$1$1 groupCartMenuCroutonViewModel$pollGroupCart$1$1$1$1 = new GroupCartMenuCroutonViewModel$pollGroupCart$1$1$1$1(this.f55770c, this.f55771d, dVar);
        groupCartMenuCroutonViewModel$pollGroupCart$1$1$1$1.b = obj;
        return groupCartMenuCroutonViewModel$pollGroupCart$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupCartMenuCroutonViewModel$pollGroupCart$1$1$1$1) create((f) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (in.swiggy.android.menu.footer.b.R3(r5, r8, r7) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if (r5.W3(r8, true, r7) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        f fVar = (f) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55769a;
        b bVar = this.f55770c;
        if (i2 == 0) {
            l.b(obj);
            if (fVar instanceof g) {
                s sVarA = ((g) fVar).a();
                this.b = null;
                this.f55769a = 1;
            } else {
                if (!(fVar instanceof h)) {
                    p.j();
                    return null;
                }
                in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((h) fVar).c();
                this.b = null;
                this.f55769a = 2;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        if (n.u(this.f55771d)) {
            b.S3(bVar, ((Number) bVar.E.getF87262a()).longValue());
        }
        return Unit.f87273a;
    }
}
