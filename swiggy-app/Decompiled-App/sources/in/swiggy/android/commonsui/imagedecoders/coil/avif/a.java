package in.swiggy.android.commonsui.imagedecoders.coil.avif;

import android.content.Context;
import android.content.res.Resources;
import coil.decode.g;
import coil.decode.h;
import coil.fetch.l;
import coil.request.n;
import com.bumptech.glide.c;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32273a;

    public a(Context context) {
        context.getClass();
        this.f32273a = context;
    }

    @Override // coil.decode.g
    public final h a(l lVar, n nVar, coil.g gVar) {
        lVar.getClass();
        nVar.getClass();
        Context context = this.f32273a;
        c cVarA = c.a(context);
        cVarA.getClass();
        Resources resources = context.getResources();
        resources.getClass();
        return new b(cVarA, lVar, resources);
    }
}
