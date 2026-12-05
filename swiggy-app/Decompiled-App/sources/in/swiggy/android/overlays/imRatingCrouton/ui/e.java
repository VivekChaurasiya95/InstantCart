package in.swiggy.android.overlays.imRatingCrouton.ui;

import android.graphics.Color;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollBarStyling;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.f;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f61413a;
    public final f b;

    static {
        new ScrollBarStyling(new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
    }

    public e(GridScrollDotIndicator gridScrollDotIndicator, in.swiggy.android.commons.utils.contextservice.c cVar, int i2) {
        int color;
        int color2;
        cVar.getClass();
        this.f61413a = new ObservableBoolean(false);
        int windowSize = gridScrollDotIndicator.getWindowSize();
        float dotSpacing = gridScrollDotIndicator.getDotSpacing();
        Boolean boolValueOf = Boolean.valueOf(gridScrollDotIndicator.getShowCount());
        String textColor = gridScrollDotIndicator.getTextColor();
        int color3 = -1;
        if (textColor != null) {
            try {
                color3 = Color.parseColor(textColor);
            } catch (Exception unused) {
            }
        }
        int i3 = color3;
        float activeHeight = gridScrollDotIndicator.getActiveHeight();
        String activeColor = gridScrollDotIndicator.getActiveColor();
        int color4 = -16777216;
        if (activeColor == null) {
            color = -16777216;
        } else {
            try {
                color = Color.parseColor(activeColor);
            } catch (Exception unused2) {
                color = -16777216;
            }
        }
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.e eVar = new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(color, activeHeight, 1.0f, 56);
        float inactiveMediumHeight = gridScrollDotIndicator.getInactiveMediumHeight();
        String inactiveColor = gridScrollDotIndicator.getInactiveColor();
        if (inactiveColor == null) {
            color2 = -16777216;
        } else {
            try {
                color2 = Color.parseColor(inactiveColor);
            } catch (Exception unused3) {
                color2 = -16777216;
            }
        }
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.e eVar2 = new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(color2, inactiveMediumHeight, 0.5f, 56);
        float inactiveSmallHeight = gridScrollDotIndicator.getInactiveSmallHeight();
        String inactiveColor2 = gridScrollDotIndicator.getInactiveColor();
        if (inactiveColor2 != null) {
            try {
                color4 = Color.parseColor(inactiveColor2);
            } catch (Exception unused4) {
            }
        }
        this.b = new f(i2, windowSize, dotSpacing, boolValueOf, null, 10.0f, i3, 0, eVar, eVar2, new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(color4, inactiveSmallHeight, 0.15f, 56), false, 144);
    }
}
