package in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch;

import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.model.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String description;
        String strJ0;
        String value;
        h hVar = (h) obj;
        hVar.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList<in.swiggy.android.tejas.feature.google.googleplacesearch.model.a> arrayListB = hVar.getPredictions();
        if (arrayListB != null) {
            for (in.swiggy.android.tejas.feature.google.googleplacesearch.model.a aVar : arrayListB) {
                aVar.getClass();
                List terms = aVar.getTerms();
                if (terms == null || terms.isEmpty() || terms.size() <= 2) {
                    description = aVar.getDescription();
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (in.swiggy.android.tejas.feature.google.googleplacesearch.model.b bVar : terms.subList(0, 2)) {
                        if (bVar != null && (value = bVar.getValue()) != null) {
                            arrayList2.add(value);
                        }
                    }
                    description = com.bumptech.glide.d.j0(arrayList2);
                }
                List terms2 = aVar.getTerms();
                if (terms2 == null || terms2.isEmpty() || terms2.size() <= 3) {
                    strJ0 = "";
                } else {
                    int size = terms2.size() - 3;
                    int size2 = terms2.size() - 1;
                    ArrayList arrayList3 = new ArrayList();
                    if (size < size2) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.addAll(terms2.subList(size, size2));
                        Iterator it = arrayList4.iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            Object next = it.next();
                            next.getClass();
                            String value2 = ((in.swiggy.android.tejas.feature.google.googleplacesearch.model.b) next).getValue();
                            if (value2 != null) {
                                arrayList3.add(value2);
                            }
                        }
                    } else {
                        String value3 = ((in.swiggy.android.tejas.feature.google.googleplacesearch.model.b) terms2.get(size)).getValue();
                        if (value3 != null) {
                            arrayList3.add(value3);
                        }
                    }
                    strJ0 = com.bumptech.glide.d.j0(arrayList3);
                    strJ0.getClass();
                }
                String placeId = aVar.getPlaceId();
                if (description != null && placeId != null) {
                    arrayList.add(new in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.model.e(description, strJ0, placeId));
                }
            }
        }
        return arrayList;
    }
}
