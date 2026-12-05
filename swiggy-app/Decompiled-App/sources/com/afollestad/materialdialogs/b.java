package com.afollestad.materialdialogs;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.afollestad.materialdialogs.internal.button.DialogActionButton;
import com.afollestad.materialdialogs.internal.button.DialogActionButtonLayout;
import com.afollestad.materialdialogs.internal.main.DialogLayout;
import com.afollestad.materialdialogs.internal.main.DialogTitleLayout;
import com.afollestad.materialdialogs.internal.message.DialogContentLayout;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f13893a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Typeface f13894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Typeface f13895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Typeface f13896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DialogLayout f13897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f13898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f13899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f13900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f13901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AppCompatActivity f13902k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f13903l;

    public b(AppCompatActivity appCompatActivity) {
        super(appCompatActivity, !in.swiggy.android.widget.grid.meals.view.di.a.p(appCompatActivity) ? j.MD_Dark : j.MD_Light);
        this.f13902k = appCompatActivity;
        this.f13903l = d.f13905a;
        this.f13893a = new LinkedHashMap();
        this.b = true;
        this.f13898g = new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        this.f13899h = new ArrayList();
        this.f13900i = new ArrayList();
        this.f13901j = new ArrayList();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(appCompatActivity);
        Window window = getWindow();
        if (window == null) {
            Intrinsics.j();
        }
        window.getClass();
        layoutInflaterFrom.getClass();
        View viewInflate = layoutInflaterFrom.inflate(i.md_dialog_base, (ViewGroup) null, false);
        if (viewInflate == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        setContentView(viewGroup);
        DialogLayout dialogLayout = (DialogLayout) viewGroup;
        DialogTitleLayout dialogTitleLayout = dialogLayout.f13924h;
        if (dialogTitleLayout == null) {
            Intrinsics.l("titleLayout");
            throw null;
        }
        dialogTitleLayout.setDialog(this);
        DialogActionButtonLayout dialogActionButtonLayout = dialogLayout.f13926j;
        if (dialogActionButtonLayout != null) {
            dialogActionButtonLayout.setDialog(this);
        }
        this.f13897f = dialogLayout;
        this.f13894c = in.swiggy.android.widget.instamart.grid.di.a.i(this, Integer.valueOf(e.md_font_title));
        this.f13895d = in.swiggy.android.widget.instamart.grid.di.a.i(this, Integer.valueOf(e.md_font_body));
        this.f13896e = in.swiggy.android.widget.instamart.grid.di.a.i(this, Integer.valueOf(e.md_font_button));
        int iN = in.swiggy.android.widget.list.expandable.cta.di.a.N(this, Integer.valueOf(e.md_background_color), new Function0<Integer>() { // from class: com.afollestad.materialdialogs.MaterialDialog$invalidateBackgroundColorAndRadius$backgroundColor$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(in.swiggy.android.widget.list.expandable.cta.di.a.N(this.b, Integer.valueOf(e.colorBackgroundFloating), null, 5));
            }
        }, 1);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        int i2 = e.md_corner_radius;
        Function0<Float> function0 = new Function0<Float>() { // from class: com.afollestad.materialdialogs.MaterialDialog$invalidateBackgroundColorAndRadius$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Context context = this.b.getContext();
                context.getClass();
                return Float.valueOf(context.getResources().getDimension(g.md_dialog_default_corner_radius));
            }
        };
        TypedArray typedArrayObtainStyledAttributes = appCompatActivity.getTheme().obtainStyledAttributes(new int[]{i2});
        try {
            float dimension = typedArrayObtainStyledAttributes.getDimension(0, ((Float) function0.invoke()).floatValue());
            typedArrayObtainStyledAttributes.recycle();
            dialogLayout.setCornerRadii(new float[]{dimension, dimension, dimension, dimension, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO});
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(iN);
            dialogLayout.setBackground(gradientDrawable);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static void b(final b bVar, CharSequence charSequence) {
        if (charSequence == null) {
            com.google.gson.internal.c.t("message".concat(": You must specify a resource ID or literal value"));
            return;
        }
        DialogContentLayout contentLayout = bVar.f13897f.getContentLayout();
        Typeface typeface = bVar.f13895d;
        AppCompatActivity appCompatActivity = bVar.f13902k;
        int i2 = e.md_text_size_body;
        Function0<Integer> function0 = new Function0<Integer>() { // from class: com.afollestad.materialdialogs.MaterialDialog$message$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Context context = this.b.getContext();
                context.getClass();
                return Integer.valueOf(context.getResources().getDimensionPixelSize(g.md_message_textsize));
            }
        };
        appCompatActivity.getClass();
        TypedArray typedArrayObtainStyledAttributes = appCompatActivity.getTheme().obtainStyledAttributes(new int[]{i2});
        try {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, ((Integer) function0.invoke()).intValue());
            typedArrayObtainStyledAttributes.recycle();
            contentLayout.b(bVar, charSequence, typeface, Float.valueOf(dimensionPixelSize));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static void c(final b bVar, String str, Function1 function1) {
        bVar.f13900i.add(function1);
        DialogActionButton dialogActionButtonO = in.swiggy.android.utils.toolargetool.d.o(bVar, WhichButton.NEGATIVE);
        if (str == null && in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogActionButtonO)) {
            return;
        }
        Typeface typeface = bVar.f13896e;
        AppCompatActivity appCompatActivity = bVar.f13902k;
        int i2 = e.md_text_size_button;
        Function0<Integer> function0 = new Function0<Integer>() { // from class: com.afollestad.materialdialogs.MaterialDialog$negativeButton$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Context context = this.b.getContext();
                context.getClass();
                return Integer.valueOf(context.getResources().getDimensionPixelSize(g.md_action_button_textsize));
            }
        };
        appCompatActivity.getClass();
        TypedArray typedArrayObtainStyledAttributes = appCompatActivity.getTheme().obtainStyledAttributes(new int[]{i2});
        try {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, ((Integer) function0.invoke()).intValue());
            typedArrayObtainStyledAttributes.recycle();
            in.swiggy.android.widget.griddishfirst.view.di.a.K(bVar, dialogActionButtonO, str, R.string.cancel, typeface, null, Float.valueOf(dimensionPixelSize), 32);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static void d(final b bVar, CharSequence charSequence, Function1 function1) {
        bVar.f13899h.add(function1);
        DialogActionButton dialogActionButtonO = in.swiggy.android.utils.toolargetool.d.o(bVar, WhichButton.POSITIVE);
        if (charSequence == null && in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogActionButtonO)) {
            return;
        }
        Typeface typeface = bVar.f13896e;
        AppCompatActivity appCompatActivity = bVar.f13902k;
        int i2 = e.md_text_size_button;
        Function0<Integer> function0 = new Function0<Integer>() { // from class: com.afollestad.materialdialogs.MaterialDialog$positiveButton$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Context context = this.b.getContext();
                context.getClass();
                return Integer.valueOf(context.getResources().getDimensionPixelSize(g.md_action_button_textsize));
            }
        };
        appCompatActivity.getClass();
        TypedArray typedArrayObtainStyledAttributes = appCompatActivity.getTheme().obtainStyledAttributes(new int[]{i2});
        try {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, ((Integer) function0.invoke()).intValue());
            typedArrayObtainStyledAttributes.recycle();
            in.swiggy.android.widget.griddishfirst.view.di.a.K(bVar, dialogActionButtonO, charSequence, R.string.ok, typeface, null, Float.valueOf(dimensionPixelSize), 32);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static void e(final b bVar, String str) {
        if (str == null) {
            com.google.gson.internal.c.t(EntityTileTextContainer.TITLE.concat(": You must specify a resource ID or literal value"));
            return;
        }
        TextView titleView$core = bVar.f13897f.getTitleLayout().getTitleView$core();
        Typeface typeface = bVar.f13894c;
        Integer numValueOf = Integer.valueOf(e.md_color_title);
        AppCompatActivity appCompatActivity = bVar.f13902k;
        int i2 = e.md_text_size_title;
        Function0<Integer> function0 = new Function0<Integer>() { // from class: com.afollestad.materialdialogs.MaterialDialog$title$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Context context = this.b.getContext();
                context.getClass();
                return Integer.valueOf(context.getResources().getDimensionPixelSize(g.md_title_textsize));
            }
        };
        appCompatActivity.getClass();
        TypedArray typedArrayObtainStyledAttributes = appCompatActivity.getTheme().obtainStyledAttributes(new int[]{i2});
        try {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, ((Integer) function0.invoke()).intValue());
            typedArrayObtainStyledAttributes.recycle();
            in.swiggy.android.widget.griddishfirst.view.di.a.K(bVar, titleView$core, str, 0, typeface, numValueOf, Float.valueOf(dimensionPixelSize), 8);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void a() {
        super.setCancelable(false);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        this.f13903l.getClass();
        Object systemService = this.f13902k.getSystemService("input_method");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        }
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View currentFocus = getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : this.f13897f.getWindowToken(), 0);
        super.dismiss();
    }

    @Override // android.app.Dialog
    public final void show() {
        AppCompatCheckBox checkBoxPrompt;
        Window window = getWindow();
        if (window == null) {
            Intrinsics.j();
        }
        window.getClass();
        this.f13903l.getClass();
        AppCompatActivity appCompatActivity = this.f13902k;
        appCompatActivity.getClass();
        DialogLayout dialogLayout = this.f13897f;
        dialogLayout.getClass();
        window.setSoftInputMode(16);
        WindowManager windowManager = window.getWindowManager();
        if (windowManager != null) {
            Resources resources = appCompatActivity.getResources();
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            int i2 = point.x;
            dialogLayout.setMaxHeight(point.y - (resources.getDimensionPixelSize(g.md_dialog_vertical_margin) * 2));
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = Math.min(resources.getDimensionPixelSize(g.md_dialog_max_width), i2 - (resources.getDimensionPixelSize(g.md_dialog_horizontal_margin) * 2));
            window.setAttributes(layoutParams);
        }
        Object obj = this.f13893a.get("md.custom_view_no_vertical_padding");
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        boolean zE = Intrinsics.e((Boolean) obj, Boolean.TRUE);
        in.swiggy.android.widget.grid.rxcards.view.di.b.O(this.f13898g, this);
        if (dialogLayout.getTitleLayout().b() && !zE) {
            dialogLayout.getContentLayout().a(dialogLayout.getFrameMarginVertical$core(), dialogLayout.getFrameMarginVertical$core());
        }
        DialogActionButtonLayout buttonsLayout = dialogLayout.getButtonsLayout();
        if (buttonsLayout == null || (checkBoxPrompt = buttonsLayout.getCheckBoxPrompt()) == null) {
            defpackage.e.f("The dialog does not have an attached buttons layout.");
            return;
        }
        if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(checkBoxPrompt)) {
            DialogContentLayout contentLayout = dialogLayout.getContentLayout();
            kotlin.reflect.k[] kVarArr = DialogContentLayout.f13941g;
            contentLayout.a(-1, 0);
        } else if (dialogLayout.getContentLayout().getChildCount() > 1) {
            DialogContentLayout contentLayout2 = dialogLayout.getContentLayout();
            int frameMarginVerticalLess$core = dialogLayout.getFrameMarginVerticalLess$core();
            View view = contentLayout2.f13944d;
            if (view == null) {
                view = contentLayout2.f13945e;
            }
            if (frameMarginVerticalLess$core != -1) {
                com.afollestad.materialdialogs.utils.b.d(0, frameMarginVerticalLess$core, 7, view);
            }
        }
        super.show();
        DialogActionButton dialogActionButtonO = in.swiggy.android.utils.toolargetool.d.o(this, WhichButton.NEGATIVE);
        if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogActionButtonO)) {
            dialogActionButtonO.post(new c(dialogActionButtonO, 0));
            return;
        }
        DialogActionButton dialogActionButtonO2 = in.swiggy.android.utils.toolargetool.d.o(this, WhichButton.POSITIVE);
        if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogActionButtonO2)) {
            dialogActionButtonO2.post(new c(dialogActionButtonO2, 1));
        }
    }
}
