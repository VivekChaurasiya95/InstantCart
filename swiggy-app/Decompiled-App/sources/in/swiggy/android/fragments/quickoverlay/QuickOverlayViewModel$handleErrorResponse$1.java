package in.swiggy.android.fragments.quickoverlay;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.activities.PDPLaunchType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.quickoverlay.QuickOverlayViewModel$handleErrorResponse$1", f = "QuickOverlayViewModel.kt", l = {1251}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class QuickOverlayViewModel$handleErrorResponse$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51447a;
    public final /* synthetic */ v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.error.s f51448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f51449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f51450e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickOverlayViewModel$handleErrorResponse$1(v vVar, in.swiggy.android.tejas.commons.error.s sVar, Integer num, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = vVar;
        this.f51448c = sVar;
        this.f51449d = num;
        this.f51450e = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new QuickOverlayViewModel$handleErrorResponse$1(this.b, this.f51448c, this.f51449d, this.f51450e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickOverlayViewModel$handleErrorResponse$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51447a;
        v vVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            PDPLaunchType pDPLaunchType = vVar.A1;
            ObservableBoolean observableBoolean = vVar.b3;
            int i3 = u.f51501a[pDPLaunchType.ordinal()];
            if (i3 == 1) {
                j0 j0Var = vVar.U3;
                in.swiggy.android.commons.utils.l lVar = new in.swiggy.android.commons.utils.l(b.f51477a);
                this.f51447a = 1;
                if (j0Var.emit(lVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i3 == 2 || i3 == 3) {
                if (this.f51450e) {
                    vVar.R2.clear();
                    vVar.V2.clear();
                    observableBoolean.f(true);
                    observableBoolean.b();
                    vVar.T2.f(false);
                }
                vVar.U3();
                in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY4 = vVar.Y4();
                if (aVarY4 == null) {
                    aVarY4 = null;
                }
                if (aVarY4 != null) {
                    aVarY4.f54831f.f(true);
                }
                in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY5 = vVar.Y4();
                in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVar = aVarY5 != null ? aVarY5 : null;
                if (aVar != null) {
                    aVar.a();
                }
            } else if (i3 != 4) {
                androidx.work.impl.model.p.j();
                return null;
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        in.swiggy.android.viewmodelfactoryutils.d dVarD = ((in.swiggy.android.viewmodelfactoryutils.error.j) vVar.z3.getF87262a()).d(this.f51448c, new in.swiggy.android.logging.error.a(vVar.j(), "mReferrer"), this.f51449d);
        if (dVarD != null) {
            ObservableBoolean observableBoolean2 = vVar.X2;
            ObservableArrayList observableArrayList = vVar.W2;
            observableBoolean2.f(true);
            observableArrayList.clear();
            observableArrayList.add(dVarD);
        }
        return Unit.f87273a;
    }
}
