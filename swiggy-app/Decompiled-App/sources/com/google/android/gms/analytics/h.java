package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LogPrinter;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements o {
    public static final Uri b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LogPrinter f20299a = new LogPrinter(4, "GA/LogCatTransport");

    static {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("uri");
        builder.authority("local");
        b = builder.build();
    }

    @Override // com.google.android.gms.analytics.o
    public final void a(i iVar) {
        ArrayList arrayList = new ArrayList(iVar.f20305g.values());
        Collections.sort(arrayList, new androidx.compose.animation.graphics.vector.d(12));
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            String string = ((j) arrayList.get(i2)).toString();
            if (!TextUtils.isEmpty(string)) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(string);
            }
        }
        this.f20299a.println(sb.toString());
    }

    @Override // com.google.android.gms.analytics.o
    public final Uri zzb() {
        return b;
    }
}
