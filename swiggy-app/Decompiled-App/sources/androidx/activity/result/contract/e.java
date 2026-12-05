package androidx.activity.result.contract;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import androidx.compose.ui.graphics.l;
import androidx.work.impl.model.p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    public static Context a(Context context, String str) {
        return context.createAttributionContext(str);
    }

    public static Icon b(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    public static String c(Context context) {
        return context.getAttributionTag();
    }

    public static ResolveInfo d(Context context) {
        context.getClass();
        return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
    }

    public static String e(j jVar) {
        jVar.getClass();
        if (jVar instanceof h) {
            return "image/*";
        }
        if (jVar instanceof i) {
            return "video/*";
        }
        if (jVar instanceof g) {
            return null;
        }
        p.j();
        return null;
    }

    public static boolean f() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            return true;
        }
        return i2 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2;
    }

    public static boolean g(Canvas canvas, float f2, float f3, float f4, float f5) {
        return canvas.quickReject(f2, f3, f4, f5);
    }

    public static boolean h(Canvas canvas, Path path) {
        return canvas.quickReject(path);
    }

    public static boolean i(Canvas canvas, RectF rectF) {
        return canvas.quickReject(rectF);
    }

    public static void j(Outline outline, l lVar) {
        if (lVar instanceof l) {
            outline.setPath(lVar.f7125a);
        } else {
            kotlinx.io.a.y("Unable to obtain android.graphics.Path");
        }
    }
}
