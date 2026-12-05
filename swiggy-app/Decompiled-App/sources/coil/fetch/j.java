package coil.fetch;

import android.net.Uri;
import coil.request.n;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f13199a;
    public final Lazy b;

    public j(Lazy lazy, Lazy lazy2) {
        this.f13199a = lazy;
        this.b = lazy2;
    }

    @Override // coil.fetch.g
    public final h a(Object obj, n nVar, coil.g gVar) {
        Uri uri = (Uri) obj;
        if (Intrinsics.e(uri.getScheme(), "http") || Intrinsics.e(uri.getScheme(), "https")) {
            return new k(uri.toString(), nVar, this.f13199a, this.b);
        }
        return null;
    }
}
