package in.swiggy.android.widgetitem.dishfirst;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79444a;
    public final /* synthetic */ h b;

    public /* synthetic */ d(h hVar, int i2) {
        this.f79444a = i2;
        this.b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.camera.view.c cVar;
        in.swiggy.android.listingkit.handlers.a aVar;
        int i2 = this.f79444a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                hVar.Q0();
                int i3 = hVar.F.b;
                if (i3 > 0 && (aVar = hVar.f79454f) != null) {
                    aVar.Q0(hVar.R0());
                }
                if (hVar.D) {
                    cVar = hVar.f79461m;
                    if (cVar != null) {
                        cVar.b(hVar);
                    }
                    hVar.D = false;
                } else if (i3 == 0 && ((in.swiggy.android.commons.utils.contextservice.b) hVar.M0()).r() == BusinessLine.Food && com.bumptech.glide.d.g0(hVar.f79458j)) {
                    String value = hVar.o.getValue("xp_enable_customisation_half_card_instant_commit");
                    if (value == null) {
                        value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                    }
                    if (com.facebook.appevents.j.O(value, false)) {
                        cVar = hVar.f79461m;
                        if (cVar != null) {
                            cVar.b(hVar);
                        }
                        hVar.D = false;
                    }
                }
                break;
            default:
                hVar.K.f(hVar.T0());
                break;
        }
        return Unit.f87273a;
    }
}
