package g;

import android.content.Context;
import android.util.Pair;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f27451k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f27452l;

    public c(Context context, AppInfo appInfo) throws AuthError {
        super(context, appInfo);
        if (appInfo == null) {
            throw new AuthError("Appinfo can not be null to make an OAuthTokenRequest", AuthError.ERROR_TYPE.ERROR_UNKNOWN);
        }
        this.f27451k = appInfo.b;
        this.f27452l = appInfo.f14797e;
    }

    @Override // g.e
    public final String l() {
        return "/auth/o2/token";
    }

    @Override // g.e
    public final ArrayList m() {
        return new ArrayList();
    }

    @Override // g.e
    public final ArrayList n() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("grant_type", r()));
        arrayList.add(new Pair(PaymentConstants.CLIENT_ID, this.f27452l));
        arrayList.addAll(q());
        return arrayList;
    }

    public abstract ArrayList q();

    public abstract String r();
}
