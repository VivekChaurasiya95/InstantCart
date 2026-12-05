package in.swiggy.android.utils.croutons;

import com.payu.otpparser.d;
import defpackage.e;
import in.swiggy.android.mvvm.home.viewmodel.t;
import in.swiggy.android.overlays.network.g;
import in.swiggy.android.overlays.network.h;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f68011a;

    public b(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f68011a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(h hVar, ContinuationImpl continuationImpl) {
        OverlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1 overlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1;
        if (continuationImpl instanceof OverlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1) {
            overlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1 = (OverlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1) continuationImpl;
            int i2 = overlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1.f68008d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                overlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1.f68008d = i2 - Integer.MIN_VALUE;
            } else {
                overlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1 = new OverlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1(this, continuationImpl);
            }
        } else {
            overlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1 = new OverlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1(this, continuationImpl);
        }
        Object objC = overlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = overlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1.f68008d;
        String string = null;
        if (i3 == 0) {
            l.b(objC);
            if (hVar == null) {
                return Unit.f87273a;
            }
            if (hVar instanceof g) {
                overlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1.f68006a = hVar;
                overlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1.f68008d = 1;
                objC = in.swiggy.android.overlays.utils.a.c(hVar, overlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                string = hVar.toString();
            }
            if (string != null) {
                in.swiggy.android.analytics.interfaces.a aVar = this.f68011a;
                aVar.a(aVar.t("HUD-related_screen", "overlay-api-response", string, 9999));
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hVar = overlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1.f68006a;
        l.b(objC);
        List list = (List) objC;
        CroutonSource croutonSourceB = in.swiggy.android.overlays.utils.a.b(hVar);
        if (croutonSourceB == CroutonSource.OVERLAYS || croutonSourceB == CroutonSource.PERSISTENT_STORAGE) {
            in.swiggy.android.overlays.trackCrouton.logs.h hVar2 = new in.swiggy.android.overlays.trackCrouton.logs.h(d.R(list, new t(18)), croutonSourceB.name());
            kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
            aVar2.getClass();
            string = aVar2.d(in.swiggy.android.overlays.trackCrouton.logs.h.Companion.serializer(), hVar2);
        }
        if (string != null) {
            in.swiggy.android.analytics.interfaces.a aVar3 = this.f68011a;
            aVar3.a(aVar3.t("HUD-related_screen", "overlay-api-response", string, 9999));
        }
        return Unit.f87273a;
    }
}
