package in.swiggy.android.discovery.contextualtrigger.triggers;

import androidx.work.impl.model.p;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.d0;
import in.swiggy.android.imCart.e0;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f41742a;

    public j(k kVar) {
        this.f41742a = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // kotlinx.coroutines.flow.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object emit(Pair pair, kotlin.coroutines.d dVar) {
        FloatyCartOffsetHandler$setup$1$2$emit$1 floatyCartOffsetHandler$setup$1$2$emit$1;
        FloatyOffsetBlockReason floatyOffsetBlockReason;
        e0 e0Var;
        k kVar = this.f41742a;
        Lazy lazy = kVar.f41754m;
        Lazy lazy2 = kVar.n;
        if (dVar instanceof FloatyCartOffsetHandler$setup$1$2$emit$1) {
            floatyCartOffsetHandler$setup$1$2$emit$1 = (FloatyCartOffsetHandler$setup$1$2$emit$1) dVar;
            int i2 = floatyCartOffsetHandler$setup$1$2$emit$1.f41702e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                floatyCartOffsetHandler$setup$1$2$emit$1.f41702e = i2 - Integer.MIN_VALUE;
            } else {
                floatyCartOffsetHandler$setup$1$2$emit$1 = new FloatyCartOffsetHandler$setup$1$2$emit$1(this, dVar);
            }
        } else {
            floatyCartOffsetHandler$setup$1$2$emit$1 = new FloatyCartOffsetHandler$setup$1$2$emit$1(this, dVar);
        }
        Object obj = floatyCartOffsetHandler$setup$1$2$emit$1.f41700c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = floatyCartOffsetHandler$setup$1$2$emit$1.f41702e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            e0 e0Var2 = (e0) pair.f87263a;
            floatyOffsetBlockReason = (FloatyOffsetBlockReason) pair.b;
            long j2 = kVar.f41746e;
            floatyCartOffsetHandler$setup$1$2$emit$1.f41699a = e0Var2;
            floatyCartOffsetHandler$setup$1$2$emit$1.b = floatyOffsetBlockReason;
            floatyCartOffsetHandler$setup$1$2$emit$1.f41702e = 1;
            if (n.l(j2, floatyCartOffsetHandler$setup$1$2$emit$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            e0Var = e0Var2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            floatyOffsetBlockReason = floatyCartOffsetHandler$setup$1$2$emit$1.b;
            e0Var = floatyCartOffsetHandler$setup$1$2$emit$1.f41699a;
            kotlin.l.b(obj);
        }
        int i4 = i.f41741a[floatyOffsetBlockReason.ordinal()];
        if (i4 == 1) {
            boolean z = kVar.f41749h;
            in.swiggy.android.mvvm.services.k kVar2 = kVar.f41745d;
            int iN = z ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_10dp) : kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_65dp);
            if (e0Var == null) {
                if (z) {
                    iN = ((Number) kVar.f41753l.getF87262a()).intValue();
                } else {
                    iN = 0;
                }
            } else if (!(e0Var instanceof d0)) {
                if (!(e0Var instanceof c0)) {
                    p.j();
                    return null;
                }
                if (!((c0) e0Var).f52017a.b.isEmpty()) {
                    if (z) {
                        iN = ((Number) kVar.f41753l.getF87262a()).intValue();
                    } else {
                        iN = 0;
                    }
                }
            }
            k.a(kVar, iN);
        } else if (i4 != 2) {
            if (i4 != 3) {
                p.j();
                return null;
            }
            if (kVar.f41752k != ((Number) lazy2.getF87262a()).intValue()) {
                k.a(kVar, ((Number) lazy2.getF87262a()).intValue());
            }
        } else if (kVar.f41752k != ((Number) lazy.getF87262a()).intValue()) {
            k.a(kVar, ((Number) lazy.getF87262a()).intValue());
        }
        return Unit.f87273a;
    }
}
