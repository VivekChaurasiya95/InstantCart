package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class g3 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static g3 f693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static g3 f694l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f695a;
    public final CharSequence b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f3 f697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f3 f698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h3 f701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f703j;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.appcompat.widget.f3] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.f3] */
    public g3(View view, CharSequence charSequence) {
        final int i2 = 0;
        this.f697d = new Runnable(this) { // from class: androidx.appcompat.widget.f3
            public final /* synthetic */ g3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                g3 g3Var = this.b;
                switch (i3) {
                    case 0:
                        g3Var.c(false);
                        break;
                    default:
                        g3Var.a();
                        break;
                }
            }
        };
        final int i3 = 1;
        this.f698e = new Runnable(this) { // from class: androidx.appcompat.widget.f3
            public final /* synthetic */ g3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                g3 g3Var = this.b;
                switch (i4) {
                    case 0:
                        g3Var.c(false);
                        break;
                    default:
                        g3Var.a();
                        break;
                }
            }
        };
        this.f695a = view;
        this.b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = androidx.core.view.y0.f10013a;
        this.f696c = Build.VERSION.SDK_INT >= 28 ? androidx.compose.foundation.text.contextmenu.internal.z.v(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f703j = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(g3 g3Var) {
        g3 g3Var2 = f693k;
        if (g3Var2 != null) {
            g3Var2.f695a.removeCallbacks(g3Var2.f697d);
        }
        f693k = g3Var;
        if (g3Var != null) {
            g3Var.f695a.postDelayed(g3Var.f697d, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        g3 g3Var = f694l;
        View view = this.f695a;
        if (g3Var == this) {
            f694l = null;
            h3 h3Var = this.f701h;
            if (h3Var != null) {
                View view2 = (View) h3Var.b;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) h3Var.f709a).getSystemService("window")).removeView(view2);
                }
                this.f701h = null;
                this.f703j = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f693k == this) {
            b(null);
        }
        view.removeCallbacks(this.f698e);
    }

    public final void c(boolean z) {
        int height;
        int i2;
        int i3;
        int i4;
        long longPressTimeout;
        long j2;
        long j3;
        View view = this.f695a;
        if (view.isAttachedToWindow()) {
            b(null);
            g3 g3Var = f694l;
            if (g3Var != null) {
                g3Var.a();
            }
            f694l = this;
            this.f702i = z;
            h3 h3Var = new h3(view.getContext());
            View view2 = (View) h3Var.b;
            Context context = (Context) h3Var.f709a;
            this.f701h = h3Var;
            int width = this.f699f;
            int i5 = this.f700g;
            boolean z2 = this.f702i;
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) h3Var.f711d;
            if (view2.getParent() != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            ((TextView) h3Var.f710c).setText(this.b);
            int[] iArr = (int[]) h3Var.f714g;
            int[] iArr2 = (int[]) h3Var.f713f;
            Rect rect = (Rect) h3Var.f712e;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(androidx.appcompat.d.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(androidx.appcompat.d.tooltip_precise_anchor_extra_offset);
                height = i5 + dimensionPixelOffset2;
                i2 = i5 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i2 = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z2 ? androidx.appcompat.d.tooltip_y_offset_touch : androidx.appcompat.d.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            int i6 = width;
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                for (Context context2 = view.getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i4 = 1;
            } else {
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i3 = 0;
                    i4 = 1;
                } else {
                    Resources resources = context.getResources();
                    i4 = 1;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i3 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i7 = iArr2[i3] - iArr[i3];
                iArr2[i3] = i7;
                iArr2[i4] = iArr2[i4] - iArr[i4];
                layoutParams.x = (i7 + i6) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, i3);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i8 = iArr2[i4];
                int i9 = ((i8 + i2) - dimensionPixelOffset3) - measuredHeight;
                int i10 = i8 + height + dimensionPixelOffset3;
                if (z2) {
                    if (i9 >= 0) {
                        layoutParams.y = i9;
                    } else {
                        layoutParams.y = i10;
                    }
                } else if (measuredHeight + i10 <= rect.height()) {
                    layoutParams.y = i10;
                } else {
                    layoutParams.y = i9;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f702i) {
                j3 = 2500;
            } else {
                WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                if ((view.getWindowSystemUiVisibility() & 1) == i4) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j2 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j2 = 15000;
                }
                j3 = j2 - longPressTimeout;
            }
            f3 f3Var = this.f698e;
            view.removeCallbacks(f3Var);
            view.postDelayed(f3Var, j3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f701h == null || !this.f702i) {
            View view2 = this.f695a;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.f703j = true;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.f701h == null) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (this.f703j) {
                        this.f699f = x;
                        this.f700g = y;
                        this.f703j = false;
                        b(this);
                    } else {
                        int iAbs = Math.abs(x - this.f699f);
                        int i2 = this.f696c;
                        if (iAbs > i2 || Math.abs(y - this.f700g) > i2) {
                            this.f699f = x;
                            this.f700g = y;
                            this.f703j = false;
                            b(this);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f699f = view.getWidth() / 2;
        this.f700g = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }
}
