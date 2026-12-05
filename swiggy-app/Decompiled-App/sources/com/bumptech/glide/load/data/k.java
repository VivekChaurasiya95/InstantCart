package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15119a;
    public final AssetManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f15120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15121d;

    public k(AssetManager assetManager, String str, int i2) {
        this.f15121d = i2;
        this.b = assetManager;
        this.f15119a = str;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        switch (this.f15121d) {
            case 0:
                return AssetFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c() {
        Object obj = this.f15120c;
        if (obj == null) {
            return;
        }
        try {
            switch (this.f15121d) {
                case 0:
                    ((AssetFileDescriptor) obj).close();
                    break;
                default:
                    ((InputStream) obj).close();
                    break;
            }
        } catch (IOException unused) {
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final DataSource d() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, c cVar) {
        Object objOpenFd;
        try {
            AssetManager assetManager = this.b;
            String str = this.f15119a;
            switch (this.f15121d) {
                case 0:
                    objOpenFd = assetManager.openFd(str);
                    break;
                default:
                    objOpenFd = assetManager.open(str);
                    break;
            }
            this.f15120c = objOpenFd;
            cVar.f(objOpenFd);
        } catch (IOException e2) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                LogInstrumentation.d("AssetPathFetcher", "Failed to load data from asset manager", e2);
            }
            cVar.b(e2);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
    }
}
