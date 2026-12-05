package in.swiggy.android.tejas.feature.search.suggestions.transformers;

import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion;
import com.swiggy.gandalf.widgets.v2.InlineSuggestionContainer;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.container.model.ContainerBackground;
import in.swiggy.android.tejas.commons.container.transformers.ContainerAnimationTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c containerAnimationTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c containerBackgroundTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dimensionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c inlineWidgetSuggestionContainerTransformer;

    public f(d dVar, ContainerAnimationTransformer containerAnimationTransformer, in.swiggy.android.tejas.feature.container.transformers.a aVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.inlineWidgetSuggestionContainerTransformer = dVar;
        this.containerAnimationTransformer = containerAnimationTransformer;
        this.containerBackgroundTransformer = aVar;
        this.dimensionTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Dimension dimension;
        Dimension dimension2;
        GlobalAutoSuggestion.InlineWidgets inlineWidgets = (GlobalAutoSuggestion.InlineWidgets) obj;
        inlineWidgets.getClass();
        if (inlineWidgets.equals(new GlobalAutoSuggestion.InlineWidgets(false, null, null, false, null, null, null, null, null, 511, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.dimensionTransformer;
        Container.ContainerSize size = inlineWidgets.getSize();
        if (size == null || (dimension = size.getWidth()) == null) {
            dimension = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension3 = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar.transform(dimension);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.dimensionTransformer;
        Container.ContainerSize size2 = inlineWidgets.getSize();
        if (size2 == null || (dimension2 = size2.getHeight()) == null) {
            dimension2 = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension4 = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar2.transform(dimension2);
        ItemStyle itemStyle = (dimension3 == null || dimension4 == null) ? null : new ItemStyle(dimension3, dimension4, null, null, null, null, 60, null);
        boolean show_inline_widgets = inlineWidgets.getShow_inline_widgets();
        String inline_widgets_link = inlineWidgets.getInline_widgets_link();
        boolean show_separator = inlineWidgets.getShow_separator();
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.inlineWidgetSuggestionContainerTransformer;
        InlineSuggestionContainer inline_suggestions = inlineWidgets.getInline_suggestions();
        if (inline_suggestions == null) {
            inline_suggestions = new InlineSuggestionContainer(null, null, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.feature.search.suggestions.model.d dVar = (in.swiggy.android.tejas.feature.search.suggestions.model.d) cVar3.transform(inline_suggestions);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.containerBackgroundTransformer;
        Container.Background background = inlineWidgets.getBackground();
        if (background == null) {
            background = new Container.Background(null, null, 0, null, null, 31, null);
        }
        return new in.swiggy.android.tejas.feature.search.suggestions.model.e(show_inline_widgets, inline_widgets_link, show_separator, dVar, (ContainerBackground) cVar4.transform(background), (ContainerAnimation) this.containerAnimationTransformer.transform(inlineWidgets.getAnimation()), itemStyle);
    }
}
