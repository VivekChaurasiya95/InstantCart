package g;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f27475k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f27476l;

    public o(Context context, Bundle bundle, AppInfo appInfo, String str) {
        super(context, appInfo);
        this.f27475k = str;
        if (bundle != null) {
            this.f27476l = bundle.getBoolean(AuthzConstants.BUNDLE_KEY.SANDBOX.val, false);
        }
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final q a(androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
        return new p(jVar);
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final void i() {
    }

    @Override // g.e
    public final String l() {
        return "/user/profile";
    }

    @Override // g.e
    public final ArrayList m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("Authorization", "Bearer " + this.f27475k));
        return arrayList;
    }

    @Override // g.e
    public final ArrayList n() {
        return new ArrayList();
    }

    @Override // g.e
    public final boolean o() {
        return this.f27476l;
    }
}
