package in.swiggy.android.compose.screen.host;

import com.payu.threedsbase.constants.APIConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuGroupOrderController$fetchAndScheduleNext$2", f = "MenuGroupOrderController.kt", l = {450, 458}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/grouporder/data/models/b;", APIConstants.PAYMENT_API_RESULT, "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class MenuGroupOrderController$fetchAndScheduleNext$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34438a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ oc f34439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f34440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f34441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f34442f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuGroupOrderController$fetchAndScheduleNext$2(oc ocVar, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Ref$BooleanRef ref$BooleanRef3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34439c = ocVar;
        this.f34440d = ref$BooleanRef;
        this.f34441e = ref$BooleanRef2;
        this.f34442f = ref$BooleanRef3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuGroupOrderController$fetchAndScheduleNext$2 menuGroupOrderController$fetchAndScheduleNext$2 = new MenuGroupOrderController$fetchAndScheduleNext$2(this.f34439c, this.f34440d, this.f34441e, this.f34442f, dVar);
        menuGroupOrderController$fetchAndScheduleNext$2.b = obj;
        return menuGroupOrderController$fetchAndScheduleNext$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuGroupOrderController$fetchAndScheduleNext$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        if (in.swiggy.android.compose.screen.host.oc.d(r6, r8, r0) == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009b, code lost:
    
        if (in.swiggy.android.compose.screen.host.oc.b(r6, r8) == r1) goto L39;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var;
        String strG;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34438a;
        oc ocVar = this.f34439c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (!ocVar.b.f84534j.b) {
                return Unit.f87273a;
            }
            if (fVar instanceof in.swiggy.android.tejas.h) {
                in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c();
                boolean z = this.f34440d.f87424a;
                this.b = null;
                this.f34438a = 1;
            } else {
                if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                in.swiggy.android.tejas.commons.error.s sVarA = ((in.swiggy.android.tejas.g) fVar).a();
                this.b = null;
                this.f34438a = 2;
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            this.f34441e.f87424a = true;
            if (this.f34442f.f87424a) {
                in.swiggy.grouporder.data.models.b bVar = ocVar.t;
                if ((bVar != null ? Intrinsics.e(bVar.getLockedStatus(), Boolean.TRUE) : false) && ((pc) ocVar.f35347m.getValue()).f35384d && (d0Var = ocVar.o) != null && (strG = ocVar.g()) != null) {
                    kotlinx.coroutines.n.w(d0Var, null, null, new MenuGroupOrderController$unlockGroupCart$1(ocVar, strG, null), 3);
                }
            }
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
