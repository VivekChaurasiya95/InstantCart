package com.google.android.material.transition.platform;

import android.graphics.RectF;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RectF f22608a = new RectF();

    public static View a(View view, int i2) {
        String resourceName = view.getResources().getResourceName(i2);
        while (view != null) {
            if (view.getId() != i2) {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return view;
            }
        }
        com.google.gson.internal.c.t(l.o(resourceName, " is not a valid ancestor"));
        return null;
    }

    public static float b(String[] strArr, int i2) {
        float f2 = Float.parseFloat(strArr[i2]);
        if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 <= 1.0f) {
            return f2;
        }
        com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f2, "Motion easing control point value must be between 0 and 1; instead got: "));
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public static RectF c(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        return new RectF(i2, i3, view.getWidth() + i2, view.getHeight() + i3);
    }

    public static boolean d(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static float e(float f2, float f3, float f4) {
        return a1.a(f3, f2, f4, f2);
    }

    public static float f(float f2, float f3, float f4, float f5, float f6, boolean z) {
        if (z && (f6 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f6 > 1.0f)) {
            return e(f2, f3, f6);
        }
        if (f6 < f4) {
            return f2;
        }
        return f6 > f5 ? f3 : e(f2, f3, (f6 - f4) / (f5 - f4));
    }

    public static int g(float f2, float f3, float f4, int i2, int i3) {
        if (f4 < f2) {
            return i2;
        }
        return f4 > f3 ? i3 : (int) e(i2, i3, (f4 - f2) / (f3 - f2));
    }
}
