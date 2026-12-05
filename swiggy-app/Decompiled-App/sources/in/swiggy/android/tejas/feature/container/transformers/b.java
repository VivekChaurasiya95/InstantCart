package in.swiggy.android.tejas.feature.container.transformers;

import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.container.model.ContainerBackground;
import in.swiggy.android.tejas.commons.container.model.ContainerData;
import in.swiggy.android.tejas.commons.container.model.ContainerHeader;
import in.swiggy.android.tejas.commons.container.model.ContainerTextStyle;
import in.swiggy.android.tejas.commons.container.transformers.ContainerAnimationTransformer;
import in.swiggy.android.tejas.commons.feature.container.transformers.ContainerStyleTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c containerAnimationTransformer;

    @NotNull
    private final c containerBackgroundTransformer;

    @NotNull
    private final c containerStyleTransformer;

    @NotNull
    private final c dimensionTransformer;

    @NotNull
    private final c fontTransformer;

    @NotNull
    private final dagger.a resultEntityFactory;

    public b(ContainerStyleTransformer containerStyleTransformer, ContainerAnimationTransformer containerAnimationTransformer, a aVar, c cVar, c cVar2, dagger.a aVar2) {
        cVar.getClass();
        cVar2.getClass();
        aVar2.getClass();
        this.containerStyleTransformer = containerStyleTransformer;
        this.containerAnimationTransformer = containerAnimationTransformer;
        this.containerBackgroundTransformer = aVar;
        this.fontTransformer = cVar;
        this.dimensionTransformer = cVar2;
        this.resultEntityFactory = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Dimension dimension;
        Dimension dimension2;
        FontName font_name;
        FontName font_name2;
        Container.TextStyle subtitle_style;
        Container.TextStyle subtitle_style2;
        Container.TextStyle title_style;
        Container.TextStyle title_style2;
        Container container = (Container) obj;
        container.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = container.getCards().iterator();
        while (it.hasNext()) {
            List list = (List) ((c) this.resultEntityFactory.get()).transform((Card) it.next());
            if (list != null) {
                arrayList.addAll(list);
            }
        }
        c cVar = this.dimensionTransformer;
        Container.ContainerSize size = container.getSize();
        if (size == null || (dimension = size.getWidth()) == null) {
            dimension = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension3 = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar.transform(dimension);
        c cVar2 = this.dimensionTransformer;
        Container.ContainerSize size2 = container.getSize();
        if (size2 == null || (dimension2 = size2.getHeight()) == null) {
            dimension2 = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension4 = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar2.transform(dimension2);
        String color = null;
        ItemStyle itemStyle = (dimension3 == null || dimension4 == null) ? null : new ItemStyle(dimension3, dimension4, null, null, null, null, 60, null);
        String id = container.getId();
        Container.Header header_ = container.getHeader_();
        String title = header_ != null ? header_.getTitle() : null;
        if (title == null) {
            title = "";
        }
        Container.Header header_2 = container.getHeader_();
        String subtitle = header_2 != null ? header_2.getSubtitle() : null;
        if (subtitle == null) {
            subtitle = "";
        }
        Container.Header header_3 = container.getHeader_();
        String color2 = (header_3 == null || (title_style2 = header_3.getTitle_style()) == null) ? null : title_style2.getColor();
        if (color2 == null) {
            color2 = "";
        }
        c cVar3 = this.fontTransformer;
        Container.Header header_4 = container.getHeader_();
        if (header_4 == null || (title_style = header_4.getTitle_style()) == null || (font_name = title_style.getFont_name()) == null) {
            font_name = FontName.FONT_NAME_INVALID.INSTANCE;
        }
        LabelFont labelFont = (LabelFont) cVar3.transform(font_name);
        if (labelFont == null) {
            labelFont = LabelFont.V2Body1NeutralBold;
        }
        ContainerTextStyle containerTextStyle = new ContainerTextStyle(color2, labelFont);
        Container.Header header_5 = container.getHeader_();
        if (header_5 != null && (subtitle_style2 = header_5.getSubtitle_style()) != null) {
            color = subtitle_style2.getColor();
        }
        String str = color != null ? color : "";
        c cVar4 = this.fontTransformer;
        Container.Header header_6 = container.getHeader_();
        if (header_6 == null || (subtitle_style = header_6.getSubtitle_style()) == null || (font_name2 = subtitle_style.getFont_name()) == null) {
            font_name2 = FontName.FONT_NAME_INVALID.INSTANCE;
        }
        LabelFont labelFont2 = (LabelFont) cVar4.transform(font_name2);
        if (labelFont2 == null) {
            labelFont2 = LabelFont.V2Body1NeutralBold;
        }
        ContainerHeader containerHeader = new ContainerHeader(title, subtitle, containerTextStyle, new ContainerTextStyle(str, labelFont2));
        ContainerAnimation containerAnimation = (ContainerAnimation) this.containerAnimationTransformer.transform(container.getAnimation());
        c cVar5 = this.containerBackgroundTransformer;
        Container.Background background = container.getBackground();
        if (background == null) {
            background = new Container.Background(null, null, 0, null, null, 31, null);
        }
        ContainerBackground containerBackground = (ContainerBackground) cVar5.transform(background);
        c cVar6 = this.containerStyleTransformer;
        Layout.ContainerStyle style = container.getStyle();
        if (style == null) {
            style = new Layout.ContainerStyle(null, null, null, null, null, null, null, 127, null);
        }
        return new in.swiggy.android.tejas.feature.container.model.a(new ContainerData(id, containerHeader, containerBackground, containerAnimation, (ContainerStyle) cVar6.transform(style), itemStyle, arrayList));
    }
}
