package androidx.transition;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.collection.g f12145a;
    public final /* synthetic */ y b;

    public x(y yVar, androidx.collection.g gVar) {
        this.b = yVar;
        this.f12145a = gVar;
    }

    @Override // androidx.transition.t
    public final void f(v vVar) {
        ((ArrayList) this.f12145a.get(this.b.b)).remove(vVar);
        vVar.x(this);
    }
}
