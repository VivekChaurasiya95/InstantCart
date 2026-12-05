package in.swiggy.android.tejas.print.transformers;

import com.swiggy.im.v1.PrintPreviewCard;
import com.swiggy.im.v1.PrintPreviewDocument;
import in.swiggy.android.tejas.print.data.u;
import in.swiggy.android.tejas.print.data.v;
import in.swiggy.android.tejas.print.data.x;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c printPreviewTransformer;

    public b(c cVar) {
        this.printPreviewTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PrintPreviewCard printPreviewCard = (PrintPreviewCard) obj;
        printPreviewCard.getClass();
        if (printPreviewCard.equals(new PrintPreviewCard(null, null, 3, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = printPreviewCard.getDocuments().iterator();
        while (it.hasNext()) {
            x xVar = (x) this.printPreviewTransformer.transform((PrintPreviewDocument) it.next());
            if (xVar != null) {
                arrayList.add(xVar);
            }
        }
        return new v(new u(CollectionsKt.E0(arrayList)));
    }
}
