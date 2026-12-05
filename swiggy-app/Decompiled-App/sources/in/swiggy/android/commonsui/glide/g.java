package in.swiggy.android.commonsui.glide;

import android.content.Context;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.resource.bitmap.n;
import com.facebook.appevents.j;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends com.bumptech.glide.request.g {
    public g(Context context, boolean z) {
        context.getClass();
        if (j.C(Boolean.valueOf(z))) {
            DecodeFormat decodeFormat = DecodeFormat.PREFER_ARGB_8888;
            com.bumptech.glide.e.g(decodeFormat);
            B(n.f15419f, decodeFormat).B(com.bumptech.glide.load.resource.gif.f.f15486a, decodeFormat);
        }
    }
}
