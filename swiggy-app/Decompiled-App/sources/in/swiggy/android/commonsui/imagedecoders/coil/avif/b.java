package in.swiggy.android.commonsui.imagedecoders.coil.avif;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import coil.decode.e;
import coil.decode.h;
import coil.decode.m;
import coil.fetch.l;
import com.bumptech.glide.c;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.bitmap.n;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.coroutines.d;
import okio.BufferedSource;
import okio.e0;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f32274a;
    public final Resources b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.integration.avif.b f32275c;

    public b(c cVar, l lVar, Resources resources) {
        this.f32274a = lVar;
        this.b = resources;
        this.f32275c = new com.bumptech.glide.integration.avif.b(cVar.f14981c.a().e(), new com.bumptech.glide.integration.avif.a(cVar.f14980a), cVar.f14982d);
    }

    @Override // coil.decode.h
    public final Object a(d dVar) {
        InputStream inputStreamV1;
        c0 c0VarC;
        m mVar = this.f32274a.f13205a;
        e0 e0VarE1 = mVar.e1();
        if (e0VarE1 != null) {
            inputStreamV1 = new FileInputStream(e0VarE1.toFile());
        } else {
            BufferedSource bufferedSourceD = mVar.d();
            inputStreamV1 = bufferedSourceD != null ? bufferedSourceD.v1() : null;
        }
        if (inputStreamV1 != null) {
            g gVar = new g();
            gVar.b.put(n.f15419f, DecodeFormat.PREFER_ARGB_8888);
            try {
                c0VarC = ((com.bumptech.glide.integration.avif.a) this.f32275c.f15087d).c(com.bumptech.glide.util.b.b(inputStreamV1), gVar);
            } catch (Exception unused) {
                c0VarC = null;
            }
            if (c0VarC != null) {
                return new e(new BitmapDrawable(this.b, (Bitmap) ((com.bumptech.glide.load.resource.bitmap.d) c0VarC).b), true);
            }
        }
        return null;
    }
}
