package in.swiggy.android.dorestaurantdetail.viewmodels;

import androidx.camera.camera2.internal.f2;
import androidx.lifecycle.ViewModelKt;
import defpackage.e;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.tejas.r;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dorestaurantdetail.viewmodels.DineoutRestaurantDetailViewModel$getRestaurantDetail$$inlined$ioScope$1", f = "DineoutRestaurantDetailViewModel.kt", l = {161}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutRestaurantDetailViewModel$getRestaurantDetail$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47240a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f47241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f47242d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutRestaurantDetailViewModel$getRestaurantDetail$$inlined$ioScope$1(d dVar, c cVar, String str) {
        super(2, dVar);
        this.f47241c = cVar;
        this.f47242d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        DineoutRestaurantDetailViewModel$getRestaurantDetail$$inlined$ioScope$1 dineoutRestaurantDetailViewModel$getRestaurantDetail$$inlined$ioScope$1 = new DineoutRestaurantDetailViewModel$getRestaurantDetail$$inlined$ioScope$1(dVar, this.f47241c, this.f47242d);
        dineoutRestaurantDetailViewModel$getRestaurantDetail$$inlined$ioScope$1.b = obj;
        return dineoutRestaurantDetailViewModel$getRestaurantDetail$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutRestaurantDetailViewModel$getRestaurantDetail$$inlined$ioScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objK;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47240a;
        c cVar = this.f47241c;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.dovoucher.usecase.b bVar = cVar.D;
            if (bVar == null) {
                Intrinsics.l("voucherCartService");
                throw null;
            }
            String strB0 = CollectionsKt.b0(((Map) bVar.f47477e.f87960a.getValue()).values(), ",", null, null, new in.swiggy.android.dosplitbill.presentation.ui.b(3), 30);
            in.swiggy.android.doeventdetail.usecases.a aVar = cVar.A;
            String str = cVar.c0;
            String str2 = cVar.p0;
            String str3 = cVar.C0;
            aVar.getClass();
            str.getClass();
            str2.getClass();
            String str4 = this.f47242d;
            str4.getClass();
            f2 f2Var = (f2) aVar.f47061g;
            f2Var.getClass();
            boolean zG = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) f2Var.b)).g();
            in.swiggy.android.donetwork.api.b bVar2 = (in.swiggy.android.donetwork.api.b) f2Var.f1067a;
            n nVarD = r.d(r.INSTANCE, zG ? bVar2.b(str, str2, str3, strB0, true, str4) : bVar2.a(str, str2, str3, strB0, true, str4), (in.swiggy.android.tejas.api.c) f2Var.f1069d, (in.swiggy.android.donetwork.transformers.c) f2Var.f1068c, (in.swiggy.android.donetwork.transformers.a) f2Var.f1070e, (in.swiggy.android.dodigitalmenu.transformers.c) f2Var.f1071f, null, 66);
            this.b = null;
            this.f47240a = 1;
            objK = i.k(nVarD, this);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            objK = obj;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(cVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new DineoutRestaurantDetailViewModel$getRestaurantDetail$lambda$0$$inlined$uiScope$1(null, cVar, (in.swiggy.android.tejas.f) objK), 2);
        return Unit.f87273a;
    }
}
