package com.bumptech.glide.disklrucache;

import androidx.compose.foundation.lazy.layout.r1;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.File;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14995a;
    public final long[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File[] f14996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File[] f14997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r1 f14999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f15000g;

    public c(d dVar, String str) {
        this.f15000g = dVar;
        this.f14995a = str;
        int i2 = dVar.f15006g;
        File file = dVar.f15001a;
        this.b = new long[i2];
        this.f14996c = new File[i2];
        this.f14997d = new File[i2];
        StringBuilder sb = new StringBuilder(str);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        int length = sb.length();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(i3);
            this.f14996c[i3] = new File(file, sb.toString());
            sb.append(AbstractFileStore.TMP_SUFFIX);
            this.f14997d[i3] = new File(file, sb.toString());
            sb.setLength(length);
        }
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (long j2 : this.b) {
            sb.append(SafeJsonPrimitive.NULL_CHAR);
            sb.append(j2);
        }
        return sb.toString();
    }
}
