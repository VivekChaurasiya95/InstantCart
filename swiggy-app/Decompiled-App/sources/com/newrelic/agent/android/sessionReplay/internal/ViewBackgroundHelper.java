package com.newrelic.agent.android.sessionReplay.internal;

import android.R;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;

/* JADX INFO: loaded from: classes4.dex */
public class ViewBackgroundHelper {
    public static void getBackGroundFromDrawable(StringBuilder sb, GradientDrawable gradientDrawable, float f2) {
        try {
            try {
                float[] cornerRadii = gradientDrawable.getCornerRadii();
                if (cornerRadii == null || cornerRadii.length <= 0) {
                    float pixel = getPixel(gradientDrawable.getCornerRadius(), f2);
                    if (pixel > b.DEFAULT_ASPECT_RATIO) {
                        sb.append(" border-radius: ");
                        sb.append(pixel);
                        sb.append("px;");
                    }
                } else {
                    sb.append(" border-radius: ");
                    sb.append(getPixel(cornerRadii[0], f2));
                    sb.append("px;");
                }
            } catch (Exception unused) {
            }
        } catch (NullPointerException unused2) {
            float pixel2 = getPixel(gradientDrawable.getCornerRadius(), f2);
            if (pixel2 > b.DEFAULT_ASPECT_RATIO) {
                sb.append(" border-radius: ");
                sb.append(pixel2);
                sb.append("px;");
            }
        }
        Paint strokePaint = ReflectionUtils.getStrokePaint(gradientDrawable);
        if (strokePaint != null) {
            String str = String.format("%06x", Integer.valueOf(strokePaint.getColor() & 16777215));
            sb.append(" border:");
            sb.append(getPixel(strokePaint.getStrokeWidth(), f2));
            sb.append(ComposeSessionReplayConstants.CSS.PX_UNIT);
            sb.append(" solid #");
            sb.append(str);
            sb.append(";");
        }
    }

    @NonNull
    public static String getBackgroundColor(View view) {
        Drawable background = view.getBackground();
        if (background == null) {
            return "";
        }
        return view.getBackgroundTintList() != null ? toRGBAHexString(view.getBackgroundTintList().getColorForState(new int[]{R.attr.state_enabled}, 0)) : getDrawableColor(background);
    }

    @NonNull
    private static String getDrawableColor(Drawable drawable) {
        Integer reactNativeBackgroundColor = ReflectionUtils.getReactNativeBackgroundColor(drawable);
        if (reactNativeBackgroundColor != null) {
            return toRGBAHexString(reactNativeBackgroundColor.intValue());
        }
        if (drawable instanceof ColorDrawable) {
            String rGBAHexString = toRGBAHexString(((ColorDrawable) drawable).getColor());
            return rGBAHexString.length() > 3 ? rGBAHexString : in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR;
        }
        if (drawable instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
            if (gradientDrawable.getColors() != null && gradientDrawable.getColors().length > 0) {
                return toRGBAHexString(gradientDrawable.getColors()[0]);
            }
            if (gradientDrawable.getColor() != null) {
                return toRGBAHexString(gradientDrawable.getColor().getDefaultColor());
            }
        } else {
            if (drawable instanceof InsetDrawable) {
                return getDrawableColor(((InsetDrawable) drawable).getDrawable());
            }
            if (drawable instanceof RippleDrawable) {
                RippleDrawable rippleDrawable = (RippleDrawable) drawable;
                if (rippleDrawable.getNumberOfLayers() > 1) {
                    return getDrawableColor(rippleDrawable.getDrawable(1));
                }
            } else if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                for (int i2 = 0; i2 < layerDrawable.getNumberOfLayers(); i2++) {
                    Drawable drawable2 = layerDrawable.getDrawable(i2);
                    if (drawable2 != null) {
                        String drawableColor = getDrawableColor(drawable2);
                        if (!drawableColor.isEmpty()) {
                            return drawableColor;
                        }
                    }
                }
            }
        }
        return "";
    }

    private static float getPixel(float f2, float f3) {
        return f2 / f3;
    }

    private static String toRGBAHexString(int i2) {
        return String.format("#%02x%02x%02x", Integer.valueOf(Color.red(i2)), Integer.valueOf(Color.green(i2)), Integer.valueOf(Color.blue(i2)), Integer.valueOf(Color.alpha(i2)));
    }
}
