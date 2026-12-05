package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.model.u;
import com.bumptech.glide.load.model.v;
import com.bumptech.glide.load.resource.bitmap.b0;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;

/* JADX INFO: loaded from: classes.dex */
public final class b implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15363a;
    public final Context b;

    public b(Context context, int i2) {
        this.f15363a = i2;
        switch (i2) {
            case 1:
                this.b = context.getApplicationContext();
                break;
            default:
                this.b = context.getApplicationContext();
                break;
        }
    }

    @Override // com.bumptech.glide.load.model.v
    public final boolean a(Object obj) {
        switch (this.f15363a) {
            case 0:
                Uri uri = (Uri) obj;
                return com.facebook.appevents.internal.e.K(uri) && !uri.getPathSegments().contains(CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO);
            default:
                Uri uri2 = (Uri) obj;
                return com.facebook.appevents.internal.e.K(uri2) && uri2.getPathSegments().contains(CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO);
        }
    }

    @Override // com.bumptech.glide.load.model.v
    public final u b(Object obj, int i2, int i3, g gVar) {
        Long l2;
        int i4 = this.f15363a;
        Context context = this.b;
        switch (i4) {
            case 0:
                Uri uri = (Uri) obj;
                if (i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || i2 > 512 || i3 > 384) {
                    return null;
                }
                return new u(new com.bumptech.glide.signature.d(uri), com.bumptech.glide.load.data.mediastore.b.f(context, uri));
            default:
                Uri uri2 = (Uri) obj;
                if (i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || i2 > 512 || i3 > 384 || (l2 = (Long) gVar.c(b0.f15399d)) == null || l2.longValue() != -1) {
                    return null;
                }
                return new u(new com.bumptech.glide.signature.d(uri2), com.bumptech.glide.load.data.mediastore.b.g(context, uri2));
        }
    }
}
