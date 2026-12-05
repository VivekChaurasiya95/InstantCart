package in.swiggy.android.commonsui.utils.glide;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.appevents.j;
import in.swiggy.android.commons.utils.w;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f32601a = new LinkedHashMap();
    public static boolean b;

    public static void a(Bitmap bitmap, String str) {
        int allocationByteCount;
        if (b) {
            LinkedHashMap linkedHashMap = f32601a;
            if (linkedHashMap.containsKey(str)) {
                return;
            }
            try {
                allocationByteCount = bitmap.getAllocationByteCount();
            } catch (Exception e2) {
                w.l("BitmapSizeLogger", e2);
                allocationByteCount = 0;
            }
            if (str != null) {
                linkedHashMap.put(str, Integer.valueOf(allocationByteCount));
            }
            c(allocationByteCount, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e A[Catch: Exception -> 0x0059, TryCatch #0 {Exception -> 0x0059, blocks: (B:8:0x000e, B:10:0x0012, B:12:0x001a, B:14:0x001e, B:17:0x002a, B:18:0x002b, B:26:0x004e, B:27:0x0055, B:19:0x002e, B:21:0x003b, B:23:0x0041), top: B:32:0x000e }] */
    public static void b(Drawable drawable, String str) {
        int i2;
        int iWidth;
        if (b) {
            LinkedHashMap linkedHashMap = f32601a;
            if (linkedHashMap.containsKey(str)) {
                return;
            }
            try {
                if (drawable instanceof BitmapDrawable) {
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    if (bitmap != null) {
                        a(bitmap, str);
                        return;
                    }
                    return;
                }
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                    Rect bounds = drawable.getBounds();
                    bounds.getClass();
                    if (bounds.width() <= 0 || bounds.height() <= 0) {
                        i2 = 0;
                    } else {
                        iWidth = bounds.width() * bounds.height();
                    }
                    if (str != null) {
                        linkedHashMap.put(str, Integer.valueOf(i2));
                    }
                    c(i2, str);
                }
                iWidth = intrinsicWidth * intrinsicHeight;
                i2 = iWidth * 4;
                if (str != null) {
                    linkedHashMap.put(str, Integer.valueOf(i2));
                }
                c(i2, str);
            } catch (Exception e2) {
                w.l("GlideRequestListener", e2);
            }
        }
    }

    public static void c(int i2, String str) {
        String str2;
        double d2 = ((double) i2) / 1024.0d;
        double d3 = d2 / 1024.0d;
        if (d3 >= 1.0d) {
            str2 = String.format("%.2f MB", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
        } else if (d2 >= 1.0d) {
            str2 = String.format("%.2f KB", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
        } else {
            str2 = i2 + " bytes";
        }
        StringBuilder sbN = androidx.compose.ui.unit.a.n(i2, "Image file size: ", " (", str2, " bytes) | URL: ");
        sbN.append(str);
        w.e("BitmapSizeLogger", sbN.toString());
        if (i2 > 4194304) {
            if (str == null) {
                str = "unknown";
            }
            j.H("bitmap_size", p0.g(new Pair("image_url", str), new Pair("image_bitmap_size_bytes", Integer.valueOf(i2))));
        }
    }
}
