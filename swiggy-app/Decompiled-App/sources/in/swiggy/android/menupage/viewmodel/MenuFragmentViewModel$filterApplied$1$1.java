package in.swiggy.android.menupage.viewmodel;

import androidx.databinding.ObservableArrayList;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$filterApplied$1$1", f = "MenuFragmentViewModel.kt", l = {2703}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFragmentViewModel$filterApplied$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56847a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f56848c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFragmentViewModel$filterApplied$1$1(s sVar, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = sVar;
        this.f56848c = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFragmentViewModel$filterApplied$1$1(this.b, this.f56848c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFragmentViewModel$filterApplied$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        s sVar = this.b;
        d dVar = sVar.M4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56847a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f56847a = 1;
            if (kotlinx.coroutines.n.l(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        ObservableArrayList observableArrayList = sVar.k4;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : observableArrayList) {
            if (obj2 instanceof in.swiggy.android.menupage.widgetviewmodel.f) {
                arrayList.add(obj2);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        int i3 = this.f56848c;
        if (zIsEmpty) {
            i3++;
        }
        d.u0(dVar, i3);
        dVar.u.b();
        return Unit.f87273a;
    }
}
