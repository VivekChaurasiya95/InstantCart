package in.swiggy.android.tejas.feature.menu.itemcategory.transformer;

import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.presentation.food.v2.ItemCategory;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.TitleFontItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final ContainerStyleV2Transformer containerStyleV2Transformer;

    public b(ContainerStyleV2Transformer containerStyleV2Transformer) {
        this.containerStyleV2Transformer = containerStyleV2Transformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final TitleFontItem transform(ItemCategory.TitleFont titleFont) {
        titleFont.getClass();
        ContainerStyleV2Transformer containerStyleV2Transformer = this.containerStyleV2Transformer;
        ContainerStyle container_style = titleFont.getContainer_style();
        if (container_style == null) {
            container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        return new TitleFontItem(titleFont.getFont_image_url(), containerStyleV2Transformer.transform(container_style));
    }
}
