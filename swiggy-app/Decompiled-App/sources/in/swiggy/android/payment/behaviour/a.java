package in.swiggy.android.payment.behaviour;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.appevents.internal.e;
import com.phonepe.intent.sdk.api.PhonePe;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    default void init(Context context) {
        context.getClass();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        defaultSharedPreferences.getClass();
        Boolean boolValueOf = Boolean.valueOf(defaultSharedPreferences.getBoolean("PHONEPE_INIT", false));
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.e(boolValueOf, bool)) {
            return;
        }
        PhonePe.init(context);
        e.P(defaultSharedPreferences, "PHONEPE_INIT", bool);
    }
}
