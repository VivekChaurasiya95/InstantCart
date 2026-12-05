package in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import com.swiggy.gandalf.widgets.v2.PollConfig;
import com.swiggy.gandalf.widgets.v2.PopupConfig;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.e frequencyCappingTransformer;

    @NotNull
    private final d iplPollingConfigTransformer;

    @NotNull
    private final e iplPopupConfigTransformer;

    public b(d dVar, e eVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.feature.home.transformers.e eVar2) {
        cVar.getClass();
        this.iplPollingConfigTransformer = dVar;
        this.iplPopupConfigTransformer = eVar;
        this.ctaTransformer = cVar;
        this.frequencyCappingTransformer = eVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a transform(IplFloatyWidget iplFloatyWidget) {
        iplFloatyWidget.getClass();
        e eVar = this.iplPopupConfigTransformer;
        PopupConfig popup_config = iplFloatyWidget.getPopup_config();
        if (popup_config == null) {
            popup_config = new PopupConfig(null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVarTransform = eVar.transform(popup_config);
        d dVar = this.iplPollingConfigTransformer;
        PollConfig poll_config = iplFloatyWidget.getPoll_config();
        if (poll_config == null) {
            poll_config = new PollConfig(0L, 0L, null, 7, null);
        }
        dVar.getClass();
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.d dVarA = d.a(poll_config);
        in.swiggy.android.tejas.feature.home.transformers.e eVar2 = this.frequencyCappingTransformer;
        FrequencyCapping frequency_capping = iplFloatyWidget.getFrequency_capping();
        if (frequency_capping == null) {
            frequency_capping = new FrequencyCapping(false, null, null, 7, null);
        }
        eVar2.getClass();
        in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCappingA = in.swiggy.android.tejas.feature.home.transformers.e.a(frequency_capping);
        String widget_id = iplFloatyWidget.getWidget_id();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta action = iplFloatyWidget.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a(widget_id, (CTA) cVar.transform(action), iplFloatyWidget.getOffer_callout(), eVarTransform, dVarA, Long.valueOf(iplFloatyWidget.getOffer_end_timestamp()), iplFloatyWidget.getBanner_id(), iplFloatyWidget.getFloaty_type(), iplFloatyWidget.getBusiness_line(), iplFloatyWidget.getHide_timer(), iplFloatyWidget.getEntity_id(), iplFloatyWidget.getEntity_type(), frequencyCappingA);
    }
}
