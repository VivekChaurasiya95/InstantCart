package in.swiggy.android.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bumptech.glide.d;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/receiver/OrderDetailsReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderDetailsReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        int i2 = OrderDetailsActivity.G;
        if (intent == null || (stringExtra = intent.getStringExtra("order_id")) == null) {
            stringExtra = "";
        }
        Intent intent2 = new Intent(context, (Class<?>) OrderDetailsActivity.class);
        if (d.e0(stringExtra)) {
            intent2.putExtra("issueType", stringExtra);
            intent2.putExtra("is_by_order_id", true);
        }
        intent2.addFlags(268435456);
        intent2.putExtra("is_from_track", true);
        if (context != null) {
            context.startActivity(intent2);
        }
    }
}
