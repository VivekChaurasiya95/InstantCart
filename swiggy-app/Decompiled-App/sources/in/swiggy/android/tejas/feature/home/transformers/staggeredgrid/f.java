package in.swiggy.android.tejas.feature.home.transformers.staggeredgrid;

import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.StaggeredMediaLayoutCard;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.commons.utils.CropType;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.home.model.staggeredgrid.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c remoteLottieEntityTransformer;

    @NotNull
    private final c staggeredGridItemFactory;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoV2Transformer;

    public f(c cVar, in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.d dVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar2.getClass();
        this.staggeredGridItemFactory = cVar;
        this.remoteLottieEntityTransformer = dVar;
        this.textInfoV2Transformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TextInfo textInfo;
        CropType cropType;
        StaggeredMediaLayoutCard staggeredMediaLayoutCard = (StaggeredMediaLayoutCard) obj;
        staggeredMediaLayoutCard.getClass();
        Object objA = this.staggeredGridItemFactory.a(staggeredMediaLayoutCard);
        if (objA == null) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.remoteLottieEntityTransformer;
        LotteInfoLayoutCard.LotteCardInfo expiry_lottie = staggeredMediaLayoutCard.getExpiry_lottie();
        if (expiry_lottie == null) {
            expiry_lottie = new LotteInfoLayoutCard.LotteCardInfo(null, null, null, null, false, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, -1, 1, null);
        }
        RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) cVar.transform(expiry_lottie);
        g gVar = remoteLottieEntity != null ? new g(remoteLottieEntity, staggeredMediaLayoutCard.getAuto_transition_trigger_in_seconds(), staggeredMediaLayoutCard.getExpiry_lottie_duration_in_seconds(), staggeredMediaLayoutCard.getAuto_transition_toast_message()) : null;
        StaggeredMediaLayoutCard.ItemStyle style = staggeredMediaLayoutCard.getStyle();
        float width = style != null ? style.getWidth() : 0.0f;
        StaggeredMediaLayoutCard.ItemStyle style2 = staggeredMediaLayoutCard.getStyle();
        float height = style2 != null ? style2.getHeight() : 0.0f;
        StaggeredMediaLayoutCard.ItemStyle style3 = staggeredMediaLayoutCard.getStyle();
        float top = style3 != null ? style3.getTop() : 0.0f;
        StaggeredMediaLayoutCard.ItemStyle style4 = staggeredMediaLayoutCard.getStyle();
        float left = style4 != null ? style4.getLeft() : 0.0f;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textInfoV2Transformer;
        StaggeredMediaLayoutCard.Overlay overlay = staggeredMediaLayoutCard.getOverlay();
        if (overlay == null || (textInfo = overlay.getText_info()) == null) {
            textInfo = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar2.transform(textInfo);
        StaggeredMediaLayoutCard.Overlay overlay2 = staggeredMediaLayoutCard.getOverlay();
        String background_color = overlay2 != null ? overlay2.getBackground_color() : null;
        if (background_color == null) {
            background_color = "";
        }
        StaggeredMediaLayoutCard.Overlay overlay3 = staggeredMediaLayoutCard.getOverlay();
        String icon_url = overlay3 != null ? overlay3.getIcon_url() : null;
        in.swiggy.android.tejas.feature.home.model.staggeredgrid.b bVar = new in.swiggy.android.tejas.feature.home.model.staggeredgrid.b(textInfoV2, background_color, icon_url != null ? icon_url : "");
        float bottom_right = 0.0f;
        float f2 = height;
        float f3 = top;
        float f4 = left;
        CornerRadius media_item_corner_radius = staggeredMediaLayoutCard.getMedia_item_corner_radius();
        float top_left = media_item_corner_radius != null ? media_item_corner_radius.getTop_left() : 0.0f;
        CornerRadius media_item_corner_radius2 = staggeredMediaLayoutCard.getMedia_item_corner_radius();
        float top_right = media_item_corner_radius2 != null ? media_item_corner_radius2.getTop_right() : 0.0f;
        CornerRadius media_item_corner_radius3 = staggeredMediaLayoutCard.getMedia_item_corner_radius();
        float bottom_left = media_item_corner_radius3 != null ? media_item_corner_radius3.getBottom_left() : 0.0f;
        CornerRadius media_item_corner_radius4 = staggeredMediaLayoutCard.getMedia_item_corner_radius();
        if (media_item_corner_radius4 != null) {
            bottom_right = media_item_corner_radius4.getBottom_right();
        }
        in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius cornerRadius = new in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius(top_left, top_right, bottom_left, bottom_right);
        boolean is_haptic_enabled = staggeredMediaLayoutCard.getIs_haptic_enabled();
        com.swiggy.gandalf.widgets.v2.CropType crop_style = staggeredMediaLayoutCard.getCrop_style();
        if (Intrinsics.e(crop_style, com.swiggy.gandalf.widgets.v2.CropType.CROP_TYPE_INVALID.INSTANCE)) {
            cropType = CropType.CROP_TYPE_INVALID;
        } else if (Intrinsics.e(crop_style, com.swiggy.gandalf.widgets.v2.CropType.CROP_TYPE_FIXED_WIDTH_FROM_TOP.INSTANCE)) {
            cropType = CropType.CROP_TYPE_FIXED_WIDTH_FROM_TOP;
        } else if (Intrinsics.e(crop_style, com.swiggy.gandalf.widgets.v2.CropType.CROP_TYPE_FIXED_ASPECT_RATIO_FROM_BOTTOM_RIGHT.INSTANCE)) {
            cropType = CropType.CROP_TYPE_FIXED_ASPECT_RATIO_FROM_BOTTOM_RIGHT;
        } else {
            cropType = Intrinsics.e(crop_style, com.swiggy.gandalf.widgets.v2.CropType.CROP_TYPE_FIXED_HEIGHT_FROM_LEFT.INSTANCE) ? CropType.CROP_TYPE_FIXED_HEIGHT_FROM_LEFT : CropType.CROP_TYPE_INVALID;
        }
        CropType cropType2 = cropType;
        BorderStyle selection_border_style = staggeredMediaLayoutCard.getSelection_border_style();
        if (selection_border_style == null) {
            selection_border_style = new BorderStyle(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255, null);
        }
        return new in.swiggy.android.tejas.feature.home.model.staggeredgrid.e(objA, width, f2, f3, f4, gVar, bVar, cornerRadius, is_haptic_enabled, cropType2, selection_border_style.equals(new BorderStyle(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255, null)) ? null : new in.swiggy.android.tejas.feature.home.model.staggeredgrid.a(selection_border_style.getColor(), selection_border_style.getHeight()));
    }
}
