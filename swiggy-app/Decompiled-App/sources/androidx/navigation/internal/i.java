package androidx.navigation.internal;

import androidx.camera.camera2.internal.l;
import androidx.navigation.v;
import defpackage.w;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11037a;
    public final /* synthetic */ String b;

    public /* synthetic */ i(String str, int i2) {
        this.f11037a = i2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f11037a;
        String str = this.b;
        switch (i2) {
            case 0:
                v vVar = new v();
                vVar.e(str);
                return vVar.a();
            case 1:
                return w.D("Core_EventHandler shouldTrackEvent(): ", str, " is not whitelisted in gdpr");
            case 2:
                return w.D("Core_EventHandler shouldTrackEvent(): ", str, " event is blacklisted");
            case 3:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler getUniversalLinkParams(): param available, campaignInfo = ".concat(str);
            case 4:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler processIntent(): extracted params " + ((Object) in.swiggy.android.nux.loginlimit.h.a0(str));
            case 5:
                return w.D("Core_Properties processObjectAttribute() : Passed datatype for ", str, " isn't supported.");
            case 6:
                return "Core_BatchHelper getBatchData() : encoded batch: ".concat(str);
            case 7:
                return "Core_SyncHandler scheduleAppCloseSync() : Sync Type - ".concat(str);
            case 8:
                return w.k("Core_RemoteConfigHandler loadConfig() : Stored Config: ", str);
            case 9:
                return w.k("Core_CoreRepository syncReports() : Syncing reports: requestId: ", str);
            case 10:
                return w.k("Core_Utils getSha256ForString() : Hashing with SHA-256 failed for ", str);
            case 11:
                return w.k("Core_Utils isIsoDate() : Not an ISO Date String ", str);
            case 12:
                return l.o(str, " ------Start of bundle extras------");
            default:
                return l.o(str, " -------End of bundle extras-------");
        }
    }

    public /* synthetic */ i(String str, int i2, Object obj) {
        this.f11037a = i2;
        this.b = str;
    }
}
