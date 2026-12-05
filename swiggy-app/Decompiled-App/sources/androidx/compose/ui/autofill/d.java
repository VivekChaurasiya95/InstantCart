package androidx.compose.ui.autofill;

import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillValue;
import java.util.Iterator;
import java.util.Map;
import kotlin.NotImplementedError;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static final void a(a aVar, SparseArray sparseArray) {
        if (aVar.b.f6872a.isEmpty()) {
            return;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iKeyAt = sparseArray.keyAt(i2);
            AutofillValue autofillValueC = androidx.compose.runtime.f.c(sparseArray.get(iKeyAt));
            if (autofillValueC.isText()) {
                n nVar = aVar.b;
                autofillValueC.getTextValue().toString();
                if (nVar.f6872a.get(Integer.valueOf(iKeyAt)) != null) {
                    defpackage.e.c();
                    return;
                }
            } else {
                if (autofillValueC.isDate()) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (autofillValueC.isList()) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (autofillValueC.isToggle()) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public static final void b(a aVar, ViewStructure viewStructure) {
        n nVar = aVar.b;
        if (nVar.f6872a.isEmpty()) {
            return;
        }
        int iAddChildCount = viewStructure.addChildCount(nVar.f6872a.size());
        Iterator it = nVar.f6872a.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                defpackage.e.c();
                return;
            }
            ViewStructure viewStructureNewChild = viewStructure.newChild(iAddChildCount);
            i.f(viewStructureNewChild, aVar.f6859d, iIntValue);
            viewStructureNewChild.setId(iIntValue, aVar.f6857a.getContext().getPackageName(), null, null);
            i.g(viewStructureNewChild, 1);
            throw null;
        }
    }
}
