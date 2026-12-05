package in.swiggy.android.compose.screen.host;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f2 implements b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Set f34892a;

    @Override // in.swiggy.android.compose.screen.host.b3
    public final a3 a(ComposeHostRoute composeHostRoute) {
        composeHostRoute.getClass();
        Iterator it = this.f34892a.iterator();
        while (it.hasNext()) {
            a3 a3VarA = ((b3) it.next()).a(composeHostRoute);
            if (a3VarA != null) {
                return a3VarA;
            }
        }
        return null;
    }
}
