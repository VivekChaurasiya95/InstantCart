package in.swiggy.android.track.v4.service.extension.maps;

import android.graphics.Bitmap;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.track.i;
import in.swiggy.android.track.v4.service.s;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f67237a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.data.mapwidget.model.a f67238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.maps.model.e f67239d;

    public /* synthetic */ b(com.google.android.gms.maps.model.e eVar, in.swiggy.android.track.v4.data.mapwidget.model.a aVar, s sVar, Function1 function1) {
        this.f67237a = function1;
        this.b = sVar;
        this.f67238c = aVar;
        this.f67239d = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        com.google.android.gms.maps.model.e eVar;
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        Function1 function1 = this.f67237a;
        if (function1 != null) {
            function1.invoke(bitmap);
        }
        s sVar = this.b;
        Bitmap bitmapU = com.payu.crashlogger.e.u(sVar, bitmap, sVar.t ? null : this.f67238c.b, i.other_pin);
        if (bitmapU != null && (eVar = this.f67239d) != null) {
            try {
                eVar.d(in.swiggy.android.widget.clustercard.di.a.o(bitmapU));
            } catch (Exception e2) {
                w.l("TrackMapHandlerService", e2);
            }
        }
        return Unit.f87273a;
    }
}
