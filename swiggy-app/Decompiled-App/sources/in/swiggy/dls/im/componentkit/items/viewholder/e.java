package in.swiggy.dls.im.componentkit.items.viewholder;

import in.swiggy.dls.im.componentkit.items.MediaPlaybackIntent;
import in.swiggy.dls.im.componentkit.items.z;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f84181a;

    public e(f fVar) {
        this.f84181a = fVar;
    }

    @Override // in.swiggy.dls.im.componentkit.items.z
    public final void d() {
        f fVar = this.f84181a;
        if (fVar.B) {
            return;
        }
        fVar.B = true;
        fVar.T(MediaPlaybackIntent.AUTOMATIC);
    }

    @Override // in.swiggy.dls.im.componentkit.items.z
    public final void f() {
        f fVar = this.f84181a;
        fVar.B = false;
        fVar.S();
    }
}
