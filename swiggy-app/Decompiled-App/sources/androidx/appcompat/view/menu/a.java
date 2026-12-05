package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements androidx.core.internal.view.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f420a;
    public CharSequence b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent f421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f429k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f430l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f431m;
    public boolean n;
    public boolean o;
    public int p;

    @Override // androidx.core.internal.view.a
    public final q a() {
        return null;
    }

    @Override // androidx.core.internal.view.a
    public final androidx.core.internal.view.a b(q qVar) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f426h;
        if (drawable != null) {
            if (this.n || this.o) {
                this.f426h = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f426h = drawableMutate;
                if (this.n) {
                    drawableMutate.setTintList(this.f430l);
                }
                if (this.o) {
                    this.f426h.setTintMode(this.f431m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f425g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f424f;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f428j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f426h;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f430l;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f431m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f421c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f423e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f422d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f420a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.b;
        return charSequence != null ? charSequence : this.f420a;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f429k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2, int i2) {
        this.f424f = Character.toLowerCase(c2);
        this.f425g = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        this.p = (z ? 1 : 0) | (this.p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        this.p = (z ? 2 : 0) | (this.p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f428j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        this.p = (z ? 16 : 0) | (this.p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i2) {
        this.f426h = this.f427i.getDrawable(i2);
        c();
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f430l = colorStateList;
        this.n = true;
        c();
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f431m = mode;
        this.o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f421c = intent;
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2, int i2) {
        this.f422d = c2;
        this.f423e = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c3, int i2, int i3) {
        this.f422d = c2;
        this.f423e = KeyEvent.normalizeMetaState(i2);
        this.f424f = Character.toLowerCase(c3);
        this.f425g = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i2) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i2) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i2) {
        this.f420a = this.f427i.getResources().getString(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f429k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        this.p = (this.p & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final androidx.core.internal.view.a setContentDescription(CharSequence charSequence) {
        this.f428j = charSequence;
        return this;
    }

    @Override // androidx.core.internal.view.a, android.view.MenuItem
    public final androidx.core.internal.view.a setTooltipText(CharSequence charSequence) {
        this.f429k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2) {
        this.f422d = c2;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f426h = drawable;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2) {
        this.f424f = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f420a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c3) {
        this.f422d = c2;
        this.f424f = Character.toLowerCase(c3);
        return this;
    }
}
