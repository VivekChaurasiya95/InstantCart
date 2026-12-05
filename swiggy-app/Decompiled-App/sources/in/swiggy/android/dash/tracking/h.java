package in.swiggy.android.dash.tracking;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.work.impl.model.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41272a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f41272a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f41272a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                n nVarY1 = ((TrackingFragment) obj2).y1();
                jVar.getClass();
                String str = (String) nVarY1.D0.getValue();
                if (str != null && !StringsKt.T(str)) {
                    in.swiggy.android.dash.tracking.status.a aVar = nVarY1.K;
                    boolean z = jVar instanceof in.swiggy.android.permission.g;
                    aVar.getClass();
                    boolean zO = com.facebook.appevents.j.O(aVar.b.getValue("use_dial_intent_android"), true);
                    Uri uri = Uri.parse("tel:" + StringsKt.u0(str).toString());
                    if (!zO && z) {
                        Context f30397e = aVar.f41340a.getF30397e();
                        if (f30397e != null) {
                            f30397e.startActivity(new Intent("android.intent.action.CALL", uri));
                        }
                    } else {
                        uri.getClass();
                        aVar.a(uri);
                    }
                }
                return Unit.f87273a;
            case 1:
                TrackingFragment trackingFragment = (TrackingFragment) obj2;
                String str2 = (String) obj;
                if (str2 != null && !StringsKt.T(str2)) {
                    trackingFragment.Y.f62154d.invoke();
                }
                return Unit.f87273a;
            default:
                ObservableBoolean observableBoolean = ((f) obj2).F;
                in.swiggy.android.dash.tracking.map.g gVar = (in.swiggy.android.dash.tracking.map.g) obj;
                if (gVar instanceof in.swiggy.android.dash.tracking.map.e) {
                    observableBoolean.f(false);
                } else {
                    if (!(gVar instanceof in.swiggy.android.dash.tracking.map.f)) {
                        p.j();
                        return null;
                    }
                    observableBoolean.f(true);
                }
                return Unit.f87273a;
        }
    }
}
