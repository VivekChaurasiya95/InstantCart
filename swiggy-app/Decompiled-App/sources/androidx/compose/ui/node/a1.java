package androidx.compose.ui.node;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.p f7772a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.runtime.collection.c f7773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.runtime.collection.c f7774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1 f7776f;

    public a1(c1 c1Var, androidx.compose.ui.p pVar, int i2, androidx.compose.runtime.collection.c cVar, androidx.compose.runtime.collection.c cVar2, boolean z) {
        this.f7776f = c1Var;
        this.f7772a = pVar;
        this.b = i2;
        this.f7773c = cVar;
        this.f7774d = cVar2;
        this.f7775e = z;
    }

    public final boolean a(int i2, int i3) {
        androidx.compose.runtime.collection.c cVar = this.f7773c;
        int i4 = this.b;
        androidx.compose.ui.o oVar = (androidx.compose.ui.o) cVar.f6310a[i2 + i4];
        androidx.compose.ui.o oVar2 = (androidx.compose.ui.o) this.f7774d.f6310a[i4 + i3];
        return Intrinsics.e(oVar, oVar2) || oVar.getClass() == oVar2.getClass();
    }
}
