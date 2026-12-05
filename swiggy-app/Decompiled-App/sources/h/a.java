package h;

import android.content.Context;
import androidx.camera.camera2.internal.l;
import com.amazon.identity.auth.device.api.authorization.Region;
import com.amazon.identity.auth.device.api.authorization.SubRegion;
import com.amazon.identity.auth.device.authorization.Service;
import com.amazon.identity.auth.device.authorization.Stage;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f27484g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f27485h = new HashMap();
    public Service b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Region f27488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SubRegion f27489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27490f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Stage f27486a = Stage.PROD;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27487c = false;

    public a(Context context, AppInfo appInfo) {
        this.f27488d = Region.NA;
        this.f27488d = Region.valueOf(context.getSharedPreferences("com.amazon.lwa.LWASharedPreferences", 0).getString("com.amazon.lwa.regionMode", Region.AUTO.toString()));
        if (appInfo != null) {
            this.f27490f = appInfo.f14799g;
        }
    }

    public static String b(Service service, Stage stage, boolean z, Enum r4) {
        String string = service.toString();
        String string2 = stage.toString();
        String string3 = r4.toString();
        StringBuilder sb = new StringBuilder();
        sb.append(string);
        sb.append(CLConstants.DOT_SALT_DELIMETER);
        sb.append(string2);
        sb.append(CLConstants.DOT_SALT_DELIMETER);
        sb.append(z);
        return l.v(sb, CLConstants.DOT_SALT_DELIMETER, string3);
    }

    public static void c(Service service, Stage stage, boolean z, Region region, String str) {
        f27484g.put(b(service, stage, z, region), str);
        if (Region.AUTO == region || Service.PANDA != service) {
            return;
        }
        f27485h.put(str, region);
    }

    public final String a() {
        if (Region.AUTO == this.f27488d) {
            Region region = Region.NA;
            try {
                String str = this.f27490f;
                if (str != null) {
                    region = (Region) f27485h.get("https://" + new URL(str).getHost());
                }
            } catch (MalformedURLException unused) {
            }
            this.f27488d = region;
        }
        return (String) f27484g.get(b(this.b, this.f27486a, this.f27487c, this.f27488d));
    }
}
