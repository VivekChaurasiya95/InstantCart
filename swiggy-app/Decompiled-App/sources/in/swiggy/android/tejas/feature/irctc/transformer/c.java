package in.swiggy.android.tejas.feature.irctc.transformer;

import com.swiggy.gandalf.widgets.v2.Address;
import com.swiggy.gandalf.widgets.v2.IRCTCHeader;
import com.swiggy.gandalf.widgets.v2.IrctcHeaderAction;
import com.swiggy.gandalf.widgets.v2.IrctcOrderMetaInfo;
import com.swiggy.gandalf.widgets.v2.Serviceability;
import com.swiggy.gandalf.widgets.v2.Station;
import in.swiggy.android.tejas.feature.irctc.model.h;
import in.swiggy.android.tejas.feature.irctc.model.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c irctcAddressTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c irctcHeaderCtaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c irctcOrderMetaDataTransformer;

    public c(a aVar, b bVar, g gVar) {
        this.irctcAddressTransformer = aVar;
        this.irctcHeaderCtaTransformer = bVar;
        this.irctcOrderMetaDataTransformer = gVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        IRCTCHeader iRCTCHeader = (IRCTCHeader) obj;
        iRCTCHeader.getClass();
        if (new IRCTCHeader(null, null, null, null, null, null, null, null, 255, null).equals(iRCTCHeader)) {
            return null;
        }
        String id = iRCTCHeader.getId();
        String background_color = iRCTCHeader.getBackground_color();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.irctcAddressTransformer;
        Address address = iRCTCHeader.getAddress();
        if (address == null) {
            address = new Address(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.feature.irctc.model.a aVar = (in.swiggy.android.tejas.feature.irctc.model.a) cVar.transform(address);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.irctcHeaderCtaTransformer;
        IrctcHeaderAction action = iRCTCHeader.getAction();
        if (action == null) {
            action = new IrctcHeaderAction(null, null, null, null, 15, null);
        }
        in.swiggy.android.tejas.feature.irctc.model.b bVar = (in.swiggy.android.tejas.feature.irctc.model.b) cVar2.transform(action);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.irctcOrderMetaDataTransformer;
        IrctcOrderMetaInfo irctc_order_metainfo = iRCTCHeader.getIrctc_order_metainfo();
        if (irctc_order_metainfo == null) {
            irctc_order_metainfo = new IrctcOrderMetaInfo(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.feature.irctc.model.g gVar = (in.swiggy.android.tejas.feature.irctc.model.g) cVar3.transform(irctc_order_metainfo);
        String view_type = iRCTCHeader.getView_type();
        if (StringsKt.T(view_type)) {
            view_type = "v1";
        }
        String str = view_type;
        List<Station> station_list = iRCTCHeader.getStation_list();
        ArrayList arrayList = new ArrayList(b0.q(station_list, 10));
        for (Station station : station_list) {
            String station_id = station.getStation_id();
            String station_name = station.getStation_name();
            String arrival_timestamp = station.getArrival_timestamp();
            boolean is_selected = station.getIs_selected();
            String favourite_badge = station.getFavourite_badge();
            Serviceability serviceability = station.getServiceability();
            arrayList.add(new h(station_id, station_name, arrival_timestamp, is_selected, favourite_badge, serviceability != null ? new i(serviceability.getIs_serviceable(), serviceability.getTitle(), serviceability.getSubtitle()) : null));
        }
        return new in.swiggy.android.tejas.feature.irctc.model.c(id, background_color, aVar, bVar, gVar, str, arrayList);
    }
}
