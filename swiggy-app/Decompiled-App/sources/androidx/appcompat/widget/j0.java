package androidx.appcompat.widget;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements o0, DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.app.j f718a;
    public k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f720d;

    public j0(p0 p0Var) {
        this.f720d = p0Var;
    }

    @Override // androidx.appcompat.widget.o0
    public final boolean a() {
        androidx.appcompat.app.j jVar = this.f718a;
        if (jVar != null) {
            return jVar.isShowing();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.o0
    public final int b() {
        return 0;
    }

    @Override // androidx.appcompat.widget.o0
    public final void c(int i2) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.o0
    public final void dismiss() {
        androidx.appcompat.app.j jVar = this.f718a;
        if (jVar != null) {
            jVar.dismiss();
            this.f718a = null;
        }
    }

    @Override // androidx.appcompat.widget.o0
    public final CharSequence e() {
        return this.f719c;
    }

    @Override // androidx.appcompat.widget.o0
    public final Drawable f() {
        return null;
    }

    @Override // androidx.appcompat.widget.o0
    public final void g(CharSequence charSequence) {
        this.f719c = charSequence;
    }

    @Override // androidx.appcompat.widget.o0
    public final void h(int i2) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.o0
    public final void i(int i2) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.o0
    public final void j(int i2, int i3) {
        if (this.b == null) {
            return;
        }
        p0 p0Var = this.f720d;
        androidx.appcompat.app.i iVar = new androidx.appcompat.app.i(p0Var.getPopupContext());
        CharSequence charSequence = this.f719c;
        if (charSequence != null) {
            iVar.setTitle(charSequence);
        }
        k0 k0Var = this.b;
        int selectedItemPosition = p0Var.getSelectedItemPosition();
        androidx.appcompat.app.e eVar = iVar.f265a;
        eVar.f243m = k0Var;
        eVar.n = this;
        eVar.q = selectedItemPosition;
        eVar.p = true;
        androidx.appcompat.app.j jVarCreate = iVar.create();
        this.f718a = jVarCreate;
        AlertController$RecycleListView alertController$RecycleListView = jVarCreate.f267g.f254f;
        alertController$RecycleListView.setTextDirection(i2);
        alertController$RecycleListView.setTextAlignment(i3);
        this.f718a.show();
    }

    @Override // androidx.appcompat.widget.o0
    public final int k() {
        return 0;
    }

    @Override // androidx.appcompat.widget.o0
    public final void l(ListAdapter listAdapter) {
        this.b = (k0) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        p0 p0Var = this.f720d;
        p0Var.setSelection(i2);
        if (p0Var.getOnItemClickListener() != null) {
            p0Var.performItemClick(null, i2, this.b.getItemId(i2));
        }
        dismiss();
    }

    @Override // androidx.appcompat.widget.o0
    public final void p(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }
}
