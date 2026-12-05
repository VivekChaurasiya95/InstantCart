package in.swiggy.android.tejas.feature.tracking.remindNudge.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaPresentation;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.RemindNudgeCta;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Cta cta = (Cta) obj;
        cta.getClass();
        CtaMetaInfo ctaMetaInfo = null;
        if (Intrinsics.e(cta, new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null))) {
            return null;
        }
        Cta.CtaMeta meta_info = cta.getMeta_info();
        if (!new Cta.CtaMeta(null, null, null, false, false, null, null, 0L, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, false, null, Integer.MAX_VALUE, null).equals(meta_info) && meta_info != null) {
            ctaMetaInfo = new CtaMetaInfo(Boolean.valueOf(meta_info.getIs_floating()), meta_info.getUnderlined(), meta_info.getCta_bg_color(), (String) null, meta_info.getCta_text_color(), meta_info.getCta_sub_text_color(), meta_info.getCta_bg_image(), (String) null, Long.valueOf(meta_info.getLoader_timer()), (String) null, (PaddingInfo) null, (Float) null, (List) null, (List) null, (LabelFont) null, (CornerRadius) null, (Dimension) null, (List) null, (CtaPresentation) null, 523912, (DefaultConstructorMarker) null);
        }
        return new RemindNudgeCta(cta.getLink(), cta.getText(), ctaMetaInfo);
    }
}
