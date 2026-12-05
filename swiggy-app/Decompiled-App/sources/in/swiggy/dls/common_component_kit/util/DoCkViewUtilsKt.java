package in.swiggy.dls.common_component_kit.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.camera.camera2.internal.l;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.food.utils.c;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0016\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007\u001a\u0014\u0010\u0007\u001a\u00020\b*\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n\u001a\f\u0010\u000b\u001a\u0004\u0018\u00010\f*\u00020\r\u001a\u0014\u0010\u000e\u001a\u00020\u0003*\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u001a\u0014\u0010\u0012\u001a\u00020\u0003*\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u001a\u0014\u0010\u0013\u001a\u00020\u0003*\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u001a\u001e\u0010\u0014\u001a\u00020\u0003*\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002\u001a\u0016\u0010\u0017\u001a\u00020\u0016*\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0016H\u0007\u001a\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"VISIBILITY_ANIM_DURATION", "", "setDoTextInfoV2", "", "Lin/swiggy/android/dls/textview/DlsTextView;", "doTextInfoV2", "Lin/swiggy/dls/common_component_kit/model/DoTextInfoV2;", "toPx", "", Constants.RESOURCES_DIR_NAME, "Landroid/content/res/Resources;", "findActivity", "Landroid/app/Activity;", "Landroid/content/Context;", "visible", "Landroid/view/View;", "animate", "", "invisible", "gone", "hide", "hidingStrategy", "", "safeParseColor", "", "fallback", "sanitizeValue", "value", "common_component_kit"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DoCkViewUtilsKt {
    private static final long VISIBILITY_ANIM_DURATION = 300;

    public static final Activity findActivity(@NotNull Context context) {
        context.getClass();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        baseContext.getClass();
        return findActivity(baseContext);
    }

    public static final void gone(@NotNull View view, boolean z) {
        view.getClass();
        hide(view, 8, z);
    }

    public static /* synthetic */ void gone$default(View view, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        gone(view, z);
    }

    private static final void hide(View view, int i2, boolean z) {
        if (z) {
            view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setListener(new in.swiggy.android.searchcommons.b(view, i2, 2)).getClass();
        } else {
            view.setVisibility(i2);
        }
    }

    public static /* synthetic */ void hide$default(View view, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        hide(view, i2, z);
    }

    public static final void invisible(@NotNull View view, boolean z) {
        view.getClass();
        hide(view, 4, z);
    }

    public static /* synthetic */ void invisible$default(View view, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        invisible(view, z);
    }

    @SuppressLint({"ColorParseUsage"})
    public static final int safeParseColor(@NotNull String str, int i2) {
        str.getClass();
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return i2;
        }
    }

    public static /* synthetic */ int safeParseColor$default(String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        return safeParseColor(str, i2);
    }

    @NotNull
    public static final String sanitizeValue(long j2) {
        long jMax = Math.max(0L, j2);
        return jMax < 10 ? l.k(jMax, "0") : String.valueOf(jMax);
    }

    public static final void setDoTextInfoV2(@NotNull DlsTextView dlsTextView, DoTextInfoV2 doTextInfoV2) {
        dlsTextView.getClass();
        if (doTextInfoV2 == null) {
            return;
        }
        dlsTextView.setText(doTextInfoV2.f79601a);
        dlsTextView.setTextColor(doTextInfoV2.b);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
    }

    public static final float toPx(float f2, Resources resources) {
        return TypedValue.applyDimension(1, f2, resources != null ? resources.getDisplayMetrics() : null);
    }

    public static final void visible(@NotNull View view, boolean z) {
        view.getClass();
        if (z) {
            view.animate().alpha(1.0f).setDuration(300L).setListener(new c(view, 5)).getClass();
        } else {
            view.setVisibility(0);
        }
    }

    public static /* synthetic */ void visible$default(View view, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        visible(view, z);
    }
}
