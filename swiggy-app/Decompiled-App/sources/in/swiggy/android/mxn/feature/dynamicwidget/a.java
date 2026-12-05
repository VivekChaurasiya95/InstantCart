package in.swiggy.android.mxn.feature.dynamicwidget;

import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.u;
import com.swiggy.android.dw.schema.model.v2.y;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f58769a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f58770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f58771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f58772e;

    public a(Function0 function0, Function0 function1) {
        this.f58769a = function0;
        this.b = function1;
    }

    public static boolean a(m1 m1Var) {
        if (m1Var instanceof g1) {
            return true;
        }
        if (!(m1Var instanceof y)) {
            return false;
        }
        List listC = ((y) m1Var).c();
        if ((listC instanceof Collection) && listC.isEmpty()) {
            return false;
        }
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            if (a(((u) it.next()).a())) {
                return true;
            }
        }
        return false;
    }
}
