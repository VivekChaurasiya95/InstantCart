package in.swiggy.android.notificationkit.services;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.WorkerParameters;
import androidx.work.p;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.analytics.interfaces.a;
import in.swiggy.android.apputils.services.worker.AbstractWorker;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.network.b;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/notificationkit/services/KabootarDismissNotification;", "Lin/swiggy/android/apputils/services/worker/AbstractWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/analytics/interfaces/a;", "swiggyEventHandler", "Lin/swiggy/android/tejas/network/b;", "apiGeneratedService", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/analytics/interfaces/a;Lin/swiggy/android/tejas/network/b;)V", "notification-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class KabootarDismissNotification extends AbstractWorker {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f60440i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KabootarDismissNotification(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull a aVar, @NotNull b bVar) {
        super(context, workerParameters, bVar);
        context.getClass();
        workerParameters.getClass();
        aVar.getClass();
        bVar.getClass();
        this.f60440i = aVar;
    }

    @Override // androidx.work.Worker
    public final p doWork() throws JSONException {
        String strOptString;
        g.V(this.f30397e, this.f60440i, getInputData().b("landingActivity"), getInputData().b("pushFrom"), getInputData().b("category"), getInputData().b("rating_type"), getInputData().b("metaInfo"));
        androidx.work.g inputData = getInputData();
        inputData.getClass();
        String strB = inputData.b("metaInfo");
        int iOptInt = 0;
        try {
            if (TextUtils.isEmpty(strB)) {
                strOptString = "";
            } else {
                JSONObject jSONObject = new JSONObject(strB);
                strOptString = jSONObject.optString("messageId", "");
                strOptString.getClass();
                try {
                    iOptInt = jSONObject.optInt("orderId", 0);
                } catch (Exception e2) {
                    e = e2;
                    w.l("KabootarDismissNotification", e);
                }
            }
        } catch (Exception e3) {
            e = e3;
            strOptString = "";
        }
        String strB2 = inputData.b("notificationType");
        if (!TextUtils.isEmpty(strB2)) {
            String str = strB2 != null ? strB2 : "";
            String strB3 = inputData.b("orderJobId");
            boolean zEquals = str.equals("NPS");
            a aVar = this.f60440i;
            if (zEquals) {
                l.R(strOptString, iOptInt, aVar);
            } else if (str.equals("NI")) {
                l.S(aVar, strB3);
            }
        }
        return p.b();
    }
}
