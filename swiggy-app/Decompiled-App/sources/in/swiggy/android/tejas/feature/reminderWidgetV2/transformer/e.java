package in.swiggy.android.tejas.feature.reminderWidgetV2.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Header;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerStyleTransformer;

    public e(in.swiggy.android.tejas.commons.transformers.c cVar, d dVar) {
        cVar.getClass();
        this.ctaInfoTransformer = cVar;
        this.headerStyleTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Header header = (Header) obj;
        header.getClass();
        String title = header.getTitle();
        String subtitle = header.getSubtitle();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaInfoTransformer;
        Cta action = header.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta = (CTA) cVar.transform(action);
        String image_id = header.getImage_id();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.headerStyleTransformer;
        Header.HeaderStyle header_styling = header.getHeader_styling();
        if (header_styling == null) {
            header_styling = new Header.HeaderStyle(null, 0, 0, null, null, null, 0, null, false, null, null, null, null, null, 16383, null);
        }
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.d dVar = (in.swiggy.android.tejas.commons.reminderWidgetV2.models.d) cVar2.transform(header_styling);
        String leading_text = header.getLeading_text();
        Boolean boolValueOf = Boolean.valueOf(header.getVisibility());
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaInfoTransformer;
        Cta secondary_action = header.getSecondary_action();
        if (secondary_action == null) {
            secondary_action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.tejas.commons.reminderWidgetV2.models.c(title, subtitle, cta, image_id, dVar, leading_text, boolValueOf, (CTA) cVar3.transform(secondary_action), header.getChevron_hidden());
    }
}
