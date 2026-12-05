package coil3.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import okio.e0;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static void a(o oVar, e0 e0Var) {
        if (oVar.exists(e0Var)) {
            return;
        }
        try {
            oVar.sink(e0Var).close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void b(o oVar, e0 e0Var) throws IOException {
        try {
            IOException iOException = null;
            for (e0 e0Var2 : oVar.list(e0Var)) {
                try {
                    if (oVar.metadata(e0Var2).b) {
                        b(oVar, e0Var2);
                    }
                    oVar.delete(e0Var2);
                } catch (IOException e2) {
                    if (iOException == null) {
                        iOException = e2;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }
}
