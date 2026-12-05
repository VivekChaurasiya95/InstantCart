package in.swiggy.android.tejas.feature.menu.header.transformer;

import com.swiggy.presentation.food.v2.SuffixCallout;
import in.swiggy.android.tejas.feature.menu.header.model.HeaderDescriptionSuffix;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SuffixCallout suffixCallout = (SuffixCallout) obj;
        suffixCallout.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = suffixCallout.getOffer_ids().iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return new HeaderDescriptionSuffix(suffixCallout.getDisplay_text(), arrayList);
    }
}
