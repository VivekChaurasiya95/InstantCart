package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes8.dex */
public final class d {
    public static LayerDrawable a(GradientDrawable.Orientation orientation, float[] fArr, int[] iArr) {
        int color;
        int color2;
        int color3;
        int color4;
        int color5;
        int color6;
        try {
            color = Color.parseColor("#33000000");
        } catch (Exception unused) {
            color = 0;
        }
        Integer numValueOf = Integer.valueOf(color);
        try {
            color2 = Color.parseColor("#1A000000");
        } catch (Exception unused2) {
            color2 = 0;
        }
        Integer numValueOf2 = Integer.valueOf(color2);
        try {
            color3 = Color.parseColor("#0D000000");
        } catch (Exception unused3) {
            color3 = 0;
        }
        Integer numValueOf3 = Integer.valueOf(color3);
        try {
            color4 = Color.parseColor("#0D000000");
        } catch (Exception unused4) {
            color4 = 0;
        }
        Integer numValueOf4 = Integer.valueOf(color4);
        try {
            color5 = Color.parseColor("#1A000000");
        } catch (Exception unused5) {
            color5 = 0;
        }
        Integer numValueOf5 = Integer.valueOf(color5);
        try {
            color6 = Color.parseColor("#33000000");
        } catch (Exception unused6) {
            color6 = 0;
        }
        int[] iArrD0 = CollectionsKt.D0(a0.j(numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, Integer.valueOf(color6)));
        orientation.getClass();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(iArr);
        gradientDrawable.setOrientation(orientation);
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setCornerRadii(fArr);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setGradientType(0);
        gradientDrawable2.setOrientation(orientation);
        gradientDrawable2.setColors(iArrD0);
        gradientDrawable2.setCornerRadii(fArr);
        return new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2});
    }
}
