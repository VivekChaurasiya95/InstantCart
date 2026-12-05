package in.swiggy.android.tejas.feature.irctc.transformer;

import com.swiggy.gandalf.widgets.v2.IrctcOrderMetaInfo;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c irctcMetaInfoDataTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c irctcMetaInfoHeaderTransformer;

    public g(e eVar, f fVar) {
        this.irctcMetaInfoDataTransformer = eVar;
        this.irctcMetaInfoHeaderTransformer = fVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        IrctcOrderMetaInfo irctcOrderMetaInfo = (IrctcOrderMetaInfo) obj;
        irctcOrderMetaInfo.getClass();
        if (new IrctcOrderMetaInfo(null, null, null, 7, null).equals(irctcOrderMetaInfo)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<IrctcOrderMetaInfo.IrctcOrderDetails> it = irctcOrderMetaInfo.getIrctc_order_details().iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.irctc.model.e eVar = (in.swiggy.android.tejas.feature.irctc.model.e) this.irctcMetaInfoDataTransformer.transform(it.next());
            if (eVar != null) {
                arrayList.add(eVar);
            }
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.irctcMetaInfoHeaderTransformer;
        IrctcOrderMetaInfo.MetainfoHeader metainfo_header = irctcOrderMetaInfo.getMetainfo_header();
        if (metainfo_header == null) {
            metainfo_header = new IrctcOrderMetaInfo.MetainfoHeader(null, null, null, null, 15, null);
        }
        return new in.swiggy.android.tejas.feature.irctc.model.g((in.swiggy.android.tejas.feature.irctc.model.f) cVar.transform(metainfo_header), arrayList);
    }
}
