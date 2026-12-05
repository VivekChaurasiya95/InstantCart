package g;

import android.content.Context;
import android.util.Pair;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f27470m;
    public final String n;
    public final String o;

    public k(String str, String str2, String str3, AppInfo appInfo, Context context) {
        super(context, appInfo);
        this.f27470m = str;
        this.n = str3;
        this.o = str2;
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final q a(androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
        return new l(jVar, this.f27451k);
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final void i() {
    }

    @Override // g.c
    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("code", this.f27470m));
        arrayList.add(new Pair("redirect_uri", this.n));
        arrayList.add(new Pair("code_verifier", this.o));
        return arrayList;
    }

    @Override // g.c
    public final String r() {
        return "authorization_code";
    }
}
