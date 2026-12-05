package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.DishStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerStyle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c socialMarkerTypeTransformer;

    public p(in.swiggy.android.tejas.commons.transformers.c cVar, f1 f1Var) {
        cVar.getClass();
        this.fontTransformer = cVar;
        this.socialMarkerTypeTransformer = f1Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DishStyle dishStyle = (DishStyle) obj;
        dishStyle.getClass();
        if (dishStyle.getSocial_marker_style().isEmpty()) {
            return null;
        }
        List<DishStyle.SocialMarkerStyle> social_marker_style = dishStyle.getSocial_marker_style();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(social_marker_style, 10));
        for (DishStyle.SocialMarkerStyle socialMarkerStyle : social_marker_style) {
            SocialMarkerType socialMarkerType = (SocialMarkerType) this.socialMarkerTypeTransformer.transform(socialMarkerStyle.getSocial_marker_type());
            if (socialMarkerType == null) {
                socialMarkerType = SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID;
            }
            arrayList.add(new SocialMarkerStyle(socialMarkerType, socialMarkerStyle.getTitle(), (LabelFont) this.fontTransformer.transform(socialMarkerStyle.getText_style()), socialMarkerStyle.getText_color()));
        }
        return new in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishStyle(arrayList);
    }
}
