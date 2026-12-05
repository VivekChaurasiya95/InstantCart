package in.swiggy.android.mvvm.bindingadapters;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.view.snowfall.SnowfallView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57528a;
    public final /* synthetic */ SnowfallView b;

    public /* synthetic */ c(SnowfallView snowfallView, int i2) {
        this.f57528a = i2;
        this.b = snowfallView;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:17:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0041  */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    @Override // java.lang.Runnable
    public final void run() {
        double d2;
        double d3;
        int i2 = this.f57528a;
        SnowfallView snowfallView = this.b;
        switch (i2) {
            case 0:
                snowfallView.setVisibility(8);
                break;
            default:
                in.swiggy.android.view.snowfall.f[] fVarArr = snowfallView.f68324j;
                if (fVarArr != null) {
                    boolean z = false;
                    for (in.swiggy.android.view.snowfall.f fVar : fVarArr) {
                        boolean z2 = fVar.f68348k;
                        com.google.android.exoplayer2.text.ssa.c cVar = fVar.b;
                        if (z2) {
                            fVar.f68345h += fVar.f68343f;
                            d2 = fVar.f68346i + fVar.f68344g;
                            fVar.f68346i = d2;
                            d3 = cVar.b;
                            if (d2 > d3) {
                                if (z2) {
                                    fVar.f68346i = d3 + ((double) fVar.f68340c);
                                    fVar.f68349l = true;
                                } else if (fVar.f68349l) {
                                    fVar.f68349l = false;
                                    fVar.b(null);
                                } else {
                                    fVar.b(Double.valueOf(-fVar.f68340c));
                                }
                            }
                            z = true;
                        } else {
                            double d4 = fVar.f68346i;
                            if (d4 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d4 < cVar.b) {
                                fVar.f68345h += fVar.f68343f;
                                d2 = fVar.f68346i + fVar.f68344g;
                                fVar.f68346i = d2;
                                d3 = cVar.b;
                                if (d2 > d3) {
                                    if (z2) {
                                        fVar.f68346i = d3 + ((double) fVar.f68340c);
                                        fVar.f68349l = true;
                                    } else if (fVar.f68349l) {
                                        fVar.f68349l = false;
                                        fVar.b(null);
                                    } else {
                                        fVar.b(Double.valueOf(-fVar.f68340c));
                                    }
                                }
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        snowfallView.postInvalidateOnAnimation();
                    }
                    break;
                }
                break;
        }
    }
}
