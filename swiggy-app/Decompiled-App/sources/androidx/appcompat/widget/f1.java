package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RectF f672l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap f673m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f674a = 0;
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f675c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f676d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f677e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f678f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f679g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c1 f683k;

    public f1(TextView textView) {
        this.f681i = textView;
        this.f682j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f683k = new d1();
        } else {
            this.f683k = new c1();
        }
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i2 : iArr) {
                if (i2 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i2)) < 0) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr2[i3] = ((Integer) arrayList.get(i3)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f673m;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            concurrentHashMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e2);
            return null;
        }
    }

    public static Object e(Object obj, String str, Object obj2) {
        try {
            return d(str).invoke(obj, null);
        } catch (Exception e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e2);
            return obj2;
        }
    }

    public final void a() {
        if (f()) {
            if (this.b) {
                if (this.f681i.getMeasuredHeight() <= 0 || this.f681i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f683k.b(this.f681i) ? 1048576 : (this.f681i.getMeasuredWidth() - this.f681i.getTotalPaddingLeft()) - this.f681i.getTotalPaddingRight();
                int height = (this.f681i.getHeight() - this.f681i.getCompoundPaddingBottom()) - this.f681i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f672l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fC = c(rectF);
                        if (fC != this.f681i.getTextSize()) {
                            g(fC, 0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f678f.length;
        if (length == 0) {
            defpackage.e.f("No available text sizes to choose from.");
            return 0;
        }
        int i2 = length - 1;
        int i3 = 0;
        int i4 = 1;
        while (true) {
            int[] iArr = this.f678f;
            if (i4 > i2) {
                return iArr[i3];
            }
            int i5 = (i4 + i2) / 2;
            int i6 = iArr[i5];
            TextView textView = this.f681i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            CharSequence charSequence = (transformationMethod == null || (transformation = transformationMethod.getTransformation(text, textView)) == null) ? text : transformation;
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f680h;
            if (textPaint == null) {
                this.f680h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f680h.set(textView.getPaint());
            this.f680h.setTextSize(i6);
            StaticLayout staticLayoutA = b1.a(charSequence, (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines, this.f681i, this.f680h, this.f683k);
            if ((maxLines == -1 || (staticLayoutA.getLineCount() <= maxLines && staticLayoutA.getLineEnd(staticLayoutA.getLineCount() - 1) == charSequence.length())) && staticLayoutA.getHeight() <= rectF.bottom) {
                int i7 = i5 + 1;
                i3 = i4;
                i4 = i7;
            } else {
                i3 = i5 - 1;
                i2 = i3;
            }
        }
    }

    public final boolean f() {
        return j() && this.f674a != 0;
    }

    public final void g(float f2, int i2) {
        Context context = this.f682j;
        float fApplyDimension = TypedValue.applyDimension(i2, f2, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f681i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(textView, null);
                    }
                } catch (Exception e2) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e2);
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean h() {
        if (j() && this.f674a == 1) {
            if (!this.f679g || this.f678f.length == 0) {
                int iFloor = ((int) Math.floor((this.f677e - this.f676d) / this.f675c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i2 = 0; i2 < iFloor; i2++) {
                    iArr[i2] = Math.round((i2 * this.f675c) + this.f676d);
                }
                this.f678f = b(iArr);
            }
            this.b = true;
        } else {
            this.b = false;
        }
        return this.b;
    }

    public final boolean i() {
        int[] iArr = this.f678f;
        int length = iArr.length;
        boolean z = length > 0;
        this.f679g = z;
        if (z) {
            this.f674a = 1;
            this.f676d = iArr[0];
            this.f677e = iArr[length - 1];
            this.f675c = -1.0f;
        }
        return z;
    }

    public final boolean j() {
        return !(this.f681i instanceof AppCompatEditText);
    }

    public final void k(float f2, float f3, float f4) {
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            com.google.gson.internal.c.t(a1.j("Minimum auto-size text size (", f2, "px) is less or equal to (0px)"));
            return;
        }
        if (f3 <= f2) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.n("Maximum auto-size text size (", f3, "px) is less or equal to minimum auto-size text size (", f2, "px)"));
            return;
        }
        if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            com.google.gson.internal.c.t(a1.j("The auto-size step granularity (", f4, "px) is less or equal to (0px)"));
            return;
        }
        this.f674a = 1;
        this.f676d = f2;
        this.f677e = f3;
        this.f675c = f4;
        this.f679g = false;
    }
}
