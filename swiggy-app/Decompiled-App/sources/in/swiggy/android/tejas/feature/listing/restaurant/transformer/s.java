package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.ExpectationNotifierPopup;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.PopUpData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class s implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public s(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ExpectationNotifierPopup expectationNotifierPopup = (ExpectationNotifierPopup) obj;
        expectationNotifierPopup.getClass();
        if (Intrinsics.e(expectationNotifierPopup, new ExpectationNotifierPopup(null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, null, null, 2047, null))) {
            return null;
        }
        String image_url = expectationNotifierPopup.getImage_url();
        float aspect_ratio = expectationNotifierPopup.getAspect_ratio();
        float width_ratio = expectationNotifierPopup.getWidth_ratio();
        float horizontal_margin = expectationNotifierPopup.getHorizontal_margin();
        float vertical_margin = expectationNotifierPopup.getVertical_margin();
        String id = expectationNotifierPopup.getId();
        String popup_type = expectationNotifierPopup.getPopup_type();
        int max_count = expectationNotifierPopup.getMax_count();
        String bg_color = expectationNotifierPopup.getBg_color();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = expectationNotifierPopup.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new PopUpData(image_url, aspect_ratio, width_ratio, horizontal_margin, vertical_margin, id, popup_type, max_count, bg_color, (CTA) cVar.transform(cta));
    }
}
