package in.swiggy.dls.componentkit.dineout.loyalty;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f80869a;

    public a(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f80869a = sharedPreferences;
    }

    public final void a(int i2, long j2) {
        SharedPreferences.Editor editorEdit = this.f80869a.edit();
        editorEdit.putLong("lastTriggerTime", j2);
        editorEdit.putInt("currentCount", i2);
        editorEdit.apply();
    }
}
