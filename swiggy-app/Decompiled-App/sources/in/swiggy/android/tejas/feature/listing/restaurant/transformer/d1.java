package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.MarkerType;
import com.swiggy.presentation.food.v2.RxPersonalizedMarker;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarker;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarkerType;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class d1 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RxPersonalisationMarkerType rxPersonalisationMarkerType;
        RxPersonalizedMarker rxPersonalizedMarker = (RxPersonalizedMarker) obj;
        rxPersonalizedMarker.getClass();
        String text = rxPersonalizedMarker.getText();
        MarkerType marker_type = rxPersonalizedMarker.getMarker_type();
        Iterator it = RxPersonalisationMarkerType.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                rxPersonalisationMarkerType = RxPersonalisationMarkerType.MARKER_TYPE_INVALID;
                break;
            }
            rxPersonalisationMarkerType = (RxPersonalisationMarkerType) it.next();
            marker_type.getClass();
        } while (!Intrinsics.e(marker_type instanceof MarkerType.Unrecognized ? "UNRECOGNIZED" : marker_type.toString(), rxPersonalisationMarkerType.name()));
        String deeplink = rxPersonalizedMarker.getDeeplink();
        if (StringsKt.T(deeplink)) {
            deeplink = null;
        }
        String left_icon_id = rxPersonalizedMarker.getLeft_icon_id();
        String str = !StringsKt.T(left_icon_id) ? left_icon_id : null;
        String info_icon_id = rxPersonalizedMarker.getInfo_icon_id();
        String str2 = !StringsKt.T(info_icon_id) ? info_icon_id : null;
        String background_color = rxPersonalizedMarker.getBackground_color();
        String str3 = !StringsKt.T(background_color) ? background_color : null;
        String lottie_url = rxPersonalizedMarker.getLottie_url();
        return new RxPersonalisationMarker(text, rxPersonalisationMarkerType, deeplink, str, str2, str3, !StringsKt.T(lottie_url) ? lottie_url : null);
    }
}
