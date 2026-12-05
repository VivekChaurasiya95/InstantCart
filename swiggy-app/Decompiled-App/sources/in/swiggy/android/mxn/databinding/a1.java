package in.swiggy.android.mxn.databinding;

import android.view.View;
import in.swiggy.android.mxn.feature.container.CardContainerWidget;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 extends androidx.databinding.z {
    public final /* synthetic */ int w;
    public final CardContainerWidget x;
    public in.swiggy.android.mxn.feature.container.f y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(androidx.databinding.g gVar, View view, int i2) {
        super(0, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                CardContainerWidget cardContainerWidget = (CardContainerWidget) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.x = cardContainerWidget;
                this.z = -1L;
                cardContainerWidget.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 1, null, null);
                this.z = -1L;
                CardContainerWidget cardContainerWidget2 = (CardContainerWidget) objArrX[0];
                this.x = cardContainerWidget2;
                cardContainerWidget2.setTag(null);
                K(view);
                t();
                break;
        }
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
        }
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.mxn.feature.container.f) obj;
                synchronized (this) {
                    this.z |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (132 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.mxn.feature.container.f) obj;
                synchronized (this) {
                    this.z |= 1;
                    break;
                }
                c(132);
                C();
                return true;
        }
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        int iIntValue;
        long j3;
        int i3;
        int i4;
        in.swiggy.android.mxn.feature.container.model.b bVarF0 = null;
        int i5 = 0;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.mxn.feature.container.f fVar = this.y;
                long j4 = 3 & j2;
                if (j4 == 0 || fVar == null) {
                    i2 = 0;
                    iIntValue = 0;
                } else {
                    bVarF0 = fVar.F0();
                    int iIntValue2 = ((Number) fVar.q.getF87262a()).intValue();
                    int iIntValue3 = ((Number) fVar.p.getF87262a()).intValue();
                    iIntValue = ((Number) fVar.r.getF87262a()).intValue();
                    i2 = iIntValue2;
                    i5 = iIntValue3;
                }
                if (j4 != 0) {
                    kotlin.jvm.internal.m.i0(this.x, i5);
                    kotlin.jvm.internal.m.j0(this.x, i2);
                    kotlin.jvm.internal.m.f0(this.x, iIntValue);
                    this.x.setDataModel(bVarF0);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j3 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.mxn.feature.container.f fVar2 = this.y;
                long j5 = 3 & j3;
                if (j5 == 0 || fVar2 == null) {
                    i3 = 0;
                    i4 = 0;
                } else {
                    int iIntValue4 = ((Number) fVar2.q.getF87262a()).intValue();
                    int iIntValue5 = ((Number) fVar2.p.getF87262a()).intValue();
                    int iIntValue6 = ((Number) fVar2.r.getF87262a()).intValue();
                    bVarF0 = fVar2.F0();
                    i3 = iIntValue4;
                    i5 = iIntValue5;
                    i4 = iIntValue6;
                }
                if (j5 != 0) {
                    kotlin.jvm.internal.m.i0(this.x, i5);
                    kotlin.jvm.internal.m.j0(this.x, i3);
                    kotlin.jvm.internal.m.f0(this.x, i4);
                    CardContainerWidget cardContainerWidget = this.x;
                    int i6 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                    cardContainerWidget.getClass();
                    if (bVarF0 == null) {
                        cardContainerWidget.setVisibility(8);
                        return;
                    } else {
                        cardContainerWidget.setDataModel(bVarF0);
                        return;
                    }
                }
                return;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.z = 2L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.z = 2L;
                    break;
                }
                C();
                return;
        }
    }
}
