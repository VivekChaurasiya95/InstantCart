package in.swiggy.android.deeplink.interfaces;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public interface e {
    /* JADX WARN: Multi-variable type inference failed */
    default String getScope() {
        Intent intent;
        String strN0 = n0();
        if (strN0 != null) {
            return strN0;
        }
        String stringExtra = null;
        Activity activity = this instanceof Activity ? (Activity) this : null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("extra_inherited_mro_cart_scope");
        }
        return in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.v(stringExtra);
    }

    /* JADX WARN: Multi-variable type inference failed */
    default String n0() {
        Intent intent;
        String stringExtra = null;
        Activity activity = this instanceof Activity ? (Activity) this : null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("extra_mro_cart_scope");
        }
        return in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.v(stringExtra);
    }
}
