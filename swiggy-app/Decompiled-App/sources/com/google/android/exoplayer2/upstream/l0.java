package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Resources f19605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Uri f19607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AssetFileDescriptor f19608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FileInputStream f19609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f19610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f19611k;

    public l0(Context context) {
        super(false);
        this.f19605e = context.getResources();
        this.f19606f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i2) {
        StringBuilder sb = new StringBuilder(26);
        sb.append("rawresource:///");
        sb.append(i2);
        return Uri.parse(sb.toString());
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // com.google.android.exoplayer2.upstream.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        this.f19607g = null;
        try {
            FileInputStream fileInputStream = this.f19609i;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f19609i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f19608h;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f19608h = null;
                    if (this.f19611k) {
                        this.f19611k = false;
                        d();
                    }
                } catch (IOException e2) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(null, e2, 2000);
                }
            } catch (Throwable th) {
                this.f19608h = null;
                if (this.f19611k) {
                    this.f19611k = false;
                    d();
                }
                throw th;
            }
        } catch (IOException e3) {
            throw new RawResourceDataSource$RawResourceDataSourceException(null, e3, 2000);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return this.f19607g;
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) throws RawResourceDataSource$RawResourceDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.f19610j;
        if (j2 != 0) {
            if (j2 != -1) {
                try {
                    i3 = (int) Math.min(j2, i3);
                } catch (IOException e2) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(null, e2, 2000);
                }
            }
            FileInputStream fileInputStream = this.f19609i;
            int i4 = com.google.android.exoplayer2.util.x.f19759a;
            int i5 = fileInputStream.read(bArr, i2, i3);
            long j3 = this.f19610j;
            if (i5 != -1) {
                if (j3 != -1) {
                    this.f19610j = j3 - ((long) i5);
                }
                b(i5);
                return i5;
            }
            if (j3 != -1) {
                throw new RawResourceDataSource$RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) throws RawResourceDataSource$RawResourceDataSourceException {
        int identifier;
        Uri uri = mVar.f19612a;
        long j2 = mVar.f19617g;
        long j3 = mVar.f19616f;
        this.f19607g = uri;
        boolean zEquals = TextUtils.equals("rawresource", uri.getScheme());
        Resources resources = this.f19605e;
        if (zEquals) {
            try {
                String lastPathSegment = uri.getLastPathSegment();
                lastPathSegment.getClass();
                identifier = Integer.parseInt(lastPathSegment);
            } catch (NumberFormatException unused) {
                throw new RawResourceDataSource$RawResourceDataSourceException("Resource identifier must be an integer.", null, RibbonData.CONTENT_MODE_TEXT);
            }
        } else {
            if (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1) {
                String lastPathSegment2 = uri.getLastPathSegment();
                lastPathSegment2.getClass();
                if (lastPathSegment2.matches("\\d+")) {
                    String lastPathSegment3 = uri.getLastPathSegment();
                    lastPathSegment3.getClass();
                    identifier = Integer.parseInt(lastPathSegment3);
                }
            }
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new RawResourceDataSource$RawResourceDataSourceException("URI must either use scheme rawresource or android.resource", null, RibbonData.CONTENT_MODE_TEXT);
            }
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                path = path.substring(1);
            }
            String host = uri.getHost();
            String strConcat = TextUtils.isEmpty(host) ? "" : String.valueOf(host).concat(":");
            identifier = resources.getIdentifier(path.length() != 0 ? strConcat.concat(path) : new String(strConcat), "raw", this.f19606f);
            if (identifier == 0) {
                throw new RawResourceDataSource$RawResourceDataSourceException("Resource not found.", null, 2005);
            }
        }
        e();
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(identifier);
            this.f19608h = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                String strValueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 24);
                sb.append("Resource is compressed: ");
                sb.append(strValueOf);
                throw new RawResourceDataSource$RawResourceDataSourceException(sb.toString(), null, 2000);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.f19609i = fileInputStream;
            try {
                if (length != -1 && j3 > length) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(null, null, 2008);
                }
                long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j3) - startOffset;
                if (jSkip != j3) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(null, null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.f19610j = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f19610j = size;
                        if (size < 0) {
                            throw new RawResourceDataSource$RawResourceDataSourceException(null, null, 2008);
                        }
                    }
                } else {
                    long j4 = length - jSkip;
                    this.f19610j = j4;
                    if (j4 < 0) {
                        throw new DataSourceException(2008);
                    }
                }
                if (j2 != -1) {
                    long j5 = this.f19610j;
                    this.f19610j = j5 == -1 ? j2 : Math.min(j5, j2);
                }
                this.f19611k = true;
                f(mVar);
                return j2 != -1 ? j2 : this.f19610j;
            } catch (RawResourceDataSource$RawResourceDataSourceException e2) {
                throw e2;
            } catch (IOException e3) {
                throw new RawResourceDataSource$RawResourceDataSourceException(null, e3, 2000);
            }
        } catch (Resources.NotFoundException e4) {
            throw new RawResourceDataSource$RawResourceDataSourceException(null, e4, 2005);
        }
    }
}
