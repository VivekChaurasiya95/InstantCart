package in.swiggy.android.track.v4.service;

import android.content.Intent;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.track.activities.TrackOrderActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f67134a;

    public /* synthetic */ a(d dVar) {
        this.f67134a = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strT;
        ((String) obj).getClass();
        d dVar = this.f67134a;
        in.swiggy.android.track.v4.repository.e eVar = dVar.f67145f;
        String str = eVar.f66964a;
        in.swiggy.android.commoninterfaces.l lVar = dVar.f67146g;
        int i2 = c.f67138a[eVar.b.ordinal()];
        if (i2 != 1) {
            strT = i2 != 2 ? ((in.swiggy.android.feature.web.a) lVar).q : ((in.swiggy.android.feature.web.a) lVar).q;
        } else {
            strT = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) dVar.f67147h).a()) ? kotlin.text.x.t(((in.swiggy.android.feature.web.a) lVar).u, "{order_param}", "toing_order", false) : ((in.swiggy.android.feature.web.a) lVar).q;
        }
        String strO = androidx.camera.camera2.internal.l.o(strT, str);
        TrackOrderActivity trackOrderActivity = dVar.f67141a;
        LynxData lynxData = new LynxData(strO, false, 0, null, null, null, false, null, 254, null);
        int requestCode = lynxData.getRequestCode();
        Intent intent = new Intent(trackOrderActivity, (Class<?>) LynxActivity.class);
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            trackOrderActivity.startActivity(intent, null);
        } else {
            trackOrderActivity.startActivityForResult(intent, requestCode, null);
        }
        return Unit.f87273a;
    }
}
