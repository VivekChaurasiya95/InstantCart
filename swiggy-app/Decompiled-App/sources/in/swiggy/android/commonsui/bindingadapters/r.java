package in.swiggy.android.commonsui.bindingadapters;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import kotlin.Pair;
import kotlin.collections.o0;

/* JADX INFO: loaded from: classes4.dex */
public class r implements com.bumptech.glide.request.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32205a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32206c;

    public r(Context context, int i2, String str) {
        this.f32205a = i2;
        switch (i2) {
            case 1:
                this.b = context;
                this.f32206c = str;
                break;
            default:
                context.getClass();
                this.b = context;
                this.f32206c = str;
                break;
        }
    }

    public boolean a(Drawable drawable, Object obj, com.bumptech.glide.request.target.i iVar, DataSource dataSource, boolean z) {
        in.swiggy.android.commons.utils.w.e("GlideRequestListener", " -> " + (dataSource != null ? dataSource.name() : null));
        String str = this.f32206c;
        if (str != null) {
            in.swiggy.android.commonsui.glide.preload.monitor.b.a(str);
        }
        in.swiggy.android.commonsui.utils.glide.a.b(drawable, str);
        return false;
    }

    @Override // com.bumptech.glide.request.f
    public boolean i(GlideException glideException, Object obj, com.bumptech.glide.request.target.i iVar, boolean z) {
        int i2 = this.f32205a;
        Context context = this.b;
        switch (i2) {
            case 0:
                SharedPreferences sharedPreferencesU = com.facebook.appevents.cloudbridge.c.u(context);
                if (glideException != null) {
                    com.facebook.appevents.cloudbridge.c.f(sharedPreferencesU, "image_load_failure", "GlideRequestListener-onLoadFailed", o0.b(new Pair("", glideException.getMessage())));
                }
                break;
            default:
                SharedPreferences sharedPreferencesU2 = com.facebook.appevents.cloudbridge.c.u(context);
                if (glideException != null) {
                    com.facebook.appevents.cloudbridge.c.f(sharedPreferencesU2, "image_load_failure", "GlideRequestListener-onLoadFailed", o0.b(new Pair("", glideException.getMessage())));
                }
                break;
        }
        return false;
    }

    @Override // com.bumptech.glide.request.f
    public boolean k(Object obj, Object obj2, com.bumptech.glide.request.target.i iVar, DataSource dataSource, boolean z) {
        switch (this.f32205a) {
            case 0:
                a((Drawable) obj, obj2, iVar, dataSource, z);
                break;
            default:
                Drawable drawable = (Drawable) obj;
                in.swiggy.android.commons.utils.w.e("GlideRequestListenerWithPreload", " -> " + (dataSource != null ? dataSource.name() : null));
                String str = this.f32206c;
                if (str != null) {
                    in.swiggy.android.commonsui.glide.preload.monitor.b.a(str);
                }
                in.swiggy.android.commonsui.utils.glide.a.b(drawable, str);
                Context context = this.b;
                com.bumptech.glide.c.b(context).f(context).t(str).a(((com.bumptech.glide.request.g) new com.bumptech.glide.request.g().g(com.bumptech.glide.load.engine.o.b)).C(new com.bumptech.glide.signature.d(String.valueOf(str)))).Z();
                break;
        }
        return false;
    }
}
