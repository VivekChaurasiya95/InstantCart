package com.google.android.exoplayer2.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.w1;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.source.l1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends androidx.recyclerview.widget.v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f19386d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f19387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f19388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o0 f19389g;

    public c0(o0 o0Var, int i2) {
        this.f19388f = i2;
        this.f19389g = o0Var;
        this.f19387e = o0Var;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        if (this.f19386d.isEmpty()) {
            return 0;
        }
        return this.f19386d.size() + 1;
    }

    @Override // androidx.recyclerview.widget.v0
    public /* bridge */ /* synthetic */ void n(w1 w1Var, int i2) {
        switch (this.f19388f) {
            case 1:
                y((k0) w1Var, i2);
                break;
            default:
                y((k0) w1Var, i2);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        return new k0(LayoutInflater.from(this.f19387e.getContext()).inflate(s.exo_styled_sub_settings_list_item, viewGroup, false));
    }

    public boolean w(com.google.android.exoplayer2.trackselection.u uVar) {
        for (int i2 = 0; i2 < this.f19386d.size(); i2++) {
            if (((com.google.android.exoplayer2.trackselection.t) uVar.f19289a.get(((l0) this.f19386d.get(i2)).f19429a.f17130a)) != null) {
                return true;
            }
        }
        return false;
    }

    public void x(List list) {
        o0 o0Var = this.f19389g;
        ImageView imageView = o0Var.C1;
        boolean z = false;
        for (int i2 = 0; i2 < list.size(); i2++) {
            l0 l0Var = (l0) list.get(i2);
            if (l0Var.f19429a.f17132d[l0Var.b]) {
                z = true;
                break;
            }
        }
        if (imageView != null) {
            imageView.setImageDrawable(z ? o0Var.G : o0Var.H);
            imageView.setContentDescription(z ? o0Var.I : o0Var.J);
        }
        this.f19386d = list;
    }

    public void y(k0 k0Var, int i2) {
        switch (this.f19388f) {
            case 1:
                z(k0Var, i2);
                if (i2 > 0) {
                    l0 l0Var = (l0) this.f19386d.get(i2 - 1);
                    k0Var.v.setVisibility(l0Var.f19429a.f17132d[l0Var.b] ? 0 : 4);
                }
                break;
            default:
                z(k0Var, i2);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
    public final void z(k0 k0Var, int i2) {
        o0 o0Var = this.f19387e;
        if (o0Var.K == null) {
        }
        int i3 = 0;
        boolean z = true;
        if (i2 != 0) {
            l0 l0Var = (l0) this.f19386d.get(i2 - 1);
            l1 l1Var = l0Var.f19429a.f17130a;
            o1 o1Var = o0Var.K;
            o1Var.getClass();
            if (((com.google.android.exoplayer2.trackselection.t) o1Var.C().x.f19289a.get(l1Var)) != null) {
                z = l0Var.f19429a.f17132d[l0Var.b];
            }
            k0Var.u.setText(l0Var.f19430c);
            k0Var.v.setVisibility(z ? 0 : 4);
            k0Var.f11577a.setOnClickListener(new m0(i3, this, l1Var, l0Var));
            return;
        }
        switch (this.f19388f) {
            case 0:
                k0Var.u.setText(u.exo_track_selection_auto);
                o1 o1Var2 = this.f19389g.K;
                o1Var2.getClass();
                k0Var.v.setVisibility(w(o1Var2.C().x) ? 4 : 0);
                k0Var.f11577a.setOnClickListener(new b0(this, i3));
                break;
            default:
                k0Var.u.setText(u.exo_track_selection_none);
                for (int i4 = 0; i4 < this.f19386d.size(); i4++) {
                    l0 l0Var2 = (l0) this.f19386d.get(i4);
                    if (l0Var2.f19429a.f17132d[l0Var2.b]) {
                        z = false;
                        k0Var.v.setVisibility(z ? 0 : 4);
                        k0Var.f11577a.setOnClickListener(new b0(this, 2));
                    }
                    break;
                }
                k0Var.v.setVisibility(z ? 0 : 4);
                k0Var.f11577a.setOnClickListener(new b0(this, 2));
                break;
        }
    }

    private final void A(String str) {
    }
}
