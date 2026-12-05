package in.swiggy.android.widget.im.cross.sell.compose.factory;

import androidx.compose.foundation.lazy.grid.y;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.f0;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f73497a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f73498c;

    public j(k kVar, y yVar, Function0 function0) {
        this.f73497a = kVar;
        this.b = yVar;
        this.f73498c = function0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008c, code lost:
    
        if (in.swiggy.android.widget.im.cross.sell.compose.factory.k.b(r4, r12.b, r13, r0) == r1) goto L30;
     */
    @Override // kotlinx.coroutines.flow.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(in.swiggy.android.instamart.crosssell.core.f fVar, kotlin.coroutines.d dVar) {
        IMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1 iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1;
        Integer num;
        if (dVar instanceof IMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1) {
            iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1 = (IMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1) dVar;
            int i2 = iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.f73453d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.f73453d = i2 - Integer.MIN_VALUE;
            } else {
                iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1 = new IMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1(this, dVar);
            }
        } else {
            iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1 = new IMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1(this, dVar);
        }
        Object objH = iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.f73453d;
        k kVar = this.f73497a;
        if (i3 == 0) {
            kotlin.l.b(objH);
            long j2 = fVar.f53509a;
            if (j2 > 0) {
                iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.f73451a = fVar;
                iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.f73453d = 1;
                if (kotlinx.coroutines.n.l(j2, iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1) != coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            fVar = iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.f73451a;
            kotlin.l.b(objH);
        } else if (i3 == 2) {
            kotlin.l.b(objH);
            num = (Integer) objH;
            if (num != null) {
                return Unit.f87273a;
            }
            int iIntValue = num.intValue();
            iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.f73451a = null;
            iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.f73453d = 3;
        } else {
            if (i3 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objH);
        }
        return Unit.f87273a;
        in.swiggy.android.instamart.crosssell.core.f fVar2 = fVar;
        kotlin.time.e eVar = kotlin.time.f.b;
        long jK0 = com.google.android.play.core.appupdate.b.K0(1000L, DurationUnit.MILLISECONDS);
        IMCrossSellRevealUseCase$RevealScroll$1$1$1$index$1 iMCrossSellRevealUseCase$RevealScroll$1$1$1$index$1 = new IMCrossSellRevealUseCase$RevealScroll$1$1$1$index$1(kVar, this.b, this.f73498c, fVar2, null);
        iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.f73451a = null;
        iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.f73453d = 2;
        objH = f0.h(kotlinx.coroutines.n.B(jK0), iMCrossSellRevealUseCase$RevealScroll$1$1$1$index$1, iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1);
        if (objH != coroutineSingletons) {
            num = (Integer) objH;
            if (num != null) {
                return Unit.f87273a;
            }
            int iIntValue2 = num.intValue();
            iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.f73451a = null;
            iMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1.f73453d = 3;
        }
        return coroutineSingletons;
    }
}
