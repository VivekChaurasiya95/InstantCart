package in.swiggy.android.notificationkit.chatnotification.receiver;

import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.q;
import androidx.work.multiprocess.p;
import com.facebook.appevents.cloudbridge.c;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.base.SwiggyBaseBroadcastReceiver;
import in.swiggy.android.notificationkit.chatnotification.utils.a;
import in.swiggy.android.tejas.oldapi.models.usercomms.ChatSmartChoice;
import in.swiggy.android.widget.list.unserviceable.restaurant.di.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/notificationkit/chatnotification/receiver/ChatNotificationReplyReceiver;", "Lin/swiggy/android/mvvm/base/SwiggyBaseBroadcastReceiver;", "<init>", "()V", "notification-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ChatNotificationReplyReceiver extends SwiggyBaseBroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f60324a;
    public IFeatureFlags b;

    public final a a() {
        a aVar = this.f60324a;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("chatNotificationUtils");
        throw null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Object objE;
        context.getClass();
        intent.getClass();
        c.z(this, context);
        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
        String stringExtra = intent.getStringExtra("ConversationId");
        String stringExtra2 = intent.getStringExtra("KEY_SENDER");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        if (resultsFromIntent != null) {
            CharSequence charSequence = resultsFromIntent.getCharSequence("KEY_REPLY");
            if (stringExtra != null) {
                boolean zO = false;
                a().g(String.valueOf(charSequence), stringExtra2, stringExtra, false);
                a().f(stringExtra, false);
                ChatSmartChoice chatSmartChoiceE = a().e(String.valueOf(charSequence));
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                IFeatureFlags iFeatureFlags = this.b;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                String value = iFeatureFlags.getValue("use_remote_work");
                boolean zO2 = j.O("true", true);
                if (value == null) {
                    zO = zO2;
                } else if (!StringsKt.T(value)) {
                    zO = j.O(value, zO2);
                }
                if (zO) {
                    objE = p.c(applicationContext);
                } else {
                    objE = q.e(applicationContext);
                    objE.getClass();
                }
                b.P(objE, stringExtra, String.valueOf(charSequence), a().c(), a().d(), chatSmartChoiceE);
            }
        }
    }
}
