package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin;

import android.app.Activity;
import android.location.Location;
import androidx.camera.core.impl.i0;
import com.google.android.gms.internal.location.zzbp;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends LocationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f65756a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f65757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65758d;

    public h(Activity activity, i iVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        this.f65756a = activity;
        this.b = iVar;
        this.f65757c = str;
        this.f65758d = swiggyLynxWebView;
    }

    @Override // com.google.android.gms.location.LocationCallback
    public final void onLocationResult(LocationResult locationResult) {
        Location location;
        locationResult.getClass();
        List list = locationResult.f21123a;
        if (list.get(0) == null || (location = (Location) list.get(0)) == null) {
            return;
        }
        int i2 = com.google.android.gms.location.d.f21146a;
        new zzbp(this.f65756a).removeLocationUpdates(this).addOnCompleteListener(new i0(this.b, location, this.f65757c, this.f65758d));
    }
}
