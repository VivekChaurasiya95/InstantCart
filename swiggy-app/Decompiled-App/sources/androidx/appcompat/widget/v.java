package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f834a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f838f;

    public v() {
        this.f834a = new int[]{androidx.appcompat.e.abc_textfield_search_default_mtrl_alpha, androidx.appcompat.e.abc_textfield_default_mtrl_alpha, androidx.appcompat.e.abc_ab_share_pack_mtrl_alpha};
        this.b = new int[]{androidx.appcompat.e.abc_ic_commit_search_api_mtrl_alpha, androidx.appcompat.e.abc_seekbar_tick_mark_material, androidx.appcompat.e.abc_ic_menu_share_mtrl_alpha, androidx.appcompat.e.abc_ic_menu_copy_mtrl_am_alpha, androidx.appcompat.e.abc_ic_menu_cut_mtrl_alpha, androidx.appcompat.e.abc_ic_menu_selectall_mtrl_alpha, androidx.appcompat.e.abc_ic_menu_paste_mtrl_am_alpha};
        this.f835c = new int[]{androidx.appcompat.e.abc_textfield_activated_mtrl_alpha, androidx.appcompat.e.abc_textfield_search_activated_mtrl_alpha, androidx.appcompat.e.abc_cab_background_top_mtrl_alpha, androidx.appcompat.e.abc_text_cursor_material, androidx.appcompat.e.abc_text_select_handle_left_mtrl, androidx.appcompat.e.abc_text_select_handle_middle_mtrl, androidx.appcompat.e.abc_text_select_handle_right_mtrl};
        this.f836d = new int[]{androidx.appcompat.e.abc_popup_background_mtrl_mult, androidx.appcompat.e.abc_cab_background_internal_bg, androidx.appcompat.e.abc_menu_hardkey_panel_mtrl_mult};
        this.f837e = new int[]{androidx.appcompat.e.abc_tab_indicator_material, androidx.appcompat.e.abc_textfield_search_material};
        this.f838f = new int[]{androidx.appcompat.e.abc_btn_check_material, androidx.appcompat.e.abc_btn_radio_material, androidx.appcompat.e.abc_btn_check_material_anim, androidx.appcompat.e.abc_btn_radio_material_anim};
    }

    public static boolean a(int i2, int[] iArr) {
        for (int i3 : iArr) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList b(Context context, int i2) {
        int iC = s2.c(context, androidx.appcompat.a.colorControlHighlight);
        int iB = s2.b(context, androidx.appcompat.a.colorButtonNormal);
        int[] iArr = s2.b;
        int[] iArr2 = s2.f809d;
        int iC2 = androidx.core.graphics.b.c(iC, i2);
        return new ColorStateList(new int[][]{iArr, iArr2, s2.f808c, s2.f811f}, new int[]{iB, iC2, androidx.core.graphics.b.c(iC, i2), i2});
    }

    public static LayerDrawable c(k2 k2Var, Context context, int i2) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i2);
        Drawable drawableD = k2Var.d(context, androidx.appcompat.e.abc_star_black_48dp);
        Drawable drawableD2 = k2Var.d(context, androidx.appcompat.e.abc_star_half_black_48dp);
        if ((drawableD instanceof BitmapDrawable) && drawableD.getIntrinsicWidth() == dimensionPixelSize && drawableD.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableD;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableD.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableD2 instanceof BitmapDrawable) && drawableD2.getIntrinsicWidth() == dimensionPixelSize && drawableD2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableD2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableD2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    public static void e(Drawable drawable, int i2, PorterDuff.Mode mode) {
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = w.b;
        }
        drawableMutate.setColorFilter(w.c(i2, mode));
    }

    public ColorStateList d(Context context, int i2) {
        if (i2 == androidx.appcompat.e.abc_edit_text_material) {
            return androidx.compose.ui.graphics.b.b(context, androidx.appcompat.c.abc_tint_edittext);
        }
        if (i2 == androidx.appcompat.e.abc_switch_track_mtrl_alpha) {
            return androidx.compose.ui.graphics.b.b(context, androidx.appcompat.c.abc_tint_switch_track);
        }
        if (i2 != androidx.appcompat.e.abc_switch_thumb_material) {
            if (i2 == androidx.appcompat.e.abc_btn_default_mtrl_shape) {
                return b(context, s2.c(context, androidx.appcompat.a.colorButtonNormal));
            }
            if (i2 == androidx.appcompat.e.abc_btn_borderless_material) {
                return b(context, 0);
            }
            if (i2 == androidx.appcompat.e.abc_btn_colored_material) {
                return b(context, s2.c(context, androidx.appcompat.a.colorAccent));
            }
            if (i2 == androidx.appcompat.e.abc_spinner_mtrl_am_alpha || i2 == androidx.appcompat.e.abc_spinner_textfield_background_material) {
                return androidx.compose.ui.graphics.b.b(context, androidx.appcompat.c.abc_tint_spinner);
            }
            if (a(i2, (int[]) this.b)) {
                return s2.d(context, androidx.appcompat.a.colorControlNormal);
            }
            if (a(i2, (int[]) this.f837e)) {
                return androidx.compose.ui.graphics.b.b(context, androidx.appcompat.c.abc_tint_default);
            }
            if (a(i2, (int[]) this.f838f)) {
                return androidx.compose.ui.graphics.b.b(context, androidx.appcompat.c.abc_tint_btn_checkable);
            }
            if (i2 == androidx.appcompat.e.abc_seekbar_thumb_material) {
                return androidx.compose.ui.graphics.b.b(context, androidx.appcompat.c.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = s2.d(context, androidx.appcompat.a.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = s2.b;
            iArr2[0] = s2.b(context, androidx.appcompat.a.colorSwitchThumbNormal);
            iArr[1] = s2.f810e;
            iArr2[1] = s2.c(context, androidx.appcompat.a.colorControlActivated);
            iArr[2] = s2.f811f;
            iArr2[2] = s2.c(context, androidx.appcompat.a.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = s2.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = s2.f810e;
            iArr2[1] = s2.c(context, androidx.appcompat.a.colorControlActivated);
            iArr[2] = s2.f811f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public v(Function0 function0) {
        this.f834a = function0;
        this.b = null;
        this.f835c = null;
        this.f836d = null;
        this.f837e = null;
        this.f838f = null;
    }
}
