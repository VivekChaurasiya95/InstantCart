package in.swiggy.android.commonsui.utils.dls;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends com.bumptech.glide.request.target.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f32583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f32584f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(ImageView imageView, Object obj, int i2) {
        super(imageView);
        this.f32583e = i2;
        this.f32584f = obj;
    }

    @Override // com.bumptech.glide.request.target.e, com.bumptech.glide.request.target.f
    public final /* bridge */ /* synthetic */ void i(Object obj) {
        switch (this.f32583e) {
            case 0:
                i((Drawable) obj);
                break;
            case 1:
                i((Drawable) obj);
                break;
            default:
                i((Drawable) obj);
                break;
        }
    }

    @Override // com.bumptech.glide.request.target.e
    /* JADX INFO: renamed from: k */
    public final void i(Drawable drawable) {
        switch (this.f32583e) {
            case 0:
                super.i(drawable);
                Object obj = ((io.ktor.client.plugins.api.c) this.f32584f).b;
                break;
            case 1:
                super.i(drawable);
                Object obj2 = ((io.ktor.client.plugins.api.c) this.f32584f).b;
                break;
            default:
                super.i(drawable);
                ((in.swiggy.android.dls.imageloading.f) this.f32584f).j();
                break;
        }
    }
}
