package in.swiggy.android.commonsui.bindingadapters;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.airbnb.lottie.LottieAnimationView;
import in.swiggy.android.commonsui.utils.AssetType;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends com.bumptech.glide.request.target.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LottieAnimationView f32158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Drawable f32159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.commonsui.utils.f f32160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f32161g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(LottieAnimationView lottieAnimationView, Drawable drawable, in.swiggy.android.commonsui.utils.f fVar, String str) {
        super(lottieAnimationView);
        this.f32158d = lottieAnimationView;
        this.f32159e = drawable;
        this.f32160f = fVar;
        this.f32161g = str;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        Bitmap bitmap = (Bitmap) obj;
        in.swiggy.android.commonsui.utils.f fVar = this.f32160f;
        if (fVar != null) {
            fVar.a(AssetType.IMAGE, this.f32161g, in.swiggy.android.commonsui.utils.e.f32599d);
        }
        this.f32158d.setImageBitmap(bitmap);
    }

    @Override // com.bumptech.glide.request.target.d
    public final void i() {
        in.swiggy.android.commonsui.utils.f fVar = this.f32160f;
        if (fVar != null) {
            fVar.a(AssetType.IMAGE, this.f32161g, in.swiggy.android.commonsui.utils.b.f32550d);
        }
    }

    @Override // com.bumptech.glide.request.target.i
    public final void j(Drawable drawable) {
        this.f32158d.setImageDrawable(this.f32159e);
    }

    @Override // com.bumptech.glide.request.target.d
    public final void k() {
        this.f32158d.setImageDrawable(this.f32159e);
        in.swiggy.android.commonsui.utils.f fVar = this.f32160f;
        if (fVar != null) {
            fVar.a(AssetType.IMAGE, this.f32161g, in.swiggy.android.commonsui.utils.d.f32564d);
        }
    }
}
