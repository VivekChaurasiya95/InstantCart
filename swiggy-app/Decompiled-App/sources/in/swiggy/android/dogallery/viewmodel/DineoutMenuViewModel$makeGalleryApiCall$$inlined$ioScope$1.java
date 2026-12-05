package in.swiggy.android.dogallery.viewmodel;

import androidx.camera.camera2.internal.f2;
import androidx.lifecycle.ViewModelKt;
import defpackage.e;
import in.swiggy.android.commons.utils.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dogallery.viewmodel.DineoutMenuViewModel$makeGalleryApiCall$$inlined$ioScope$1", f = "DineoutMenuViewModel.kt", l = {158}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutMenuViewModel$makeGalleryApiCall$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47138a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f47139c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutMenuViewModel$makeGalleryApiCall$$inlined$ioScope$1(kotlin.coroutines.d dVar, d dVar2) {
        super(2, dVar);
        this.f47139c = dVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutMenuViewModel$makeGalleryApiCall$$inlined$ioScope$1 dineoutMenuViewModel$makeGalleryApiCall$$inlined$ioScope$1 = new DineoutMenuViewModel$makeGalleryApiCall$$inlined$ioScope$1(dVar, this.f47139c);
        dineoutMenuViewModel$makeGalleryApiCall$$inlined$ioScope$1.b = obj;
        return dineoutMenuViewModel$makeGalleryApiCall$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutMenuViewModel$makeGalleryApiCall$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47138a;
        d dVar = this.f47139c;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.dobookinglist.usecases.a aVar = dVar.f47156d;
            n nVarO = f2.O((f2) aVar.f45355e, dVar.t, null, null, 6);
            this.b = null;
            this.f47138a = 1;
            obj = i.k(nVarO, this);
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
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(dVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new DineoutMenuViewModel$makeGalleryApiCall$lambda$0$$inlined$uiScope$1(null, (in.swiggy.android.tejas.f) obj, dVar), 2);
        return Unit.f87273a;
    }
}
