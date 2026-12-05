package in.swiggy.android.commonsui.utils.dls;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.navigation.p0;
import in.swiggy.android.commons.utils.w;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f32581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f32582e;

    public /* synthetic */ d(int i2, Function1 function1) {
        this.f32581d = i2;
        this.f32582e = function1;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
        int i2 = this.f32581d;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        int i2 = this.f32581d;
        Function1 function1 = this.f32582e;
        switch (i2) {
            case 0:
                ((p0) function1).invoke((Drawable) obj);
                break;
            default:
                ((in.swiggy.android.track.v4.service.extension.maps.b) function1).invoke((Bitmap) obj);
                break;
        }
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.i
    public void j(Drawable drawable) {
        switch (this.f32581d) {
            case 1:
                w.l("TrackMapHandlerService", new Throwable("onLoadFailed"));
                break;
        }
    }

    private final void i(Drawable drawable) {
    }

    private final void k(Drawable drawable) {
    }
}
