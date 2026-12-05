package in.swiggy.android.tejas.im.grid.transformers;

import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.tejas.commons.listing.grid.model.FestiveItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeMode;
import in.swiggy.android.tejas.commons.listing.grid.model.VariantTheme;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/im/grid/transformers/FestiveItemStyleTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/ItemCollectionCard$ThemedItemStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/FestiveItemStyle;", "<init>", "()V", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme;", "variantTheme", "Lin/swiggy/android/tejas/commons/listing/grid/model/VariantTheme;", "transformVariantTheme", "(Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme;)Lin/swiggy/android/tejas/commons/listing/grid/model/VariantTheme;", "t", "transform", "(Lcom/swiggy/im/v1/ItemCollectionCard$ThemedItemStyle;)Lin/swiggy/android/tejas/commons/listing/grid/model/FestiveItemStyle;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FestiveItemStyleTransformer implements c {
    private final VariantTheme transformVariantTheme(ItemCollectionCard.VariantTheme variantTheme) {
        ThemeMode themeMode;
        if (variantTheme != null) {
            if (!variantTheme.equals(new ItemCollectionCard.VariantTheme(null, null, null, 7, null))) {
                String background_color = variantTheme.getBackground_color();
                String str = background_color.length() > 0 ? background_color : null;
                ItemCollectionCard.VariantTheme.ThemeMode theme_mode = variantTheme.getTheme_mode();
                if (Intrinsics.e(theme_mode, ItemCollectionCard.VariantTheme.ThemeMode.THEME_MODE_LIGHT.INSTANCE)) {
                    themeMode = ThemeMode.THEME_MODE_LIGHT;
                } else {
                    themeMode = Intrinsics.e(theme_mode, ItemCollectionCard.VariantTheme.ThemeMode.THEME_MODE_DARK.INSTANCE) ? ThemeMode.THEME_MODE_DARK : ThemeMode.THEME_MODE_INVALID;
                }
                return new VariantTheme(str, themeMode);
            }
        }
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public FestiveItemStyle transform(@NotNull ItemCollectionCard.ThemedItemStyle t) {
        t.getClass();
        if (Intrinsics.e(t, new ItemCollectionCard.ThemedItemStyle(null, null, null, null, null, null, null, null, b.DEFAULT_ASPECT_RATIO, null, b.DEFAULT_ASPECT_RATIO, null, null, null, b.DEFAULT_ASPECT_RATIO, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null))) {
            return null;
        }
        String cta_background_color = t.getCta_background_color();
        String str = cta_background_color.length() > 0 ? cta_background_color : null;
        String cta_border_color = t.getCta_border_color();
        String str2 = cta_border_color.length() > 0 ? cta_border_color : null;
        String item_description_color = t.getItem_description_color();
        String str3 = item_description_color.length() > 0 ? item_description_color : null;
        String mrp_color = t.getMrp_color();
        String str4 = mrp_color.length() > 0 ? mrp_color : null;
        String offer_price_color = t.getOffer_price_color();
        String str5 = offer_price_color.length() > 0 ? offer_price_color : null;
        VariantTheme variantThemeTransformVariantTheme = transformVariantTheme(t.getVariant_theme());
        String background_image = t.getBackground_image();
        String str6 = background_image.length() > 0 ? background_image : null;
        String cta_icon_color = t.getCta_icon_color();
        String str7 = cta_icon_color.length() > 0 ? cta_icon_color : null;
        Float fValueOf = Float.valueOf(t.getCta_corner_radius());
        String item_image_background_color = t.getItem_image_background_color();
        String str8 = item_image_background_color.length() > 0 ? item_image_background_color : null;
        Float fValueOf2 = Float.valueOf(t.getItem_image_corner_radius());
        String item_quantity_text_color = t.getItem_quantity_text_color();
        String str9 = item_quantity_text_color.length() > 0 ? item_quantity_text_color : null;
        String item_quantity_background_color = t.getItem_quantity_background_color();
        String str10 = item_quantity_background_color.length() > 0 ? item_quantity_background_color : null;
        String item_quantity_stroke_color = t.getItem_quantity_stroke_color();
        return new FestiveItemStyle(str, str2, str3, str4, str5, variantThemeTransformVariantTheme, str6, str7, fValueOf, str8, fValueOf2, str9, str10, item_quantity_stroke_color.length() > 0 ? item_quantity_stroke_color : null, Float.valueOf(t.getItem_quantity_corner_radius()));
    }
}
