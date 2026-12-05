package krrvc;

import android.app.Activity;

/* JADX INFO: loaded from: classes8.dex */
public final class adjic {
    public static boolean irjuc(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }
}
