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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dogallery.viewmodel.DineoutGalleryViewModel$getGalleryData$$inlined$ioScope$1", f = "DineoutGalleryViewModel.kt", l = {158}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutGalleryViewModel$getGalleryData$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47132a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f47133c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutGalleryViewModel$getGalleryData$$inlined$ioScope$1(kotlin.coroutines.d dVar, c cVar) {
        super(2, dVar);
        this.f47133c = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutGalleryViewModel$getGalleryData$$inlined$ioScope$1 dineoutGalleryViewModel$getGalleryData$$inlined$ioScope$1 = new DineoutGalleryViewModel$getGalleryData$$inlined$ioScope$1(dVar, this.f47133c);
        dineoutGalleryViewModel$getGalleryData$$inlined$ioScope$1.b = obj;
        return dineoutGalleryViewModel$getGalleryData$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutGalleryViewModel$getGalleryData$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47132a;
        c cVar = this.f47133c;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.dobookinglist.usecases.a aVar = cVar.f47146d;
            String str = cVar.s;
            String str2 = cVar.t;
            String str3 = cVar.u;
            f2 f2Var = (f2) aVar.f45355e;
            n nVarO = (str3 == null || str3.length() == 0) ? f2.O(f2Var, str, null, null, 6) : f2.O(f2Var, null, str2, str3, 1);
            this.b = null;
            this.f47132a = 1;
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
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(cVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new DineoutGalleryViewModel$getGalleryData$lambda$0$$inlined$uiScope$1(null, cVar, (in.swiggy.android.tejas.f) obj), 2);
        return Unit.f87273a;
    }
}
