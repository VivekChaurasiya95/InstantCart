package in.swiggy.android.dagger;

import in.swiggy.android.imOverlay.ui.ImFullScreenPreviewFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class x1 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40539a;
    public final dagger.android.b b;

    public /* synthetic */ x1(w1 w1Var, dagger.android.b bVar, int i2) {
        this.f40539a = i2;
        this.b = bVar;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40539a;
        dagger.android.b bVar = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.print.e) obj).getClass();
                return new j0((w) bVar, 2);
            case 1:
                ((in.swiggy.android.print.e) obj).getClass();
                return new j0((w) bVar, 3);
            case 2:
                ((in.swiggy.android.print.o) obj).getClass();
                return new j0((w) bVar, 4);
            case 3:
                ((ImFullScreenPreviewFragment) obj).getClass();
                return new j0((s3) bVar, 6);
            default:
                ((ImFullScreenPreviewFragment) obj).getClass();
                return new j0((y4) bVar, 9);
        }
    }

    public /* synthetic */ x1(w1 w1Var, dagger.android.b bVar, dagger.android.b bVar2, int i2) {
        this.f40539a = i2;
        this.b = bVar2;
    }
}
