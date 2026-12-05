package in.swiggy.android.widget.background.layout.compose.factory;

import android.net.Uri;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.b0;
import kotlin.k;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {
    /* JADX WARN: Multi-variable type inference failed */
    public static final in.swiggy.android.widget.background.layout.compose.kit.e a(in.swiggy.android.widget.background.layout.compose.kit.e eVar, in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e eVar2) {
        Object failure;
        Boolean boolQ0;
        try {
            k kVar = Result.b;
            failure = Uri.parse(eVar.f69016a);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Uri uri = (Uri) failure;
        String strB = b(uri, "artboard");
        String strB2 = b(uri, "animation");
        String strB3 = b(uri, "stateMachine");
        String strB4 = b(uri, "autoBind");
        boolean zBooleanValue = (strB4 == null || (boolQ0 = StringsKt.q0(strB4)) == null) ? false : boolQ0.booleanValue();
        String strB5 = b(uri, "loopMode");
        List listD = eVar2.d();
        ArrayList arrayList = new ArrayList(b0.q(listD, 10));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(((RiveEventAction) it.next()).getKey());
        }
        kotlinx.collections.immutable.c cVarB = arrayList instanceof kotlinx.collections.immutable.c ? (kotlinx.collections.immutable.c) arrayList : null;
        if (cVarB == null) {
            kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar = kotlinx.collections.immutable.implementations.persistentOrderedSet.b.f87674e;
            bVar.getClass();
            kotlinx.collections.immutable.implementations.persistentOrderedSet.c cVar = new kotlinx.collections.immutable.implementations.persistentOrderedSet.c(bVar);
            cVar.addAll(arrayList);
            cVarB = cVar.b();
        }
        return in.swiggy.android.widget.background.layout.compose.kit.e.a(eVar, strB, strB2, strB3, zBooleanValue, strB5, cVarB, null, null, null, null, false, null, 16131);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012  */
    public static final String b(Uri uri, String str) {
        Object failure;
        String queryParameter;
        try {
            k kVar = Result.b;
            if (uri == null || (queryParameter = uri.getQueryParameter(str)) == null) {
                failure = null;
            } else {
                boolean zT = StringsKt.T(queryParameter);
                failure = queryParameter;
                if (zT) {
                    failure = null;
                }
            }
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (String) (failure instanceof Result.Failure ? null : failure);
    }
}
