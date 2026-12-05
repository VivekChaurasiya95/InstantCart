package androidx.compose.ui.platform;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d2 implements androidx.compose.ui.node.p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8019a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Float f8020c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f8021d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.ui.semantics.l f8022e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.ui.semantics.l f8023f = null;

    public d2(int i2, ArrayList arrayList) {
        this.f8019a = i2;
        this.b = arrayList;
    }

    public final int a() {
        return this.f8019a;
    }

    public final void b(androidx.compose.ui.semantics.l lVar) {
        this.f8022e = lVar;
    }

    @Override // androidx.compose.ui.node.p1
    public final boolean b0() {
        return this.b.contains(this);
    }

    public final void c(androidx.compose.ui.semantics.l lVar) {
        this.f8023f = lVar;
    }
}
