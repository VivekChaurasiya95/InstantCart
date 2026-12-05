package in.swiggy.android.tejas.feature.irctc.transformer;

import com.swiggy.gandalf.widgets.v2.IrctcOrderMetaInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        IrctcOrderMetaInfo.IrctcOrderDetails irctcOrderDetails = (IrctcOrderMetaInfo.IrctcOrderDetails) obj;
        irctcOrderDetails.getClass();
        if (new IrctcOrderMetaInfo.IrctcOrderDetails(null, null, null, 7, null).equals(irctcOrderDetails)) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.irctc.model.e(irctcOrderDetails.getTitle(), irctcOrderDetails.getImage_id());
    }
}
