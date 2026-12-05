package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AssetManager f19486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f19487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InputStream f19488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f19489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19490i;

    public b(Context context) {
        super(false);
        this.f19486e = context.getAssets();
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
        this.f19487f = null;
        try {
            try {
                InputStream inputStream = this.f19488g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f19488g = null;
                if (this.f19490i) {
                    this.f19490i = false;
                    d();
                }
            } catch (IOException e2) {
                throw new AssetDataSource$AssetDataSourceException(2000, e2);
            }
        } catch (Throwable th) {
            this.f19488g = null;
            if (this.f19490i) {
                this.f19490i = false;
                d();
            }
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return this.f19487f;
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) throws AssetDataSource$AssetDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.f19489h;
        if (j2 != 0) {
            if (j2 != -1) {
                try {
                    i3 = (int) Math.min(j2, i3);
                } catch (IOException e2) {
                    throw new AssetDataSource$AssetDataSourceException(2000, e2);
                }
            }
            InputStream inputStream = this.f19488g;
            int i4 = com.google.android.exoplayer2.util.x.f19759a;
            int i5 = inputStream.read(bArr, i2, i3);
            if (i5 != -1) {
                long j3 = this.f19489h;
                if (j3 != -1) {
                    this.f19489h = j3 - ((long) i5);
                }
                b(i5);
                return i5;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) throws AssetDataSource$AssetDataSourceException {
        try {
            Uri uri = mVar.f19612a;
            long j2 = mVar.f19616f;
            this.f19487f = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                path = path.substring(1);
            }
            e();
            InputStream inputStreamOpen = this.f19486e.open(path, 1);
            this.f19488g = inputStreamOpen;
            if (inputStreamOpen.skip(j2) < j2) {
                throw new AssetDataSource$AssetDataSourceException(2008, null);
            }
            long j3 = mVar.f19617g;
            if (j3 != -1) {
                this.f19489h = j3;
            } else {
                long jAvailable = this.f19488g.available();
                this.f19489h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f19489h = -1L;
                }
            }
            this.f19490i = true;
            f(mVar);
            return this.f19489h;
        } catch (AssetDataSource$AssetDataSourceException e2) {
            throw e2;
        } catch (IOException e3) {
            throw new AssetDataSource$AssetDataSourceException(e3 instanceof FileNotFoundException ? 2005 : 2000, e3);
        }
    }
}
