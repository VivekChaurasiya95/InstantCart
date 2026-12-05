package g;

import android.content.Context;
import android.util.Pair;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.ArrayList;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f27469k;

    public i(Context context, AppInfo appInfo, String str) {
        super(context, appInfo);
        this.f27469k = str;
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final q a(androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
        return new j(jVar);
    }

    @Override // com.amazon.identity.auth.device.endpoint.AbstractHTTPSRequest
    public final void i() {
    }

    @Override // g.e
    public final String l() {
        return "/auth/relyingPartyLogout";
    }

    @Override // g.e
    public final ArrayList n() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("token_type", "bearer"));
        arrayList.add(new Pair(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, this.f27469k));
        return arrayList;
    }
}
