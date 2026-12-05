package com.facebook;

import android.content.SharedPreferences;
import java.util.Set;
import kotlin.collections.EmptySet;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.moengage.core.internal.storage.preference.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f16243a;

    public b() {
        SharedPreferences sharedPreferences = k.a().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        sharedPreferences.getClass();
        this.f16243a = sharedPreferences;
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public Set B(EmptySet emptySet) {
        Set<String> stringSet;
        emptySet.getClass();
        SharedPreferences sharedPreferences = this.f16243a;
        return (sharedPreferences == null || (stringSet = sharedPreferences.getStringSet("sent_activity_list", emptySet)) == null) ? emptySet : stringSet;
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void D(float f2, String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutFloat;
        SharedPreferences sharedPreferences = this.f16243a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutFloat = editorEdit.putFloat(str, f2)) == null) {
            return;
        }
        editorPutFloat.apply();
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void b(int i2, String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        SharedPreferences sharedPreferences = this.f16243a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutInt = editorEdit.putInt(str, i2)) == null) {
            return;
        }
        editorPutInt.apply();
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void e(String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences sharedPreferences = this.f16243a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorRemove = editorEdit.remove(str)) == null) {
            return;
        }
        editorRemove.apply();
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public boolean getBoolean(String str, boolean z) {
        SharedPreferences sharedPreferences = this.f16243a;
        return sharedPreferences != null ? sharedPreferences.getBoolean(str, z) : z;
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public int getInt(String str, int i2) {
        SharedPreferences sharedPreferences = this.f16243a;
        return sharedPreferences != null ? sharedPreferences.getInt(str, i2) : i2;
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public long getLong(String str) {
        SharedPreferences sharedPreferences = this.f16243a;
        if (sharedPreferences != null) {
            return sharedPreferences.getLong(str, 0L);
        }
        return 0L;
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public String getString(String str, String str2) {
        SharedPreferences sharedPreferences = this.f16243a;
        if (sharedPreferences != null) {
            return sharedPreferences.getString(str, str2);
        }
        return null;
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void p(long j2, String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutLong;
        SharedPreferences sharedPreferences = this.f16243a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutLong = editorEdit.putLong(str, j2)) == null) {
            return;
        }
        editorPutLong.apply();
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void putBoolean(String str, boolean z) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences sharedPreferences = this.f16243a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutBoolean = editorEdit.putBoolean(str, z)) == null) {
            return;
        }
        editorPutBoolean.apply();
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void putString(String str, String str2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        str2.getClass();
        SharedPreferences sharedPreferences = this.f16243a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString(str, str2)) == null) {
            return;
        }
        editorPutString.apply();
    }

    @Override // com.moengage.core.internal.storage.preference.c
    public void putStringSet(String str, Set set) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutStringSet;
        SharedPreferences sharedPreferences = this.f16243a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutStringSet = editorEdit.putStringSet(str, set)) == null) {
            return;
        }
        editorPutStringSet.apply();
    }

    public /* synthetic */ b(SharedPreferences sharedPreferences) {
        this.f16243a = sharedPreferences;
    }
}
