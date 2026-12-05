package in.swiggy.android.dls.textview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f45210a;
    public static final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float[] f45211c;

    static {
        List listJ = a0.j("#0050FF", "#F332F9", "#FF5200");
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Float fValueOf2 = Float.valueOf(0.5f);
        Float fValueOf3 = Float.valueOf(1.0f);
        f45210a = new h(listJ, a0.j(fValueOf, fValueOf2, fValueOf3));
        List listJ2 = a0.j("#0050FF", "#F332F9", "#FF5200");
        List listJ3 = a0.j(fValueOf, fValueOf2, fValueOf3);
        listJ2.getClass();
        listJ3.getClass();
        b = new i(new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f}, new int[]{Color.parseColor("#0050FF"), Color.parseColor("#F332F9"), Color.parseColor("#FF5200")});
        f45211c = new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f};
    }

    public static i a(Context context, TextGradient textGradient, ThemeType themeType) {
        int i2 = f.b[textGradient.ordinal()];
        if (i2 == 1) {
            return b;
        }
        if (i2 != 2) {
            androidx.work.impl.model.p.j();
            return null;
        }
        Resources.Theme themeK0 = kotlin.jvm.internal.u.k0(themeType, context);
        return new i(f45211c, new int[]{kotlin.jvm.internal.m.R(in.swiggy.android.dls.f.brandPrimary, context, themeK0), kotlin.jvm.internal.m.R(in.swiggy.android.dls.f.brandSecondary, context, themeK0)});
    }
}
