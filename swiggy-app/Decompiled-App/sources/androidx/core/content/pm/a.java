package androidx.core.content.pm;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.activity.result.contract.c;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f9705a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent[] f9706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IconCompat f9709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PersistableBundle f9710g;

    public final ShortcutInfo a() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.f9705a, this.b).setShortLabel(this.f9707d).setIntents(this.f9706c);
        IconCompat iconCompat = this.f9709f;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.i(this.f9705a));
        }
        if (!TextUtils.isEmpty(this.f9708e)) {
            intents.setLongLabel(this.f9708e);
        }
        if (!TextUtils.isEmpty(null)) {
            intents.setDisabledMessage(null);
        }
        intents.setRank(0);
        PersistableBundle persistableBundle = this.f9710g;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            intents.setLongLived(false);
        } else {
            if (this.f9710g == null) {
                this.f9710g = new PersistableBundle();
            }
            this.f9710g.putBoolean("extraLongLived", false);
            intents.setExtras(this.f9710g);
        }
        if (i2 >= 33) {
            c.b(intents);
        }
        return intents.build();
    }
}
