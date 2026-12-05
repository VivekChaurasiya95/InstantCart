package defpackage;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdvertisingIdClient f12951a;

    public c0(Context context) {
        context.getClass();
        this.f12951a = new AdvertisingIdClient(context.getApplicationContext(), 30000L, false);
    }
}
