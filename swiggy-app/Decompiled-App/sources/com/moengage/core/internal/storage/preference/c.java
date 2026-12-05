package com.moengage.core.internal.storage.preference;

import java.util.Set;
import kotlin.collections.EmptySet;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    Set B(EmptySet emptySet);

    void D(float f2, String str);

    void b(int i2, String str);

    void e(String str);

    boolean getBoolean(String str, boolean z);

    int getInt(String str, int i2);

    long getLong(String str);

    String getString(String str, String str2);

    void p(long j2, String str);

    void putBoolean(String str, boolean z);

    void putString(String str, String str2);

    void putStringSet(String str, Set set);
}
