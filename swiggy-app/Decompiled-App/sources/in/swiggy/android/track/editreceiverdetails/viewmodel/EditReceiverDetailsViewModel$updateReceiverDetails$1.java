package in.swiggy.android.track.editreceiverdetails.viewmodel;

import androidx.work.impl.model.p;
import defpackage.e;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.track.editreceiverdetails.data.EditReceiverState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.track.editreceiverdetails.viewmodel.EditReceiverDetailsViewModel$updateReceiverDetails$1", f = "EditReceiverDetailsViewModel.kt", l = {273, 286}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class EditReceiverDetailsViewModel$updateReceiverDetails$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66342a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f66343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.deliveryInstructions.c f66344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f66345e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditReceiverDetailsViewModel$updateReceiverDetails$1(b bVar, String str, in.swiggy.android.tejas.deliveryInstructions.c cVar, String str2, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f66343c = str;
        this.f66344d = cVar;
        this.f66345e = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new EditReceiverDetailsViewModel$updateReceiverDetails$1(this.b, this.f66343c, this.f66344d, this.f66345e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditReceiverDetailsViewModel$updateReceiverDetails$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0084, code lost:
    
        if (in.swiggy.android.track.editreceiverdetails.viewmodel.b.R3(r5, "Something went wrong. Please try again later.", r9) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f66342a;
        b bVar = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        q0 q0Var = bVar.f66355l;
        Boolean bool = Boolean.TRUE;
        q0Var.getClass();
        q0Var.l(null, bool);
        in.swiggy.android.track.editreceiverdetails.repository.a aVar = bVar.f66347d;
        in.swiggy.android.tejas.deliveryInstructions.e eVar = new in.swiggy.android.tejas.deliveryInstructions.e(this.f66343c, this.f66344d, this.f66345e);
        this.f66342a = 1;
        obj = aVar.c(eVar, this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        f fVar = (f) obj;
        if (fVar instanceof h) {
            in.swiggy.android.doutils.e eVarT3 = bVar.T3();
            String str = bVar.u;
            String strV3 = bVar.V3();
            String str2 = bVar.x;
            if (str2 == null) {
                str2 = "track_v4";
            }
            in.swiggy.android.doutils.e.d(eVarT3, "impression-pop-up-receiver-details-change-successfull", str, strV3, str2);
            bVar.f66354k.k(EditReceiverState.EditReceiverStateSuccess.INSTANCE);
            q0 q0Var2 = bVar.f66355l;
            Boolean bool2 = Boolean.FALSE;
            q0Var2.getClass();
            q0Var2.l(null, bool2);
        } else {
            if (!(fVar instanceof g)) {
                p.j();
                return null;
            }
            q0 q0Var3 = bVar.f66355l;
            Boolean bool3 = Boolean.FALSE;
            q0Var3.getClass();
            q0Var3.l(null, bool3);
            this.f66342a = 2;
        }
        return Unit.f87273a;
    }
}
