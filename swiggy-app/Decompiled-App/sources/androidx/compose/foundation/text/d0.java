package androidx.compose.foundation.text;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import in.swiggy.android.commonsui.glide.GlideModuleConfiguration;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okhttp3.CertificatePinner;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4683a = 0;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4685d;

    public /* synthetic */ d0(androidx.compose.ui.q qVar, androidx.compose.foundation.text.selection.p0 p0Var, androidx.compose.runtime.internal.f fVar, int i2) {
        this.b = qVar;
        this.f4684c = p0Var;
        this.f4685d = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2;
        int i3;
        List listJ;
        int i4 = this.f4683a;
        Object obj3 = this.f4685d;
        Object obj4 = this.f4684c;
        Object obj5 = this.b;
        switch (i4) {
            case 0:
                ((Integer) obj2).getClass();
                t0.f((androidx.compose.ui.q) obj5, (androidx.compose.foundation.text.selection.p0) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(385));
                return Unit.f87273a;
            default:
                com.bumptech.glide.j jVar = (com.bumptech.glide.j) obj5;
                Context context = (Context) obj4;
                com.bumptech.glide.c cVar = (com.bumptech.glide.c) obj3;
                com.bumptech.glide.load.engine.bitmap_recycle.b bVar = cVar.f14980a;
                List list = (List) obj;
                OkHttpClient.Builder builder = (OkHttpClient.Builder) obj2;
                int i5 = GlideModuleConfiguration.f32264a;
                list.getClass();
                builder.getClass();
                builder.interceptors().clear();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    builder.addInterceptor((Interceptor) it.next());
                }
                builder.certificatePinner(CertificatePinner.DEFAULT);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                builder.connectTimeout(10L, timeUnit);
                builder.readTimeout(10L, timeUnit);
                builder.writeTimeout(10L, timeUnit);
                OkHttpClient okHttpClientBuild = builder.build();
                if (com.facebook.appevents.j.O(in.swiggy.android.feature.logout.a.F(context).getString("key_cache_reuse_for_low_network", "true"), true)) {
                    i2 = 3;
                    listJ = kotlin.collections.a0.j(new in.swiggy.android.commonsui.alternatecachekeys.transformers.b(context, "res.cloudinary.com", true), new in.swiggy.android.commonsui.alternatecachekeys.transformers.b(context, "res.cloudinary.com", false), new in.swiggy.android.commonsui.alternatecachekeys.transformers.b(context, "media-assets.swiggy.com", true), new in.swiggy.android.commonsui.alternatecachekeys.transformers.b(context, "media-assets.swiggy.com", false), new in.swiggy.android.commonsui.alternatecachekeys.transformers.d(context, "res.cloudinary.com", true, 1), new in.swiggy.android.commonsui.alternatecachekeys.transformers.d(context, "res.cloudinary.com", false, 1), new in.swiggy.android.commonsui.alternatecachekeys.transformers.d(context, "media-assets.swiggy.com", true, 1), new in.swiggy.android.commonsui.alternatecachekeys.transformers.d(context, "media-assets.swiggy.com", false, 1), new in.swiggy.android.commonsui.alternatecachekeys.transformers.d(context, "res.cloudinary.com", true, 0), new in.swiggy.android.commonsui.alternatecachekeys.transformers.d(context, "res.cloudinary.com", false, 0), new in.swiggy.android.commonsui.alternatecachekeys.transformers.d(context, "media-assets.swiggy.com", true, 0), new in.swiggy.android.commonsui.alternatecachekeys.transformers.d(context, "media-assets.swiggy.com", false, 0));
                    i3 = 1;
                } else {
                    i2 = 3;
                    i3 = 1;
                    listJ = kotlin.collections.a0.j(in.swiggy.android.commonsui.alternatecachekeys.transformers.a.b, in.swiggy.android.commonsui.alternatecachekeys.transformers.a.f32092c);
                }
                jVar.k(new in.swiggy.android.commonsui.alternatecachekeys.a(okHttpClientBuild, listJ, new in.swiggy.android.apps.swiggy.a(i3)));
                Resources resources = context.getResources();
                resources.getClass();
                bVar.getClass();
                resources.getClass();
                bVar.getClass();
                androidx.work.impl.model.m mVar = new androidx.work.impl.model.m();
                mVar.f12634a = resources;
                mVar.b = bVar;
                jVar.j(com.caverock.androidsvg.q1.class, BitmapDrawable.class, mVar);
                com.bumptech.glide.load.engine.bitmap_recycle.h hVar = cVar.f14982d;
                hVar.getClass();
                bVar.getClass();
                jVar.b(com.caverock.androidsvg.q1.class, new com.bumptech.glide.load.resource.bitmap.b(hVar, bVar));
                jVar.d("legacy_append", InputStream.class, com.caverock.androidsvg.q1.class, new com.bumptech.glide.load.resource.bitmap.y(i2));
                return builder;
        }
    }

    public /* synthetic */ d0(com.bumptech.glide.j jVar, GlideModuleConfiguration glideModuleConfiguration, Context context, com.bumptech.glide.c cVar) {
        this.b = jVar;
        this.f4684c = context;
        this.f4685d = cVar;
    }
}
