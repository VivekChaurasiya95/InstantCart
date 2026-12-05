package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static k2 f729g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f731a;
    public final WeakHashMap b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f728f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j2 f730h = new j2(6);

    public static synchronized k2 c() {
        try {
            if (f729g == null) {
                f729g = new k2();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f729g;
    }

    public static synchronized PorterDuffColorFilter f(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        j2 j2Var = f730h;
        j2Var.getClass();
        int i3 = (31 + i2) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) j2Var.get(Integer.valueOf(mode.hashCode() + i3));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i2, mode);
        }
        return porterDuffColorFilter;
    }

    public final void a(Context context, int i2, ColorStateList colorStateList) {
        if (this.f731a == null) {
            this.f731a = new WeakHashMap();
        }
        androidx.collection.a1 a1Var = (androidx.collection.a1) this.f731a.get(context);
        if (a1Var == null) {
            a1Var = new androidx.collection.a1(0);
            this.f731a.put(context, a1Var);
        }
        int i3 = a1Var.f2101d;
        if (i3 != 0 && i2 <= a1Var.b[i3 - 1]) {
            a1Var.d(i2, colorStateList);
            return;
        }
        if (a1Var.f2099a && i3 >= a1Var.b.length) {
            androidx.collection.b1.a(a1Var);
        }
        int i4 = a1Var.f2101d;
        if (i4 >= a1Var.b.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            a1Var.b = Arrays.copyOf(a1Var.b, i8);
            a1Var.f2100c = Arrays.copyOf(a1Var.f2100c, i8);
        }
        a1Var.b[i4] = i2;
        a1Var.f2100c[i4] = colorStateList;
        a1Var.f2101d = i4 + 1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    public final Drawable b(Context context, int i2) {
        Object obj;
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        LayerDrawable layerDrawableC;
        if (this.f732c == null) {
            this.f732c = new TypedValue();
        }
        TypedValue typedValue = this.f732c;
        context.getResources().getValue(i2, typedValue, true);
        long j2 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            androidx.collection.u uVar = (androidx.collection.u) this.b.get(context);
            obj = null;
            if (uVar != null && (weakReference = (WeakReference) uVar.b(j2)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    uVar.g(j2);
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.f734e == null) {
            layerDrawableC = null;
        } else if (i2 == androidx.appcompat.e.abc_cab_background_top_material) {
            layerDrawableC = new LayerDrawable(new Drawable[]{d(context, androidx.appcompat.e.abc_cab_background_internal_bg), d(context, androidx.appcompat.e.abc_cab_background_top_mtrl_alpha)});
        } else if (i2 == androidx.appcompat.e.abc_ratingbar_material) {
            layerDrawableC = v.c(this, context, androidx.appcompat.d.abc_star_big);
        } else if (i2 == androidx.appcompat.e.abc_ratingbar_indicator_material) {
            layerDrawableC = v.c(this, context, androidx.appcompat.d.abc_star_medium);
        } else if (i2 == androidx.appcompat.e.abc_ratingbar_small_material) {
            layerDrawableC = v.c(this, context, androidx.appcompat.d.abc_star_small);
        } else {
            layerDrawableC = null;
        }
        if (layerDrawableC == null) {
            return layerDrawableC;
        }
        layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableC.getConstantState();
                if (constantState2 == null) {
                    return layerDrawableC;
                }
                androidx.collection.u uVar2 = (androidx.collection.u) this.b.get(context);
                if (uVar2 == null) {
                    uVar2 = new androidx.collection.u(obj);
                    this.b.put(context, uVar2);
                }
                uVar2.f(j2, new WeakReference(constantState2));
                return layerDrawableC;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Drawable d(Context context, int i2) {
        return e(context, i2, false);
    }

    public final synchronized Drawable e(Context context, int i2, boolean z) {
        Drawable drawableB;
        try {
            if (!this.f733d) {
                this.f733d = true;
                Drawable drawableD = d(context, androidx.appcompat.resources.a.abc_vector_test);
                if (drawableD == null || (!(drawableD instanceof androidx.vectordrawable.graphics.drawable.p) && !"android.graphics.drawable.VectorDrawable".equals(drawableD.getClass().getName()))) {
                    this.f733d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableB = b(context, i2);
            if (drawableB == null) {
                drawableB = context.getDrawable(i2);
            }
            if (drawableB != null) {
                drawableB = h(context, i2, z, drawableB);
            }
            if (drawableB != null) {
                l1.a(drawableB);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableB;
    }

    public final synchronized ColorStateList g(Context context, int i2) {
        ColorStateList colorStateList;
        androidx.collection.a1 a1Var;
        WeakHashMap weakHashMap = this.f731a;
        ColorStateList colorStateListD = null;
        colorStateList = (weakHashMap == null || (a1Var = (androidx.collection.a1) weakHashMap.get(context)) == null) ? null : (ColorStateList) a1Var.b(i2);
        if (colorStateList == null) {
            v vVar = this.f734e;
            if (vVar != null) {
                colorStateListD = vVar.d(context, i2);
            }
            if (colorStateListD != null) {
                a(context, i2, colorStateListD);
            }
            colorStateList = colorStateListD;
        }
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
    public final Drawable h(Context context, int i2, boolean z, Drawable drawable) {
        int i3;
        boolean z2;
        int iRound;
        Drawable drawableMutate;
        ColorStateList colorStateListG = g(context, i2);
        PorterDuff.Mode mode = null;
        if (colorStateListG != null) {
            Drawable drawableMutate2 = drawable.mutate();
            drawableMutate2.setTintList(colorStateListG);
            if (this.f734e != null && i2 == androidx.appcompat.e.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate2.setTintMode(mode);
            }
            return drawableMutate2;
        }
        if (this.f734e != null) {
            if (i2 == androidx.appcompat.e.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int iC = s2.c(context, androidx.appcompat.a.colorControlNormal);
                PorterDuff.Mode mode2 = w.b;
                v.e(drawableFindDrawableByLayerId, iC, mode2);
                v.e(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), s2.c(context, androidx.appcompat.a.colorControlNormal), mode2);
                v.e(layerDrawable.findDrawableByLayerId(R.id.progress), s2.c(context, androidx.appcompat.a.colorControlActivated), mode2);
                return drawable;
            }
            if (i2 == androidx.appcompat.e.abc_ratingbar_material || i2 == androidx.appcompat.e.abc_ratingbar_indicator_material || i2 == androidx.appcompat.e.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.background);
                int iB = s2.b(context, androidx.appcompat.a.colorControlNormal);
                PorterDuff.Mode mode3 = w.b;
                v.e(drawableFindDrawableByLayerId2, iB, mode3);
                v.e(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), s2.c(context, androidx.appcompat.a.colorControlActivated), mode3);
                v.e(layerDrawable2.findDrawableByLayerId(R.id.progress), s2.c(context, androidx.appcompat.a.colorControlActivated), mode3);
                return drawable;
            }
        }
        v vVar = this.f734e;
        boolean z3 = false;
        if (vVar != null) {
            PorterDuff.Mode mode4 = w.b;
            if (v.a(i2, (int[]) vVar.f834a)) {
                i3 = androidx.appcompat.a.colorControlNormal;
            } else if (v.a(i2, (int[]) vVar.f835c)) {
                i3 = androidx.appcompat.a.colorControlActivated;
            } else {
                if (v.a(i2, (int[]) vVar.f836d)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else {
                    if (i2 == androidx.appcompat.e.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i3 = 16842800;
                        z2 = true;
                    } else {
                        if (i2 != androidx.appcompat.e.abc_dialog_material_background) {
                            i3 = 0;
                            z2 = false;
                        }
                        iRound = -1;
                    }
                    if (z2) {
                        drawableMutate = drawable.mutate();
                        drawableMutate.setColorFilter(w.c(s2.c(context, i3), mode4));
                        if (iRound != -1) {
                            drawableMutate.setAlpha(iRound);
                        }
                        z3 = true;
                    }
                }
                i3 = 16842801;
            }
            z2 = true;
            iRound = -1;
            if (z2) {
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(w.c(s2.c(context, i3), mode4));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                z3 = true;
            }
        }
        if (z3 || !z) {
            return drawable;
        }
        return null;
    }
}
