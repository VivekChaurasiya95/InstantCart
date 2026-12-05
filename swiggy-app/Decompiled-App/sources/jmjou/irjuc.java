package jmjou;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class irjuc implements rmqfk {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou f87236irjuc;

    public abstract String cqqlq();

    @Override // jmjou.rmqfk
    public final void init(jmjou jmjouVar, jmjou.chmha chmhaVar) {
        this.f87236irjuc = jmjouVar;
    }

    public final SharedPreferences irjuc() {
        this.f87236irjuc.getClass();
        return jmjou.f87239irjuc.getSharedPreferences(cqqlq(), 0);
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return true;
    }

    public final void irjuc(@NonNull String str, int i2) {
        irjuc().edit().putInt(str, i2).apply();
    }

    public final void irjuc(@NonNull String str, long j2) {
        irjuc().edit().putLong(str, j2).apply();
    }

    public final void irjuc(@NonNull String str, String str2) {
        irjuc().edit().putString(str, str2).apply();
    }

    public final void irjuc(@NonNull String str, boolean z) {
        irjuc().edit().putBoolean(str, z).apply();
    }

    public final void irjuc(@NonNull String str, float f2) {
        irjuc().edit().putFloat(str, f2).apply();
    }
}
