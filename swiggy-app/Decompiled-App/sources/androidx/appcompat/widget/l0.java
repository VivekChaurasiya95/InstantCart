package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f736a;

    public l0(n0 n0Var) {
        this.f736a = n0Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        n0 n0Var = this.f736a;
        p0 p0Var = n0Var.F;
        p0Var.setSelection(i2);
        if (p0Var.getOnItemClickListener() != null) {
            p0Var.performItemClick(view, i2, n0Var.C.getItemId(i2));
        }
        n0Var.dismiss();
    }
}
