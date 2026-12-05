package in.swiggy.android.commonsui.utils.dls;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.ImageView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.google.android.gms.measurement.internal.o2;
import in.swiggy.android.commonsui.bindingadapters.r;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f32577d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f32578e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, String str, in.swiggy.android.dls.imageloading.f fVar) {
        super(context, 0, str);
        context.getClass();
        fVar.getClass();
        this.f32578e = fVar;
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.r
    public final boolean a(Drawable drawable, Object obj, com.bumptech.glide.request.target.i iVar, DataSource dataSource, boolean z) {
        int i2 = this.f32577d;
        Object obj2 = this.f32578e;
        switch (i2) {
            case 0:
                new Handler(Looper.getMainLooper()).post(new androidx.core.provider.j(16, this.b, this, drawable));
                super.a(drawable, obj, iVar, dataSource, z);
                break;
            case 1:
                ((in.swiggy.android.dls.imageloading.f) obj2).j();
                super.a(drawable, obj, iVar, dataSource, z);
                break;
            default:
                ImageView imageView = (ImageView) obj2;
                int intrinsicWidth = (drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * imageView.getHeight();
                new Handler(Looper.getMainLooper()).post(new o2(imageView.getContext(), imageView, drawable, intrinsicWidth, 3));
                super.a(drawable, obj, iVar, dataSource, z);
                break;
        }
        return false;
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.r, com.bumptech.glide.request.f
    public boolean i(GlideException glideException, Object obj, com.bumptech.glide.request.target.i iVar, boolean z) {
        switch (this.f32577d) {
            case 0:
                super.i(glideException, obj, iVar, z);
                new Handler(Looper.getMainLooper()).post(new com.google.common.util.concurrent.h(29, this.b, this));
                return true;
            case 1:
                super.i(glideException, obj, iVar, z);
                in.swiggy.android.dls.imageloading.f fVar = (in.swiggy.android.dls.imageloading.f) this.f32578e;
                Log.getStackTraceString(glideException);
                fVar.M();
                return true;
            default:
                return super.i(glideException, obj, iVar, z);
        }
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.r, com.bumptech.glide.request.f
    public final /* bridge */ /* synthetic */ boolean k(Object obj, Object obj2, com.bumptech.glide.request.target.i iVar, DataSource dataSource, boolean z) {
        switch (this.f32577d) {
            case 0:
                a((Drawable) obj, obj2, iVar, dataSource, z);
                break;
            case 1:
                a((Drawable) obj, obj2, iVar, dataSource, z);
                break;
            default:
                a((Drawable) obj, obj2, iVar, dataSource, z);
                break;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, String str, in.swiggy.android.dls.imageloading.b bVar) {
        super(context, 0, str);
        context.getClass();
        this.f32578e = bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, ImageView imageView, Context context) {
        super(context, 0, str);
        this.f32578e = imageView;
        context.getClass();
    }
}
