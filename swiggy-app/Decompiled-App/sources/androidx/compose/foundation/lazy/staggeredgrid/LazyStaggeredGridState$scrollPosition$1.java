package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LazyStaggeredGridState$scrollPosition$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, int[]> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iMin;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        w wVar = (w) this.receiver;
        j jVar = wVar.f4247e;
        int[] iArr = new int[iIntValue2];
        ((q) ((w2) wVar.f4246d).getValue()).f4216j.G(iIntValue);
        jVar.n(iIntValue + iIntValue2);
        int iV = jVar.v(iIntValue);
        if (iV == -2 || iV == -1) {
            iMin = 0;
        } else {
            if (iV < 0) {
                androidx.compose.foundation.internal.a.a("Expected positive lane number, got " + iV + " instead.");
            }
            iMin = Math.min(iV, iIntValue2);
        }
        int iO = iIntValue;
        for (int i2 = iMin - 1; -1 < i2; i2--) {
            iO = jVar.o(iO, i2);
            iArr[i2] = iO;
            if (iO == -1) {
                kotlin.collections.u.m(-1, i2, 2, iArr);
                break;
            }
        }
        iArr[iMin] = iIntValue;
        while (true) {
            iMin++;
            if (iMin >= iIntValue2) {
                return iArr;
            }
            iIntValue++;
            int length = jVar.f4173a + ((int[]) jVar.b).length;
            while (true) {
                if (iIntValue >= length) {
                    iIntValue = jVar.f4173a + ((int[]) jVar.b).length;
                    break;
                }
                if (jVar.f(iIntValue, iMin)) {
                    break;
                }
                iIntValue++;
            }
            iArr[iMin] = iIntValue;
        }
    }
}
