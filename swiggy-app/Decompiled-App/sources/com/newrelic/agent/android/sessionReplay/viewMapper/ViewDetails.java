package com.newrelic.agent.android.sessionReplay.viewMapper;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.internal.NewRelicIdGenerator;
import com.newrelic.agent.android.sessionReplay.internal.ViewBackgroundHelper;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class ViewDetails {
    public final float alpha;
    public final String backgroundColor;
    public final Drawable backgroundDrawable;
    public final float density;
    public Rect frame;
    public final boolean isHidden;
    public final int parentId;
    public final int viewId;
    public final String viewName;

    public ViewDetails(View view) {
        float f2 = view.getContext().getResources().getDisplayMetrics().density;
        this.density = f2;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float f3 = iArr[0] / f2;
        boolean z = true;
        int i2 = (int) f3;
        int i3 = (int) (iArr[1] / f2);
        this.frame = new Rect(i2, i3, (int) (i2 + (view.getWidth() / f2)), (int) (i3 + (view.getHeight() / f2)));
        this.backgroundColor = ViewBackgroundHelper.getBackgroundColor(view);
        this.backgroundDrawable = view.getBackground();
        this.alpha = view.getAlpha();
        if (view.getVisibility() != 8 && view.getVisibility() != 4) {
            z = false;
        }
        this.isHidden = z;
        this.viewName = view.getClass().getSimpleName();
        this.viewId = getStableId(view);
        if (view.getParent() instanceof ViewGroup) {
            this.parentId = getStableId((ViewGroup) view.getParent());
        } else {
            this.parentId = 0;
        }
    }

    private String generateBackgroundColorCss() {
        StringBuilder sb = new StringBuilder();
        if (!this.backgroundColor.isEmpty()) {
            sb.append("background-color: ");
            sb.append(this.backgroundColor);
            sb.append(";");
        }
        Drawable drawable = this.backgroundDrawable;
        if (drawable != null && (drawable instanceof GradientDrawable)) {
            ViewBackgroundHelper.getBackGroundFromDrawable(sb, (GradientDrawable) drawable, this.density);
        }
        return sb.toString();
    }

    private StringBuilder generatePositionCss() {
        StringBuilder sbY = l.y("position: fixed;left: ");
        sbY.append(this.frame.left);
        sbY.append("px;top: ");
        sbY.append(this.frame.top);
        sbY.append("px;width: ");
        sbY.append(this.frame.width());
        sbY.append("px;height: ");
        sbY.append(this.frame.height());
        sbY.append("px;");
        return sbY;
    }

    private int getStableId(View view) {
        Integer numValueOf = (Integer) view.getTag(-876067254);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(NewRelicIdGenerator.generateId());
            view.setTag(-876067254, numValueOf);
        }
        return numValueOf.intValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ViewDetails viewDetails = (ViewDetails) obj;
            if (this.viewId == viewDetails.viewId && Float.compare(viewDetails.alpha, this.alpha) == 0 && this.isHidden == viewDetails.isHidden && Objects.equals(this.frame, viewDetails.frame) && Objects.equals(this.backgroundColor, viewDetails.backgroundColor) && Objects.equals(this.viewName, viewDetails.viewName)) {
                return true;
            }
        }
        return false;
    }

    public String generateCssDescription() {
        return " #" + getCSSSelector() + " { " + generateInlineCSS();
    }

    public String generateInlineCSS() {
        return ((CharSequence) generatePositionCss()) + " " + generateBackgroundColorCss();
    }

    public float getAlpha() {
        return this.alpha;
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public String getCSSSelector() {
        return this.viewName + "-" + this.viewId;
    }

    public String getCssSelector() {
        return this.viewName + "-" + this.viewId;
    }

    public Rect getFrame() {
        return this.frame;
    }

    public int getViewId() {
        return this.viewId;
    }

    public String getViewName() {
        return this.viewName;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.viewId), this.frame, this.backgroundColor, Float.valueOf(this.alpha), Boolean.valueOf(this.isHidden), this.viewName);
    }

    public boolean isClear() {
        return this.alpha <= 1.0f;
    }

    public boolean isHidden() {
        return this.isHidden;
    }

    public boolean isVisible() {
        if (this.isHidden || this.alpha <= b.DEFAULT_ASPECT_RATIO) {
            return false;
        }
        return this.frame.width() > 0 || this.frame.height() > 0;
    }
}
