package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements androidx.core.internal.view.a {
    public q A;
    public MenuItem.OnActionExpandListener B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f491a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f497h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f499j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f501l;
    public final n n;
    public f0 o;
    public MenuItem.OnMenuItemClickListener p;
    public CharSequence q;
    public CharSequence r;
    public int y;
    public View z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f498i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f500k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f502m = 0;
    public ColorStateList s = null;
    public PorterDuff.Mode t = null;
    public boolean u = false;
    public boolean v = false;
    public boolean w = false;
    public int x = 16;
    public boolean C = false;

    public p(n nVar, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6) {
        this.n = nVar;
        this.f491a = i3;
        this.b = i2;
        this.f492c = i4;
        this.f493d = i5;
        this.f494e = charSequence;
        this.y = i6;
    }

    public static void c(StringBuilder sb, String str, int i2, int i3) {
        if ((i2 & i3) == i3) {
            sb.append(str);
        }
    }

    @Override // androidx.core.internal.view.a
    public final q a() {
        return this.A;
    }

    @Override // androidx.core.internal.view.a
    public final androidx.core.internal.view.a b(q qVar) {
        this.z = null;
        this.A = qVar;
        this.n.q(true);
        q qVar2 = this.A;
        if (qVar2 != null) {
            qVar2.f503a = new i.c(this, 2);
            qVar2.b.setVisibilityListener(qVar2);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.y & 8) == 0) {
            return false;
        }
        if (this.z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.n.e(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.w && (this.u || this.v)) {
            drawable = drawable.mutate();
            if (this.u) {
                drawable.setTintList(this.s);
            }
            if (this.v) {
                drawable.setTintMode(this.t);
            }
            this.w = false;
        }
        return drawable;
    }

    public final boolean e() {
        q qVar;
        if ((this.y & 8) != 0) {
            if (this.z == null && (qVar = this.A) != null) {
                this.z = qVar.b.onCreateActionView(this);
            }
            if (this.z != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.n.g(this);
        }
        return false;
    }

    public final void f(boolean z) {
        int i2 = this.x;
        if (z) {
            this.x = i2 | 32;
        } else {
            this.x = i2 & (-33);
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.z;
        if (view != null) {
            return view;
        }
        q qVar = this.A;
        if (qVar == null) {
            return null;
        }
        View viewOnCreateActionView = qVar.b.onCreateActionView(this);
        this.z = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f500k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f499j;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f501l;
        if (drawable != null) {
            return d(drawable);
        }
        int i2 = this.f502m;
        if (i2 == 0) {
            return null;
        }
        Drawable drawableQ = com.bumptech.glide.e.q(this.n.f477a, i2);
        this.f502m = 0;
        this.f501l = drawableQ;
        return d(drawableQ);
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.s;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f496g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f491a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f498i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f497h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f492c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f494e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f495f;
        return charSequence != null ? charSequence : this.f494e;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        q qVar = this.A;
        if (qVar == null || !qVar.b.overridesItemVisibility()) {
            return (this.x & 8) == 0;
        }
        return (this.x & 8) == 0 && this.A.b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i2) {
        int i3;
        n nVar = this.n;
        Context context = nVar.f477a;
        View viewInflate = LayoutInflater.from(context).inflate(i2, (ViewGroup) new LinearLayout(context), false);
        this.z = viewInflate;
        this.A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i3 = this.f491a) > 0) {
            viewInflate.setId(i3);
        }
        nVar.f486k = true;
        nVar.q(true);
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2, int i2) {
        if (this.f499j == c2 && this.f500k == i2) {
            return this;
        }
        this.f499j = Character.toLowerCase(c2);
        this.f500k = KeyEvent.normalizeMetaState(i2);
        this.n.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        int i2 = this.x;
        int i3 = (z ? 1 : 0) | (i2 & (-2));
        this.x = i3;
        if (i2 != i3) {
            this.n.q(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        int i2 = this.x;
        int i3 = i2 & 4;
        n nVar = this.n;
        if (i3 == 0) {
            int i4 = (i2 & (-3)) | (z ? 2 : 0);
            this.x = i4;
            if (i2 != i4) {
                nVar.q(false);
            }
            return this;
        }
        ArrayList arrayList = nVar.f481f;
        int size = arrayList.size();
        nVar.z();
        for (int i5 = 0; i5 < size; i5++) {
            p pVar = (p) arrayList.get(i5);
            if (pVar.b == this.b && (pVar.x & 4) != 0 && pVar.isCheckable()) {
                boolean z2 = pVar == this;
                int i6 = pVar.x;
                int i7 = (z2 ? 2 : 0) | (i6 & (-3));
                pVar.x = i7;
                if (i6 != i7) {
                    pVar.n.q(false);
                }
            }
        }
        nVar.y();
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final androidx.core.internal.view.a setContentDescription(CharSequence charSequence) {
        this.q = charSequence;
        this.n.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        int i2 = this.x;
        if (z) {
            this.x = i2 | 16;
        } else {
            this.x = i2 & (-17);
        }
        this.n.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i2) {
        this.f501l = null;
        this.f502m = i2;
        this.w = true;
        this.n.q(false);
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.s = colorStateList;
        this.u = true;
        this.w = true;
        this.n.q(false);
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.t = mode;
        this.v = true;
        this.w = true;
        this.n.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f496g = intent;
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2, int i2) {
        if (this.f497h == c2 && this.f498i == i2) {
            return this;
        }
        this.f497h = c2;
        this.f498i = KeyEvent.normalizeMetaState(i2);
        this.n.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.p = onMenuItemClickListener;
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c3, int i2, int i3) {
        this.f497h = c2;
        this.f498i = KeyEvent.normalizeMetaState(i2);
        this.f499j = Character.toLowerCase(c3);
        this.f500k = KeyEvent.normalizeMetaState(i3);
        this.n.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i2) {
        int i3 = i2 & 3;
        if (i3 != 0 && i3 != 1 && i3 != 2) {
            com.google.gson.internal.c.t("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
            return;
        }
        this.y = i2;
        n nVar = this.n;
        nVar.f486k = true;
        nVar.q(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i2) {
        setShowAsAction(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f494e = charSequence;
        this.n.q(false);
        f0 f0Var = this.o;
        if (f0Var != null) {
            f0Var.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f495f = charSequence;
        this.n.q(false);
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final androidx.core.internal.view.a setTooltipText(CharSequence charSequence) {
        this.r = charSequence;
        this.n.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        int i2 = this.x;
        int i3 = (z ? 0 : 8) | (i2 & (-9));
        this.x = i3;
        if (i2 != i3) {
            n nVar = this.n;
            nVar.f483h = true;
            nVar.q(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f494e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f502m = 0;
        this.f501l = drawable;
        this.w = true;
        this.n.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i2) {
        setTitle(this.n.f477a.getString(i2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2) {
        if (this.f497h == c2) {
            return this;
        }
        this.f497h = c2;
        this.n.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c3) {
        this.f497h = c2;
        this.f499j = Character.toLowerCase(c3);
        this.n.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2) {
        if (this.f499j == c2) {
            return this;
        }
        this.f499j = Character.toLowerCase(c2);
        this.n.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i2;
        this.z = view;
        this.A = null;
        if (view != null && view.getId() == -1 && (i2 = this.f491a) > 0) {
            view.setId(i2);
        }
        n nVar = this.n;
        nVar.f486k = true;
        nVar.q(true);
        return this;
    }
}
