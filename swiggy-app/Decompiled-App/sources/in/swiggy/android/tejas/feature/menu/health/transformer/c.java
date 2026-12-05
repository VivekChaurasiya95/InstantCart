package in.swiggy.android.tejas.feature.menu.health.transformer;

import com.swiggy.presentation.food.v2.SpecialCategoryTag;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final FontTransformer fontTransformer;

    public c(FontTransformer fontTransformer) {
        this.fontTransformer = fontTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SpecialCategoryTag specialCategoryTag = (SpecialCategoryTag) obj;
        specialCategoryTag.getClass();
        if (Intrinsics.e(specialCategoryTag, new SpecialCategoryTag(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        return new MenuSpecialItemCategoryTags(null, specialCategoryTag.getBackground_color(), specialCategoryTag.getText(), specialCategoryTag.getText_color(), this.fontTransformer.transform(specialCategoryTag.getFont()));
    }
}
