package g;

import android.content.Context;
import android.util.Pair;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.token.RefreshAtzToken;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RefreshAtzToken f27471m;

    public m(Context context, RefreshAtzToken refreshAtzToken, AppInfo appInfo) {
        super(context, appInfo);
        this.f27471m = refreshAtzToken;
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final q a(androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
        return new n(jVar, this.f27451k);
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final void i() {
        this.f27471m.getClass();
    }

    @Override // g.c
    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("refresh_token", this.f27471m.f14804c));
        return arrayList;
    }

    @Override // g.c
    public final String r() {
        return "refresh_token";
    }
}
