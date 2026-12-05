package com.google.android.exoplayer2.source.rtsp;

import android.os.Handler;
import com.google.common.collect.ImmutableList;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements com.google.android.exoplayer2.upstream.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataInputStream f18810a;
    public final androidx.camera.core.impl.w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f18811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f18812d;

    public u(w wVar, InputStream inputStream) {
        this.f18812d = wVar;
        this.f18810a = new DataInputStream(inputStream);
        androidx.camera.core.impl.w wVar2 = new androidx.camera.core.impl.w();
        wVar2.f1636c = new ArrayList();
        wVar2.f1635a = 1;
        this.b = wVar2;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void A() {
        this.f18811c = true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    @Override // com.google.android.exoplayer2.upstream.f0
    public final void m() throws IOException {
        String str;
        while (!this.f18811c) {
            byte b = this.f18810a.readByte();
            if (b == 36) {
                int unsignedByte = this.f18810a.readUnsignedByte();
                int unsignedShort = this.f18810a.readUnsignedShort();
                byte[] bArr = new byte[unsignedShort];
                this.f18810a.readFully(bArr, 0, unsignedShort);
                e0 e0Var = (e0) this.f18812d.f18817c.get(Integer.valueOf(unsignedByte));
                if (e0Var != null && !this.f18812d.f18820f) {
                    e0Var.f18712e.add(bArr);
                }
            } else if (this.f18812d.f18820f) {
                continue;
            } else {
                in.swiggy.android.mndutils.m mVar = this.f18812d.f18816a;
                androidx.camera.core.impl.w wVar = this.b;
                DataInputStream dataInputStream = this.f18810a;
                wVar.getClass();
                ImmutableList immutableListA = wVar.a(androidx.camera.core.impl.w.b(b, dataInputStream));
                while (immutableListA == null) {
                    if (wVar.f1635a == 3) {
                        long j2 = wVar.b;
                        if (j2 <= 0) {
                            defpackage.e.f("Expects a greater than zero Content-Length.");
                            return;
                        }
                        int iB = com.google.common.primitives.a.b(j2);
                        com.google.android.exoplayer2.util.c.i(iB != -1);
                        byte[] bArr2 = new byte[iB];
                        dataInputStream.readFully(bArr2, 0, iB);
                        ArrayList arrayList = (ArrayList) wVar.f1636c;
                        com.google.android.exoplayer2.util.c.i(wVar.f1635a == 3);
                        if (iB > 0) {
                            int i2 = iB - 1;
                            if (bArr2[i2] == 10) {
                                if (iB > 1) {
                                    int i3 = iB - 2;
                                    if (bArr2[i3] == 13) {
                                        str = new String(bArr2, 0, i3, w.f18815g);
                                    } else {
                                        str = new String(bArr2, 0, i2, w.f18815g);
                                    }
                                } else {
                                    str = new String(bArr2, 0, i2, w.f18815g);
                                }
                                arrayList.add(str);
                                immutableListA = ImmutableList.j(arrayList);
                                ((ArrayList) wVar.f1636c).clear();
                                wVar.f1635a = 1;
                                wVar.b = 0L;
                            }
                        }
                        com.google.gson.internal.c.t("Message body is empty or does not end with a LF.");
                        return;
                    }
                    immutableListA = wVar.a(androidx.camera.core.impl.w.b(dataInputStream.readByte(), dataInputStream));
                }
                ((Handler) mVar.b).post(new androidx.work.impl.utils.c(15, mVar, immutableListA));
            }
        }
    }
}
