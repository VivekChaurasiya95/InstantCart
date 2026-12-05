package in.swiggy.android.menupage.subpages.progressiveprofiling.fragment;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.vegmode.e;
import in.swiggy.android.vegmode.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.reflect.k;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.ProgressiveProfilingMenuBottomSheetViewModel$callSignalAPI$1", f = "ProgressiveProfilingMenuBottomSheetViewModel.kt", l = {169}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ProgressiveProfilingMenuBottomSheetViewModel$callSignalAPI$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56663a;
    public final /* synthetic */ CTA b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f56664c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressiveProfilingMenuBottomSheetViewModel$callSignalAPI$1(CTA cta, c cVar, d dVar) {
        super(2, dVar);
        this.b = cta;
        this.f56664c = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ProgressiveProfilingMenuBottomSheetViewModel$callSignalAPI$1(this.b, this.f56664c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ProgressiveProfilingMenuBottomSheetViewModel$callSignalAPI$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String link;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56663a;
        if (i2 == 0) {
            l.b(obj);
            CTA cta = this.b;
            if (Intrinsics.e(cta != null ? cta.getType() : null, "SIGNAL") && (link = cta.getLink()) != null) {
                k[] kVarArr = c.A;
                q0 q0Var = e.f68133a;
                e.d(in.swiggy.android.vegmode.d.f68132a);
                e.d(f.f68137a);
                in.swiggy.android.menupage.profilingsignal.b bVar = this.f56664c.f56671g;
                this.f56663a = 1;
                if (bVar.a(link, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
