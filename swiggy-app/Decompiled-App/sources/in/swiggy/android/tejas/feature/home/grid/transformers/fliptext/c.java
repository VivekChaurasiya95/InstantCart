package in.swiggy.android.tejas.feature.home.grid.transformers.fliptext;

import com.swiggy.gandalf.widgets.v2.ItemStyle;
import com.swiggy.gandalf.widgets.v2.MxNFlipTextCardInfo;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicFlipTextItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemStyleTransformer;

    public c(a aVar, d dVar) {
        this.dynamicFlipTextItemTransformer = aVar;
        this.itemStyleTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        in.swiggy.android.tejas.feature.home.grid.model.fliptext.a aVar;
        MxNFlipTextCardInfo mxNFlipTextCardInfo = (MxNFlipTextCardInfo) obj;
        mxNFlipTextCardInfo.getClass();
        if (mxNFlipTextCardInfo.equals(new MxNFlipTextCardInfo(null, null, null, 7, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.itemStyleTransformer;
        ItemStyle style = mxNFlipTextCardInfo.getStyle();
        if (style == null) {
            style = new ItemStyle(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle itemStyle = (in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle) cVar.transform(style);
        if (itemStyle == null) {
            return null;
        }
        MxNFlipTextCardInfo.FlipTextCardInfo info = mxNFlipTextCardInfo.getInfo();
        if (info != null && (aVar = (in.swiggy.android.tejas.feature.home.grid.model.fliptext.a) this.dynamicFlipTextItemTransformer.transform(info)) != null) {
            arrayList.add(aVar);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.fliptext.c(arrayList, itemStyle);
    }
}
