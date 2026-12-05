package in.swiggy.address.formV2.data;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class i {
    public static PoiLabellingXpVariant a(String str) {
        Object next;
        Iterator<E> it = PoiLabellingXpVariant.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((PoiLabellingXpVariant) next).getKey(), str));
        PoiLabellingXpVariant poiLabellingXpVariant = (PoiLabellingXpVariant) next;
        return poiLabellingXpVariant == null ? PoiLabellingXpVariant.CONTROL : poiLabellingXpVariant;
    }
}
