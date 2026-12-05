package in.swiggy.android.commonsui.bindingadapters;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.commonsui.utils.AssetType;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends com.bumptech.glide.request.target.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f32207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Drawable f32208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.commonsui.utils.f f32209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f32210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.multisizemxn.item.m f32211h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatImageView appCompatImageView, Drawable drawable, in.swiggy.android.commonsui.utils.f fVar, String str, in.swiggy.android.widget.multisizemxn.item.m mVar) {
        super(appCompatImageView);
        this.f32207d = appCompatImageView;
        this.f32208e = drawable;
        this.f32209f = fVar;
        this.f32210g = str;
        this.f32211h = mVar;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        Bitmap bitmap = (Bitmap) obj;
        in.swiggy.android.commonsui.utils.f fVar = this.f32209f;
        if (fVar != null) {
            AssetType assetType = AssetType.IMAGE;
            String str = this.f32210g;
            if (str == null) {
                str = "";
            }
            fVar.a(assetType, str, in.swiggy.android.commonsui.utils.e.f32599d);
        }
        this.f32207d.setImageBitmap(bitmap);
        in.swiggy.android.widget.multisizemxn.item.m mVar = this.f32211h;
        if (mVar != null) {
            mVar.a(bitmap);
        }
    }

    @Override // com.bumptech.glide.request.target.d
    public final void i() {
        in.swiggy.android.commonsui.utils.f fVar = this.f32209f;
        if (fVar != null) {
            AssetType assetType = AssetType.IMAGE;
            String str = this.f32210g;
            if (str == null) {
                str = "";
            }
            fVar.a(assetType, str, in.swiggy.android.commonsui.utils.b.f32550d);
        }
    }

    @Override // com.bumptech.glide.request.target.i
    public final void j(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.d
    public final void k() {
        this.f32207d.setImageDrawable(this.f32208e);
        in.swiggy.android.commonsui.utils.f fVar = this.f32209f;
        if (fVar != null) {
            AssetType assetType = AssetType.IMAGE;
            String str = this.f32210g;
            if (str == null) {
                str = "";
            }
            fVar.a(assetType, str, in.swiggy.android.commonsui.utils.d.f32564d);
        }
    }
}
