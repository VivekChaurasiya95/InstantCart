package com.google.android.exoplayer2.text;

import android.os.Bundle;
import android.os.Parcel;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f19052a = new i(1);
    public final ArrayDeque b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19054d;

    public d() {
        for (int i2 = 0; i2 < 2; i2++) {
            this.b.addFirst(new c(this, 0));
        }
        this.f19053c = 0;
    }

    @Override // com.google.android.exoplayer2.text.g
    public final void a(long j2) {
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final Object b() {
        com.google.android.exoplayer2.util.c.i(!this.f19054d);
        if (this.f19053c != 2) {
            return null;
        }
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        c cVar = (c) arrayDeque.removeFirst();
        i iVar = this.f19052a;
        if (iVar.c(4)) {
            cVar.a(4);
        } else {
            long j2 = iVar.f17158f;
            ByteBuffer byteBuffer = iVar.f17156d;
            byteBuffer.getClass();
            byte[] bArrArray = byteBuffer.array();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.unmarshall(bArrArray, 0, bArrArray.length);
            parcelObtain.setDataPosition(0);
            Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
            parcelObtain.recycle();
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
            parcelableArrayList.getClass();
            cVar.f(iVar.f17158f, new com.google.android.exoplayer2.extractor.jpeg.c(j2, com.google.android.exoplayer2.util.b.f(b.s, parcelableArrayList)), 0L);
        }
        iVar.e();
        this.f19053c = 0;
        return cVar;
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final Object c() {
        com.google.android.exoplayer2.util.c.i(!this.f19054d);
        if (this.f19053c != 0) {
            return null;
        }
        this.f19053c = 1;
        return this.f19052a;
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final void d(i iVar) {
        com.google.android.exoplayer2.util.c.i(!this.f19054d);
        com.google.android.exoplayer2.util.c.i(this.f19053c == 1);
        com.google.android.exoplayer2.util.c.e(this.f19052a == iVar);
        this.f19053c = 2;
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final void flush() {
        com.google.android.exoplayer2.util.c.i(!this.f19054d);
        this.f19052a.e();
        this.f19053c = 0;
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final void release() {
        this.f19054d = true;
    }
}
