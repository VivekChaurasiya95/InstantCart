package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f472a;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f476f;

    public k(n nVar, LayoutInflater layoutInflater, boolean z, int i2) {
        this.f474d = z;
        this.f475e = layoutInflater;
        this.f472a = nVar;
        this.f476f = i2;
        a();
    }

    public final void a() {
        n nVar = this.f472a;
        p pVar = nVar.v;
        if (pVar != null) {
            nVar.j();
            ArrayList arrayList = nVar.f485j;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((p) arrayList.get(i2)) == pVar) {
                    this.b = i2;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final p getItem(int i2) {
        ArrayList arrayListM;
        boolean z = this.f474d;
        n nVar = this.f472a;
        if (z) {
            nVar.j();
            arrayListM = nVar.f485j;
        } else {
            arrayListM = nVar.m();
        }
        int i3 = this.b;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return (p) arrayListM.get(i2);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListM;
        boolean z = this.f474d;
        n nVar = this.f472a;
        if (z) {
            nVar.j();
            arrayListM = nVar.f485j;
        } else {
            arrayListM = nVar.m();
        }
        return this.b < 0 ? arrayListM.size() : arrayListM.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.f475e.inflate(this.f476f, viewGroup, false);
        }
        int i3 = getItem(i2).b;
        int i4 = i2 - 1;
        int i5 = i4 >= 0 ? getItem(i4).b : i3;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f472a.n() && i3 != i5) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        a0 a0Var = (a0) view;
        if (this.f473c) {
            listMenuItemView.setForceShowIcon(true);
        }
        a0Var.c(getItem(i2));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
