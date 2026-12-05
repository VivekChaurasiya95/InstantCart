package in.swiggy.android.imPdp.views;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p0;
import androidx.recyclerview.widget.v0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.views.IMPdpFragment$setupFooterSync$1", f = "IMPdpFragment.kt", l = {445, 449}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMPdpFragment$setupFooterSync$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53017a;
    public final /* synthetic */ IMPdpFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f53019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f53020e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpFragment$setupFooterSync$1(IMPdpFragment iMPdpFragment, int i2, p0 p0Var, LinearLayoutManager linearLayoutManager, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iMPdpFragment;
        this.f53018c = i2;
        this.f53019d = p0Var;
        this.f53020e = linearLayoutManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMPdpFragment$setupFooterSync$1(this.b, this.f53018c, this.f53019d, this.f53020e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpFragment$setupFooterSync$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x009d, code lost:
    
        if (kotlinx.coroutines.n.l(100, r8) == r0) goto L35;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List listG;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53017a;
        IMPdpFragment iMPdpFragment = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f53017a = 1;
            if (n.l(20L, this) != coroutineSingletons) {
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
        iMPdpFragment.Y1 = true;
        return Unit.f87273a;
        in.swiggy.android.widget.instamart.item.kit.pdp.b bVar = iMPdpFragment.W1;
        int size = (bVar == null || (listG = bVar.g()) == null) ? 0 : listG.size();
        int i3 = (size + (-1) != this.f53018c || size <= 1) ? 1 : 2;
        v0 adapter = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).B.getAdapter();
        if ((adapter != null ? adapter.e() : 0) > i3) {
            RecyclerView recyclerView = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).B;
            recyclerView.getClass();
            if (recyclerView.getChildCount() > i3) {
                RecyclerView recyclerView2 = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).B;
                recyclerView2.getClass();
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).B.x0(this.f53019d.c(this.f53020e, com.bumptech.glide.d.K(i3, recyclerView2))[0], 0, null);
            }
        }
        this.f53017a = 2;
    }
}
