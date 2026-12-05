package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.widget.EditText;
import android.widget.TextView;
import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f55016a = {-27.95f, 54.95f, 124.92f};

    public static final void a(TextView textView, String str, String str2, String str3) {
        textView.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        if (textView.getWidth() == 0) {
            textView.addOnLayoutChangeListener(new j(textView, str, str2, str3, 0));
        }
        textView.post(new androidx.camera.camera2.internal.compat.c(textView, str, str2, str3, 17));
    }

    public static final void b(TextView textView, String str, String str2, String str3) {
        try {
            CharSequence text = textView.getText();
            String string = text != null ? text.toString() : null;
            if (string == null) {
                string = "";
            }
            if (string.length() == 0) {
                textView.getPaint().setShader(null);
                textView.invalidate();
                return;
            }
            Float fValueOf = Float.valueOf(textView.getPaint().measureText(string));
            Float f2 = fValueOf.floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fValueOf : null;
            float fFloatValue = f2 != null ? f2.floatValue() : textView.getWidth();
            if (fFloatValue <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return;
            }
            textView.setAlpha(1.0f);
            textView.setTextColor(textView.getCurrentTextColor() | (-16777216));
            LinearGradient linearGradient = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fFloatValue, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new int[]{Color.parseColor(str), Color.parseColor(str2), Color.parseColor(str3)}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
            textView.getPaint().setAlpha(255);
            textView.getPaint().setShader(linearGradient);
            textView.invalidate();
        } catch (Exception e2) {
            w.l("InfoWidgetBindingAdapter", e2);
        }
    }

    public static final void c(EditText editText, boolean z, int i2) {
        editText.getClass();
        editText.post(new g(editText, z, i2, 0));
    }
}
