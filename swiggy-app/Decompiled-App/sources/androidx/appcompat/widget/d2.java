package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class d2 implements androidx.appcompat.view.menu.d0 {
    public static final Method A;
    public static final Method z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f647a;
    public ListAdapter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r1 f648c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f652g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f655j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f656k;
    public a2 n;
    public View o;
    public AdapterView.OnItemClickListener p;
    public final Handler u;
    public Rect w;
    public boolean x;
    public final b0 y;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f649d = -2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f650e = -2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f653h = 1002;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f657l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f658m = Integer.MAX_VALUE;
    public final z1 q = new z1(this, 1);
    public final c2 r = new c2(this, 0);
    public final b2 s = new b2(this);
    public final z1 t = new z1(this, 0);
    public final Rect v = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                z = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                A = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public d2(Context context, AttributeSet attributeSet, int i2, int i3) {
        int resourceId;
        this.f647a = context;
        this.u = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.appcompat.j.ListPopupWindow, i2, 0);
        this.f651f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(androidx.appcompat.j.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(androidx.appcompat.j.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f652g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f654i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        b0 b0Var = new b0(context, attributeSet, i2, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.appcompat.j.PopupWindow, i2, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(androidx.appcompat.j.PopupWindow_overlapAnchor)) {
            b0Var.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(androidx.appcompat.j.PopupWindow_overlapAnchor, false));
        }
        int i4 = androidx.appcompat.j.PopupWindow_android_popupBackground;
        b0Var.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(i4) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(i4, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(i4) : com.bumptech.glide.e.q(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.y = b0Var;
        b0Var.setInputMethodMode(1);
    }

    @Override // androidx.appcompat.view.menu.d0
    public final boolean a() {
        return this.y.isShowing();
    }

    public final int b() {
        return this.f651f;
    }

    public final void c(int i2) {
        this.f651f = i2;
    }

    @Override // androidx.appcompat.view.menu.d0
    public final void dismiss() {
        b0 b0Var = this.y;
        b0Var.dismiss();
        b0Var.setContentView(null);
        this.f648c = null;
        this.u.removeCallbacks(this.q);
    }

    public final Drawable f() {
        return this.y.getBackground();
    }

    public final void h(int i2) {
        this.f652g = i2;
        this.f654i = true;
    }

    public final int k() {
        if (this.f654i) {
            return this.f652g;
        }
        return 0;
    }

    public void l(ListAdapter listAdapter) {
        a2 a2Var = this.n;
        if (a2Var == null) {
            this.n = new a2(this, 0);
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(a2Var);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.n);
        }
        r1 r1Var = this.f648c;
        if (r1Var != null) {
            r1Var.setAdapter(this.b);
        }
    }

    @Override // androidx.appcompat.view.menu.d0
    public final void m() {
        int i2;
        int iMakeMeasureSpec;
        int paddingBottom;
        r1 r1Var;
        r1 r1Var2 = this.f648c;
        Context context = this.f647a;
        b0 b0Var = this.y;
        if (r1Var2 == null) {
            r1 r1VarQ = q(context, !this.x);
            this.f648c = r1VarQ;
            r1VarQ.setAdapter(this.b);
            this.f648c.setOnItemClickListener(this.p);
            this.f648c.setFocusable(true);
            this.f648c.setFocusableInTouchMode(true);
            this.f648c.setOnItemSelectedListener(new w1(this));
            this.f648c.setOnScrollListener(this.s);
            b0Var.setContentView(this.f648c);
        }
        Drawable background = b0Var.getBackground();
        Rect rect = this.v;
        if (background != null) {
            background.getPadding(rect);
            int i3 = rect.top;
            i2 = rect.bottom + i3;
            if (!this.f654i) {
                this.f652g = -i3;
            }
        } else {
            rect.setEmpty();
            i2 = 0;
        }
        int iA = x1.a(b0Var, this.o, this.f652g, b0Var.getInputMethodMode() == 2);
        int i4 = this.f649d;
        if (i4 == -1) {
            paddingBottom = iA + i2;
        } else {
            int i5 = this.f650e;
            if (i5 != -2) {
                iMakeMeasureSpec = i5 != -1 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.f648c.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.f648c.getPaddingBottom() + this.f648c.getPaddingTop() + i2 : 0);
        }
        boolean z2 = b0Var.getInputMethodMode() == 2;
        b0Var.setWindowLayoutType(this.f653h);
        if (b0Var.isShowing()) {
            if (this.o.isAttachedToWindow()) {
                int width = this.f650e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.o.getWidth();
                }
                if (i4 == -1) {
                    i4 = z2 ? paddingBottom : -1;
                    int i6 = this.f650e;
                    if (z2) {
                        b0Var.setWidth(i6 == -1 ? -1 : 0);
                        b0Var.setHeight(0);
                    } else {
                        b0Var.setWidth(i6 == -1 ? -1 : 0);
                        b0Var.setHeight(-1);
                    }
                } else if (i4 == -2) {
                    i4 = paddingBottom;
                }
                b0Var.setOutsideTouchable(true);
                int i7 = width;
                View view = this.o;
                int i8 = this.f651f;
                int i9 = this.f652g;
                int i10 = i7 < 0 ? -1 : i7;
                if (i4 < 0) {
                    i4 = -1;
                }
                b0Var.update(view, i8, i9, i10, i4);
                return;
            }
            return;
        }
        int width2 = this.f650e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.o.getWidth();
        }
        if (i4 == -1) {
            i4 = -1;
        } else if (i4 == -2) {
            i4 = paddingBottom;
        }
        b0Var.setWidth(width2);
        b0Var.setHeight(i4);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = z;
            if (method != null) {
                try {
                    method.invoke(b0Var, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            y1.b(b0Var, true);
        }
        b0Var.setOutsideTouchable(true);
        b0Var.setTouchInterceptor(this.r);
        if (this.f656k) {
            b0Var.setOverlapAnchor(this.f655j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = A;
            if (method2 != null) {
                try {
                    method2.invoke(b0Var, this.w);
                } catch (Exception e2) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                }
            }
        } else {
            y1.a(b0Var, this.w);
        }
        b0Var.showAsDropDown(this.o, this.f651f, this.f652g, this.f657l);
        this.f648c.setSelection(-1);
        if ((!this.x || this.f648c.isInTouchMode()) && (r1Var = this.f648c) != null) {
            r1Var.setListSelectionHidden(true);
            r1Var.requestLayout();
        }
        if (this.x) {
            return;
        }
        this.u.post(this.t);
    }

    @Override // androidx.appcompat.view.menu.d0
    public final r1 o() {
        return this.f648c;
    }

    public final void p(Drawable drawable) {
        this.y.setBackgroundDrawable(drawable);
    }

    public r1 q(Context context, boolean z2) {
        return new r1(context, z2);
    }

    public final void r(int i2) {
        Drawable background = this.y.getBackground();
        if (background == null) {
            this.f650e = i2;
            return;
        }
        Rect rect = this.v;
        background.getPadding(rect);
        this.f650e = rect.left + rect.right + i2;
    }
}
