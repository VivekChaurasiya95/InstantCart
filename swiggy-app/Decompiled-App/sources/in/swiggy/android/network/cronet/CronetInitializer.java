package in.swiggy.android.network.cronet;

import android.content.Context;
import androidx.camera.core.impl.utils.futures.j;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.i;
import com.google.android.gms.tasks.q;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/network/cronet/CronetInitializer;", "Landroidx/startup/a;", "", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class CronetInitializer implements androidx.startup.a {
    @Override // androidx.startup.a
    public final Object create(Context context) {
        context.getClass();
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            com.google.android.gms.common.d dVar = com.google.android.gms.net.a.f21771a;
            i iVar = new i();
            q qVar = iVar.f21802a;
            if (com.google.android.gms.net.a.a()) {
                iVar.b(null);
            } else {
                new Thread(new j(18, context, iVar)).start();
            }
            qVar.addOnCompleteListener(new OnCompleteListener(this) { // from class: in.swiggy.android.network.cronet.a
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    task.getClass();
                    boolean zR = task.r();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (zR) {
                        LogInstrumentation.d("CronetInitializer", "Cronet provider installed successfully in " + jCurrentTimeMillis2 + " ms");
                        return;
                    }
                    LogInstrumentation.d("CronetInitializer", "Cronet provider could not be installed in " + jCurrentTimeMillis2 + " ms");
                }
            });
        } catch (Exception e2) {
            LogInstrumentation.e("CronetInitializer", "Error installing Cronet provider", e2);
        }
        return Unit.f87273a;
    }

    @Override // androidx.startup.a
    public final List dependencies() {
        return EmptyList.f87280a;
    }
}
