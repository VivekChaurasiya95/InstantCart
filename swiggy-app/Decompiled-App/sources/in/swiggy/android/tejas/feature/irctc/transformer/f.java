package in.swiggy.android.tejas.feature.irctc.transformer;

import com.swiggy.gandalf.widgets.v2.IrctcOrderMetaInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        IrctcOrderMetaInfo.MetainfoHeader metainfoHeader = (IrctcOrderMetaInfo.MetainfoHeader) obj;
        metainfoHeader.getClass();
        if (new IrctcOrderMetaInfo.MetainfoHeader(null, null, null, null, 15, null).equals(metainfoHeader)) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.irctc.model.f(metainfoHeader.getTitle(), metainfoHeader.getTop_text(), metainfoHeader.getTop_image_id());
    }
}
