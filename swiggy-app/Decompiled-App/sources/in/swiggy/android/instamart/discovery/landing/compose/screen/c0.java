package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a1 f53639a;
    public androidx.compose.ui.geometry.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f53640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.geometry.c f53641d;

    public c0(a1 a1Var) {
        this.f53639a = a1Var;
    }

    public final void a(androidx.compose.ui.geometry.c cVar) {
        if (Intrinsics.e(this.b, cVar)) {
            return;
        }
        this.b = cVar;
        b();
    }

    public final void b() {
        androidx.compose.ui.geometry.c cVar = this.b;
        if (cVar == null) {
            return;
        }
        float f2 = this.f53640c;
        if (f2 > cVar.b) {
            float f3 = cVar.f6993a;
            float f4 = cVar.f6995d;
            if (f2 > f4) {
                f2 = f4;
            }
            cVar = new androidx.compose.ui.geometry.c(f3, f2, cVar.f6994c, f4);
        }
        if (cVar.equals(this.f53641d)) {
            return;
        }
        this.f53641d = cVar;
        this.f53639a.invoke(cVar);
    }
}
