package in.swiggy.android.instamart_widgets_kit.crossitems;

import defpackage.e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55022a = -1;
    public final j0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f55023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j0 f55024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j0 f55025e;

    public b() {
        j0 j0VarB = k.b(0, 0, null, 7);
        this.b = j0VarB;
        this.f55023c = j0VarB;
        j0 j0VarB2 = k.b(0, 0, null, 7);
        this.f55024d = j0VarB2;
        this.f55025e = j0VarB2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        IMCrossSellPositionUseCase$hideCrossSell$1 iMCrossSellPositionUseCase$hideCrossSell$1;
        if (continuationImpl instanceof IMCrossSellPositionUseCase$hideCrossSell$1) {
            iMCrossSellPositionUseCase$hideCrossSell$1 = (IMCrossSellPositionUseCase$hideCrossSell$1) continuationImpl;
            int i2 = iMCrossSellPositionUseCase$hideCrossSell$1.f55018c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iMCrossSellPositionUseCase$hideCrossSell$1.f55018c = i2 - Integer.MIN_VALUE;
            } else {
                iMCrossSellPositionUseCase$hideCrossSell$1 = new IMCrossSellPositionUseCase$hideCrossSell$1(this, continuationImpl);
            }
        } else {
            iMCrossSellPositionUseCase$hideCrossSell$1 = new IMCrossSellPositionUseCase$hideCrossSell$1(this, continuationImpl);
        }
        Object obj = iMCrossSellPositionUseCase$hideCrossSell$1.f55017a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = iMCrossSellPositionUseCase$hideCrossSell$1.f55018c;
        if (i3 == 0) {
            l.b(obj);
            int i4 = this.f55022a;
            if (i4 != -1) {
                Integer num = new Integer(i4);
                iMCrossSellPositionUseCase$hideCrossSell$1.f55018c = 1;
                if (this.f55024d.emit(num, iMCrossSellPositionUseCase$hideCrossSell$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        this.f55022a = -1;
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(int i2, in.swiggy.android.mvvm.base.a aVar, ContinuationImpl continuationImpl) {
        IMCrossSellPositionUseCase$showCrossSellAtPosition$1 iMCrossSellPositionUseCase$showCrossSellAtPosition$1;
        if (continuationImpl instanceof IMCrossSellPositionUseCase$showCrossSellAtPosition$1) {
            iMCrossSellPositionUseCase$showCrossSellAtPosition$1 = (IMCrossSellPositionUseCase$showCrossSellAtPosition$1) continuationImpl;
            int i3 = iMCrossSellPositionUseCase$showCrossSellAtPosition$1.f55021d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                iMCrossSellPositionUseCase$showCrossSellAtPosition$1.f55021d = i3 - Integer.MIN_VALUE;
            } else {
                iMCrossSellPositionUseCase$showCrossSellAtPosition$1 = new IMCrossSellPositionUseCase$showCrossSellAtPosition$1(this, continuationImpl);
            }
        } else {
            iMCrossSellPositionUseCase$showCrossSellAtPosition$1 = new IMCrossSellPositionUseCase$showCrossSellAtPosition$1(this, continuationImpl);
        }
        Object obj = iMCrossSellPositionUseCase$showCrossSellAtPosition$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = iMCrossSellPositionUseCase$showCrossSellAtPosition$1.f55021d;
        if (i4 == 0) {
            l.b(obj);
            Pair pair = new Pair(new Integer(i2), aVar);
            iMCrossSellPositionUseCase$showCrossSellAtPosition$1.f55019a = i2;
            iMCrossSellPositionUseCase$showCrossSellAtPosition$1.f55021d = 1;
            if (this.b.emit(pair, iMCrossSellPositionUseCase$showCrossSellAtPosition$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = iMCrossSellPositionUseCase$showCrossSellAtPosition$1.f55019a;
            l.b(obj);
        }
        this.f55022a = i2;
        return Unit.f87273a;
    }
}
