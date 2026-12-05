package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes8.dex */
public class BDSStateMap implements Serializable {
    private static final long serialVersionUID = -3464451825208522308L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeMap f89924a = new TreeMap();
    public transient long b;

    /* JADX WARN: Code duplicated, block: B:35:0x0116  */
    public BDSStateMap(m mVar, long j2, byte[] bArr, byte[] bArr2) {
        q qVar;
        long j3;
        int i2;
        int i3;
        m mVar2 = mVar;
        long j4 = 1;
        this.b = (1 << mVar2.f89959c) - 1;
        long j5 = 0;
        while (j5 < j2) {
            TreeMap treeMap = this.f89924a;
            q qVar2 = mVar2.b;
            int i4 = qVar2.b;
            long j6 = j5 >> i4;
            long j7 = (j4 << i4) - j4;
            long j8 = j4;
            int i5 = (int) (j5 & j7);
            f fVar = new f(1);
            fVar.f89951c = j6;
            fVar.f89940e = i5;
            h hVar = new h(fVar);
            int i6 = 1 << i4;
            int i7 = i6 - 1;
            if (i5 < i7) {
                if (((BDS) treeMap.get(org.bouncycastle.util.d.valueOf(0))) == null || i5 == 0) {
                    treeMap.put(org.bouncycastle.util.d.valueOf(0), new BDS(qVar2, bArr, bArr2, hVar));
                }
                TreeMap treeMap2 = this.f89924a;
                Integer numValueOf = org.bouncycastle.util.d.valueOf(0);
                BDS bds = (BDS) treeMap2.get(org.bouncycastle.util.d.valueOf(0));
                bds.getClass();
            } else {
                j5 = j5;
            }
            int i8 = 1;
            while (i8 < mVar2.f89960d) {
                int i9 = (int) (j6 & j7);
                long j9 = j6 >> i4;
                f fVar2 = new f(1);
                fVar2.b = i8;
                fVar2.f89951c = j9;
                fVar2.f89940e = i9;
                h hVar2 = new h(fVar2);
                if (treeMap.get(Integer.valueOf(i8)) != null) {
                    if (j5 == 0) {
                        qVar = qVar2;
                        j3 = j9;
                    } else {
                        qVar = qVar2;
                        j3 = j9;
                        if (j5 % ((long) Math.pow(i6, i8 + 1)) == 0) {
                        }
                    }
                    if (i9 < i7 || j5 == 0) {
                        i2 = i6;
                        i3 = i7;
                    } else {
                        i2 = i6;
                        i3 = i7;
                        if ((j5 + j8) % ((long) Math.pow(i6, i8)) == 0) {
                            TreeMap treeMap3 = this.f89924a;
                            Integer numValueOf2 = org.bouncycastle.util.d.valueOf(i8);
                            BDS bds2 = (BDS) treeMap3.get(org.bouncycastle.util.d.valueOf(i8));
                            bds2.getClass();
                        }
                    }
                    i8++;
                    i6 = i2;
                    i7 = i3;
                    qVar2 = qVar;
                    j6 = j3;
                    mVar2 = mVar;
                } else {
                    qVar = qVar2;
                    j3 = j9;
                }
                treeMap.put(Integer.valueOf(i8), new BDS(qVar, bArr, bArr2, hVar2));
                if (i9 < i7) {
                    i2 = i6;
                    i3 = i7;
                } else {
                    i2 = i6;
                    i3 = i7;
                }
                i8++;
                i6 = i2;
                i7 = i3;
                qVar2 = qVar;
                j6 = j3;
                mVar2 = mVar;
            }
            j5 += j8;
            mVar2 = mVar;
            j4 = j8;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.b = objectInputStream.available() != 0 ? objectInputStream.readLong() : 0L;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(this.b);
    }

    public final BDSStateMap a(org.bouncycastle.asn1.k kVar) {
        BDSStateMap bDSStateMap = new BDSStateMap(this.b);
        TreeMap treeMap = this.f89924a;
        for (Integer num : treeMap.keySet()) {
            BDS bds = (BDS) treeMap.get(num);
            bds.getClass();
            bDSStateMap.f89924a.put(num, new BDS(bds, kVar));
        }
        return bDSStateMap;
    }

    public BDSStateMap(BDSStateMap bDSStateMap, long j2) {
        for (Integer num : bDSStateMap.f89924a.keySet()) {
            this.f89924a.put(num, new BDS((BDS) bDSStateMap.f89924a.get(num)));
        }
        this.b = j2;
    }

    public BDSStateMap(long j2) {
        this.b = j2;
    }
}
