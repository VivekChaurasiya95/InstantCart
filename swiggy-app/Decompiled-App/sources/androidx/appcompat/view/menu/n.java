package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.y0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class n implements Menu {
    public static final int[] y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f477a;
    public final Resources b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f486k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f488m;
    public Drawable n;
    public View o;
    public p v;
    public boolean x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f487l = 0;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public final ArrayList t = new ArrayList();
    public final CopyOnWriteArrayList u = new CopyOnWriteArrayList();
    public boolean w = false;

    public n(Context context) {
        boolean zY;
        boolean z = false;
        this.f477a = context;
        Resources resources = context.getResources();
        this.b = resources;
        this.f481f = new ArrayList();
        this.f482g = new ArrayList();
        this.f483h = true;
        this.f484i = new ArrayList();
        this.f485j = new ArrayList();
        this.f486k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = y0.f10013a;
            if (Build.VERSION.SDK_INT >= 28) {
                zY = androidx.compose.foundation.text.contextmenu.internal.z.Y(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zY = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zY) {
                z = true;
            }
        }
        this.f479d = z;
    }

    public final p a(int i2, int i3, int i4, CharSequence charSequence) {
        int i5;
        int i6 = ((-65536) & i4) >> 16;
        if (i6 < 0 || i6 >= 6) {
            com.google.gson.internal.c.t("order does not contain a valid category.");
            return null;
        }
        int i7 = (y[i6] << 16) | (65535 & i4);
        p pVar = new p(this, i2, i3, i4, i7, charSequence, this.f487l);
        ArrayList arrayList = this.f481f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((p) arrayList.get(size)).f493d <= i7) {
                i5 = size + 1;
                arrayList.add(i5, pVar);
                q(true);
                return pVar;
            }
        }
        i5 = 0;
        arrayList.add(i5, pVar);
        q(true);
        return pVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i2) {
        return a(0, 0, 0, this.b.getString(i2));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i2, int i3, int i4, ComponentName componentName, Intent[] intentArr, Intent intent, int i5, MenuItem[] menuItemArr) {
        int i6;
        PackageManager packageManager = this.f477a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i5 & 1) == 0) {
            removeGroup(i2);
        }
        for (int i7 = 0; i7 < size; i7++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i7);
            int i8 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i8 < 0 ? intent : intentArr[i8]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            p pVarA = a(i2, i3, i4, resolveInfo.loadLabel(packageManager));
            pVarA.setIcon(resolveInfo.loadIcon(packageManager));
            pVarA.f496g = intent2;
            if (menuItemArr != null && (i6 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i6] = pVarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        p pVarA = a(i2, i3, i4, charSequence);
        f0 f0Var = new f0(this.f477a, this, pVarA);
        pVarA.o = f0Var;
        f0Var.setHeaderTitle(pVarA.f494e);
        return f0Var;
    }

    public final void b(z zVar) {
        c(zVar, this.f477a);
    }

    public final void c(z zVar, Context context) {
        this.u.add(new WeakReference(zVar));
        zVar.i(context, this);
        this.f486k = true;
    }

    @Override // android.view.Menu
    public final void clear() {
        p pVar = this.v;
        if (pVar != null) {
            e(pVar);
        }
        this.f481f.clear();
        q(true);
    }

    public final void clearHeader() {
        this.n = null;
        this.f488m = null;
        this.o = null;
        q(false);
    }

    @Override // android.view.Menu
    public final void close() {
        d(true);
    }

    public final void d(boolean z) {
        if (this.s) {
            return;
        }
        this.s = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            z zVar = (z) weakReference.get();
            if (zVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                zVar.b(this, z);
            }
        }
        this.s = false;
    }

    public boolean e(p pVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        boolean zD = false;
        if (!copyOnWriteArrayList.isEmpty() && this.v == pVar) {
            z();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                z zVar = (z) weakReference.get();
                if (zVar != null) {
                    zD = zVar.d(pVar);
                    if (zD) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            y();
            if (zD) {
                this.v = null;
            }
        }
        return zD;
    }

    public boolean f(n nVar, MenuItem menuItem) {
        l lVar = this.f480e;
        return lVar != null && lVar.l(nVar, menuItem);
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i2) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f481f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) arrayList.get(i3);
            if (pVar.f491a == i2) {
                return pVar;
            }
            if (pVar.hasSubMenu() && (menuItemFindItem = pVar.o.findItem(i2)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public boolean g(p pVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        boolean zG = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        z();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            z zVar = (z) weakReference.get();
            if (zVar != null) {
                zG = zVar.g(pVar);
                if (zG) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        y();
        if (zG) {
            this.v = pVar;
        }
        return zG;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i2) {
        return (MenuItem) this.f481f.get(i2);
    }

    public final p h(int i2, KeyEvent keyEvent) {
        ArrayList arrayList = this.t;
        arrayList.clear();
        i(arrayList, i2, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (p) arrayList.get(0);
        }
        boolean zO = o();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) arrayList.get(i3);
            char c2 = zO ? pVar.f499j : pVar.f497h;
            char[] cArr = keyData.meta;
            if ((c2 == cArr[0] && (metaState & 2) == 0) || ((c2 == cArr[2] && (metaState & 2) != 0) || (zO && c2 == '\b' && i2 == 67))) {
                return pVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.x) {
            return true;
        }
        ArrayList arrayList = this.f481f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((p) arrayList.get(i2)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i(List list, int i2, KeyEvent keyEvent) {
        boolean zO = o();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i2 == 67) {
            ArrayList arrayList = this.f481f;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                p pVar = (p) arrayList.get(i3);
                if (pVar.hasSubMenu()) {
                    pVar.o.i(list, i2, keyEvent);
                }
                char c2 = zO ? pVar.f499j : pVar.f497h;
                if ((modifiers & 69647) == ((zO ? pVar.f500k : pVar.f498i) & 69647) && c2 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c2 == cArr[0] || c2 == cArr[2] || (zO && c2 == '\b' && i2 == 67)) && pVar.isEnabled()) {
                        list.add(pVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i2, KeyEvent keyEvent) {
        return h(i2, keyEvent) != null;
    }

    public final void j() {
        ArrayList arrayListM = m();
        if (this.f486k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
            boolean zH = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                z zVar = (z) weakReference.get();
                if (zVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zH |= zVar.h();
                }
            }
            ArrayList arrayList = this.f484i;
            ArrayList arrayList2 = this.f485j;
            if (zH) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM.size();
                for (int i2 = 0; i2 < size; i2++) {
                    p pVar = (p) arrayListM.get(i2);
                    if ((pVar.x & 32) == 32) {
                        arrayList.add(pVar);
                    } else {
                        arrayList2.add(pVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m());
            }
            this.f486k = false;
        }
    }

    public String k() {
        return "android:menu:actionviewstates";
    }

    public n l() {
        return this;
    }

    public final ArrayList m() {
        boolean z = this.f483h;
        ArrayList arrayList = this.f482g;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f481f;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            p pVar = (p) arrayList2.get(i2);
            if (pVar.isVisible()) {
                arrayList.add(pVar);
            }
        }
        this.f483h = false;
        this.f486k = true;
        return arrayList;
    }

    public boolean n() {
        return this.w;
    }

    public boolean o() {
        return this.f478c;
    }

    public boolean p() {
        return this.f479d;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i2, int i3) {
        return r(findItem(i2), null, i3);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i2, KeyEvent keyEvent, int i3) {
        p pVarH = h(i2, keyEvent);
        boolean zR = pVarH != null ? r(pVarH, null, i3) : false;
        if ((i3 & 2) != 0) {
            d(true);
        }
        return zR;
    }

    public final void q(boolean z) {
        if (this.p) {
            this.q = true;
            if (z) {
                this.r = true;
                return;
            }
            return;
        }
        if (z) {
            this.f483h = true;
            this.f486k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        z();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            z zVar = (z) weakReference.get();
            if (zVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                zVar.e();
            }
        }
        y();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ac A[SYNTHETIC] */
    public final boolean r(MenuItem menuItem, z zVar, int i2) {
        q qVar;
        boolean zExpandActionView;
        q qVar2;
        boolean z;
        f0 f0Var;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        z zVar2;
        p pVar = (p) menuItem;
        boolean zF = false;
        if (pVar == null || !pVar.isEnabled()) {
            return false;
        }
        n nVar = pVar.n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = pVar.p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(pVar)) && !nVar.f(nVar, pVar)) {
            Intent intent = pVar.f496g;
            if (intent != null) {
                try {
                    nVar.f477a.startActivity(intent);
                } catch (ActivityNotFoundException e2) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e2);
                    qVar = pVar.A;
                    if (qVar == null) {
                    }
                    zExpandActionView = false;
                    qVar2 = pVar.A;
                    if (qVar2 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (pVar.e()) {
                        zExpandActionView |= pVar.expandActionView();
                        if (zExpandActionView) {
                            d(true);
                        }
                    } else if (pVar.hasSubMenu()) {
                        if ((i2 & 4) == 0) {
                            d(false);
                        }
                        if (!pVar.hasSubMenu()) {
                            f0 f0Var2 = new f0(this.f477a, this, pVar);
                            pVar.o = f0Var2;
                            f0Var2.setHeaderTitle(pVar.f494e);
                        }
                        f0Var = pVar.o;
                        if (z) {
                            qVar2.b.onPrepareSubMenu(f0Var);
                        }
                        copyOnWriteArrayList = this.u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (zVar != null) {
                            }
                            for (WeakReference weakReference : copyOnWriteArrayList) {
                                zVar2 = (z) weakReference.get();
                                if (zVar2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zF) {
                                    zF = zVar2.f(f0Var);
                                }
                            }
                        }
                        zExpandActionView |= zF;
                        if (!zExpandActionView) {
                            d(true);
                        }
                    } else {
                        if ((i2 & 4) == 0) {
                            d(false);
                        }
                        if (!pVar.hasSubMenu()) {
                            f0 f0Var3 = new f0(this.f477a, this, pVar);
                            pVar.o = f0Var3;
                            f0Var3.setHeaderTitle(pVar.f494e);
                        }
                        f0Var = pVar.o;
                        if (z) {
                            qVar2.b.onPrepareSubMenu(f0Var);
                        }
                        copyOnWriteArrayList = this.u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            zF = zVar != null ? zVar.f(f0Var) : false;
                            while (r8.hasNext()) {
                                zVar2 = (z) weakReference.get();
                                if (zVar2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zF) {
                                    zF = zVar2.f(f0Var);
                                }
                            }
                        }
                        zExpandActionView |= zF;
                        if (!zExpandActionView) {
                            d(true);
                        }
                    }
                    return zExpandActionView;
                }
                zExpandActionView = true;
            } else {
                qVar = pVar.A;
                if (qVar == null && qVar.b.onPerformDefaultAction()) {
                    zExpandActionView = true;
                } else {
                    zExpandActionView = false;
                }
            }
        } else {
            zExpandActionView = true;
        }
        qVar2 = pVar.A;
        if (qVar2 == null && qVar2.b.hasSubMenu()) {
            z = true;
        } else {
            z = false;
        }
        if (pVar.e()) {
            zExpandActionView |= pVar.expandActionView();
            if (zExpandActionView) {
                d(true);
            }
        } else if (pVar.hasSubMenu() || z) {
            if ((i2 & 4) == 0) {
                d(false);
            }
            if (!pVar.hasSubMenu()) {
                f0 f0Var4 = new f0(this.f477a, this, pVar);
                pVar.o = f0Var4;
                f0Var4.setHeaderTitle(pVar.f494e);
            }
            f0Var = pVar.o;
            if (z) {
                qVar2.b.onPrepareSubMenu(f0Var);
            }
            copyOnWriteArrayList = this.u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (zVar != null) {
                }
                while (r8.hasNext()) {
                    zVar2 = (z) weakReference.get();
                    if (zVar2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zF) {
                        zF = zVar2.f(f0Var);
                    }
                }
            }
            zExpandActionView |= zF;
            if (!zExpandActionView) {
                d(true);
            }
        } else if ((i2 & 1) == 0) {
            d(true);
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public final void removeGroup(int i2) {
        ArrayList arrayList = this.f481f;
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (((p) arrayList.get(i4)).b == i2) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 >= 0) {
            int size2 = arrayList.size() - i4;
            while (true) {
                int i5 = i3 + 1;
                if (i3 >= size2 || ((p) arrayList.get(i4)).b != i2) {
                    break;
                }
                if (i4 >= 0 && i4 < arrayList.size()) {
                    arrayList.remove(i4);
                }
                i3 = i5;
            }
            q(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i2) {
        ArrayList arrayList = this.f481f;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((p) arrayList.get(i3)).f491a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0 || i3 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i3);
        q(true);
    }

    public final void s(z zVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            z zVar2 = (z) weakReference.get();
            if (zVar2 == null || zVar2 == zVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i2, boolean z, boolean z2) {
        ArrayList arrayList = this.f481f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) arrayList.get(i3);
            if (pVar.b == i2) {
                pVar.x = (pVar.x & (-5)) | (z2 ? 4 : 0);
                pVar.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.w = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i2, boolean z) {
        ArrayList arrayList = this.f481f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) arrayList.get(i3);
            if (pVar.b == i2) {
                pVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i2, boolean z) {
        ArrayList arrayList = this.f481f;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) arrayList.get(i3);
            if (pVar.b == i2) {
                int i4 = pVar.x;
                int i5 = (i4 & (-9)) | (z ? 0 : 8);
                pVar.x = i5;
                if (i4 != i5) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            q(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f478c = z;
        q(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f481f.size();
    }

    public final void t(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(k());
        int size = this.f481f.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = getItem(i2);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((f0) item.getSubMenu()).t(bundle);
            }
        }
        int i3 = bundle.getInt("android:menu:expandedactionview");
        if (i3 <= 0 || (menuItemFindItem = findItem(i3)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public final void u(Bundle bundle) {
        int size = this.f481f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = getItem(i2);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((f0) item.getSubMenu()).u(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(k(), sparseArray);
        }
    }

    public void v(l lVar) {
        this.f480e = lVar;
    }

    public final void w(int i2, CharSequence charSequence, int i3, Drawable drawable, View view) {
        if (view != null) {
            this.o = view;
            this.f488m = null;
            this.n = null;
        } else {
            if (i2 > 0) {
                this.f488m = this.b.getText(i2);
            } else if (charSequence != null) {
                this.f488m = charSequence;
            }
            if (i3 > 0) {
                this.n = this.f477a.getDrawable(i3);
            } else if (drawable != null) {
                this.n = drawable;
            }
            this.o = null;
        }
        q(false);
    }

    public final void x(boolean z) {
        this.x = z;
    }

    public final void y() {
        this.p = false;
        if (this.q) {
            this.q = false;
            q(this.r);
        }
    }

    public final void z() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.q = false;
        this.r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i2, int i3, int i4, CharSequence charSequence) {
        return a(i2, i3, i4, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i2, int i3, int i4, int i5) {
        return a(i2, i3, i4, this.b.getString(i5));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i2) {
        return addSubMenu(0, 0, 0, this.b.getString(i2));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i2, int i3, int i4, int i5) {
        return addSubMenu(i2, i3, i4, this.b.getString(i5));
    }
}
