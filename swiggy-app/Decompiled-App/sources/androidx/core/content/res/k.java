package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f9734a = new Object();
    public static Method b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f9735c;

    public static Shader a(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        float f2;
        float f3;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        Resources.Theme theme2 = theme;
        String name = xmlResourceParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayM0 = com.bumptech.glide.d.m0(resources, theme2, attributeSet, androidx.core.g.GradientColor);
        float f4 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayM0.getFloat(androidx.core.g.GradientColor_android_startX, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : 0.0f;
        float f5 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayM0.getFloat(androidx.core.g.GradientColor_android_startY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : 0.0f;
        float f6 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayM0.getFloat(androidx.core.g.GradientColor_android_endX, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : 0.0f;
        float f7 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayM0.getFloat(androidx.core.g.GradientColor_android_endY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : 0.0f;
        float f8 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayM0.getFloat(androidx.core.g.GradientColor_android_centerX, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : 0.0f;
        float f9 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayM0.getFloat(androidx.core.g.GradientColor_android_centerY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : 0.0f;
        int i2 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayM0.getInt(androidx.core.g.GradientColor_android_type, 0) : 0;
        int color = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayM0.getColor(androidx.core.g.GradientColor_android_startColor, 0) : 0;
        boolean z = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int i3 = 1;
        int color2 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayM0.getColor(androidx.core.g.GradientColor_android_centerColor, 0) : 0;
        float f10 = f4;
        int color3 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayM0.getColor(androidx.core.g.GradientColor_android_endColor, 0) : 0;
        float f11 = f5;
        int i4 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayM0.getInt(androidx.core.g.GradientColor_android_tileMode, 0) : 0;
        float f12 = f6;
        float f13 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayM0.getFloat(androidx.core.g.GradientColor_android_gradientRadius, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        typedArrayM0.recycle();
        int depth = xmlResourceParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlResourceParser.next();
            f2 = f13;
            if (next == i3) {
                f3 = f7;
                break;
            }
            int depth2 = xmlResourceParser.getDepth();
            f3 = f7;
            if (depth2 < depth && next == 3) {
                break;
            }
            if (next == 2) {
                if (depth2 > depth) {
                    theme2 = theme;
                } else if (xmlResourceParser.getName().equals("item")) {
                    TypedArray typedArrayM1 = com.bumptech.glide.d.m0(resources, theme2, attributeSet, androidx.core.g.GradientColorItem);
                    boolean zHasValue = typedArrayM1.hasValue(androidx.core.g.GradientColorItem_android_color);
                    boolean zHasValue2 = typedArrayM1.hasValue(androidx.core.g.GradientColorItem_android_offset);
                    if (!zHasValue || !zHasValue2) {
                        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                    }
                    int color4 = typedArrayM1.getColor(androidx.core.g.GradientColorItem_android_color, 0);
                    float f14 = typedArrayM1.getFloat(androidx.core.g.GradientColorItem_android_offset, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    typedArrayM1.recycle();
                    arrayList2.add(Integer.valueOf(color4));
                    arrayList.add(Float.valueOf(f14));
                    theme2 = theme;
                } else {
                    continue;
                }
            }
            f13 = f2;
            f7 = f3;
            i3 = 1;
        }
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = arrayList2.size() > 0 ? new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(arrayList2, arrayList) : null;
        if (aVar == null) {
            aVar = z ? new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(color, color2, color3) : new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(color, color3);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                return new SweepGradient(f8, f9, (int[]) aVar.b, (float[]) aVar.f73123c);
            }
            int[] iArr = (int[]) aVar.b;
            float[] fArr = (float[]) aVar.f73123c;
            if (i4 != 1) {
                tileMode2 = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            return new LinearGradient(f10, f11, f12, f3, iArr, fArr, tileMode2);
        }
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
        }
        int[] iArr2 = (int[]) aVar.b;
        float[] fArr2 = (float[]) aVar.f73123c;
        if (i4 != 1) {
            tileMode = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        } else {
            tileMode = Shader.TileMode.REPEAT;
        }
        return new RadialGradient(f8, f9, f2, iArr2, fArr2, tileMode);
    }

    public static ColorStateList b(int i2, Resources.Theme theme, Resources resources) {
        return resources.getColorStateList(i2, theme);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0031 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void c(Resources.Theme theme) {
        Method method;
        if (Build.VERSION.SDK_INT >= 29) {
            l.a(theme);
            return;
        }
        synchronized (f9734a) {
            if (f9735c) {
                method = b;
                if (method != null) {
                    method.invoke(theme, null);
                }
            } else {
                try {
                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                    b = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e2) {
                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e2);
                }
                f9735c = true;
                method = b;
                if (method != null) {
                    try {
                        method.invoke(theme, null);
                    } catch (IllegalAccessException | InvocationTargetException e3) {
                        Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e3);
                        b = null;
                    }
                }
            }
            throw th;
        }
    }
}
