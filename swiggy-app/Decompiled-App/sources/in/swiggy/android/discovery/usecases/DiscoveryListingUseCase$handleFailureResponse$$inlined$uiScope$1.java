package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.discovery.models.ApiSource;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$handleFailureResponse$$inlined$uiScope$1", f = "DiscoveryListingUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DiscoveryListingUseCase$handleFailureResponse$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42653a;
    public final /* synthetic */ o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.g f42654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ApiSource f42655d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$handleFailureResponse$$inlined$uiScope$1(kotlin.coroutines.d dVar, o0 o0Var, in.swiggy.android.tejas.g gVar, ApiSource apiSource) {
        super(2, dVar);
        this.b = o0Var;
        this.f42654c = gVar;
        this.f42655d = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryListingUseCase$handleFailureResponse$$inlined$uiScope$1 discoveryListingUseCase$handleFailureResponse$$inlined$uiScope$1 = new DiscoveryListingUseCase$handleFailureResponse$$inlined$uiScope$1(dVar, this.b, this.f42654c, this.f42655d);
        discoveryListingUseCase$handleFailureResponse$$inlined$uiScope$1.f42653a = obj;
        return discoveryListingUseCase$handleFailureResponse$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$handleFailureResponse$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        y0 y0Var;
        int i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        o0 o0Var = this.b;
        in.swiggy.android.pagination.d dVar = o0Var.p4;
        String str = dVar.f61615l;
        in.swiggy.android.tejas.g gVar = this.f42654c;
        if ((str == null || StringsKt.T(str)) && (y0Var = o0Var.f42909e) != null) {
            in.swiggy.android.tejas.commons.error.s sVarA = gVar.a();
            in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) y0Var;
            sVarA.getClass();
            if (kVar.f42242d.k() == DiscoveryType.LANDING) {
                y yVarS4 = kVar.s4();
                yVarS4.getClass();
                boolean z = (sVarA instanceof in.swiggy.android.tejas.commons.error.j) || (sVarA instanceof in.swiggy.android.tejas.commons.error.b);
                ObservableBoolean observableBoolean = yVarS4.y1;
                if (z) {
                    observableBoolean.f(false);
                } else {
                    observableBoolean.f(true);
                }
            }
        }
        in.swiggy.android.tejas.commons.error.s sVarA2 = gVar.a();
        if (!(sVarA2 instanceof in.swiggy.android.tejas.commons.error.r) || !(((in.swiggy.android.tejas.commons.error.r) sVarA2).a() instanceof CancellationException)) {
            k1 k1VarO4 = o0Var.o4();
            in.swiggy.android.tejas.commons.error.s sVarA3 = gVar.a();
            in.swiggy.android.repositories.listing.d dVar2 = k1VarO4.n;
            sVarA3.getClass();
            int i3 = k1VarO4.G;
            ObservableArrayList observableArrayList = k1VarO4.f42864d;
            y1 y1Var = k1VarO4.C;
            y1Var.f43031k.f(8);
            if (k1VarO4.F && k1VarO4.L && y1Var.f43032l < observableArrayList.size()) {
                j4.r(observableArrayList, y1Var.f43032l);
            } else if (k1VarO4.L && (i2 = i3 + 1) < observableArrayList.size() && !dVar2.f62804e) {
                j4.r(observableArrayList, i2);
            }
            if (!k1VarO4.F && dVar2.f62804e) {
                dVar2.f62801a.onNext(new in.swiggy.android.repositories.listing.a(sVarA3));
            } else {
                k1VarO4.L = false;
                o0Var.A.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.l0(true)));
                o0Var.A3.f(false);
                if (o0Var.y2) {
                    o0Var.S4(sVarA2, gVar.c(), this.f42655d);
                } else {
                    dVar.c();
                }
            }
        }
        o0Var.w2 = false;
        return Unit.f87273a;
    }
}
