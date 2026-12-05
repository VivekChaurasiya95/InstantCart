package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ContentResolver f19573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f19574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AssetFileDescriptor f19575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FileInputStream f19576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f19577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f19578j;

    public f(Context context) {
        super(false);
        this.f19573e = context.getContentResolver();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // com.google.android.exoplayer2.upstream.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        this.f19574f = null;
        try {
            FileInputStream fileInputStream = this.f19576h;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f19576h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f19575g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f19575g = null;
                    if (this.f19578j) {
                        this.f19578j = false;
                        d();
                    }
                } catch (IOException e2) {
                    throw new ContentDataSource$ContentDataSourceException(2000, e2);
                }
            } catch (Throwable th) {
                this.f19575g = null;
                if (this.f19578j) {
                    this.f19578j = false;
                    d();
                }
                throw th;
            }
        } catch (IOException e3) {
            throw new ContentDataSource$ContentDataSourceException(2000, e3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return this.f19574f;
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) throws ContentDataSource$ContentDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.f19577i;
        if (j2 != 0) {
            if (j2 != -1) {
                try {
                    i3 = (int) Math.min(j2, i3);
                } catch (IOException e2) {
                    throw new ContentDataSource$ContentDataSourceException(2000, e2);
                }
            }
            FileInputStream fileInputStream = this.f19576h;
            int i4 = com.google.android.exoplayer2.util.x.f19759a;
            int i5 = fileInputStream.read(bArr, i2, i3);
            if (i5 != -1) {
                long j3 = this.f19577i;
                if (j3 != -1) {
                    this.f19577i = j3 - ((long) i5);
                }
                b(i5);
                return i5;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) throws ContentDataSource$ContentDataSourceException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uri = mVar.f19612a;
            long j2 = mVar.f19617g;
            long j3 = mVar.f19616f;
            this.f19574f = uri;
            e();
            boolean zEquals = FirebaseAnalytics.Param.CONTENT.equals(mVar.f19612a.getScheme());
            ContentResolver contentResolver = this.f19573e;
            if (zEquals) {
                Bundle bundle = new Bundle();
                if (com.google.android.exoplayer2.util.x.f19759a >= 31) {
                    e.a(bundle);
                }
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uri, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            }
            this.f19575g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                String strValueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 36);
                sb.append("Could not open file descriptor for: ");
                sb.append(strValueOf);
                throw new ContentDataSource$ContentDataSourceException(2000, new IOException(sb.toString()));
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f19576h = fileInputStream;
            if (length != -1 && j3 > length) {
                throw new ContentDataSource$ContentDataSourceException(2008, null);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(startOffset + j3) - startOffset;
            if (jSkip != j3) {
                throw new ContentDataSource$ContentDataSourceException(2008, null);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f19577i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f19577i = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSource$ContentDataSourceException(2008, null);
                    }
                }
            } else {
                long j4 = length - jSkip;
                this.f19577i = j4;
                if (j4 < 0) {
                    throw new ContentDataSource$ContentDataSourceException(2008, null);
                }
            }
            if (j2 != -1) {
                long j5 = this.f19577i;
                this.f19577i = j5 == -1 ? j2 : Math.min(j5, j2);
            }
            this.f19578j = true;
            f(mVar);
            return j2 != -1 ? j2 : this.f19577i;
        } catch (ContentDataSource$ContentDataSourceException e2) {
            throw e2;
        } catch (IOException e3) {
            throw new ContentDataSource$ContentDataSourceException(e3 instanceof FileNotFoundException ? 2005 : 2000, e3);
        }
    }
}
