package in.swiggy.android.compose.screen.host;

import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes5.dex */
public final class i7 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35047a;
    public final /* synthetic */ Ref$IntRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f35048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f35049d;

    public /* synthetic */ i7(Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2, androidx.compose.runtime.h1 h1Var, int i2) {
        this.f35047a = i2;
        this.b = ref$IntRef;
        this.f35048c = ref$IntRef2;
        this.f35049d = h1Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f35047a;
        String str = "down";
        androidx.compose.runtime.h1 h1Var = this.f35049d;
        Ref$IntRef ref$IntRef = this.f35048c;
        Ref$IntRef ref$IntRef2 = this.b;
        switch (i2) {
            case 0:
                Triple triple = (Triple) obj;
                int iIntValue = ((Number) triple.f87271a).intValue();
                int iIntValue2 = ((Number) triple.b).intValue();
                if (((Boolean) triple.f87272c).booleanValue()) {
                    int i3 = ref$IntRef2.f87427a;
                    if (iIntValue <= i3 && (iIntValue != i3 || iIntValue2 <= ref$IntRef.f87427a)) {
                        str = (iIntValue < i3 || (iIntValue == i3 && iIntValue2 < ref$IntRef.f87427a)) ? "up" : (String) h1Var.getValue();
                    }
                } else {
                    str = "idle";
                }
                h1Var.setValue(str);
                ref$IntRef2.f87427a = iIntValue;
                ref$IntRef.f87427a = iIntValue2;
                break;
            default:
                Triple triple2 = (Triple) obj;
                int iIntValue3 = ((Number) triple2.f87271a).intValue();
                int iIntValue4 = ((Number) triple2.b).intValue();
                if (((Boolean) triple2.f87272c).booleanValue()) {
                    int i4 = ref$IntRef2.f87427a;
                    if (iIntValue3 <= i4 && (iIntValue3 != i4 || iIntValue4 <= ref$IntRef.f87427a)) {
                        str = (iIntValue3 < i4 || (iIntValue3 == i4 && iIntValue4 < ref$IntRef.f87427a)) ? "up" : (String) h1Var.getValue();
                    }
                } else {
                    str = "idle";
                }
                h1Var.setValue(str);
                ref$IntRef2.f87427a = iIntValue3;
                ref$IntRef.f87427a = iIntValue4;
                break;
        }
        return Unit.f87273a;
    }
}
