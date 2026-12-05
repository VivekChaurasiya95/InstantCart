package in.swiggy.android.tejas.feature.listing.collection.transformers;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.CalendarPopUp;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.GenericWidgetWithBottomButton;
import com.swiggy.gandalf.widgets.v2.GenricBottomButton;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c calendarDataTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaCardTransformer;

    public k(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.feature.calendar.transformer.a aVar, in.swiggy.android.tejas.feature.listing.grid.transformer.v2.media.a aVar2) {
        cVar.getClass();
        this.ctaTransformer = cVar;
        this.calendarDataTransformer = aVar;
        this.mediaCardTransformer = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GenricBottomButton button;
        GenericWidgetWithBottomButton genericWidgetWithBottomButton = (GenericWidgetWithBottomButton) obj;
        genericWidgetWithBottomButton.getClass();
        if (!genericWidgetWithBottomButton.equals(new GenericWidgetWithBottomButton(null, null, null, 7, null)) && !Intrinsics.e(genericWidgetWithBottomButton.getButton(), new GenricBottomButton(null, null, null, null, null, null, null, null, null, null, 1023, null)) && (button = genericWidgetWithBottomButton.getButton()) != null) {
            in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
            Cta cta = button.getCta();
            if (cta == null) {
                cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            CTA cta2 = (CTA) cVar.transform(cta);
            if (cta2 != null) {
                AnyMessage callout_icon = button.getCallout_icon();
                String callout_text = button.getCallout_text();
                String button_text = button.getButton_text();
                String button_color = button.getButton_color();
                String button_text_color = button.getButton_text_color();
                String background_color = button.getBackground_color();
                in.swiggy.android.tejas.commons.transformers.c cVar2 = this.calendarDataTransformer;
                CalendarPopUp calendar_popup = button.getCalendar_popup();
                if (calendar_popup == null) {
                    calendar_popup = new CalendarPopUp(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
                }
                return new in.swiggy.android.tejas.feature.listing.collection.model.h(new in.swiggy.android.tejas.feature.listing.collection.model.g(callout_text, button_text, button_color, button_text_color, background_color, cta2, (CalendarData) cVar2.transform(calendar_popup), callout_icon != null ? this.mediaCardTransformer.transform(callout_icon) : null));
            }
        }
        return null;
    }
}
