package in.swiggy.android.mxn.databinding;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class t0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58428a;
    public in.swiggy.android.mxn.instamart.grid.viewModel.c b;

    public /* synthetic */ t0(int i2) {
        this.f58428a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String strH;
        switch (this.f58428a) {
            case 0:
                in.swiggy.android.mxn.instamart.grid.viewModel.c cVar = this.b;
                ToolTipTargetData toolTipTargetData = cVar.f59826k;
                if ((toolTipTargetData != null ? toolTipTargetData.f57105a : null) != ToolTipType.DINECASH) {
                    if ((toolTipTargetData != null ? toolTipTargetData.f57105a : null) != ToolTipType.DINECASH_RDP) {
                        cVar.W3();
                        ToolTipTargetData toolTipTargetData2 = cVar.f59826k;
                        if (toolTipTargetData2 == null || (str = toolTipTargetData2.f57106c) == null || (strH = in.swiggy.android.discovery.b.H(str)) == null) {
                            cVar.r.postValue(Boolean.TRUE);
                        } else {
                            cVar.q.postValue(Boolean.TRUE);
                            in.swiggy.android.listingkit.interfaces.k.q(cVar.f59821f, "deeplink", strH, null, cVar.U3(), 4);
                        }
                    }
                }
                break;
            default:
                this.b.r.postValue(Boolean.TRUE);
                break;
        }
        return null;
    }
}
