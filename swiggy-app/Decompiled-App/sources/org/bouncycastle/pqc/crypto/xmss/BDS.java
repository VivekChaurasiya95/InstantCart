package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes8.dex */
public final class BDS implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient in.swiggy.klytics.transformer.c f89914a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f89915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f89916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f89917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TreeMap f89918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Stack f89919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TreeMap f89920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f89921i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f89922j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient int f89923k;

    public BDS(BDS bds, org.bouncycastle.asn1.k kVar) {
        this.f89914a = new in.swiggy.klytics.transformer.c(new androidx.collection.i(kVar));
        this.b = bds.b;
        this.f89916d = bds.f89916d;
        ArrayList arrayList = new ArrayList();
        this.f89917e = arrayList;
        arrayList.addAll(bds.f89917e);
        this.f89918f = new TreeMap();
        for (Integer num : bds.f89918f.keySet()) {
            this.f89918f.put(num, (LinkedList) ((LinkedList) bds.f89918f.get(num)).clone());
        }
        Stack stack = new Stack();
        this.f89919g = stack;
        stack.addAll(bds.f89919g);
        this.f89915c = new ArrayList();
        Iterator it = bds.f89915c.iterator();
        while (it.hasNext()) {
            this.f89915c.add(((BDSTreeHash) it.next()).clone());
        }
        this.f89920h = new TreeMap((Map) bds.f89920h);
        int i2 = bds.f89921i;
        this.f89921i = i2;
        this.f89923k = bds.f89923k;
        this.f89922j = bds.f89922j;
        if (this.f89917e == null) {
            defpackage.e.f("authenticationPath == null");
            throw null;
        }
        if (this.f89918f == null) {
            defpackage.e.f("retain == null");
            throw null;
        }
        if (this.f89919g == null) {
            defpackage.e.f("stack == null");
            throw null;
        }
        if (this.f89915c == null) {
            defpackage.e.f("treeHashInstances == null");
            throw null;
        }
        if (in.swiggy.android.widget.rxcards.viewmodels.rig.o.D(this.b, i2)) {
            return;
        }
        defpackage.e.f("index in BDS state out of bounds");
        throw null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iAvailable = objectInputStream.available();
        int i2 = this.b;
        this.f89923k = iAvailable != 0 ? objectInputStream.readInt() : (1 << i2) - 1;
        int i3 = this.f89923k;
        if (i3 > (1 << i2) - 1 || this.f89921i > i3 + 1 || objectInputStream.available() != 0) {
            kotlinx.io.a.B("inconsistent BDS data detected");
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.f89923k);
    }

    public final void a(byte[] bArr, byte[] bArr2, h hVar) {
        h hVar2;
        int i2;
        h hVar3 = hVar;
        long j2 = hVar3.b;
        int i3 = hVar3.f89953a;
        int i4 = 0;
        f fVar = new f(0);
        fVar.b = i3;
        fVar.f89951c = j2;
        g gVar = new g(fVar);
        d dVar = new d();
        dVar.b = i3;
        dVar.f89951c = j2;
        e eVar = new e(dVar);
        int i5 = 0;
        while (true) {
            int i6 = this.b;
            int i7 = 1 << i6;
            Stack stack = this.f89919g;
            if (i5 >= i7) {
                return;
            }
            f fVar2 = new f(1);
            fVar2.b = hVar3.f89953a;
            fVar2.f89951c = hVar3.b;
            fVar2.f89940e = i5;
            fVar2.f89941f = hVar3.f89947f;
            fVar2.f89942g = hVar3.f89948g;
            fVar2.f89952d = hVar3.f89955d;
            h hVar4 = new h(fVar2);
            in.swiggy.klytics.transformer.c cVar = this.f89914a;
            cVar.d(cVar.c(bArr2, hVar4), bArr);
            io.github.jamsesso.jsonlogic.evaluator.b bVarB = cVar.b(hVar4);
            f fVar3 = new f(i4);
            fVar3.b = gVar.f89953a;
            fVar3.f89951c = gVar.b;
            fVar3.f89940e = i5;
            fVar3.f89941f = gVar.f89944f;
            fVar3.f89942g = gVar.f89945g;
            fVar3.f89952d = gVar.f89955d;
            gVar = new g(fVar3);
            XMSSNode xMSSNodeV = in.swiggy.android.widget.clustercard.di.a.v(cVar, bVarB, gVar);
            d dVar2 = new d();
            dVar2.b = eVar.f89953a;
            dVar2.f89951c = eVar.b;
            dVar2.f89937f = i5;
            dVar2.f89952d = eVar.f89955d;
            eVar = new e(dVar2);
            while (!stack.isEmpty()) {
                int i8 = ((XMSSNode) stack.peek()).f89930a;
                int i9 = xMSSNodeV.f89930a;
                if (i8 != i9) {
                    break;
                }
                int i10 = i5 / (1 << i9);
                if (i10 == 1) {
                    this.f89917e.add(xMSSNodeV);
                }
                int i11 = this.f89916d;
                if (i10 == 3) {
                    if (i9 < i6 - i11) {
                        BDSTreeHash bDSTreeHash = (BDSTreeHash) this.f89915c.get(i9);
                        bDSTreeHash.f89925a = xMSSNodeV;
                        bDSTreeHash.f89926c = i9;
                        hVar2 = hVar4;
                        if (i9 == bDSTreeHash.b) {
                            bDSTreeHash.f89929f = true;
                        }
                    } else {
                        hVar2 = hVar4;
                    }
                    i2 = 3;
                } else {
                    hVar2 = hVar4;
                    i2 = 3;
                }
                if (i10 >= i2 && (i10 & 1) == 1 && i9 >= i6 - i11 && i9 <= i6 - 2) {
                    Integer numValueOf = Integer.valueOf(i9);
                    TreeMap treeMap = this.f89918f;
                    if (treeMap.get(numValueOf) == null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(xMSSNodeV);
                        treeMap.put(Integer.valueOf(i9), linkedList);
                    } else {
                        ((LinkedList) treeMap.get(Integer.valueOf(i9))).add(xMSSNodeV);
                    }
                }
                d dVar3 = new d();
                dVar3.b = eVar.f89953a;
                dVar3.f89951c = eVar.b;
                dVar3.f89936e = eVar.f89938e;
                dVar3.f89937f = (eVar.f89939f - 1) / 2;
                dVar3.f89952d = eVar.f89955d;
                e eVar2 = new e(dVar3);
                XMSSNode xMSSNodeB = in.swiggy.android.widget.clustercard.di.a.B(cVar, (XMSSNode) stack.pop(), xMSSNodeV, eVar2);
                xMSSNodeV = new XMSSNode(xMSSNodeB.f89930a + 1, in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(xMSSNodeB.b));
                d dVar4 = new d();
                dVar4.b = eVar2.f89953a;
                dVar4.f89951c = eVar2.b;
                dVar4.f89936e = eVar2.f89938e + 1;
                dVar4.f89937f = eVar2.f89939f;
                dVar4.f89952d = eVar2.f89955d;
                eVar = new e(dVar4);
                hVar4 = hVar2;
            }
            stack.push(xMSSNodeV);
            i5++;
            hVar3 = hVar4;
            i4 = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [int] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r5v19, types: [int] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [int] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v7 */
    public final void b(byte[] bArr, byte[] bArr2, h hVar) {
        int i2;
        ?? r9;
        h hVar2;
        int i3;
        int i4;
        Stack stack;
        int i5;
        int i6;
        int i7;
        long j2;
        int i8;
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        h hVar3 = hVar;
        long j3 = hVar3.b;
        int i9 = hVar3.f89953a;
        if (this.f89922j) {
            defpackage.e.f("index already used");
            return;
        }
        int i10 = this.f89921i;
        ?? r10 = 1;
        if (i10 > this.f89923k - 1) {
            defpackage.e.f("index out of bounds");
            return;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i2 = this.b;
            if (i12 >= i2) {
                i12 = 0;
                break;
            } else if (((i10 >> i12) & 1) == 0) {
                break;
            } else {
                i12++;
            }
        }
        int i13 = (this.f89921i >> (i12 + 1)) & 1;
        TreeMap treeMap = this.f89920h;
        ArrayList arrayList = this.f89917e;
        if (i13 == 0 && i12 < i2 - 1) {
            treeMap.put(Integer.valueOf(i12), arrayList.get(i12));
        }
        ArrayList<BDSTreeHash> arrayList2 = this.f89915c;
        int i14 = this.f89916d;
        in.swiggy.klytics.transformer.c cVar = this.f89914a;
        if (i12 == 0) {
            f fVar = new f(1);
            fVar.b = i9;
            fVar.f89951c = j3;
            fVar.f89940e = this.f89921i;
            fVar.f89941f = hVar3.f89947f;
            fVar.f89942g = hVar3.f89948g;
            fVar.f89952d = hVar3.f89955d;
            hVar3 = new h(fVar);
            cVar.d(cVar.c(bArr4, hVar3), bArr3);
            io.github.jamsesso.jsonlogic.evaluator.b bVarB = cVar.b(hVar3);
            f fVar2 = new f(0);
            fVar2.b = i9;
            fVar2.f89951c = j3;
            fVar2.f89940e = this.f89921i;
            fVar2.f89941f = 0;
            fVar2.f89942g = 0;
            fVar2.f89952d = 0;
            arrayList.set(0, in.swiggy.android.widget.clustercard.di.a.v(cVar, bVarB, new g(fVar2)));
        } else {
            ?? r16 = 1;
            d dVar = new d();
            dVar.b = i9;
            dVar.f89951c = j3;
            int i15 = i12 - 1;
            dVar.f89936e = i15;
            dVar.f89937f = this.f89921i >> i12;
            dVar.f89952d = 0;
            e eVar = new e(dVar);
            cVar.d(cVar.c(bArr4, hVar3), bArr3);
            XMSSNode xMSSNodeB = in.swiggy.android.widget.clustercard.di.a.B(cVar, (XMSSNode) arrayList.get(i15), (XMSSNode) treeMap.get(Integer.valueOf(i15)), eVar);
            arrayList.set(i12, new XMSSNode(xMSSNodeB.f89930a + 1, in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(xMSSNodeB.b)));
            treeMap.remove(Integer.valueOf(i15));
            int i16 = 0;
            while (i16 < i12) {
                arrayList.set(i16, i16 < i2 - i14 ? ((BDSTreeHash) arrayList2.get(i16)).f89925a : ((LinkedList) this.f89918f.get(Integer.valueOf(i16))).removeFirst());
                i16++;
            }
            int iMin = Math.min(i12, i2 - i14);
            int i17 = 0;
            while (i17 < iMin) {
                int i18 = ((r16 << i17) * 3) + this.f89921i + 1;
                if (i18 < (r16 << i2)) {
                    BDSTreeHash bDSTreeHash = (BDSTreeHash) arrayList2.get(i17);
                    bDSTreeHash.f89925a = null;
                    bDSTreeHash.f89926c = bDSTreeHash.b;
                    bDSTreeHash.f89927d = i18;
                    r9 = r16;
                    bDSTreeHash.f89928e = r9;
                    bDSTreeHash.f89929f = false;
                } else {
                    r9 = r16;
                }
                i17++;
                r16 = r9;
            }
            r10 = r16;
        }
        BDSTreeHash bDSTreeHash2 = null;
        int i19 = 0;
        ?? r11 = r10;
        while (i19 < ((i2 - i14) >> r11)) {
            BDSTreeHash bDSTreeHash3 = bDSTreeHash2;
            for (BDSTreeHash bDSTreeHash4 : arrayList2) {
                if (!bDSTreeHash4.f89929f && bDSTreeHash4.f89928e && (bDSTreeHash3 == null || bDSTreeHash4.b() < bDSTreeHash3.b() || (bDSTreeHash4.b() == bDSTreeHash3.b() && bDSTreeHash4.f89927d < bDSTreeHash3.f89927d))) {
                    bDSTreeHash3 = bDSTreeHash4;
                }
            }
            if (bDSTreeHash3 != null) {
                int i20 = bDSTreeHash3.b;
                if (bDSTreeHash3.f89929f || !bDSTreeHash3.f89928e) {
                    defpackage.e.f("finished or not initialized");
                    return;
                }
                f fVar3 = new f(1);
                fVar3.b = hVar3.f89953a;
                fVar3.f89951c = hVar3.b;
                int i21 = bDSTreeHash3.f89927d;
                fVar3.f89940e = i21;
                fVar3.f89941f = hVar3.f89947f;
                fVar3.f89942g = hVar3.f89948g;
                fVar3.f89952d = hVar3.f89955d;
                h hVar4 = new h(fVar3);
                f fVar4 = new f(i11);
                int i22 = hVar4.f89953a;
                fVar4.b = i22;
                i4 = i2;
                long j4 = hVar4.b;
                fVar4.f89951c = j4;
                fVar4.f89940e = i21;
                hVar2 = hVar3;
                g gVar = new g(fVar4);
                d dVar2 = new d();
                dVar2.b = i22;
                dVar2.f89951c = j4;
                dVar2.f89937f = i21;
                e eVar2 = new e(dVar2);
                cVar.d(cVar.c(bArr4, hVar4), bArr3);
                XMSSNode xMSSNodeV = in.swiggy.android.widget.clustercard.di.a.v(cVar, cVar.b(hVar4), gVar);
                while (true) {
                    stack = this.f89919g;
                    boolean zIsEmpty = stack.isEmpty();
                    i5 = eVar2.f89955d;
                    i6 = eVar2.f89939f;
                    i7 = eVar2.f89938e;
                    j2 = eVar2.b;
                    i8 = eVar2.f89953a;
                    if (zIsEmpty) {
                        i3 = i19;
                        break;
                    }
                    i3 = i19;
                    if (((XMSSNode) stack.peek()).f89930a != xMSSNodeV.f89930a || ((XMSSNode) stack.peek()).f89930a == i20) {
                        break;
                    }
                    d dVar3 = new d();
                    dVar3.b = i8;
                    dVar3.f89951c = j2;
                    dVar3.f89936e = i7;
                    dVar3.f89937f = (i6 - 1) / 2;
                    dVar3.f89952d = i5;
                    e eVar3 = new e(dVar3);
                    XMSSNode xMSSNodeB2 = in.swiggy.android.widget.clustercard.di.a.B(cVar, (XMSSNode) stack.pop(), xMSSNodeV, eVar3);
                    xMSSNodeV = new XMSSNode(xMSSNodeB2.f89930a + 1, in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(xMSSNodeB2.b));
                    d dVar4 = new d();
                    dVar4.b = eVar3.f89953a;
                    dVar4.f89951c = eVar3.b;
                    dVar4.f89936e = eVar3.f89938e + 1;
                    dVar4.f89937f = eVar3.f89939f;
                    dVar4.f89952d = eVar3.f89955d;
                    eVar2 = new e(dVar4);
                    i19 = i3;
                }
                XMSSNode xMSSNode = bDSTreeHash3.f89925a;
                if (xMSSNode == null) {
                    bDSTreeHash3.f89925a = xMSSNodeV;
                } else if (xMSSNode.f89930a == xMSSNodeV.f89930a) {
                    d dVar5 = new d();
                    dVar5.b = i8;
                    dVar5.f89951c = j2;
                    dVar5.f89936e = i7;
                    dVar5.f89937f = (i6 - 1) / 2;
                    dVar5.f89952d = i5;
                    xMSSNodeV = new XMSSNode(bDSTreeHash3.f89925a.f89930a + 1, in.swiggy.android.widget.rxcards.viewmodels.rig.o.q(in.swiggy.android.widget.clustercard.di.a.B(cVar, xMSSNode, xMSSNodeV, new e(dVar5)).b));
                    bDSTreeHash3.f89925a = xMSSNodeV;
                } else {
                    stack.push(xMSSNodeV);
                }
                if (bDSTreeHash3.f89925a.f89930a == i20) {
                    bDSTreeHash3.f89929f = true;
                } else {
                    bDSTreeHash3.f89926c = xMSSNodeV.f89930a;
                    bDSTreeHash3.f89927d++;
                }
            } else {
                hVar2 = hVar3;
                i3 = i19;
                i4 = i2;
            }
            i19 = i3 + 1;
            bArr3 = bArr;
            bArr4 = bArr2;
            hVar3 = hVar2;
            i2 = i4;
            i11 = 0;
            r11 = 1;
            bDSTreeHash2 = null;
        }
        this.f89921i++;
    }

    public BDS(BDS bds) {
        this.f89914a = new in.swiggy.klytics.transformer.c((androidx.collection.i) bds.f89914a.f84681a);
        this.b = bds.b;
        this.f89916d = bds.f89916d;
        ArrayList arrayList = new ArrayList();
        this.f89917e = arrayList;
        arrayList.addAll(bds.f89917e);
        this.f89918f = new TreeMap();
        for (Integer num : bds.f89918f.keySet()) {
            this.f89918f.put(num, (LinkedList) ((LinkedList) bds.f89918f.get(num)).clone());
        }
        Stack stack = new Stack();
        this.f89919g = stack;
        stack.addAll(bds.f89919g);
        this.f89915c = new ArrayList();
        Iterator it = bds.f89915c.iterator();
        while (it.hasNext()) {
            this.f89915c.add(((BDSTreeHash) it.next()).clone());
        }
        this.f89920h = new TreeMap((Map) bds.f89920h);
        this.f89921i = bds.f89921i;
        this.f89923k = bds.f89923k;
        this.f89922j = bds.f89922j;
    }

    public BDS(in.swiggy.klytics.transformer.c cVar, int i2, int i3, int i4) {
        this.f89914a = cVar;
        this.b = i2;
        this.f89923k = i4;
        this.f89916d = i3;
        if (i3 <= i2 && i3 >= 2) {
            int i5 = i2 - i3;
            if (i5 % 2 == 0) {
                this.f89917e = new ArrayList();
                this.f89918f = new TreeMap();
                this.f89919g = new Stack();
                this.f89915c = new ArrayList();
                for (int i6 = 0; i6 < i5; i6++) {
                    this.f89915c.add(new BDSTreeHash(i6));
                }
                this.f89920h = new TreeMap();
                this.f89921i = 0;
                this.f89922j = false;
                return;
            }
        }
        com.google.gson.internal.c.t("illegal value for BDS parameter k");
        throw null;
    }

    public BDS(BDS bds, byte[] bArr, byte[] bArr2, h hVar) {
        this.f89914a = new in.swiggy.klytics.transformer.c((androidx.collection.i) bds.f89914a.f84681a);
        this.b = bds.b;
        this.f89916d = bds.f89916d;
        ArrayList arrayList = new ArrayList();
        this.f89917e = arrayList;
        arrayList.addAll(bds.f89917e);
        this.f89918f = new TreeMap();
        for (Integer num : bds.f89918f.keySet()) {
            this.f89918f.put(num, (LinkedList) ((LinkedList) bds.f89918f.get(num)).clone());
        }
        Stack stack = new Stack();
        this.f89919g = stack;
        stack.addAll(bds.f89919g);
        this.f89915c = new ArrayList();
        Iterator it = bds.f89915c.iterator();
        while (it.hasNext()) {
            this.f89915c.add(((BDSTreeHash) it.next()).clone());
        }
        this.f89920h = new TreeMap((Map) bds.f89920h);
        this.f89921i = bds.f89921i;
        this.f89923k = bds.f89923k;
        this.f89922j = false;
        b(bArr, bArr2, hVar);
    }

    public BDS(q qVar, byte[] bArr, byte[] bArr2, h hVar) {
        in.swiggy.klytics.transformer.c cVar = new in.swiggy.klytics.transformer.c(qVar.f89983g);
        int i2 = qVar.b;
        this(cVar, i2, qVar.f89979c, (1 << i2) - 1);
        a(bArr, bArr2, hVar);
    }
}
