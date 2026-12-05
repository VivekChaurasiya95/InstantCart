package in.swiggy.android.imPdp.views;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.imPdp.PdpState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.views.IMPdpFragment$doOutAnimation$2", f = "IMPdpFragment.kt", l = {684, 687}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMPdpFragment$doOutAnimation$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52988a;
    public final /* synthetic */ IMPdpFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpFragment$doOutAnimation$2(IMPdpFragment iMPdpFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iMPdpFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMPdpFragment$doOutAnimation$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpFragment$doOutAnimation$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        if (kotlinx.coroutines.n.l(75, r8) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52988a;
        IMPdpFragment iMPdpFragment = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f52988a = 1;
            if (n.l(100L, this) != coroutineSingletons) {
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
            kotlin.l.b(obj);
        }
        if (iMPdpFragment.getView() == null) {
            return Unit.f87273a;
        }
        RecyclerView recyclerView = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).x;
        recyclerView.getClass();
        recyclerView.setVisibility(8);
        IMPdpChildLayout iMPdpChildLayout = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E;
        iMPdpChildLayout.getClass();
        iMPdpChildLayout.setVisibility(8);
        ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.clearAnimation();
        ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).x.clearAnimation();
        ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).B.clearAnimation();
        ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).C.clearAnimation();
        return Unit.f87273a;
        in.swiggy.android.widget.instamart.item.kit.pdp.b bVar = iMPdpFragment.W1;
        if (bVar != null) {
            bVar.b();
        }
        iMPdpFragment.W1 = null;
        FragmentActivity activity = iMPdpFragment.getActivity();
        IMPdpActivity iMPdpActivity = activity instanceof IMPdpActivity ? (IMPdpActivity) activity : null;
        if (iMPdpActivity != null) {
            iMPdpActivity.Y0(PdpState.EXITING);
        }
        this.f52988a = 2;
    }
}
