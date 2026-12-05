package in.swiggy.android.track.v4.service.extension.maps;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.o;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f67240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.commonsui.glide.e f67241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f67242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f67243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f67244h;

    public c(b bVar, in.swiggy.android.commonsui.glide.e eVar, int i2, int i3, int i4) {
        this.f67240d = bVar;
        this.f67241e = eVar;
        this.f67242f = i2;
        this.f67243g = i3;
        this.f67244h = i4;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        this.f67240d.invoke((Bitmap) obj);
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.i
    public final void j(Drawable drawable) {
        in.swiggy.android.commonsui.glide.d dVarF0 = this.f67241e.y().l0(Integer.valueOf(this.f67242f)).f0(((com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) new com.bumptech.glide.request.g().g(o.f15274c)).l()).u(this.f67243g, this.f67244h));
        dVarF0.Q(new in.swiggy.android.commonsui.utils.dls.d(1, this.f67240d), null, dVarF0, com.bumptech.glide.util.f.f15609a);
    }
}
