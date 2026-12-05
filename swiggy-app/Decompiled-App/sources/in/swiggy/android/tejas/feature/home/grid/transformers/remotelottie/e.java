package in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie;

import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c remoteLottieEntityTransformer;

    public e(d dVar, b bVar) {
        this.remoteLottieEntityTransformer = dVar;
        this.itemStyleTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a transform(LotteInfoLayoutCard lotteInfoLayoutCard) {
        lotteInfoLayoutCard.getClass();
        if (lotteInfoLayoutCard.equals(new LotteInfoLayoutCard(null, null, null, 7, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.itemStyleTransformer;
        LotteInfoLayoutCard.ItemStyle style = lotteInfoLayoutCard.getStyle();
        if (style == null) {
            style = new LotteInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        ItemStyle itemStyle = (ItemStyle) cVar.transform(style);
        if (itemStyle == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = lotteInfoLayoutCard.getInfo().iterator();
        while (it.hasNext()) {
            RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) this.remoteLottieEntityTransformer.transform((LotteInfoLayoutCard.LotteCardInfo) it.next());
            if (remoteLottieEntity != null) {
                arrayList.add(remoteLottieEntity);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a(arrayList, itemStyle);
    }
}
