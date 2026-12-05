package androidx.camera.camera2.internal;

import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements androidx.camera.core.impl.utils.futures.a, com.google.android.exoplayer2.q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1110a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1112d;

    public /* synthetic */ j(int i2, in.swiggy.android.instamartcommons.imReels.player.d dVar, int i3, int i4) {
        this.f1110a = i2;
        this.f1112d = dVar;
        this.b = i3;
        this.f1111c = i4;
    }

    @Override // androidx.camera.core.impl.utils.futures.a
    public com.google.common.util.concurrent.j apply(Object obj) {
        d1 d1Var = ((q) this.f1112d).n;
        int i2 = this.f1110a;
        int i3 = this.b;
        return androidx.camera.core.impl.utils.futures.k.c(new q0(d1Var.e(i2, i3, this.f1111c), (androidx.camera.core.impl.utils.executor.k) d1Var.f1052g, i3));
    }

    @Override // com.google.android.exoplayer2.q1
    public void b(int i2, Object obj) throws JSONException {
        in.swiggy.android.instamartcommons.imReels.fragment.e eVar;
        in.swiggy.android.instamartcommons.imReels.player.d dVar = (in.swiggy.android.instamartcommons.imReels.player.d) this.f1112d;
        int i3 = dVar.v[this.b];
        int i4 = this.f1110a;
        if (i4 == i3 && (eVar = dVar.f55207m) != null) {
            eVar.invoke(Integer.valueOf(i4), Integer.valueOf(this.f1111c));
        }
    }

    public /* synthetic */ j(q qVar, int i2, int i3, int i4) {
        this.f1112d = qVar;
        this.f1110a = i2;
        this.b = i3;
        this.f1111c = i4;
    }
}
