package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.g1;
import androidx.appcompat.widget.i3;
import androidx.appcompat.widget.l3;
import androidx.core.view.c1;
import androidx.core.view.f1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends t implements androidx.appcompat.view.menu.l, LayoutInflater.Factory2 {
    public static final androidx.collection.z0 p1 = new androidx.collection.z0(0);
    public static final int[] x1 = {R.attr.windowBackground};
    public static final boolean y1 = !"robolectric".equals(Build.FINGERPRINT);
    public ViewGroup A;
    public Rect A0;
    public TextView B;
    public View C;
    public Rect C0;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public m0[] L;
    public m0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public Configuration R;
    public final int S;
    public int T;
    public int U;
    public boolean V;
    public h0 W;
    public h0 X;
    public boolean Y;
    public int Z;
    public r0 c1;
    public OnBackInvokedDispatcher e1;
    public OnBackInvokedCallback g1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f285j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f286k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Window f287l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g0 f288m;
    public final m n;
    public a o;
    public androidx.appcompat.view.j p;
    public boolean p0;
    public CharSequence q;
    public ActionBarOverlayLayout r;
    public com.google.android.gms.auth.api.signin.internal.h s;
    public f.b t;
    public androidx.appcompat.view.b u;
    public ActionBarContextView v;
    public PopupWindow w;
    public y x;
    public boolean z;
    public f1 y = null;
    public final u c0 = new u(this, 0);

    public n0(Context context, Window window, m mVar, Object obj) {
        AppCompatActivity appCompatActivity = null;
        this.S = -100;
        this.f286k = context;
        this.n = mVar;
        this.f285j = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof AppCompatActivity)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    appCompatActivity = (AppCompatActivity) context;
                    break;
                }
            }
            if (appCompatActivity != null) {
                this.S = ((n0) appCompatActivity.getDelegate()).S;
            }
        }
        if (this.S == -100) {
            String name = this.f285j.getClass().getName();
            androidx.collection.z0 z0Var = p1;
            Integer num = (Integer) z0Var.get(name);
            if (num != null) {
                this.S = num.intValue();
                z0Var.remove(this.f285j.getClass().getName());
            }
        }
        if (window != null) {
            p(window);
        }
        androidx.appcompat.widget.w.d();
    }

    public static androidx.core.os.i q(Context context) {
        androidx.core.os.i iVar;
        if (Build.VERSION.SDK_INT >= 33 || (iVar = t.f310c) == null) {
            return null;
        }
        androidx.core.os.i iVarB = b0.b(context.getApplicationContext().getResources().getConfiguration());
        androidx.core.os.i iVarT = in.swiggy.android.commons.utils.c.t(iVar, iVarB);
        return iVarT.f9805a.f9806a.isEmpty() ? iVarB : iVarT;
    }

    public static Configuration u(Context context, int i2, androidx.core.os.i iVar, Configuration configuration, boolean z) {
        int i3;
        if (i2 == 1) {
            i3 = 16;
        } else if (i2 != 2) {
            i3 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i3 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (iVar != null) {
            b0.d(configuration2, iVar);
        }
        return configuration2;
    }

    public final void A() {
        x();
        if (this.F && this.o == null) {
            Object obj = this.f285j;
            if (obj instanceof Activity) {
                this.o = new z0((Activity) obj, this.G);
            } else if (obj instanceof Dialog) {
                this.o = new z0((Dialog) obj);
            }
            a aVar = this.o;
            if (aVar != null) {
                aVar.l(this.p0);
            }
        }
    }

    public final void B(int i2) {
        this.Z = (1 << i2) | this.Z;
        if (this.Y) {
            return;
        }
        View decorView = this.f287l.getDecorView();
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        decorView.postOnAnimation(this.c0);
        this.Y = true;
    }

    public final int C(Context context, int i2) {
        if (i2 != -100) {
            if (i2 != -1) {
                if (i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        if (i2 != 3) {
                            defpackage.e.f("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        if (this.X == null) {
                            this.X = new h0(this, context);
                        }
                        return this.X.h();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    if (this.W == null) {
                        this.W = new h0(this, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a.J(context));
                    }
                    return this.W.h();
                }
            }
            return i2;
        }
        return -1;
    }

    public final boolean D() {
        boolean z = this.N;
        this.N = false;
        m0 m0VarZ = z(0);
        if (!m0VarZ.f283m) {
            androidx.appcompat.view.b bVar = this.u;
            if (bVar != null) {
                bVar.a();
                return true;
            }
            A();
            a aVar = this.o;
            if (aVar == null || !aVar.b()) {
                return false;
            }
        } else if (!z) {
            t(m0VarZ, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public final void E(m0 m0Var, KeyEvent keyEvent) {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        boolean z = m0Var.f283m;
        int i3 = m0Var.f272a;
        if (z || this.Q) {
            return;
        }
        Context context = this.f286k;
        if (i3 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f287l.getCallback();
        if (callback != null && !callback.onMenuOpened(i3, m0Var.f278h)) {
            t(m0Var, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && G(m0Var, keyEvent)) {
            k0 k0Var = m0Var.f275e;
            if (k0Var != null && !m0Var.n) {
                View view = m0Var.f277g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i2 = -1;
                }
                m0Var.f282l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
                layoutParams2.gravity = m0Var.f273c;
                layoutParams2.windowAnimations = m0Var.f274d;
                windowManager.addView(m0Var.f275e, layoutParams2);
                m0Var.f283m = true;
                if (i3 == 0) {
                    I();
                }
            }
            if (k0Var == null) {
                A();
                a aVar = this.o;
                Context contextE = aVar != null ? aVar.e() : null;
                if (contextE != null) {
                    context = contextE;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(context.getTheme());
                themeNewTheme.resolveAttribute(androidx.appcompat.a.actionBarPopupTheme, typedValue, true);
                int i4 = typedValue.resourceId;
                if (i4 != 0) {
                    themeNewTheme.applyStyle(i4, true);
                }
                themeNewTheme.resolveAttribute(androidx.appcompat.a.panelMenuListTheme, typedValue, true);
                int i5 = typedValue.resourceId;
                if (i5 != 0) {
                    themeNewTheme.applyStyle(i5, true);
                } else {
                    themeNewTheme.applyStyle(androidx.appcompat.i.Theme_AppCompat_CompactMenu, true);
                }
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                m0Var.f280j = dVar;
                TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(androidx.appcompat.j.AppCompatTheme);
                m0Var.b = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.j.AppCompatTheme_panelBackground, 0);
                m0Var.f274d = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.j.AppCompatTheme_android_windowAnimationStyle, 0);
                typedArrayObtainStyledAttributes.recycle();
                m0Var.f275e = new k0(this, m0Var.f280j);
                m0Var.f273c = 81;
            } else if (m0Var.n && k0Var.getChildCount() > 0) {
                m0Var.f275e.removeAllViews();
            }
            View view2 = m0Var.f277g;
            if (view2 == null) {
                if (m0Var.f278h != null) {
                    if (this.t == null) {
                        this.t = new f.b(this);
                    }
                    f.b bVar = this.t;
                    if (m0Var.f279i == null) {
                        androidx.appcompat.view.menu.j jVar = new androidx.appcompat.view.menu.j(m0Var.f280j, androidx.appcompat.g.abc_list_menu_item_layout);
                        m0Var.f279i = jVar;
                        jVar.c(bVar);
                        m0Var.f278h.b(m0Var.f279i);
                    }
                    View view3 = (View) m0Var.f279i.j(m0Var.f275e);
                    m0Var.f276f = view3;
                    if (view3 != null) {
                    }
                }
                m0Var.n = true;
                return;
            }
            m0Var.f276f = view2;
            if (m0Var.f276f != null && (m0Var.f277g != null || m0Var.f279i.a().getCount() > 0)) {
                ViewGroup.LayoutParams layoutParams3 = m0Var.f276f.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                }
                m0Var.f275e.setBackgroundResource(m0Var.b);
                ViewParent parent = m0Var.f276f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(m0Var.f276f);
                }
                m0Var.f275e.addView(m0Var.f276f, layoutParams3);
                if (!m0Var.f276f.hasFocus()) {
                    m0Var.f276f.requestFocus();
                }
            }
            m0Var.n = true;
            return;
            i2 = -2;
            m0Var.f282l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = m0Var.f273c;
            layoutParams4.windowAnimations = m0Var.f274d;
            windowManager.addView(m0Var.f275e, layoutParams4);
            m0Var.f283m = true;
            if (i3 == 0) {
                I();
            }
        }
    }

    public final boolean F(m0 m0Var, int i2, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.n nVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((m0Var.f281k || G(m0Var, keyEvent)) && (nVar = m0Var.f278h) != null) {
            return nVar.performShortcut(i2, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:82:0x010e  */
    public final boolean G(m0 m0Var, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.n nVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        Resources.Theme themeNewTheme;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.Q) {
            boolean z = m0Var.f281k;
            int i2 = m0Var.f272a;
            int i3 = 1;
            if (z) {
                return true;
            }
            m0 m0Var2 = this.M;
            if (m0Var2 != null && m0Var2 != m0Var) {
                t(m0Var2, false);
            }
            Window.Callback callback = this.f287l.getCallback();
            if (callback != null) {
                m0Var.f277g = callback.onCreatePanelView(i2);
            }
            boolean z2 = i2 == 0 || i2 == 108;
            if (z2 && (actionBarOverlayLayout4 = this.r) != null) {
                actionBarOverlayLayout4.r();
            }
            if (m0Var.f277g == null && (!z2 || !(this.o instanceof u0))) {
                androidx.appcompat.view.menu.n nVar2 = m0Var.f278h;
                if (nVar2 == null || m0Var.o) {
                    if (nVar2 == null) {
                        Context context = this.f286k;
                        if ((i2 == 0 || i2 == 108) && this.r != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(androidx.appcompat.a.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(androidx.appcompat.a.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(androidx.appcompat.a.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                                dVar.getTheme().setTo(themeNewTheme);
                                context = dVar;
                            }
                        }
                        androidx.appcompat.view.menu.n nVar3 = new androidx.appcompat.view.menu.n(context);
                        nVar3.v(this);
                        androidx.appcompat.view.menu.n nVar4 = m0Var.f278h;
                        if (nVar3 != nVar4) {
                            if (nVar4 != null) {
                                nVar4.s(m0Var.f279i);
                            }
                            m0Var.f278h = nVar3;
                            androidx.appcompat.view.menu.j jVar = m0Var.f279i;
                            if (jVar != null) {
                                nVar3.b(jVar);
                            }
                        }
                        if (m0Var.f278h != null) {
                            if (z2 && (actionBarOverlayLayout2 = this.r) != null) {
                                if (this.s == null) {
                                    this.s = new com.google.android.gms.auth.api.signin.internal.h(this, i3);
                                }
                                actionBarOverlayLayout2.q(m0Var.f278h, this.s);
                            }
                            m0Var.f278h.z();
                            if (callback.onCreatePanelMenu(i2, m0Var.f278h)) {
                                m0Var.o = false;
                            } else {
                                nVar = m0Var.f278h;
                                if (nVar != null) {
                                    if (nVar != null) {
                                        nVar.s(m0Var.f279i);
                                    }
                                    m0Var.f278h = null;
                                }
                                if (z2 && (actionBarOverlayLayout = this.r) != null) {
                                    actionBarOverlayLayout.q(null, this.s);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            if (this.s == null) {
                                this.s = new com.google.android.gms.auth.api.signin.internal.h(this, i3);
                            }
                            actionBarOverlayLayout2.q(m0Var.f278h, this.s);
                        }
                        m0Var.f278h.z();
                        if (callback.onCreatePanelMenu(i2, m0Var.f278h)) {
                            nVar = m0Var.f278h;
                            if (nVar != null) {
                                if (nVar != null) {
                                    nVar.s(m0Var.f279i);
                                }
                                m0Var.f278h = null;
                            }
                            if (z2) {
                                actionBarOverlayLayout.q(null, this.s);
                            }
                        } else {
                            m0Var.o = false;
                        }
                    }
                }
                m0Var.f278h.z();
                Bundle bundle = m0Var.p;
                if (bundle != null) {
                    m0Var.f278h.t(bundle);
                    m0Var.p = null;
                }
                if (!callback.onPreparePanel(0, m0Var.f277g, m0Var.f278h)) {
                    if (z2 && (actionBarOverlayLayout3 = this.r) != null) {
                        actionBarOverlayLayout3.q(null, this.s);
                    }
                    m0Var.f278h.y();
                    return false;
                }
                m0Var.f278h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                m0Var.f278h.y();
            }
            m0Var.f281k = true;
            m0Var.f282l = false;
            this.M = m0Var;
            return true;
        }
        return false;
    }

    public final void H() {
        if (this.z) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void I() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.e1 != null && (z(0).f283m || this.u != null)) {
                z = true;
            }
            if (z && this.g1 == null) {
                this.g1 = f0.b(this.e1, this);
            } else {
                if (z || (onBackInvokedCallback = this.g1) == null) {
                    return;
                }
                f0.c(this.e1, onBackInvokedCallback);
                this.g1 = null;
            }
        }
    }

    @Override // androidx.appcompat.app.t
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f286k);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof n0) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // androidx.appcompat.app.t
    public final void b() {
        if (this.o != null) {
            A();
            if (this.o.f()) {
                return;
            }
            B(0);
        }
    }

    @Override // androidx.appcompat.app.t
    public final void d() {
        String strZ;
        this.O = true;
        o(false, true);
        y();
        Object obj = this.f285j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strZ = com.facebook.appevents.internal.e.z(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new IllegalArgumentException(e2);
                }
            } catch (IllegalArgumentException unused) {
                strZ = null;
            }
            if (strZ != null) {
                a aVar = this.o;
                if (aVar == null) {
                    this.p0 = true;
                } else {
                    aVar.l(true);
                }
            }
            synchronized (t.f315h) {
                t.f(this);
                t.f314g.add(new WeakReference(this));
            }
        }
        this.R = new Configuration(this.f286k.getResources().getConfiguration());
        this.P = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // androidx.appcompat.app.t
    public final void e() {
        if (this.f285j instanceof Activity) {
            synchronized (t.f315h) {
                t.f(this);
            }
        }
        if (this.Y) {
            this.f287l.getDecorView().removeCallbacks(this.c0);
        }
        this.Q = true;
        if (this.S != -100) {
            Object obj = this.f285j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                p1.put(this.f285j.getClass().getName(), Integer.valueOf(this.S));
            } else {
                p1.remove(this.f285j.getClass().getName());
            }
        } else {
            p1.remove(this.f285j.getClass().getName());
        }
        a aVar = this.o;
        if (aVar != null) {
            aVar.h();
        }
        h0 h0Var = this.W;
        if (h0Var != null) {
            h0Var.c();
        }
        h0 h0Var2 = this.X;
        if (h0Var2 != null) {
            h0Var2.c();
        }
    }

    @Override // androidx.appcompat.app.t
    public final boolean g(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i2 = 108;
        } else if (i2 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i2 = 109;
        }
        if (this.J && i2 == 108) {
            return false;
        }
        if (this.F && i2 == 1) {
            this.F = false;
        }
        if (i2 == 1) {
            H();
            this.J = true;
            return true;
        }
        if (i2 == 2) {
            H();
            this.D = true;
            return true;
        }
        if (i2 == 5) {
            H();
            this.E = true;
            return true;
        }
        if (i2 == 10) {
            H();
            this.H = true;
            return true;
        }
        if (i2 == 108) {
            H();
            this.F = true;
            return true;
        }
        if (i2 != 109) {
            return this.f287l.requestFeature(i2);
        }
        H();
        this.G = true;
        return true;
    }

    @Override // androidx.appcompat.app.t
    public final void h(int i2) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f286k).inflate(i2, viewGroup);
        this.f288m.b(this.f287l.getCallback());
    }

    @Override // androidx.appcompat.app.t
    public final void i(View view) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f288m.b(this.f287l.getCallback());
    }

    @Override // androidx.appcompat.app.t
    public final void j(View view, ViewGroup.LayoutParams layoutParams) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f288m.b(this.f287l.getCallback());
    }

    @Override // androidx.appcompat.app.t
    public final void k(CharSequence charSequence) {
        this.q = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.r;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        a aVar = this.o;
        if (aVar != null) {
            aVar.p(charSequence);
            return;
        }
        TextView textView = this.B;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // androidx.appcompat.view.menu.l
    public final boolean l(androidx.appcompat.view.menu.n nVar, MenuItem menuItem) {
        m0 m0Var;
        Window.Callback callback = this.f287l.getCallback();
        if (callback != null && !this.Q) {
            androidx.appcompat.view.menu.n nVarL = nVar.l();
            m0[] m0VarArr = this.L;
            int length = m0VarArr != null ? m0VarArr.length : 0;
            for (int i2 = 0; i2 < length; i2++) {
                m0Var = m0VarArr[i2];
                if (m0Var != null && m0Var.f278h == nVarL) {
                    if (m0Var != null) {
                        return callback.onMenuItemSelected(m0Var.f272a, menuItem);
                    }
                }
            }
            m0Var = null;
            if (m0Var != null) {
                return callback.onMenuItemSelected(m0Var.f272a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.t
    public final androidx.appcompat.view.b m(androidx.appcompat.view.a aVar) {
        androidx.appcompat.view.b bVarOnWindowStartingSupportActionMode;
        ViewGroup viewGroup;
        if (aVar == null) {
            com.google.gson.internal.c.t("ActionMode callback can not be null.");
            return null;
        }
        androidx.appcompat.view.b bVar = this.u;
        if (bVar != null) {
            bVar.a();
        }
        Object[] objArr = 0;
        int i2 = 1;
        com.airbnb.lottie.network.f fVar = new com.airbnb.lottie.network.f(this, aVar, false, i2);
        A();
        a aVar2 = this.o;
        m mVar = this.n;
        if (aVar2 != null) {
            androidx.appcompat.view.b bVarQ = aVar2.q(fVar);
            this.u = bVarQ;
            if (bVarQ != null) {
                mVar.onSupportActionModeStarted(bVarQ);
            }
        }
        if (this.u == null) {
            f1 f1Var = this.y;
            if (f1Var != null) {
                f1Var.b();
            }
            androidx.appcompat.view.b bVar2 = this.u;
            if (bVar2 != null) {
                bVar2.a();
            }
            if (this.Q) {
                bVarOnWindowStartingSupportActionMode = null;
            } else {
                try {
                    bVarOnWindowStartingSupportActionMode = mVar.onWindowStartingSupportActionMode(fVar);
                } catch (AbstractMethodError unused) {
                    bVarOnWindowStartingSupportActionMode = null;
                }
            }
            if (bVarOnWindowStartingSupportActionMode != null) {
                this.u = bVarOnWindowStartingSupportActionMode;
            } else {
                if (this.v == null) {
                    boolean z = this.I;
                    Context context = this.f286k;
                    if (z) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(androidx.appcompat.a.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                            dVar.getTheme().setTo(themeNewTheme);
                            context = dVar;
                        }
                        this.v = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, androidx.appcompat.a.actionModePopupWindowStyle);
                        this.w = popupWindow;
                        in.swiggy.android.menupage.fragment.g.B(popupWindow);
                        this.w.setContentView(this.v);
                        this.w.setWidth(-1);
                        context.getTheme().resolveAttribute(androidx.appcompat.a.actionBarSize, typedValue, true);
                        this.v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.w.setHeight(-2);
                        this.x = new y(this, objArr == true ? 1 : 0);
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.A.findViewById(androidx.appcompat.f.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            A();
                            a aVar3 = this.o;
                            Context contextE = aVar3 != null ? aVar3.e() : null;
                            if (contextE != null) {
                                context = contextE;
                            }
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                            this.v = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (this.v != null) {
                    f1 f1Var2 = this.y;
                    if (f1Var2 != null) {
                        f1Var2.b();
                    }
                    this.v.e();
                    androidx.appcompat.view.e eVar = new androidx.appcompat.view.e(this.v.getContext(), this.v, fVar);
                    if (fVar.i(eVar, eVar.c())) {
                        eVar.g();
                        this.v.c(eVar);
                        this.u = eVar;
                        Object[] objArr2 = this.z && (viewGroup = this.A) != null && viewGroup.isLaidOut();
                        ActionBarContextView actionBarContextView = this.v;
                        if (objArr2 == true) {
                            actionBarContextView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            f1 f1VarC = androidx.core.view.x0.c(this.v);
                            f1VarC.a(1.0f);
                            this.y = f1VarC;
                            f1VarC.e(new x(this, i2));
                        } else {
                            actionBarContextView.setAlpha(1.0f);
                            this.v.setVisibility(0);
                            if (this.v.getParent() instanceof View) {
                                View view = (View) this.v.getParent();
                                WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                                androidx.core.view.m0.c(view);
                            }
                        }
                        if (this.w != null) {
                            this.f287l.getDecorView().post(this.x);
                        }
                    } else {
                        this.u = null;
                    }
                }
            }
            androidx.appcompat.view.b bVar3 = this.u;
            if (bVar3 != null) {
                mVar.onSupportActionModeStarted(bVar3);
            }
            I();
            this.u = this.u;
        }
        I();
        return this.u;
    }

    @Override // androidx.appcompat.view.menu.l
    public final void n(androidx.appcompat.view.menu.n nVar) {
        ActionBarOverlayLayout actionBarOverlayLayout = this.r;
        if (actionBarOverlayLayout == null || !actionBarOverlayLayout.b() || (ViewConfiguration.get(this.f286k).hasPermanentMenuKey() && !this.r.n())) {
            m0 m0VarZ = z(0);
            m0VarZ.n = true;
            t(m0VarZ, false);
            E(m0VarZ, null);
            return;
        }
        Window.Callback callback = this.f287l.getCallback();
        if (this.r.o()) {
            this.r.i();
            if (this.Q) {
                return;
            }
            callback.onPanelClosed(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, z(0).f278h);
            return;
        }
        if (callback == null || this.Q) {
            return;
        }
        if (this.Y && (1 & this.Z) != 0) {
            View decorView = this.f287l.getDecorView();
            u uVar = this.c0;
            decorView.removeCallbacks(uVar);
            uVar.run();
        }
        m0 m0VarZ2 = z(0);
        androidx.appcompat.view.menu.n nVar2 = m0VarZ2.f278h;
        if (nVar2 == null || m0VarZ2.o || !callback.onPreparePanel(0, m0VarZ2.f277g, nVar2)) {
            return;
        }
        callback.onMenuOpened(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, m0VarZ2.f278h);
        this.r.s();
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00e3  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean o(boolean z, boolean z2) {
        int i2;
        boolean z3;
        if (this.Q) {
            return false;
        }
        int i3 = this.S;
        if (i3 == -100) {
            i3 = t.b;
        }
        Context context = this.f286k;
        int iC = C(context, i3);
        int i4 = Build.VERSION.SDK_INT;
        androidx.core.os.i iVarQ = i4 < 33 ? q(context) : null;
        if (!z2 && iVarQ != null) {
            iVarQ = b0.b(context.getResources().getConfiguration());
        }
        Configuration configurationU = u(context, iC, iVarQ, null, false);
        boolean z4 = this.V;
        boolean z5 = true;
        Object obj = this.f285j;
        if (z4 || !(obj instanceof Activity)) {
            this.V = true;
            i2 = this.U;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i2 = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), i4 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.U = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                    this.U = 0;
                }
                this.V = true;
                i2 = this.U;
            }
        }
        Configuration configuration = this.R;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i5 = configuration.uiMode & 48;
        int i6 = configurationU.uiMode & 48;
        androidx.core.os.i iVarB = b0.b(configuration);
        androidx.core.os.i iVarB2 = iVarQ == null ? null : b0.b(configurationU);
        int i7 = i5 != i6 ? 512 : 0;
        if (iVarB2 != null && !iVarB.equals(iVarB2)) {
            i7 |= 8196;
        }
        if (((~i2) & i7) != 0 && z && this.O && ((y1 || this.P) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z3 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i7 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationU.getLayoutDirection());
                }
                androidx.core.app.d.u(activity);
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i7 == 0) {
            z5 = z3;
        } else {
            boolean z6 = (i2 & i7) == i7;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i6;
            if (iVarB2 != null) {
                b0.d(configuration2, iVarB2);
            }
            resources.updateConfiguration(configuration2, null);
            if (Build.VERSION.SDK_INT < 26) {
                com.bumptech.glide.f.r(resources);
            }
            int i8 = this.T;
            if (i8 != 0) {
                context.setTheme(i8);
                context.getTheme().applyStyle(this.T, true);
            }
            if (z6 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof LifecycleOwner) {
                    if (((LifecycleOwner) activity2).getLifecycle().getState().isAtLeast(Lifecycle.State.CREATED)) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.P && !this.Q) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (z5 && (obj instanceof AppCompatActivity)) {
            if ((i7 & 512) != 0) {
                ((AppCompatActivity) obj).onNightModeChanged(iC);
            }
            if ((i7 & 4) != 0) {
                ((AppCompatActivity) obj).onLocalesChanged(iVarQ);
            }
        }
        if (iVarB2 != null) {
            b0.c(b0.b(context.getResources().getConfiguration()));
        }
        h0 h0Var = this.W;
        if (i3 == 0) {
            if (h0Var == null) {
                this.W = new h0(this, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a.J(context));
            }
            this.W.g();
        } else if (h0Var != null) {
            h0Var.c();
        }
        h0 h0Var2 = this.X;
        if (i3 == 3) {
            if (h0Var2 == null) {
                this.X = new h0(this, context);
            }
            this.X.g();
        } else if (h0Var2 != null) {
            h0Var2.c();
        }
        return z5;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View d0Var;
        View view2 = null;
        if (this.c1 == null) {
            int[] iArr = androidx.appcompat.j.AppCompatTheme;
            Context context2 = this.f286k;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(androidx.appcompat.j.AppCompatTheme_viewInflaterClass);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.c1 = new r0();
            } else {
                try {
                    this.c1 = (r0) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.c1 = new r0();
                }
            }
        }
        r0 r0Var = this.c1;
        int i2 = i3.f716a;
        r0Var.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.appcompat.j.View, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(androidx.appcompat.j.View_theme, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context dVar = (resourceId == 0 || ((context instanceof androidx.appcompat.view.d) && ((androidx.appcompat.view.d) context).f357a == resourceId)) ? context : new androidx.appcompat.view.d(context, resourceId);
        str.getClass();
        switch (str) {
            case "RatingBar":
                d0Var = new androidx.appcompat.widget.d0(dVar, attributeSet);
                break;
            case "CheckedTextView":
                d0Var = new androidx.appcompat.widget.t(dVar, attributeSet);
                break;
            case "MultiAutoCompleteTextView":
                d0Var = new androidx.appcompat.widget.a0(dVar, attributeSet);
                break;
            case "TextView":
                d0Var = r0Var.e(dVar, attributeSet);
                break;
            case "ImageButton":
                d0Var = new AppCompatImageButton(dVar, attributeSet);
                break;
            case "SeekBar":
                d0Var = new androidx.appcompat.widget.f0(dVar, attributeSet);
                break;
            case "Spinner":
                d0Var = new androidx.appcompat.widget.p0(dVar, attributeSet);
                break;
            case "RadioButton":
                d0Var = r0Var.d(dVar, attributeSet);
                break;
            case "ToggleButton":
                d0Var = new g1(dVar, attributeSet);
                break;
            case "ImageView":
                d0Var = new AppCompatImageView(dVar, attributeSet);
                break;
            case "AutoCompleteTextView":
                d0Var = r0Var.a(dVar, attributeSet);
                break;
            case "CheckBox":
                d0Var = r0Var.c(dVar, attributeSet);
                break;
            case "EditText":
                d0Var = new AppCompatEditText(dVar, attributeSet);
                break;
            case "Button":
                d0Var = r0Var.b(dVar, attributeSet);
                break;
            default:
                d0Var = null;
                break;
        }
        if (d0Var == null && context != dVar) {
            Object[] objArr = r0Var.f307a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = dVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i3 = 0;
                    while (true) {
                        String[] strArr = r0.f305g;
                        if (i3 < 3) {
                            View viewF = r0Var.f(dVar, str, strArr[i3]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i3++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = r0Var.f(dVar, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            d0Var = view2;
        }
        if (d0Var != null) {
            Context context3 = d0Var.getContext();
            if ((context3 instanceof ContextWrapper) && d0Var.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, r0.f301c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    d0Var.setOnClickListener(new q0(d0Var, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = dVar.obtainStyledAttributes(attributeSet, r0.f302d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                    new androidx.core.view.k0(androidx.core.e.tag_accessibility_heading, Boolean.class, 0, 28, 3).a(d0Var, Boolean.valueOf(z));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = dVar.obtainStyledAttributes(attributeSet, r0.f303e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    androidx.core.view.x0.p(d0Var, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = dVar.obtainStyledAttributes(attributeSet, r0.f304f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z2 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = androidx.core.view.x0.f10008a;
                    new androidx.core.view.k0(androidx.core.e.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).a(d0Var, Boolean.valueOf(z2));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return d0Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    public final void p(Window window) {
        Drawable drawableE;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f287l != null) {
            defpackage.e.f("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof g0) {
            defpackage.e.f("AppCompat has already installed itself into the Window");
            return;
        }
        g0 g0Var = new g0(this, callback);
        this.f288m = g0Var;
        window.setCallback(g0Var);
        Context context = this.f286k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, x1);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableE = null;
        } else {
            androidx.appcompat.widget.w wVarA = androidx.appcompat.widget.w.a();
            synchronized (wVarA) {
                drawableE = wVarA.f840a.e(context, resourceId, true);
            }
        }
        if (drawableE != null) {
            window.setBackgroundDrawable(drawableE);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f287l = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.e1) != null) {
            return;
        }
        Object obj = this.f285j;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.g1) != null) {
            f0.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.g1 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.e1 = f0.a(activity);
            } else {
                this.e1 = null;
            }
        } else {
            this.e1 = null;
        }
        I();
    }

    public final void r(int i2, m0 m0Var, androidx.appcompat.view.menu.n nVar) {
        if (nVar == null) {
            if (m0Var == null && i2 >= 0) {
                m0[] m0VarArr = this.L;
                if (i2 < m0VarArr.length) {
                    m0Var = m0VarArr[i2];
                }
            }
            if (m0Var != null) {
                nVar = m0Var.f278h;
            }
        }
        if ((m0Var == null || m0Var.f283m) && !this.Q) {
            g0 g0Var = this.f288m;
            Window.Callback callback = this.f287l.getCallback();
            g0Var.getClass();
            try {
                g0Var.f248d = true;
                callback.onPanelClosed(i2, nVar);
            } finally {
                g0Var.f248d = false;
            }
        }
    }

    public final void s(androidx.appcompat.view.menu.n nVar) {
        if (this.K) {
            return;
        }
        this.K = true;
        this.r.g();
        Window.Callback callback = this.f287l.getCallback();
        if (callback != null && !this.Q) {
            callback.onPanelClosed(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, nVar);
        }
        this.K = false;
    }

    public final void t(m0 m0Var, boolean z) {
        k0 k0Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        if (z && m0Var.f272a == 0 && (actionBarOverlayLayout = this.r) != null && actionBarOverlayLayout.o()) {
            s(m0Var.f278h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f286k.getSystemService("window");
        if (windowManager != null && m0Var.f283m && (k0Var = m0Var.f275e) != null) {
            windowManager.removeView(k0Var);
            if (z) {
                r(m0Var.f272a, m0Var, null);
            }
        }
        m0Var.f281k = false;
        m0Var.f282l = false;
        m0Var.f283m = false;
        m0Var.f276f = null;
        m0Var.n = true;
        if (this.M == m0Var) {
            this.M = null;
        }
        if (m0Var.f272a == 0) {
            I();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fe A[RETURN] */
    public final boolean v(KeyEvent keyEvent) {
        View decorView;
        int keyCode;
        m0 m0VarZ;
        ActionBarOverlayLayout actionBarOverlayLayout;
        Context context;
        boolean z;
        boolean zI;
        boolean zG;
        AudioManager audioManager;
        m0 m0VarZ2;
        Object obj = this.f285j;
        if ((!(obj instanceof androidx.core.view.l) && !(obj instanceof p0)) || (decorView = this.f287l.getDecorView()) == null || !c1.a(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                g0 g0Var = this.f288m;
                Window.Callback callback = this.f287l.getCallback();
                g0Var.getClass();
                try {
                    g0Var.f247c = true;
                    boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                    g0Var.f247c = false;
                    if (!zDispatchKeyEvent) {
                        keyCode = keyEvent.getKeyCode();
                        if (keyEvent.getAction() == 0) {
                            if (keyCode != 4) {
                                this.N = (keyEvent.getFlags() & 128) != 0;
                                return false;
                            }
                            if (keyCode == 82) {
                                if (keyEvent.getRepeatCount() == 0) {
                                    m0VarZ2 = z(0);
                                    if (!m0VarZ2.f283m) {
                                        G(m0VarZ2, keyEvent);
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (keyCode != 4) {
                            if (keyCode == 82) {
                                if (this.u == null) {
                                    m0VarZ = z(0);
                                    actionBarOverlayLayout = this.r;
                                    context = this.f286k;
                                    if (actionBarOverlayLayout != null || !actionBarOverlayLayout.b() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                        z = m0VarZ.f283m;
                                        if (!z || m0VarZ.f282l) {
                                            t(m0VarZ, true);
                                            zI = z;
                                        } else if (m0VarZ.f281k) {
                                            if (m0VarZ.o) {
                                                m0VarZ.f281k = false;
                                                zG = G(m0VarZ, keyEvent);
                                            } else {
                                                zG = true;
                                            }
                                            if (zG) {
                                                E(m0VarZ, keyEvent);
                                                zI = true;
                                            } else {
                                                zI = false;
                                            }
                                        } else {
                                            zI = false;
                                        }
                                    } else if (this.r.o()) {
                                        zI = this.r.i();
                                    } else if (this.Q || !G(m0VarZ, keyEvent)) {
                                        zI = false;
                                    } else {
                                        zI = this.r.s();
                                    }
                                    if (zI) {
                                        audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                        if (audioManager != null) {
                                            audioManager.playSoundEffect(0);
                                            return true;
                                        }
                                        Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (D()) {
                            return false;
                        }
                    }
                } catch (Throwable th) {
                    g0Var.f247c = false;
                    throw th;
                }
            } else {
                keyCode = keyEvent.getKeyCode();
                if (keyEvent.getAction() == 0) {
                    if (keyCode != 4) {
                        this.N = (keyEvent.getFlags() & 128) != 0;
                        return false;
                    }
                    if (keyCode == 82) {
                        if (keyEvent.getRepeatCount() == 0) {
                            m0VarZ2 = z(0);
                            if (!m0VarZ2.f283m) {
                                G(m0VarZ2, keyEvent);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (keyCode != 4) {
                    if (keyCode == 82) {
                        if (this.u == null) {
                            m0VarZ = z(0);
                            actionBarOverlayLayout = this.r;
                            context = this.f286k;
                            if (actionBarOverlayLayout != null) {
                                z = m0VarZ.f283m;
                                if (z) {
                                    t(m0VarZ, true);
                                    zI = z;
                                } else {
                                    t(m0VarZ, true);
                                    zI = z;
                                }
                            } else {
                                z = m0VarZ.f283m;
                                if (z) {
                                    t(m0VarZ, true);
                                    zI = z;
                                } else {
                                    t(m0VarZ, true);
                                    zI = z;
                                }
                            }
                            if (zI) {
                                audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                if (audioManager != null) {
                                    audioManager.playSoundEffect(0);
                                    return true;
                                }
                                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (D()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void w(int i2) {
        m0 m0VarZ = z(i2);
        if (m0VarZ.f278h != null) {
            Bundle bundle = new Bundle();
            m0VarZ.f278h.u(bundle);
            if (bundle.size() > 0) {
                m0VarZ.p = bundle;
            }
            m0VarZ.f278h.z();
            m0VarZ.f278h.clear();
        }
        m0VarZ.o = true;
        m0VarZ.n = true;
        if ((i2 == 108 || i2 == 0) && this.r != null) {
            m0 m0VarZ2 = z(0);
            m0VarZ2.f281k = false;
            G(m0VarZ2, null);
        }
    }

    public final void x() {
        ViewGroup viewGroup;
        if (this.z) {
            return;
        }
        int[] iArr = androidx.appcompat.j.AppCompatTheme;
        Context context = this.f286k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.j.AppCompatTheme_windowActionBar)) {
            typedArrayObtainStyledAttributes.recycle();
            defpackage.e.f("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        int i2 = 0;
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.AppCompatTheme_windowNoTitle, false)) {
            g(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.AppCompatTheme_windowActionBar, false)) {
            g(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.AppCompatTheme_windowActionBarOverlay, false)) {
            g(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.AppCompatTheme_windowActionModeOverlay, false)) {
            g(10);
        }
        this.I = typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        y();
        this.f287l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.J) {
            viewGroup = this.H ? (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.g.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.g.abc_screen_simple, (ViewGroup) null);
        } else if (this.I) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.g.abc_dialog_title_material, (ViewGroup) null);
            this.G = false;
            this.F = false;
        } else if (this.F) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(androidx.appcompat.a.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(context, typedValue.resourceId) : context).inflate(androidx.appcompat.g.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(androidx.appcompat.f.decor_content_parent);
            this.r = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f287l.getCallback());
            if (this.G) {
                this.r.m(109);
            }
            if (this.D) {
                this.r.m(2);
            }
            if (this.E) {
                this.r.m(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb.append(this.F);
            sb.append(", windowActionBarOverlay: ");
            sb.append(this.G);
            sb.append(", android:windowIsFloating: ");
            sb.append(this.I);
            sb.append(", windowActionModeOverlay: ");
            sb.append(this.H);
            sb.append(", windowNoTitle: ");
            com.google.gson.internal.c.t(defpackage.w.q(sb, this.J, " }"));
            return;
        }
        v vVar = new v(this, i2);
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        androidx.core.view.o0.m(viewGroup, vVar);
        if (this.r == null) {
            this.B = (TextView) viewGroup.findViewById(androidx.appcompat.f.title);
        }
        boolean z = l3.f739a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e3) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e3);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(androidx.appcompat.f.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f287l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f287l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new w(this));
        this.A = viewGroup;
        Object obj = this.f285j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.q;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.r;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                a aVar = this.o;
                if (aVar != null) {
                    aVar.p(title);
                } else {
                    TextView textView = this.B;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.A.findViewById(R.id.content);
        View decorView = this.f287l.getDecorView();
        contentFrameLayout2.f584g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(androidx.appcompat.j.AppCompatTheme);
        typedArrayObtainStyledAttributes2.getValue(androidx.appcompat.j.AppCompatTheme_windowMinWidthMajor, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(androidx.appcompat.j.AppCompatTheme_windowMinWidthMinor, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(androidx.appcompat.j.AppCompatTheme_windowFixedWidthMajor)) {
            typedArrayObtainStyledAttributes2.getValue(androidx.appcompat.j.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(androidx.appcompat.j.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes2.getValue(androidx.appcompat.j.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(androidx.appcompat.j.AppCompatTheme_windowFixedHeightMajor)) {
            typedArrayObtainStyledAttributes2.getValue(androidx.appcompat.j.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(androidx.appcompat.j.AppCompatTheme_windowFixedHeightMinor)) {
            typedArrayObtainStyledAttributes2.getValue(androidx.appcompat.j.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.z = true;
        m0 m0VarZ = z(0);
        if (this.Q || m0VarZ.f278h != null) {
            return;
        }
        B(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
    }

    public final void y() {
        if (this.f287l == null) {
            Object obj = this.f285j;
            if (obj instanceof Activity) {
                p(((Activity) obj).getWindow());
            }
        }
        if (this.f287l != null) {
            return;
        }
        defpackage.e.f("We have not been given a Window");
    }

    public final m0 z(int i2) {
        m0[] m0VarArr = this.L;
        if (m0VarArr == null || m0VarArr.length <= i2) {
            m0[] m0VarArr2 = new m0[i2 + 1];
            if (m0VarArr != null) {
                System.arraycopy(m0VarArr, 0, m0VarArr2, 0, m0VarArr.length);
            }
            this.L = m0VarArr2;
            m0VarArr = m0VarArr2;
        }
        m0 m0Var = m0VarArr[i2];
        if (m0Var != null) {
            return m0Var;
        }
        m0 m0Var2 = new m0();
        m0Var2.f272a = i2;
        m0Var2.n = false;
        m0VarArr[i2] = m0Var2;
        return m0Var2;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
