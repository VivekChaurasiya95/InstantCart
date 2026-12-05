package com.google.android.exoplayer2.text.dvb;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.google.android.exoplayer2.text.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f19055m;
    public final Object n;

    public a(List list) {
        this.f19055m = 0;
        byte[] bArr = (byte[]) list.get(0);
        int length = bArr.length;
        this.n = new i(((bArr[0] & 255) << 8) | (bArr[1] & 255), (bArr[3] & 255) | ((bArr[2] & 255) << 8));
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    @Override // com.google.android.exoplayer2.text.e
    public final com.google.android.exoplayer2.text.f e(int r49, boolean r50, byte[] r51) {
        /*
            Method dump skipped, instruction units count: 1280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.dvb.a.e(int, boolean, byte[]):com.google.android.exoplayer2.text.f");
    }

    public a() {
        this.f19055m = 1;
        this.n = new com.bumptech.glide.util.a();
    }
}
