package in.swiggy.android.commonsui.view.confetti;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import in.swiggy.android.commonsui.utils.g;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static g f32781a;

    static {
        new Paint().setStyle(Paint.Style.FILL);
    }

    public static Bitmap a(Context context, int i2) {
        Drawable drawable = context.getDrawable(i2);
        if (drawable instanceof BitmapDrawable) {
            return BitmapFactoryInstrumentation.decodeResource(context.getResources(), i2);
        }
        if (!(drawable instanceof VectorDrawable)) {
            com.google.gson.internal.c.t("unsupported drawable type");
            return null;
        }
        VectorDrawable vectorDrawable = (VectorDrawable) drawable;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawable.draw(canvas);
        return bitmapCreateBitmap;
    }
}
