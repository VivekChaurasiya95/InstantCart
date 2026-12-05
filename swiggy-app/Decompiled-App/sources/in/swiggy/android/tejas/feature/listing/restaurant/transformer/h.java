package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.AdsDifferentiatedMediaDetails;
import com.swiggy.presentation.food.v2.AdsUI;
import com.swiggy.presentation.food.v2.AdsUIDisplayTypeEnum;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsUIData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsUIDisplayType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final b adsDifferentiatedMediaDetailsTransformer;

    @NotNull
    private final g adsUiDisplayTransformer;

    public h(g gVar, b bVar) {
        this.adsUiDisplayTransformer = gVar;
        this.adsDifferentiatedMediaDetailsTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AdsUI adsUI = (AdsUI) obj;
        adsUI.getClass();
        g gVar = this.adsUiDisplayTransformer;
        AdsUIDisplayTypeEnum display_type = adsUI.getDisplay_type();
        gVar.getClass();
        AdsUIDisplayType adsUIDisplayTypeA = g.a(display_type);
        b bVar = this.adsDifferentiatedMediaDetailsTransformer;
        AdsDifferentiatedMediaDetails differentiated_ui_media_details = adsUI.getDifferentiated_ui_media_details();
        if (differentiated_ui_media_details == null) {
            differentiated_ui_media_details = new AdsDifferentiatedMediaDetails(0L, null, null, null, null, null, 63, null);
        }
        return new AdsUIData(adsUIDisplayTypeA, bVar.transform(differentiated_ui_media_details));
    }
}
