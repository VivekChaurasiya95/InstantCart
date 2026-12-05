package androidx.core.content.res;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import androidx.collection.w;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f9736a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f9737c = new Object();

    public static Typeface a(Context context, int i2) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i2, new TypedValue(), 0, null, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    public static Typeface b(Context context, int i2, TypedValue typedValue, int i3, in.swiggy.android.feature.logout.a aVar, boolean z, boolean z2) throws Exception {
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i2) + "\" (" + Integer.toHexString(i2) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceB = null;
        if (string.startsWith("res/")) {
            int i4 = typedValue.assetCookie;
            w wVar = androidx.core.graphics.h.b;
            Typeface typeface = (Typeface) wVar.get(androidx.core.graphics.h.c(resources, i2, string, i4, i3));
            int i5 = 2;
            if (typeface != null) {
                if (aVar != null) {
                    new Handler(Looper.getMainLooper()).post(new androidx.activity.d(i5, aVar, typeface));
                }
                typefaceB = typeface;
            } else if (!z2) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        d dVarB0 = com.google.android.play.core.appupdate.b.B0(resources.getXml(i2), resources);
                        if (dVarB0 == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (aVar != null) {
                                aVar.h(-3);
                            }
                        } else {
                            typefaceB = androidx.core.graphics.h.b(context, dVarB0, resources, i2, string, typedValue.assetCookie, i3, aVar, z);
                        }
                    } else {
                        int i6 = typedValue.assetCookie;
                        Typeface typefaceN = androidx.core.graphics.h.f9777a.n(context, resources, i2, string, i3);
                        if (typefaceN != null) {
                            wVar.put(androidx.core.graphics.h.c(resources, i2, string, i6, i3), typefaceN);
                        }
                        if (aVar != null) {
                            if (typefaceN != null) {
                                new Handler(Looper.getMainLooper()).post(new androidx.activity.d(i5, aVar, typefaceN));
                            } else {
                                aVar.h(-3);
                            }
                        }
                        typefaceB = typefaceN;
                    }
                } catch (IOException e2) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e2);
                    if (aVar != null) {
                        aVar.h(-3);
                    }
                } catch (XmlPullParserException e3) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e3);
                    if (aVar != null) {
                        aVar.h(-3);
                    }
                }
            }
        } else if (aVar != null) {
            aVar.h(-3);
        }
        if (typefaceB != null || aVar != null || z2) {
            return typefaceB;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i2) + " could not be retrieved.");
    }
}
