package in.swiggy.android.mxn.feature.floatingwidget.viewmodel;

import in.swiggy.android.commonsui.utils.AssetType;
import in.swiggy.android.commonsui.utils.f;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.android.mxn.feature.floatingwidget.view.FloatyWidgetView;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58858a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar, int i2) {
        this.f58858a = i2;
        this.b = eVar;
    }

    @Override // in.swiggy.android.commonsui.utils.f
    public final void a(AssetType assetType, String str, g gVar) {
        in.swiggy.android.menupage.provider.c cVar;
        in.swiggy.android.menupage.provider.c cVar2;
        int i2 = this.f58858a;
        in.swiggy.android.commonsui.utils.e eVar = in.swiggy.android.commonsui.utils.e.f32599d;
        e eVar2 = this.b;
        assetType.getClass();
        str.getClass();
        switch (i2) {
            case 0:
                if ((gVar instanceof in.swiggy.android.commonsui.utils.e) && assetType == AssetType.IMAGE && eVar2.f58861d.b && gVar == eVar && (cVar = eVar2.s) != null) {
                    FloatyWidgetView.setDataModel$lambda$0((FloatyWidgetView) cVar.b);
                    break;
                }
                break;
            default:
                if ((gVar instanceof in.swiggy.android.commonsui.utils.e) && assetType == AssetType.LOTTIE && eVar2.f58862e.b && gVar == eVar && (cVar2 = eVar2.s) != null) {
                    FloatyWidgetView.setDataModel$lambda$0((FloatyWidgetView) cVar2.b);
                    break;
                }
                break;
        }
    }
}
