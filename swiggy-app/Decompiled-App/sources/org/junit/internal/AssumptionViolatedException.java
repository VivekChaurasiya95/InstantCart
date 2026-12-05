package org.junit.internal;

import in.swiggy.android.mxn.feature.dineout.entityTile.ui.g;
import java.io.IOException;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class AssumptionViolatedException extends RuntimeException {
    private static final long serialVersionUID = 2;

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        ObjectOutputStream.PutField putFieldPutFields = objectOutputStream.putFields();
        putFieldPutFields.put("fAssumption", (Object) null);
        putFieldPutFields.put("fValueMatcher", false);
        putFieldPutFields.put("fMatcher", (Object) null);
        putFieldPutFields.put("fValue", (Object) null);
        objectOutputStream.writeFields();
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return ((StringBuilder) new g(23).b).toString();
    }

    public final void a(g gVar) {
    }
}
