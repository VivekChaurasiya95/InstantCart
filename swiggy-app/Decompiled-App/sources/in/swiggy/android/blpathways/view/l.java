package in.swiggy.android.blpathways.view;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30709a;
    public final /* synthetic */ n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f30710c;

    public /* synthetic */ l(n nVar, s sVar, int i2) {
        this.f30709a = i2;
        this.b = nVar;
        this.f30710c = sVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f30709a;
        s sVar = this.f30710c;
        n nVar = this.b;
        switch (i2) {
            case 0:
                nVar.f30720f = false;
                if (nVar.b == sVar) {
                    Integer num = nVar.f30717c;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        View viewJ = sVar.j(iIntValue);
                        if (viewJ != null) {
                            int height = viewJ.getHeight();
                            Integer numValueOf = Integer.valueOf(height);
                            if (height <= 0) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                nVar.f30716a.setIndicatorContentHeight(numValueOf.intValue());
                            }
                        }
                        int i3 = 1;
                        if (!nVar.b()) {
                            nVar.d(iIntValue, 10);
                            sVar.k(new l(nVar, sVar, i3));
                        } else {
                            nVar.f30719e = true;
                        }
                    }
                }
                break;
            default:
                if (nVar.b == sVar) {
                    nVar.e();
                }
                break;
        }
        return Unit.f87273a;
    }
}
