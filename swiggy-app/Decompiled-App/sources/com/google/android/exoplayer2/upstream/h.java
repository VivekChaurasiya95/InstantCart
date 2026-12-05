package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f19579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f19580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19582h;

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
        if (this.f19580f != null) {
            this.f19580f = null;
            d();
        }
        this.f19579e = null;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        m mVar = this.f19579e;
        if (mVar != null) {
            return mVar.f19612a;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        int i4 = this.f19582h;
        if (i4 == 0) {
            return -1;
        }
        int iMin = Math.min(i3, i4);
        byte[] bArr2 = this.f19580f;
        int i5 = com.google.android.exoplayer2.util.x.f19759a;
        System.arraycopy(bArr2, this.f19581g, bArr, i2, iMin);
        this.f19581g += iMin;
        this.f19582h -= iMin;
        b(iMin);
        return iMin;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) throws DataSourceException, ParserException {
        e();
        this.f19579e = mVar;
        Uri uri = mVar.f19612a;
        long j2 = mVar.f19617g;
        String scheme = uri.getScheme();
        boolean zEquals = "data".equals(scheme);
        String strValueOf = String.valueOf(scheme);
        com.google.android.exoplayer2.util.c.f(zEquals, strValueOf.length() != 0 ? "Unsupported scheme: ".concat(strValueOf) : new String("Unsupported scheme: "));
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            String strValueOf2 = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(strValueOf2.length() + 23);
            sb.append("Unexpected URI format: ");
            sb.append(strValueOf2);
            throw new ParserException(sb.toString(), null, true, 0);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f19580f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e2) {
                String strValueOf3 = String.valueOf(str);
                throw new ParserException(strValueOf3.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(strValueOf3) : new String("Error while parsing Base64 encoded string: "), e2, true, 0);
            }
        } else {
            this.f19580f = URLDecoder.decode(str, com.google.common.base.i.f22912a.name()).getBytes(com.google.common.base.i.f22913c);
        }
        long j3 = mVar.f19616f;
        byte[] bArr = this.f19580f;
        if (j3 > bArr.length) {
            this.f19580f = null;
            throw new DataSourceException(2008);
        }
        int i3 = (int) j3;
        this.f19581g = i3;
        int length = bArr.length - i3;
        this.f19582h = length;
        if (j2 != -1) {
            this.f19582h = (int) Math.min(length, j2);
        }
        f(mVar);
        return j2 != -1 ? j2 : this.f19582h;
    }
}
