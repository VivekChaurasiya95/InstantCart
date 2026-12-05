package in.swiggy.android.tejas.feature.tracking.transformers;

import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.tracking.model.consumable.EtaStatus;
import in.swiggy.android.tejas.feature.tracking.model.network.d;
import in.swiggy.android.tejas.feature.tracking.model.network.e;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    public static in.swiggy.android.tejas.feature.tracking.model.consumable.a a(e eVar) {
        EtaStatus etaStatus;
        eVar.getClass();
        Integer etaInMinutes = eVar.getEtaInMinutes();
        d etaDetails = eVar.getEtaDetails();
        String text = etaDetails != null ? etaDetails.getText() : null;
        d etaDetails2 = eVar.getEtaDetails();
        String bgColor = etaDetails2 != null ? etaDetails2.getBgColor() : null;
        d etaDetails3 = eVar.getEtaDetails();
        String status = etaDetails3 != null ? etaDetails3.getStatus() : null;
        if (status == null) {
            etaStatus = EtaStatus.NONE;
        } else {
            int iHashCode = status.hashCode();
            if (iHashCode != -2026635966) {
                if (iHashCode != -578269907) {
                    if (iHashCode == 65740611 && status.equals(in.swiggy.android.tejas.feature.tracking.e.EARLY)) {
                        etaStatus = EtaStatus.EARLY;
                    } else {
                        etaStatus = EtaStatus.NONE;
                    }
                } else if (status.equals(in.swiggy.android.tejas.feature.tracking.e.ON_TIME)) {
                    etaStatus = EtaStatus.ON_TIME;
                } else {
                    etaStatus = EtaStatus.NONE;
                }
            } else if (status.equals(in.swiggy.android.tejas.feature.tracking.e.DELAYED)) {
                etaStatus = EtaStatus.DELAYED;
            } else {
                etaStatus = EtaStatus.NONE;
            }
        }
        d etaDetails4 = eVar.getEtaDetails();
        return new in.swiggy.android.tejas.feature.tracking.model.consumable.a(text, bgColor, etaInMinutes, etaStatus, etaDetails4 != null ? etaDetails4.getTopLabelEta() : null);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((e) obj);
    }
}
