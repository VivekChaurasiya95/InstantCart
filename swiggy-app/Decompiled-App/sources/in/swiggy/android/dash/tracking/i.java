package in.swiggy.android.dash.tracking;

import android.content.Intent;
import in.swiggy.android.dash.view.dialogs.DoubleActionDialog;
import in.swiggy.android.tejas.feature.timeline.model.DeInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41289a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41290c;

    public /* synthetic */ i(DoubleActionDialog doubleActionDialog, k kVar) {
        this.f41289a = 1;
        this.b = doubleActionDialog;
        this.f41290c = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String altMobile;
        int i2 = this.f41289a;
        Object obj = this.b;
        Object obj2 = this.f41290c;
        switch (i2) {
            case 0:
                ((k) obj2).invoke();
                ((DoubleActionDialog) obj).dismiss();
                break;
            case 1:
                ((DoubleActionDialog) obj).dismiss();
                ((k) obj2).invoke();
                break;
            case 2:
                n nVar = (n) obj2;
                in.swiggy.android.analytics.interfaces.a aVar = nVar.E0;
                aVar.d(aVar.t("go-guest-timeline", "share_link_timeline", nVar.n, 9999));
                TrackingService trackingService = nVar.H;
                trackingService.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", (String) obj);
                TrackingFragment trackingFragment = trackingService.f41206a;
                trackingFragment.startActivity(Intent.createChooser(intent, trackingFragment.getString(in.swiggy.android.dash.l.share_track_title)));
                break;
            default:
                TimelineState timelineState = (TimelineState) obj2;
                n nVar2 = (n) obj;
                DeInfo deInfo = timelineState.getDeInfo();
                if (deInfo == null || (altMobile = deInfo.getMobile()) == null) {
                    DeInfo deInfo2 = timelineState.getDeInfo();
                    altMobile = deInfo2 != null ? deInfo2.getAltMobile() : null;
                }
                if (altMobile != null) {
                    nVar2.C0.setValue(altMobile);
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i(int i2, Object obj, Object obj2) {
        this.f41289a = i2;
        this.f41290c = obj;
        this.b = obj2;
    }
}
