package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.InfoStyle;
import com.swiggy.presentation.dinersone.v1.LogoCtx;
import com.swiggy.presentation.dinersone.v1.RestaurantHighlightsV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalRestaurantHighlightsV2;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/VendorHighlightsTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlightsV2;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalRestaurantHighlightsV2;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "fontTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlightsV2;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalRestaurantHighlightsV2;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VendorHighlightsTransformer implements c {

    @NotNull
    private final c fontTransformer;

    public VendorHighlightsTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.fontTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public LocalRestaurantHighlightsV2 transform(@NotNull RestaurantHighlightsV2 t) {
        FontName font_name;
        t.getClass();
        String title = t.getTitle();
        InfoStyle style = t.getStyle();
        String text_colour = style != null ? style.getText_colour() : null;
        if (text_colour == null) {
            text_colour = "";
        }
        InfoStyle style2 = t.getStyle();
        String bg_colour = style2 != null ? style2.getBg_colour() : null;
        String str = bg_colour != null ? bg_colour : "";
        LogoCtx logo = t.getLogo();
        ImageBadge imageBadge = new ImageBadge(logo != null ? logo.getLogo() : null, 2);
        c cVar = this.fontTransformer;
        InfoStyle style3 = t.getStyle();
        if (style3 == null || (font_name = style3.getFont_name()) == null) {
            font_name = FontName.FONT_NAME_INVALID.INSTANCE;
        }
        return new LocalRestaurantHighlightsV2(title, text_colour, str, imageBadge, (LabelFont) cVar.transform(font_name));
    }
}
