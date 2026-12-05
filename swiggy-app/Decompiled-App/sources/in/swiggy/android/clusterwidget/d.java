package in.swiggy.android.clusterwidget;

import android.widget.FrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31135a;
    public final /* synthetic */ ClusterWidget b;

    public /* synthetic */ d(ClusterWidget clusterWidget, int i2) {
        this.f31135a = i2;
        this.b = clusterWidget;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f A[PHI: r2
  0x001f: PHI (r2v5 java.lang.Integer) = (r2v1 java.lang.Integer), (r2v3 java.lang.Integer) binds: [B:11:0x001d, B:17:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue;
        int i2;
        int minimumHeight;
        int i3 = this.f31135a;
        ClusterWidget clusterWidget = this.b;
        switch (i3) {
            case 0:
                clusterWidget.o = (f) obj;
                break;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                FrameLayout frameLayout = clusterWidget.f31094k;
                if (iIntValue2 != 0) {
                    int i4 = clusterWidget.f31086c;
                    Integer numValueOf = Integer.valueOf(i4);
                    if (i4 <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                        i2 = iIntValue + iIntValue2;
                        minimumHeight = clusterWidget.getMinimumHeight();
                        if (i2 < minimumHeight) {
                            i2 = minimumHeight;
                        }
                        clusterWidget.l(i2);
                    } else {
                        int height = frameLayout.getHeight();
                        numValueOf = Integer.valueOf(height);
                        if (height <= 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            int measuredHeight = frameLayout.getMeasuredHeight();
                            Integer numValueOf2 = measuredHeight > 0 ? Integer.valueOf(measuredHeight) : null;
                            if (numValueOf2 != null) {
                                iIntValue = numValueOf2.intValue();
                            }
                        }
                        i2 = iIntValue + iIntValue2;
                        minimumHeight = clusterWidget.getMinimumHeight();
                        if (i2 < minimumHeight) {
                            i2 = minimumHeight;
                        }
                        clusterWidget.l(i2);
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
