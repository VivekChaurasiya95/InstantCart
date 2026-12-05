package in.swiggy.android.feature.print;

import in.swiggy.android.feature.print.fragment.PrintPreviewFragment;
import in.swiggy.android.feature.print.viewmodels.z;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.print.FragmentActionServices$updatePrintPreviewDataAndUi$1$1$1", f = "FragmentActionServices.kt", l = {93}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FragmentActionServices$updatePrintPreviewDataAndUi$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49704a;
    public final /* synthetic */ PrintPreviewFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f49705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.feature.print.viewmodels.g f49706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.feature.print.viewmodels.g f49707e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentActionServices$updatePrintPreviewDataAndUi$1$1$1(PrintPreviewFragment printPreviewFragment, ArrayList arrayList, in.swiggy.android.feature.print.viewmodels.g gVar, in.swiggy.android.feature.print.viewmodels.g gVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = printPreviewFragment;
        this.f49705c = arrayList;
        this.f49706d = gVar;
        this.f49707e = gVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FragmentActionServices$updatePrintPreviewDataAndUi$1$1$1(this.b, this.f49705c, this.f49706d, this.f49707e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FragmentActionServices$updatePrintPreviewDataAndUi$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49704a;
        if (i2 == 0) {
            l.b(obj);
            z zVar = (z) this.b.u1();
            this.f49704a = 1;
            if (zVar.R3(this.f49705c, this.f49706d, this.f49707e, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
