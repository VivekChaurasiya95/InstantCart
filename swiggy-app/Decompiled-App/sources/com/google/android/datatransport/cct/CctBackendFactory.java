package com.google.android.datatransport.cct;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.runtime.backends.g;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory {
    public g create(com.google.android.datatransport.runtime.backends.c cVar) {
        Context context = ((com.google.android.datatransport.runtime.backends.b) cVar).f16711a;
        com.google.android.datatransport.runtime.backends.b bVar = (com.google.android.datatransport.runtime.backends.b) cVar;
        return new c(context, bVar.b, bVar.f16712c);
    }
}
