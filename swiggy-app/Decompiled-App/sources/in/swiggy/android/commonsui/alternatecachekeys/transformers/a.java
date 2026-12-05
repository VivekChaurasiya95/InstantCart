package in.swiggy.android.commonsui.alternatecachekeys.transformers;

import android.text.TextUtils;
import com.bumptech.glide.load.model.m;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.q;
import in.swiggy.android.commons.utils.f0;
import kotlin.text.x;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements f0 {
    public static final a b = new a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f32092c = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32093a;

    public /* synthetic */ a(int i2) {
        this.f32093a = i2;
    }

    @Override // in.swiggy.android.commons.utils.f0
    public final com.bumptech.glide.load.d a(m mVar) {
        switch (this.f32093a) {
            case 0:
                mVar.getClass();
                String strC = mVar.c();
                strC.getClass();
                return new m(x.t(strC, "f_avif", "f_webp", true));
            default:
                mVar.getClass();
                String strC2 = mVar.c();
                strC2.getClass();
                String strT = x.t(strC2, "media-assets.swiggy.com", "res.cloudinary.com", true);
                q qVar = n.Y0;
                if (TextUtils.isEmpty(strT)) {
                    com.google.gson.internal.c.t("Must not be null or empty");
                    return null;
                }
                com.bumptech.glide.e.h(qVar, "Argument must not be null");
                return new m(x.t(strT, "f_avif", "f_webp", true));
        }
    }
}
