package androidx.transition;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f12103a;
    public final /* synthetic */ ArrayList b;

    public i(View view, ArrayList arrayList) {
        this.f12103a = view;
        this.b = arrayList;
    }

    @Override // androidx.transition.t
    public final void e(v vVar) {
        vVar.x(this);
        vVar.a(this);
    }

    @Override // androidx.transition.t
    public final void f(v vVar) {
        vVar.x(this);
        this.f12103a.setVisibility(8);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((View) arrayList.get(i2)).setVisibility(0);
        }
    }

    @Override // androidx.transition.t
    public final void g(v vVar) {
    }

    @Override // androidx.transition.t
    public final void a() {
    }

    @Override // androidx.transition.t
    public final void d() {
    }
}
