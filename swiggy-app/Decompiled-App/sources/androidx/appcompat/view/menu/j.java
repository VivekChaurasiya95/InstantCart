package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements z, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f466a;
    public LayoutInflater b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y f470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f471g;

    public j(Context context, int i2) {
        this.f469e = i2;
        this.f466a = context;
        this.b = LayoutInflater.from(context);
    }

    public final i a() {
        if (this.f471g == null) {
            this.f471g = new i(this);
        }
        return this.f471g;
    }

    @Override // androidx.appcompat.view.menu.z
    public final void b(n nVar, boolean z) {
        y yVar = this.f470f;
        if (yVar != null) {
            yVar.b(nVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.z
    public final void c(y yVar) {
        this.f470f = yVar;
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean d(p pVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.z
    public final void e() {
        i iVar = this.f471g;
        if (iVar != null) {
            iVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean f(f0 f0Var) {
        if (!f0Var.hasVisibleItems()) {
            return false;
        }
        o oVar = new o();
        oVar.f489a = f0Var;
        androidx.appcompat.app.i iVar = new androidx.appcompat.app.i(f0Var.f477a);
        j jVar = new j(iVar.getContext(), androidx.appcompat.g.abc_list_menu_item_layout);
        oVar.f490c = jVar;
        jVar.f470f = oVar;
        f0Var.b(jVar);
        i iVarA = oVar.f490c.a();
        androidx.appcompat.app.e eVar = iVar.f265a;
        eVar.f243m = iVarA;
        eVar.n = oVar;
        View view = f0Var.o;
        if (view != null) {
            eVar.f235e = view;
        } else {
            eVar.f233c = f0Var.n;
            iVar.setTitle(f0Var.f488m);
        }
        eVar.f242l = oVar;
        androidx.appcompat.app.j jVarCreate = iVar.create();
        oVar.b = jVarCreate;
        jVarCreate.setOnDismissListener(oVar);
        WindowManager.LayoutParams attributes = oVar.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        oVar.b.show();
        y yVar = this.f470f;
        if (yVar == null) {
            return true;
        }
        yVar.u(f0Var);
        return true;
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean g(p pVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean h() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.z
    public final void i(Context context, n nVar) {
        if (this.f466a != null) {
            this.f466a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.f467c = nVar;
        i iVar = this.f471g;
        if (iVar != null) {
            iVar.notifyDataSetChanged();
        }
    }

    public final b0 j(ViewGroup viewGroup) {
        if (this.f468d == null) {
            this.f468d = (ExpandedMenuView) this.b.inflate(androidx.appcompat.g.abc_expanded_menu_layout, viewGroup, false);
            if (this.f471g == null) {
                this.f471g = new i(this);
            }
            this.f468d.setAdapter((ListAdapter) this.f471g);
            this.f468d.setOnItemClickListener(this);
        }
        return this.f468d;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        this.f467c.r(this.f471g.getItem(i2), this, 0);
    }
}
