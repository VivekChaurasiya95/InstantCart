package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.text.TextUtils;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes3.dex */
public final class z extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RandomAccessFile f19690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f19691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f19692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19693h;

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
        this.f19691f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f19690e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f19690e = null;
                if (this.f19693h) {
                    this.f19693h = false;
                    d();
                }
            } catch (IOException e2) {
                throw new FileDataSource$FileDataSourceException(2000, e2);
            }
        } catch (Throwable th) {
            this.f19690e = null;
            if (this.f19693h) {
                this.f19693h = false;
                d();
            }
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return this.f19691f;
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) throws FileDataSource$FileDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.f19692g;
        if (j2 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f19690e;
            int i4 = com.google.android.exoplayer2.util.x.f19759a;
            int i5 = randomAccessFile.read(bArr, i2, (int) Math.min(j2, i3));
            if (i5 > 0) {
                this.f19692g -= (long) i5;
                b(i5);
            }
            return i5;
        } catch (IOException e2) {
            throw new FileDataSource$FileDataSourceException(2000, e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) throws FileDataSource$FileDataSourceException {
        Uri uri = mVar.f19612a;
        long j2 = mVar.f19616f;
        this.f19691f = uri;
        e();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f19690e = randomAccessFile;
            try {
                randomAccessFile.seek(j2);
                long length = mVar.f19617g;
                if (length == -1) {
                    length = this.f19690e.length() - j2;
                }
                this.f19692g = length;
                if (length < 0) {
                    throw new FileDataSource$FileDataSourceException(null, null, 2008);
                }
                this.f19693h = true;
                f(mVar);
                return this.f19692g;
            } catch (IOException e2) {
                throw new FileDataSource$FileDataSourceException(2000, e2);
            }
        } catch (FileNotFoundException e3) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSource$FileDataSourceException((com.google.android.exoplayer2.util.x.f19759a < 21 || !y.b(e3.getCause())) ? 2005 : 2006, e3);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder sbW = defpackage.w.w("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            sbW.append(fragment);
            throw new FileDataSource$FileDataSourceException(sbW.toString(), e3, RibbonData.CONTENT_MODE_TEXT);
        } catch (SecurityException e4) {
            throw new FileDataSource$FileDataSourceException(2006, e4);
        } catch (RuntimeException e5) {
            throw new FileDataSource$FileDataSourceException(2000, e5);
        }
    }
}
