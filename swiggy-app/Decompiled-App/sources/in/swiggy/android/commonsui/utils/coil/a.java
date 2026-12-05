package in.swiggy.android.commonsui.utils.coil;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.transition.d;
import java.io.File;
import kotlin.Result;
import kotlin.k;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f32557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f32558e;

    public a(m mVar, b bVar) {
        this.f32557d = mVar;
        this.f32558e = bVar;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
        m mVar = this.f32557d;
        if (mVar.x()) {
            k kVar = Result.b;
            mVar.resumeWith(new Result.Failure(new GlideSourceFetcher$GlideSourceFetchException()));
        }
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, d dVar) {
        File file = (File) obj;
        m mVar = this.f32557d;
        if (mVar.x()) {
            k kVar = Result.b;
            mVar.resumeWith(file);
        }
        b bVar = this.f32558e;
        bVar.f32561d.post(new in.swiggy.android.commonsui.bindingadapters.b(5, bVar, this));
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.i
    public final void j(Drawable drawable) {
        m mVar = this.f32557d;
        if (mVar.x()) {
            k kVar = Result.b;
            mVar.resumeWith(new Result.Failure(new GlideSourceFetcher$GlideSourceFetchException()));
        }
        b bVar = this.f32558e;
        bVar.f32561d.post(new in.swiggy.android.commonsui.bindingadapters.b(5, bVar, this));
    }
}
