package in.swiggy.android.docombinedinventory.viewmodels;

import androidx.lifecycle.ViewModelKt;
import defpackage.e;
import in.swiggy.android.commons.utils.f;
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
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.docombinedinventory.viewmodels.CombinedInventoryViewModel$fetchInventory$$inlined$ioScope$1", f = "CombinedInventoryViewModel.kt", l = {165}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class CombinedInventoryViewModel$fetchInventory$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45730a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f45731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f45732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedInventoryViewModel$fetchInventory$$inlined$ioScope$1(d dVar, a aVar, String str) {
        super(2, dVar);
        this.f45731c = aVar;
        this.f45732d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        CombinedInventoryViewModel$fetchInventory$$inlined$ioScope$1 combinedInventoryViewModel$fetchInventory$$inlined$ioScope$1 = new CombinedInventoryViewModel$fetchInventory$$inlined$ioScope$1(dVar, this.f45731c, this.f45732d);
        combinedInventoryViewModel$fetchInventory$$inlined$ioScope$1.b = obj;
        return combinedInventoryViewModel$fetchInventory$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CombinedInventoryViewModel$fetchInventory$$inlined$ioScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45730a;
        a aVar = this.f45731c;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.dobookinglist.usecases.a aVar2 = aVar.f45743d;
            String str = aVar.u;
            String str2 = aVar.z;
            String str3 = aVar.x;
            String str4 = aVar.v;
            String str5 = aVar.w;
            String str6 = aVar.A;
            n nVarR3 = aVar2.R3(str, str2, str3, this.f45732d, str4, str5, str6.length() > 0 ? str6 : null);
            this.b = null;
            this.f45730a = 1;
            obj = i.k(nVarR3, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(aVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new CombinedInventoryViewModel$fetchInventory$lambda$0$$inlined$uiScope$1(null, aVar, (in.swiggy.android.tejas.f) obj), 2);
        return Unit.f87273a;
    }
}
