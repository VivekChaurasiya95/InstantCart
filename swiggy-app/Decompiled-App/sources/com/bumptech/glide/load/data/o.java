package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class o implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f15136a;
    public final ContentResolver b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f15137c;

    public o(ContentResolver contentResolver, Uri uri) {
        this.b = contentResolver;
        this.f15136a = uri;
    }

    public abstract void b(Object obj);

    @Override // com.bumptech.glide.load.data.d
    public final void c() {
        Object obj = this.f15137c;
        if (obj != null) {
            try {
                b(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
    }

    @Override // com.bumptech.glide.load.data.d
    public final DataSource d() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, c cVar) {
        try {
            Object objF = f(this.b, this.f15136a);
            this.f15137c = objF;
            cVar.f(objF);
        } catch (FileNotFoundException e2) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                LogInstrumentation.d("LocalUriFetcher", "Failed to open Uri", e2);
            }
            cVar.b(e2);
        }
    }

    public abstract Object f(ContentResolver contentResolver, Uri uri);
}
