package in.swiggy.android.tejas.feature.listing.clusterwidget.transformer;

import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.IconOpacity;
import com.swiggy.gandalf.widgets.v2.StrokeDetails;
import com.swiggy.gandalf.widgets.v2.ThemeConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {
    public static BottomBarBackgroundDetails a(in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar) {
        if (bVar instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) {
            return new BottomBarBackgroundDetails(((in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) bVar).b(), null, null, null, null, 30, null);
        }
        if (!(bVar instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b)) {
            return new BottomBarBackgroundDetails(null, null, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b = (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) bVar;
        return new BottomBarBackgroundDetails(null, c0105b.e(), c0105b.c(), c0105b.b(), c0105b.d().name(), 1, null);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ThemeConfig themeConfig = (ThemeConfig) obj;
        themeConfig.getClass();
        BackgroundDetails selected_background_details = themeConfig.getSelected_background_details();
        if (selected_background_details == null) {
            selected_background_details = new BackgroundDetails(null, null, null, null, null, null, null, false, null, null, null, null, 4095, null);
        }
        BottomBarBackgroundDetails bottomBarBackgroundDetailsA = a(c.a(selected_background_details));
        BackgroundDetails unselected_background_details = themeConfig.getUnselected_background_details();
        if (unselected_background_details == null) {
            unselected_background_details = new BackgroundDetails(null, null, null, null, null, null, null, false, null, null, null, null, 4095, null);
        }
        BottomBarBackgroundDetails bottomBarBackgroundDetailsA2 = a(c.a(unselected_background_details));
        StrokeDetails selected_stroke_details = themeConfig.getSelected_stroke_details();
        if (selected_stroke_details == null) {
            selected_stroke_details = new StrokeDetails(0, 0, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.StrokeDetails strokeDetails = new in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.StrokeDetails(selected_stroke_details.getRadius(), selected_stroke_details.getWidth(), selected_stroke_details.getHexcolor());
        StrokeDetails unselected_stroke_details = themeConfig.getUnselected_stroke_details();
        if (unselected_stroke_details == null) {
            unselected_stroke_details = new StrokeDetails(0, 0, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.StrokeDetails strokeDetails2 = new in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.StrokeDetails(unselected_stroke_details.getRadius(), unselected_stroke_details.getWidth(), unselected_stroke_details.getHexcolor());
        String selected_text_color = themeConfig.getSelected_text_color();
        String unselected_text_color = themeConfig.getUnselected_text_color();
        String background_overlay_color = themeConfig.getBackground_overlay_color();
        IconOpacity selected_icon_opacity = themeConfig.getSelected_icon_opacity();
        float shadow = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Float fValueOf = Float.valueOf(selected_icon_opacity != null ? selected_icon_opacity.getOverlay() : 0.0f);
        IconOpacity selected_icon_opacity2 = themeConfig.getSelected_icon_opacity();
        if (selected_icon_opacity2 != null) {
            shadow = selected_icon_opacity2.getShadow();
        }
        return new BottomBarItemThemeConfig(bottomBarBackgroundDetailsA, bottomBarBackgroundDetailsA2, strokeDetails, strokeDetails2, selected_text_color, unselected_text_color, background_overlay_color, new in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.IconOpacity(fValueOf, Float.valueOf(shadow)));
    }
}
