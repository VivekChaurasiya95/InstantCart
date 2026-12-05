package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.extractor.x;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.w;
import com.google.android.play.core.splitinstall.l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.util.a f18041d = new com.bumptech.glide.util.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f18042e = new x();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w f18043f;

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    @Override // com.google.android.play.core.splitinstall.l
    public final Metadata l(com.google.android.exoplayer2.metadata.c cVar, ByteBuffer byteBuffer) {
        int i2;
        Metadata.Entry spliceNullCommand;
        Metadata.Entry spliceScheduleCommand;
        com.bumptech.glide.util.a aVar;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        int iV;
        int iQ;
        int iQ2;
        long jR;
        boolean z4;
        List list;
        long j4;
        long j5;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i3;
        int i4;
        int iQ3;
        long j6;
        boolean z9;
        long j7;
        com.bumptech.glide.util.a aVar2 = this.f18041d;
        x xVar = this.f18042e;
        w wVar = this.f18043f;
        if (wVar != null) {
            long j8 = cVar.f17955i;
            synchronized (wVar) {
                j7 = wVar.b;
            }
            if (j8 != j7) {
                w wVar2 = new w(cVar.f17158f);
                this.f18043f = wVar2;
                wVar2.a(cVar.f17158f - cVar.f17955i);
            }
        } else {
            w wVar3 = new w(cVar.f17158f);
            this.f18043f = wVar3;
            wVar3.a(cVar.f17158f - cVar.f17955i);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        aVar2.y(iLimit, bArrArray);
        xVar.n(iLimit, bArrArray);
        xVar.r(39);
        boolean z10 = true;
        long jI = (((long) xVar.i(1)) << 32) | ((long) xVar.i(32));
        xVar.r(20);
        int i5 = xVar.i(12);
        int i6 = xVar.i(8);
        aVar2.B(14);
        if (i6 == 0) {
            i2 = 0;
            spliceNullCommand = new SpliceNullCommand();
        } else if (i6 != 255) {
            long jR2 = -9223372036854775807L;
            if (i6 != 4) {
                if (i6 == 5) {
                    w wVar4 = this.f18043f;
                    long jR3 = aVar2.r();
                    boolean z11 = (aVar2.q() & 128) != 0;
                    List list2 = Collections.EMPTY_LIST;
                    if (z11) {
                        list = list2;
                        j4 = -9223372036854775807L;
                        j5 = -9223372036854775807L;
                        z5 = false;
                        z6 = false;
                        z7 = false;
                        z8 = false;
                        i3 = 0;
                        i4 = 0;
                        iQ3 = 0;
                    } else {
                        int iQ4 = aVar2.q();
                        boolean z12 = (iQ4 & 128) != 0;
                        boolean z13 = (iQ4 & 64) != 0;
                        boolean z14 = (iQ4 & 32) != 0;
                        boolean z15 = (iQ4 & 16) != 0;
                        long jA = (!z13 || z15) ? -9223372036854775807L : TimeSignalCommand.a(jI, aVar2);
                        if (z13) {
                            j6 = 90;
                        } else {
                            int iQ5 = aVar2.q();
                            ArrayList arrayList = new ArrayList(iQ5);
                            j6 = 90;
                            for (int i7 = 0; i7 < iQ5; i7++) {
                                int iQ6 = aVar2.q();
                                long jA2 = !z15 ? TimeSignalCommand.a(jI, aVar2) : -9223372036854775807L;
                                arrayList.add(new b(iQ6, jA2, wVar4.b(jA2)));
                            }
                            list2 = arrayList;
                        }
                        if (z14) {
                            long jQ = aVar2.q();
                            z9 = (jQ & 128) != 0;
                            jR2 = ((((jQ & 1) << 32) | aVar2.r()) * 1000) / j6;
                        } else {
                            z9 = false;
                        }
                        int iV2 = aVar2.v();
                        int iQ7 = aVar2.q();
                        iQ3 = aVar2.q();
                        list = list2;
                        z7 = z15;
                        z8 = z9;
                        i3 = iV2;
                        i4 = iQ7;
                        j5 = jR2;
                        j4 = jA;
                        z5 = z12;
                        z6 = z13;
                    }
                    spliceNullCommand = new SpliceInsertCommand(jR3, z11, z5, z6, z7, j4, wVar4.b(j4), list, z8, j5, i3, i4, iQ3);
                } else if (i6 != 6) {
                    spliceScheduleCommand = null;
                } else {
                    w wVar5 = this.f18043f;
                    long jA3 = TimeSignalCommand.a(jI, aVar2);
                    spliceScheduleCommand = new TimeSignalCommand(jA3, wVar5.b(jA3));
                }
                i2 = 0;
            } else {
                int iQ8 = aVar2.q();
                ArrayList arrayList2 = new ArrayList(iQ8);
                int i8 = 0;
                while (i8 < iQ8) {
                    long jR4 = aVar2.r();
                    boolean z16 = (aVar2.q() & 128) != 0 ? z10 : false;
                    ArrayList arrayList3 = new ArrayList();
                    if (z16) {
                        aVar = aVar2;
                        j2 = -9223372036854775807L;
                        j3 = -9223372036854775807L;
                        z = false;
                        z2 = false;
                        z3 = false;
                        iV = 0;
                        iQ = 0;
                        iQ2 = 0;
                    } else {
                        int iQ9 = aVar2.q();
                        boolean z17 = (iQ9 & 128) != 0 ? z10 : false;
                        boolean z18 = (iQ9 & 64) != 0 ? z10 : false;
                        boolean z19 = (iQ9 & 32) != 0 ? z10 : false;
                        long jR5 = z18 ? aVar2.r() : -9223372036854775807L;
                        if (!z18) {
                            int iQ10 = aVar2.q();
                            ArrayList arrayList4 = new ArrayList(iQ10);
                            int i9 = 0;
                            while (i9 < iQ10) {
                                com.bumptech.glide.util.a aVar3 = aVar2;
                                arrayList4.add(new c(aVar2.q(), aVar3.r()));
                                i9++;
                                aVar2 = aVar3;
                            }
                            arrayList3 = arrayList4;
                        }
                        aVar = aVar2;
                        if (z19) {
                            long jQ2 = aVar.q();
                            z4 = (jQ2 & 128) != 0;
                            jR = ((((jQ2 & 1) << 32) | aVar.r()) * 1000) / 90;
                        } else {
                            jR = -9223372036854775807L;
                            z4 = false;
                        }
                        j3 = jR;
                        z3 = z4;
                        iV = aVar.v();
                        z = z17;
                        z2 = z18;
                        j2 = jR5;
                        iQ = aVar.q();
                        iQ2 = aVar.q();
                    }
                    arrayList2.add(new d(jR4, z16, z, z2, arrayList3, j2, z3, j3, iV, iQ, iQ2));
                    i8++;
                    aVar2 = aVar;
                    z10 = true;
                }
                spliceScheduleCommand = new SpliceScheduleCommand(arrayList2);
            }
            spliceNullCommand = spliceScheduleCommand;
            i2 = 0;
        } else {
            long jR6 = aVar2.r();
            int i10 = i5 - 4;
            byte[] bArr = new byte[i10];
            i2 = 0;
            aVar2.c(0, bArr, i10);
            spliceNullCommand = new PrivateCommand(jR6, jI, bArr);
        }
        if (spliceNullCommand == null) {
            return new Metadata(new Metadata.Entry[i2]);
        }
        Metadata.Entry[] entryArr = new Metadata.Entry[1];
        entryArr[i2] = spliceNullCommand;
        return new Metadata(entryArr);
    }
}
