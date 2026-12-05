package in.swiggy.android.receiver;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.facebook.appevents.cloudbridge.c;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.mvvm.base.SwiggyBaseBroadcastReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/receiver/AppUpdateBroadcastReceiver;", "Lin/swiggy/android/mvvm/base/SwiggyBaseBroadcastReceiver;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AppUpdateBroadcastReceiver extends SwiggyBaseBroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f62431a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        c.z(this, context);
        if (Intrinsics.e(intent.getAction(), "android.intent.action.MY_PACKAGE_REPLACED")) {
            SharedPreferences sharedPreferences = this.f62431a;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("app_update_view_count", 0);
            editorEdit.putLong("app_update_cancelled_time_v2", 0L);
            editorEdit.putBoolean("app_update_cancelled", false);
            editorEdit.apply();
        }
    }
}
