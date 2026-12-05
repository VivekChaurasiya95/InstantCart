package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.work.impl.model.p;
import com.google.android.gms.internal.location.zzbp;
import com.google.android.gms.internal.location.zzce;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsStates;
import com.google.android.gms.tasks.Task;
import in.swiggy.android.permission.j;
import in.swiggy.android.searchpagecommons.l;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65728a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f65729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65730d;

    public /* synthetic */ e(i iVar, String str, SwiggyLynxWebView swiggyLynxWebView, int i2) {
        this.f65728a = i2;
        this.b = iVar;
        this.f65729c = str;
        this.f65730d = swiggyLynxWebView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LocationSettingsStates locationSettingsStates;
        switch (this.f65728a) {
            case 0:
                j jVar = (j) obj;
                boolean zE = Intrinsics.e(jVar, in.swiggy.android.permission.g.f62162a);
                String str = this.f65729c;
                SwiggyLynxWebView swiggyLynxWebView = this.f65730d;
                if (zE) {
                    ArrayList arrayList = new ArrayList();
                    LocationRequest locationRequestA = LocationRequest.a();
                    com.google.android.gms.location.g.a(100);
                    locationRequestA.f21111a = 100;
                    locationRequestA.f21112c = 0L;
                    locationRequestA.y1(0L);
                    locationRequestA.f21115f = 1;
                    arrayList.add(locationRequestA);
                    i iVar = this.b;
                    AppCompatActivity appCompatActivity = iVar.f65759f;
                    int i2 = com.google.android.gms.location.d.f21146a;
                    Task taskCheckLocationSettings = new zzce((Activity) appCompatActivity).checkLocationSettings(new LocationSettingsRequest(arrayList, false, false));
                    taskCheckLocationSettings.getClass();
                    taskCheckLocationSettings.g(new l(new e(iVar, str, swiggyLynxWebView, 1), 12));
                    taskCheckLocationSettings.d(new l(iVar, 10));
                    if (appCompatActivity != null) {
                        new zzbp((Activity) appCompatActivity).getLastLocation().c(appCompatActivity, new in.swiggy.android.perfkit.perfprofiling.network.a(11));
                    }
                } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i)) {
                    com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, new com.swiggy.lynx.plugin.core.locationrequest.f(-1.0d, -1.0d), com.swiggy.lynx.plugin.core.locationrequest.f.Companion.serializer(), 2);
                } else if (!(jVar instanceof in.swiggy.android.permission.f)) {
                    p.j();
                    return null;
                }
                return Unit.f87273a;
            default:
                com.google.android.gms.location.e eVar = (com.google.android.gms.location.e) obj;
                i iVar2 = this.b;
                AppCompatActivity appCompatActivity2 = iVar2.f65759f;
                if (appCompatActivity2 != null && eVar != null && (locationSettingsStates = eVar.f21147a.b) != null && (locationSettingsStates.f21129d || locationSettingsStates.f21130e)) {
                    int i3 = com.google.android.gms.location.d.f21146a;
                    new zzbp((Activity) appCompatActivity2).getLastLocation().f(appCompatActivity2, new l(new androidx.compose.animation.core.a(iVar2, this.f65729c, this.f65730d, appCompatActivity2, 28), 11));
                }
                return Unit.f87273a;
        }
    }
}
