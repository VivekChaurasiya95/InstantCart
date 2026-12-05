package in.swiggy.android.discovery.services;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionActivity;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42402a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nudge f42403c;

    public /* synthetic */ j(o oVar, Nudge nudge, int i2) {
        this.f42402a = i2;
        this.b = oVar;
        this.f42403c = nudge;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42402a;
        Nudge nudge = this.f42403c;
        o oVar = this.b;
        switch (i2) {
            case 0:
                dagger.a aVar = oVar.f42414g;
                ((in.swiggy.android.analytics.interfaces.a) aVar.get()).d(((in.swiggy.android.analytics.interfaces.a) aVar.get()).f(9999, "smart-nudges-hc", "click-cta-smart-nudge-subtle", nudge.f60502h, o.C(nudge)));
                if (oVar.E() != null) {
                    Fragment fragment = oVar.f42409a;
                    fragment.getClass();
                    Intent intent = new Intent(fragment.getActivity(), (Class<?>) LatLngCorrectionActivity.class);
                    String str = LatLngCorrectionActivity.t;
                    intent.putExtra("LatLngCorrectionActivity.nudge", nudge);
                    fragment.startActivity(intent);
                }
                break;
            default:
                dagger.a aVar2 = oVar.f42411d;
                ((in.swiggy.android.nudgeFramework.d) aVar2.get()).d(nudge.f60496a);
                ((in.swiggy.android.nudgeFramework.d) aVar2.get()).f60514c = false;
                LifecycleOwner lifecycleOwner = oVar.f42409a;
                in.swiggy.android.feature.address.smartNudges.a aVar3 = lifecycleOwner instanceof in.swiggy.android.feature.address.smartNudges.a ? (in.swiggy.android.feature.address.smartNudges.a) lifecycleOwner : null;
                if (aVar3 != null) {
                    aVar3.F0();
                }
                Object obj = oVar.f42413f.get();
                obj.getClass();
                in.swiggy.android.overlay.data.g gVar = new in.swiggy.android.overlay.data.g(OverlayType.SMART_ADDRESS_NUDGE, OverlayRemovalState.ALL_SCREENS);
                String str2 = in.swiggy.android.overlay.handler.b.f61314k;
                ((in.swiggy.android.overlay.handler.b) obj).a(gVar, false);
                break;
        }
        return Unit.f87273a;
    }
}
