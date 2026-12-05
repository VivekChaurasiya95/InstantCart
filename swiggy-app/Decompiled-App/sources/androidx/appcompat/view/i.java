package androidx.appcompat.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.p;
import androidx.appcompat.view.menu.q;
import androidx.appcompat.view.menu.u;
import androidx.core.view.r;
import defpackage.w;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes3.dex */
public final class i {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ j E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f375a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f386m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public q z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f376c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f377d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f378e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f379f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f380g = true;

    public i(j jVar, Menu menu) {
        this.E = jVar;
        this.f375a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.f390c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e2) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        j jVar = this.E;
        Context context = jVar.f390c;
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.f385l).setIcon(this.f386m);
        int i2 = this.v;
        if (i2 >= 0) {
            menuItem.setShowAsAction(i2);
        }
        if (this.y != null) {
            if (context.isRestricted()) {
                defpackage.e.f("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            if (jVar.f391d == null) {
                jVar.f391d = j.a(context);
            }
            Object obj = jVar.f391d;
            String str = this.y;
            h hVar = new h();
            hVar.f374a = obj;
            Class<?> cls = obj.getClass();
            try {
                hVar.b = cls.getMethod(str, h.f373c);
                menuItem.setOnMenuItemClickListener(hVar);
            } catch (Exception e2) {
                StringBuilder sbV = w.v("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbV.append(cls.getName());
                InflateException inflateException = new InflateException(sbV.toString());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }
        if (this.r >= 2) {
            if (menuItem instanceof p) {
                p pVar = (p) menuItem;
                pVar.x = (pVar.x & (-5)) | 4;
            } else if (menuItem instanceof u) {
                u uVar = (u) menuItem;
                androidx.core.internal.view.a aVar = uVar.f507c;
                try {
                    if (uVar.f508d == null) {
                        uVar.f508d = aVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    uVar.f508d.invoke(aVar, Boolean.TRUE);
                } catch (Exception e3) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e3);
                }
            }
        }
        String str2 = this.x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, j.f387e, jVar.f389a));
            z = true;
        }
        int i3 = this.w;
        if (i3 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i3);
            }
        }
        q qVar = this.z;
        if (qVar != null) {
            if (menuItem instanceof androidx.core.internal.view.a) {
                ((androidx.core.internal.view.a) menuItem).b(qVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z2 = menuItem instanceof androidx.core.internal.view.a;
        if (z2) {
            ((androidx.core.internal.view.a) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            r.b(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z2) {
            ((androidx.core.internal.view.a) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            r.f(menuItem, charSequence2);
        }
        char c2 = this.n;
        int i4 = this.o;
        if (z2) {
            ((androidx.core.internal.view.a) menuItem).setAlphabeticShortcut(c2, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            r.a(menuItem, c2, i4);
        }
        char c3 = this.p;
        int i5 = this.q;
        if (z2) {
            ((androidx.core.internal.view.a) menuItem).setNumericShortcut(c3, i5);
        } else if (Build.VERSION.SDK_INT >= 26) {
            r.e(menuItem, c3, i5);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z2) {
                ((androidx.core.internal.view.a) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                r.d(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z2) {
                ((androidx.core.internal.view.a) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                r.c(menuItem, colorStateList);
            }
        }
    }
}
