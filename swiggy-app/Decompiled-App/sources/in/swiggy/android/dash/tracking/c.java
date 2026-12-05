package in.swiggy.android.dash.tracking;

import android.os.Bundle;
import androidx.appcompat.widget.a1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.dash.view.dialogs.SingleActionDialog;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41212a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TimelineResponseData f41213c;

    public /* synthetic */ c(f fVar, TimelineResponseData timelineResponseData, int i2) {
        this.f41212a = i2;
        this.b = fVar;
        this.f41213c = timelineResponseData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FragmentManager fragmentManager;
        int i2 = this.f41212a;
        TimelineResponseData timelineResponseData = this.f41213c;
        f fVar = this.b;
        switch (i2) {
            case 0:
                fVar.A.a(timelineResponseData);
                break;
            default:
                b bVar = fVar.A;
                in.swiggy.android.mvvm.services.k kVar = fVar.f40958m;
                String string = kVar.getString(in.swiggy.android.dash.l.order_status_updated);
                String string2 = kVar.getString(in.swiggy.android.dash.l.close_to_see_new_status);
                String string3 = kVar.getString(in.swiggy.android.dash.l.see_new_status);
                c cVar = new c(fVar, timelineResponseData, 0);
                bVar.getClass();
                string.getClass();
                string2.getClass();
                string3.getClass();
                Fragment fragment = bVar.f41209a;
                if (fragment.isVisible() && (fragmentManager = fragment.getFragmentManager()) != null) {
                    Bundle bundleG = a1.g(EntityTileTextContainer.TITLE, string, "message", string2);
                    bundleG.putString("action_text", string3);
                    SingleActionDialog singleActionDialog = new SingleActionDialog();
                    singleActionDialog.setArguments(bundleG);
                    singleActionDialog.R = new g(cVar, 3);
                    in.swiggy.android.dodineoutwidgets.di.a.M(singleActionDialog, fragmentManager, "ExpandedMapServiceDIALOG", false);
                }
                break;
        }
        return Unit.f87273a;
    }
}
