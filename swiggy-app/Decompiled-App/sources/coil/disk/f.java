package coil.disk;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13169a = 0;
    public final Closeable b;

    public f(File file) {
        if (file.exists()) {
            this.b = new FileInputStream(file).getChannel();
        } else {
            com.google.gson.internal.c.t("File is null or does not exist");
            throw null;
        }
    }

    public List a() throws IOException {
        com.getkeepsafe.relinker.elf.b bVar;
        long j2;
        int i2;
        com.getkeepsafe.relinker.elf.a aVar;
        com.getkeepsafe.relinker.elf.d dVar;
        FileChannel fileChannel = (FileChannel) this.b;
        fileChannel.position(0L);
        ArrayList arrayList = new ArrayList();
        fileChannel.position(0L);
        int i3 = 8;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        if (k(byteBufferAllocate, 0L) != 1179403647) {
            com.google.gson.internal.c.t("Invalid ELF Magic!");
            return null;
        }
        d(byteBufferAllocate, 4L, 1);
        short s = (short) (byteBufferAllocate.get() & 255);
        long j3 = 5;
        d(byteBufferAllocate, 5L, 1);
        int i4 = 0;
        boolean z = ((short) (byteBufferAllocate.get() & 255)) == 2;
        if (s == 1) {
            bVar = new com.getkeepsafe.relinker.elf.b(z, this, 0);
        } else {
            if (s != 2) {
                defpackage.e.f("Invalid class type!");
                return null;
            }
            bVar = new com.getkeepsafe.relinker.elf.b(z, this, 1);
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(8);
        if (bVar.f16470a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        byteBufferAllocate2.order(byteOrder);
        long j4 = 0;
        long j5 = bVar.f16473e;
        int i5 = bVar.f16474f;
        f fVar = bVar.f16475g;
        if (j5 == 65535) {
            switch (i5) {
                case 0:
                    dVar = new com.getkeepsafe.relinker.elf.d();
                    ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(4);
                    byteBufferAllocate3.order(bVar.f16470a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
                    dVar.f16479a = fVar.k(byteBufferAllocate3, bVar.f16471c + ((long) 0) + 28);
                    break;
                default:
                    dVar = new com.getkeepsafe.relinker.elf.d();
                    ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(8);
                    byteBufferAllocate4.order(bVar.f16470a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
                    dVar.f16479a = fVar.k(byteBufferAllocate4, bVar.f16471c + ((long) 0) + 44);
                    break;
            }
            j5 = dVar.f16479a;
        } else {
            i5 = i5;
            j3 = 5;
        }
        long j6 = 0;
        while (true) {
            if (j6 < j5) {
                com.getkeepsafe.relinker.elf.c cVarA = bVar.a(j6);
                long j7 = j6;
                if (cVarA.f16476a == 2) {
                    j2 = cVarA.b;
                } else {
                    j6 = j7 + 1;
                }
            } else {
                j2 = 0;
            }
        }
        if (j2 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j8 = 0;
        while (true) {
            switch (i5) {
                case 0:
                    i2 = i3;
                    aVar = new com.getkeepsafe.relinker.elf.a();
                    ByteBuffer byteBufferAllocate5 = ByteBuffer.allocate(4);
                    byteBufferAllocate5.order(bVar.f16470a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
                    long j9 = ((long) (i4 * 8)) + j2;
                    aVar.f16469a = fVar.k(byteBufferAllocate5, j9);
                    aVar.b = fVar.k(byteBufferAllocate5, j9 + 4);
                    break;
                default:
                    aVar = new com.getkeepsafe.relinker.elf.a();
                    ByteBuffer byteBufferAllocate6 = ByteBuffer.allocate(i3);
                    byteBufferAllocate6.order(bVar.f16470a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
                    long j10 = ((long) (i4 * 16)) + j2;
                    fVar.d(byteBufferAllocate6, j10, i3);
                    aVar.f16469a = byteBufferAllocate6.getLong();
                    i2 = 8;
                    fVar.d(byteBufferAllocate6, j10 + 8, 8);
                    aVar.b = byteBufferAllocate6.getLong();
                    break;
            }
            long j11 = aVar.f16469a;
            if (j11 == 1) {
                arrayList2.add(Long.valueOf(aVar.b));
            } else if (j11 == j3) {
                j8 = aVar.b;
            }
            i4++;
            if (aVar.f16469a == j4) {
                if (j8 == j4) {
                    defpackage.e.f("String table offset not found!");
                    return null;
                }
                for (long j12 = j4; j12 < j5; j12++) {
                    com.getkeepsafe.relinker.elf.c cVarA2 = bVar.a(j12);
                    if (cVarA2.f16476a == 1) {
                        long j13 = cVarA2.f16477c;
                        if (j13 <= j8 && j8 <= cVarA2.f16478d + j13) {
                            long j14 = (j8 - j13) + cVarA2.b;
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                long jLongValue = ((Long) it.next()).longValue() + j14;
                                StringBuilder sb = new StringBuilder();
                                while (true) {
                                    long j15 = jLongValue + 1;
                                    d(byteBufferAllocate2, jLongValue, 1);
                                    short s2 = (short) (byteBufferAllocate2.get() & 255);
                                    if (s2 != 0) {
                                        sb.append((char) s2);
                                        jLongValue = j15;
                                    }
                                }
                                arrayList.add(sb.toString());
                            }
                            return arrayList;
                        }
                    }
                }
                defpackage.e.f("Could not map vma to file offset!");
                return null;
            }
            i3 = i2;
            j4 = j4;
            j5 = j5;
            j2 = j2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i2 = this.f13169a;
        Closeable closeable = this.b;
        switch (i2) {
            case 0:
                ((b) closeable).close();
                break;
            default:
                ((FileChannel) closeable).close();
                break;
        }
    }

    public void d(ByteBuffer byteBuffer, long j2, int i2) {
        byteBuffer.position(0);
        byteBuffer.limit(i2);
        long j3 = 0;
        while (j3 < i2) {
            int i3 = ((FileChannel) this.b).read(byteBuffer, j2 + j3);
            if (i3 == -1) {
                kotlinx.io.a.o();
                return;
            }
            j3 += (long) i3;
        }
        byteBuffer.position(0);
    }

    public int e(ByteBuffer byteBuffer, long j2) {
        d(byteBuffer, j2, 2);
        return byteBuffer.getShort() & 65535;
    }

    public long k(ByteBuffer byteBuffer, long j2) {
        d(byteBuffer, j2, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    public f(b bVar) {
        this.b = bVar;
    }
}
