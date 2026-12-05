package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* JADX INFO: loaded from: classes3.dex */
public final class d3 implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Toolbar f659a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Window.Callback f668k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f669l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public m f670m;
    public final int n;
    public final Drawable o;

    public d3(Toolbar toolbar, boolean z) {
        int i2;
        Drawable drawable;
        int i3 = androidx.appcompat.h.abc_action_bar_up_description;
        this.n = 0;
        this.f659a = toolbar;
        this.f665h = toolbar.getTitle();
        this.f666i = toolbar.getSubtitle();
        this.f664g = this.f665h != null;
        this.f663f = toolbar.getNavigationIcon();
        androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(toolbar.getContext(), null, androidx.appcompat.j.ActionBar, androidx.appcompat.a.actionBarStyle);
        TypedArray typedArray = (TypedArray) zVarJ.f12685c;
        this.o = zVarJ.t(androidx.appcompat.j.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence text = typedArray.getText(androidx.appcompat.j.ActionBar_title);
            if (!TextUtils.isEmpty(text)) {
                this.f664g = true;
                this.f665h = text;
                if ((this.b & 8) != 0) {
                    toolbar.setTitle(text);
                    if (this.f664g) {
                        androidx.core.view.x0.p(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(androidx.appcompat.j.ActionBar_subtitle);
            if (!TextUtils.isEmpty(text2)) {
                this.f666i = text2;
                if ((this.b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableT = zVarJ.t(androidx.appcompat.j.ActionBar_logo);
            if (drawableT != null) {
                this.f662e = drawableT;
                c();
            }
            Drawable drawableT2 = zVarJ.t(androidx.appcompat.j.ActionBar_icon);
            if (drawableT2 != null) {
                this.f661d = drawableT2;
                c();
            }
            if (this.f663f == null && (drawable = this.o) != null) {
                this.f663f = drawable;
                if ((this.b & 4) != 0) {
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            a(typedArray.getInt(androidx.appcompat.j.ActionBar_displayOptions, 0));
            int resourceId = typedArray.getResourceId(androidx.appcompat.j.ActionBar_customNavigationLayout, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.f660c;
                if (view != null && (this.b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f660c = viewInflate;
                if (viewInflate != null && (this.b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                a(this.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(androidx.appcompat.j.ActionBar_height, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(androidx.appcompat.j.ActionBar_contentInsetStart, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(androidx.appcompat.j.ActionBar_contentInsetEnd, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                toolbar.d();
                toolbar.t.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(androidx.appcompat.j.ActionBar_titleTextStyle, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.f624l = resourceId2;
                AppCompatTextView appCompatTextView = toolbar.b;
                if (appCompatTextView != null) {
                    appCompatTextView.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(androidx.appcompat.j.ActionBar_subtitleTextStyle, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f625m = resourceId3;
                AppCompatTextView appCompatTextView2 = toolbar.f615c;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(androidx.appcompat.j.ActionBar_popupTheme, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.o = toolbar.getNavigationIcon();
                i2 = 15;
            } else {
                i2 = 11;
            }
            this.b = i2;
        }
        zVarJ.K();
        if (i3 != this.n) {
            this.n = i3;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i4 = this.n;
                this.f667j = i4 != 0 ? toolbar.getContext().getString(i4) : null;
                b();
            }
        }
        this.f667j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new c3(this));
    }

    public final void a(int i2) {
        View view;
        int i3 = this.b ^ i2;
        this.b = i2;
        if (i3 != 0) {
            int i4 = i3 & 4;
            Toolbar toolbar = this.f659a;
            if (i4 != 0) {
                if ((i2 & 4) != 0) {
                    b();
                }
                if ((this.b & 4) != 0) {
                    Drawable drawable = this.f663f;
                    if (drawable == null) {
                        drawable = this.o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i3 & 3) != 0) {
                c();
            }
            if ((i3 & 8) != 0) {
                if ((i2 & 8) != 0) {
                    toolbar.setTitle(this.f665h);
                    toolbar.setSubtitle(this.f666i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i3 & 16) == 0 || (view = this.f660c) == null) {
                return;
            }
            if ((i2 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.b & 4) != 0) {
            CharSequence charSequence = this.f667j;
            boolean zIsEmpty = TextUtils.isEmpty(charSequence);
            Toolbar toolbar = this.f659a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.n);
            } else {
                toolbar.setNavigationContentDescription(charSequence);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i2 = this.b;
        if ((i2 & 2) == 0) {
            drawable = null;
        } else if ((i2 & 1) == 0 || (drawable = this.f662e) == null) {
            drawable = this.f661d;
        }
        this.f659a.setLogo(drawable);
    }
}
