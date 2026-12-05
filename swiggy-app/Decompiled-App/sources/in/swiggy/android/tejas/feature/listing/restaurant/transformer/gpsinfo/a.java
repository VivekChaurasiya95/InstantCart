package in.swiggy.android.tejas.feature.listing.restaurant.transformer.gpsinfo;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.GeneralPurposeInfo;
import com.swiggy.presentation.food.v2.GeneralPurposeInnerInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.CtaData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DeeplinkData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.StaffTemperatureData;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c deeplinkDataTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c staffTemperatureDataTransformer;

    public a(g gVar, b bVar) {
        this.staffTemperatureDataTransformer = gVar;
        this.deeplinkDataTransformer = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0049 A[PHI: r0
  0x0049: PHI (r0v5 java.lang.Object) = (r0v9 java.lang.Object), (r0v10 java.lang.Object) binds: [B:19:0x0082, B:11:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [in.swiggy.android.tejas.commons.feature.listing.base.BaseCard] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Object obj2;
        GeneralPurposeInfo generalPurposeInfo = (GeneralPurposeInfo) obj;
        generalPurposeInfo.getClass();
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        if (generalPurposeInfo.equals(new GeneralPurposeInfo(r3, null, null, null, null, null, 63, null))) {
            return null;
        }
        if (x.q(generalPurposeInfo.getLink_type(), "STAFF_TEMPERATURE", true)) {
            in.swiggy.android.tejas.commons.transformers.c cVar = this.staffTemperatureDataTransformer;
            GeneralPurposeInnerInfo info = generalPurposeInfo.getInfo();
            if (info == null) {
                info = new GeneralPurposeInnerInfo(null, null, null, null, null, 31, null);
            }
            StaffTemperatureData staffTemperatureData = (StaffTemperatureData) cVar.transform(info);
            obj2 = staffTemperatureData;
            if (staffTemperatureData != null) {
                r3 = obj2;
            }
        } else if (x.q(generalPurposeInfo.getLink_type(), "DEEPLINK", true)) {
            in.swiggy.android.tejas.commons.transformers.c cVar2 = this.deeplinkDataTransformer;
            Cta link_cta = generalPurposeInfo.getLink_cta();
            if (link_cta == null) {
                link_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            DeeplinkData deeplinkData = (DeeplinkData) cVar2.transform(link_cta);
            obj2 = deeplinkData;
            if (deeplinkData != null) {
                r3 = obj2;
            }
        }
        return new CtaData(generalPurposeInfo.getText(), generalPurposeInfo.getFont_color(), generalPurposeInfo.getLink_type(), r3);
    }
}
