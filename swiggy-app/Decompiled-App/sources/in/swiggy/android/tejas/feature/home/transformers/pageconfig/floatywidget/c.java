package in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget;

import com.swiggy.gandalf.widgets.v2.IplMenuFloatyWidget;
import com.swiggy.gandalf.widgets.v2.PollConfig;
import com.swiggy.gandalf.widgets.v2.PopupConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c iplPollingConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c popupConfigTransformer;

    public c(e eVar, d dVar) {
        this.popupConfigTransformer = eVar;
        this.iplPollingConfigTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        IplMenuFloatyWidget iplMenuFloatyWidget = (IplMenuFloatyWidget) obj;
        iplMenuFloatyWidget.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.popupConfigTransformer;
        PopupConfig popup_config = iplMenuFloatyWidget.getPopup_config();
        if (popup_config == null) {
            popup_config = new PopupConfig(null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e) cVar.transform(popup_config);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.iplPollingConfigTransformer;
        PollConfig poll_config = iplMenuFloatyWidget.getPoll_config();
        if (poll_config == null) {
            poll_config = new PollConfig(0L, 0L, null, 7, null);
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.d dVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.d) cVar2.transform(poll_config);
        if (eVar != null) {
            return new in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.c(iplMenuFloatyWidget.getWidget_id(), iplMenuFloatyWidget.getAnchor_icon(), iplMenuFloatyWidget.getBackground_color(), iplMenuFloatyWidget.getText_color(), eVar, dVar, Long.valueOf(iplMenuFloatyWidget.getOffer_end_timestamp()), iplMenuFloatyWidget.getFloaty_type());
        }
        return null;
    }
}
