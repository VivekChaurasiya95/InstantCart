package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.i0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final androidx.compose.ui.q a(androidx.compose.ui.q qVar, Function1 function1) {
        return qVar.then(new f(function1));
    }

    public static final androidx.compose.ui.q b(androidx.compose.ui.q qVar, Function1 function1) {
        return qVar.then(new i(function1));
    }

    public static final androidx.compose.ui.q c(androidx.compose.ui.q qVar, Function1 function1) {
        return qVar.then(new j(function1));
    }

    public static final androidx.compose.ui.q d(androidx.compose.ui.q qVar, float f2) {
        return f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? qVar : i0.j(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, null, 524031);
    }
}
