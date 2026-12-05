package in.swiggy.android.tejas.commons.events.grid.transformers;

import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.Chevron;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.Margin;
import com.swiggy.gandalf.widgets.v2.Style;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.BorderStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.gradient.a;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.widgets.transformers.NudgeChevronTransformer;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B]\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0001\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0001\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0001\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/transformers/ContainerStyleV2Transformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridPaddingTransformer;", "paddingTransformer", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "marginTransformer", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "Lin/swiggy/android/tejas/commons/events/grid/model/BackgroundDetailsV2;", "backgroundTransformer", "Lcom/swiggy/gandalf/widgets/v2/Style;", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "favouriteItemStyleTransformer", "Lin/swiggy/android/tejas/commons/widgets/transformers/NudgeChevronTransformer;", "nudgeChevronTransformer", "Lin/swiggy/android/tejas/commons/gradient/a;", "gradientStyleTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridPaddingTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/widgets/transformers/NudgeChevronTransformer;Lin/swiggy/android/tejas/commons/gradient/a;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;)Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridPaddingTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/widgets/transformers/NudgeChevronTransformer;", "Lin/swiggy/android/tejas/commons/gradient/a;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ContainerStyleV2Transformer implements c {

    @NotNull
    private final c backgroundTransformer;

    @NotNull
    private final c favouriteItemStyleTransformer;

    @NotNull
    private final a gradientStyleTransformer;

    @NotNull
    private final c marginTransformer;

    @NotNull
    private final NudgeChevronTransformer nudgeChevronTransformer;

    @NotNull
    private final GridPaddingTransformer paddingTransformer;

    public ContainerStyleV2Transformer(@NotNull GridPaddingTransformer gridPaddingTransformer, @NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull NudgeChevronTransformer nudgeChevronTransformer, @NotNull a aVar) {
        gridPaddingTransformer.getClass();
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        nudgeChevronTransformer.getClass();
        aVar.getClass();
        this.paddingTransformer = gridPaddingTransformer;
        this.marginTransformer = cVar;
        this.backgroundTransformer = cVar2;
        this.favouriteItemStyleTransformer = cVar3;
        this.nudgeChevronTransformer = nudgeChevronTransformer;
        this.gradientStyleTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ContainerStyleV2 transform(@NotNull ContainerStyle t) {
        t.getClass();
        if (t.equals(new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null))) {
            return null;
        }
        a aVar = this.gradientStyleTransformer;
        GradientStyle gradient_style = t.getGradient_style();
        if (gradient_style == null) {
            gradient_style = new GradientStyle(null, 0, null, 0, 0, null, 63, null);
        }
        aVar.getClass();
        in.swiggy.android.tejas.commons.gradient.GradientStyle gradientStyleA = a.a(gradient_style);
        int width = t.getWidth();
        int height = t.getHeight();
        Padding paddingTransform = this.paddingTransformer.transform(t.getPadding());
        c cVar = this.marginTransformer;
        Margin margin = t.getMargin();
        if (margin == null) {
            margin = new Margin(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        WidgetMargin widgetMargin = (WidgetMargin) cVar.transform(margin);
        CornerRadius corner_radius = t.getCorner_radius();
        if (corner_radius == null) {
            corner_radius = new CornerRadius(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius cornerRadius = new in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right());
        c cVar2 = this.backgroundTransformer;
        BackgroundDetails background = t.getBackground();
        if (background == null) {
            background = new BackgroundDetails(null, null, null, null, null, null, null, false, null, null, null, null, 4095, null);
        }
        BackgroundDetailsV2 backgroundDetailsV2 = (BackgroundDetailsV2) cVar2.transform(background);
        BorderStyle border_style = t.getBorder_style();
        String color = border_style != null ? border_style.getColor() : null;
        if (color == null) {
            color = "";
        }
        BorderStyle border_style2 = t.getBorder_style();
        float blur_value = b.DEFAULT_ASPECT_RATIO;
        float height2 = border_style2 != null ? border_style2.getHeight() : 0.0f;
        BorderStyle border_style3 = t.getBorder_style();
        float opacity = border_style3 != null ? border_style3.getOpacity() : 0.0f;
        BorderStyle border_style4 = t.getBorder_style();
        if (border_style4 != null) {
            blur_value = border_style4.getBlur_value();
        }
        BorderStyleV2 borderStyleV2 = new BorderStyleV2(color, height2, blur_value, opacity);
        c cVar3 = this.favouriteItemStyleTransformer;
        Style dimension = t.getDimension();
        if (dimension == null) {
            dimension = new Style(null, null, null, null, null, 31, null);
        }
        FavouriteItemStyle favouriteItemStyle = (FavouriteItemStyle) cVar3.transform(dimension);
        Chevron chevron = t.getChevron();
        if (chevron == null) {
            chevron = new Chevron(null, null, null, null, 15, null);
        }
        return new ContainerStyleV2(width, height, paddingTransform, widgetMargin, cornerRadius, backgroundDetailsV2, favouriteItemStyle, this.nudgeChevronTransformer.transform(chevron), borderStyleV2, gradientStyleA);
    }
}
