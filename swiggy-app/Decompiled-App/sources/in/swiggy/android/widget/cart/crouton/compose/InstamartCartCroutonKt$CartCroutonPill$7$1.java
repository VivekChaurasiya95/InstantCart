package in.swiggy.android.widget.cart.crouton.compose;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.cart.crouton.compose.InstamartCartCroutonKt$CartCroutonPill$7$1", f = "InstamartCartCrouton.kt", l = {446}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartCroutonKt$CartCroutonPill$7$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget.cart.crouton.compose.kit.h f69094a;
    public in.swiggy.android.widget.cart.crouton.compose.kit.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f69095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f69096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f69097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.cart.crouton.compose.kit.k f69098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f69099g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonKt$CartCroutonPill$7$1(f fVar, boolean z, in.swiggy.android.widget.cart.crouton.compose.kit.k kVar, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f69096d = fVar;
        this.f69097e = z;
        this.f69098f = kVar;
        this.f69099g = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartCroutonKt$CartCroutonPill$7$1(this.f69096d, this.f69097e, this.f69098f, this.f69099g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartCroutonKt$CartCroutonPill$7$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.widget.cart.crouton.compose.kit.h hVar;
        in.swiggy.android.widget.cart.crouton.compose.kit.i iVar;
        in.swiggy.android.widget.cart.crouton.compose.kit.h hVar2;
        f fVar = this.f69096d;
        h1 h1Var = fVar.f69142c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f69095c;
        in.swiggy.android.widget.cart.crouton.compose.kit.i iVarA = null;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (fVar.a()) {
                return Unit.f87273a;
            }
            if (!this.f69097e) {
                return Unit.f87273a;
            }
            in.swiggy.android.widget.cart.crouton.compose.kit.k kVar = this.f69098f;
            hVar = kVar.f69198i;
            if (hVar == null) {
                return Unit.f87273a;
            }
            fVar.e(true);
            in.swiggy.android.widget.cart.crouton.compose.kit.i iVar2 = kVar.f69194e;
            int i3 = iVar2 != null ? iVar2.b : -1;
            in.swiggy.android.widget.cart.crouton.compose.kit.i iVar3 = (in.swiggy.android.widget.cart.crouton.compose.kit.i) ((w2) h1Var).getValue();
            if (i3 > (iVar3 != null ? iVar3.b : -1)) {
                in.swiggy.android.widget.cart.crouton.compose.kit.i iVar4 = (in.swiggy.android.widget.cart.crouton.compose.kit.i) ((w2) h1Var).getValue();
                fVar.d(iVar4 != null ? in.swiggy.android.widget.cart.crouton.compose.kit.i.a(iVar4, 100.0f) : null);
                this.f69094a = hVar;
                this.b = iVar2;
                this.f69095c = 1;
                if (kotlinx.coroutines.n.l(350L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                iVar = iVar2;
                hVar2 = hVar;
            }
            ((w2) fVar.f69144e).setValue(hVar);
            ((w2) fVar.f69143d).setValue(Boolean.TRUE);
            this.f69099g.invoke();
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        iVar = this.b;
        hVar2 = this.f69094a;
        kotlin.l.b(obj);
        if (iVar != null && iVar.b == iVar.f69184a - 1 && ((int) iVar.f69185c) == 100) {
            iVarA = iVar;
        } else if (iVar != null) {
            iVarA = in.swiggy.android.widget.cart.crouton.compose.kit.i.a(iVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        fVar.d(iVarA);
        hVar = hVar2;
        ((w2) fVar.f69144e).setValue(hVar);
        ((w2) fVar.f69143d).setValue(Boolean.TRUE);
        this.f69099g.invoke();
        return Unit.f87273a;
    }
}
