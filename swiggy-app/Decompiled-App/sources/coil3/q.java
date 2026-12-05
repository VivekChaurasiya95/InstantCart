package coil3;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReference f13771a = new AtomicReference(null);

    public static final o a(Context context) {
        o oVar;
        AtomicReference atomicReference = f13771a;
        Object obj = atomicReference.get();
        o oVarA = null;
        o oVar2 = obj instanceof o ? (o) obj : null;
        if (oVar2 != null) {
            return oVar2;
        }
        while (true) {
            Object obj2 = atomicReference.get();
            if (obj2 instanceof o) {
                oVar = oVarA;
                oVarA = (o) obj2;
            } else {
                if (oVarA == null) {
                    Context applicationContext = context.getApplicationContext();
                    androidx.core.view.accessibility.d dVar = s.f13845a;
                    oVarA = r.a(applicationContext);
                }
                oVar = oVarA;
            }
            while (!atomicReference.compareAndSet(obj2, oVarA)) {
                if (atomicReference.get() != obj2) {
                    oVarA = oVar;
                }
            }
            return oVarA;
        }
    }
}
