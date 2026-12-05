package in.swiggy.android.tejas.feature.floatingprogressbutton.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FloatingProgressButton;
import com.swiggy.gandalf.widgets.v2.Margin;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.feature.events.grid.transformers.d;
import in.swiggy.android.tejas.feature.floatingprogressbutton.model.e;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c backgroundDetailsTransformer;

    @NotNull
    private final ContainerStyleV2Transformer containerStyleV2Transformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c marginTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public a(d dVar, c cVar, in.swiggy.android.tejas.feature.events.grid.transformers.a aVar, c cVar2, ContainerStyleV2Transformer containerStyleV2Transformer, g gVar) {
        cVar.getClass();
        cVar2.getClass();
        this.marginTransformer = dVar;
        this.ctaTransformer = cVar;
        this.backgroundDetailsTransformer = aVar;
        this.analyticsTransformer = cVar2;
        this.containerStyleV2Transformer = containerStyleV2Transformer;
        this.textInfoV2Transformer = gVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        BackgroundDetails backgroundDetails;
        BackgroundDetails backgroundDetails2;
        TextInfo text;
        FloatingProgressButton floatingProgressButton = (FloatingProgressButton) obj;
        floatingProgressButton.getClass();
        if (floatingProgressButton.equals(new FloatingProgressButton(0, 0, b.DEFAULT_ASPECT_RATIO, null, 0, null, null, null, null, null, null, null, b.DEFAULT_ASPECT_RATIO, null, null, null, null, 131071, null))) {
            return null;
        }
        FloatingProgressButton.StrokeConfig stroke_config = floatingProgressButton.getStroke_config();
        String stroke_default_color = stroke_config != null ? stroke_config.getStroke_default_color() : null;
        if (stroke_default_color == null) {
            stroke_default_color = "";
        }
        FloatingProgressButton.StrokeConfig stroke_config2 = floatingProgressButton.getStroke_config();
        String stroke_progress_color = stroke_config2 != null ? stroke_config2.getStroke_progress_color() : null;
        if (stroke_progress_color == null) {
            stroke_progress_color = "";
        }
        FloatingProgressButton.StrokeConfig stroke_config3 = floatingProgressButton.getStroke_config();
        e eVar = new e(stroke_default_color, stroke_progress_color, stroke_config3 != null ? stroke_config3.getStroke_width() : 0);
        c cVar = this.backgroundDetailsTransformer;
        FloatingProgressButton.IconBackgroundConfig icon_background_config = floatingProgressButton.getIcon_background_config();
        if (icon_background_config == null || (backgroundDetails = icon_background_config.getIncomplete_progress()) == null) {
            backgroundDetails = new BackgroundDetails(null, null, null, null, null, null, null, false, null, null, null, null, 4095, null);
        }
        BackgroundDetailsV2 backgroundDetailsV2 = (BackgroundDetailsV2) cVar.transform(backgroundDetails);
        c cVar2 = this.backgroundDetailsTransformer;
        FloatingProgressButton.IconBackgroundConfig icon_background_config2 = floatingProgressButton.getIcon_background_config();
        if (icon_background_config2 == null || (backgroundDetails2 = icon_background_config2.getComplete_progress()) == null) {
            backgroundDetails2 = new BackgroundDetails(null, null, null, null, null, null, null, false, null, null, null, null, 4095, null);
        }
        in.swiggy.android.tejas.feature.floatingprogressbutton.model.d dVar = new in.swiggy.android.tejas.feature.floatingprogressbutton.model.d(backgroundDetailsV2, (BackgroundDetailsV2) cVar2.transform(backgroundDetails2));
        int min_progress = floatingProgressButton.getMin_progress();
        int max_progress = floatingProgressButton.getMax_progress();
        float progress_on_selection = floatingProgressButton.getProgress_on_selection();
        String center_icon = floatingProgressButton.getCenter_icon();
        int diameter = floatingProgressButton.getDiameter();
        c cVar3 = this.marginTransformer;
        Margin margin = floatingProgressButton.getMargin();
        if (margin == null) {
            margin = new Margin(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        WidgetMargin widgetMargin = (WidgetMargin) cVar3.transform(margin);
        c cVar4 = this.ctaTransformer;
        Cta cta = floatingProgressButton.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar4.transform(cta);
        c cVar5 = this.analyticsTransformer;
        Analytics analytics = floatingProgressButton.getAnalytics();
        AnalyticsData analyticsData = (AnalyticsData) cVar5.transform(analytics == null ? new Analytics(null, null, null, null, null, null, null, 0, null, 511, null) : analytics);
        TextInfo text2 = floatingProgressButton.getText();
        String info = text2 != null ? text2.getInfo() : null;
        if (info == null) {
            info = "";
        }
        float time = floatingProgressButton.getTime();
        g gVar = this.textInfoV2Transformer;
        FloatingProgressButton.Button button = floatingProgressButton.getButton();
        TextInfoV2 textInfoV2Transform = gVar.transform((button == null || (text = button.getText()) == null) ? new TextInfo(null, null, null, false, null, null, null, 127, null) : text);
        FloatingProgressButton.Button button2 = floatingProgressButton.getButton();
        in.swiggy.android.tejas.feature.floatingprogressbutton.model.a aVar = new in.swiggy.android.tejas.feature.floatingprogressbutton.model.a(textInfoV2Transform, Integer.valueOf(button2 != null ? button2.getCorner_radius() : 0));
        ContainerStyleV2Transformer containerStyleV2Transformer = this.containerStyleV2Transformer;
        ContainerStyle container_style = floatingProgressButton.getContainer_style();
        if (container_style == null) {
            container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        return new in.swiggy.android.tejas.feature.floatingprogressbutton.model.c(new in.swiggy.android.tejas.feature.floatingprogressbutton.model.b(min_progress, max_progress, progress_on_selection, center_icon, diameter, eVar, dVar, widgetMargin, cta2, analyticsData, info, time, aVar, containerStyleV2Transformer.transform(container_style)));
    }
}
