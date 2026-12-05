package org.bouncycastle.pqc.crypto.lms;

import defpackage.w;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89849a;
    public final boolean b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f89850f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f89851i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f89852j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f89853k;

    public b(int i2, ArrayList arrayList, ArrayList arrayList2, long j2, long j3, boolean z) {
        super(true);
        this.f89853k = 0L;
        this.f89849a = i2;
        this.f89850f = Collections.unmodifiableList(arrayList);
        this.f89851i = Collections.unmodifiableList(arrayList2);
        this.f89853k = j2;
        this.f89852j = j3;
        this.b = z;
    }

    public static b a(Object obj) {
        Throwable th;
        if (obj instanceof b) {
            return (b) obj;
        }
        DataInputStream dataInputStream = null;
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream2 = (DataInputStream) obj;
            if (dataInputStream2.readInt() != 0) {
                defpackage.e.f("unknown version for hss private key");
                return null;
            }
            int i2 = dataInputStream2.readInt();
            long j2 = dataInputStream2.readLong();
            long j3 = dataInputStream2.readLong();
            boolean z = dataInputStream2.readBoolean();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList.add(h.c(obj));
            }
            for (int i4 = 0; i4 < i2 - 1; i4++) {
                arrayList2.add(j.a(obj));
            }
            return new b(i2, arrayList, arrayList2, j2, j3, z);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return a(in.swiggy.android.widget.rxcards.viewmodels.rdg.h.D((InputStream) obj));
            }
            com.google.gson.internal.c.t(w.j(obj, "cannot parse "));
            return null;
        }
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                b bVarA = a(dataInputStream3);
                dataInputStream3.close();
                return bVarA;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream = dataInputStream3;
                if (dataInputStream == null) {
                    throw th;
                }
                dataInputStream.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final Object clone() {
        try {
            return a(getEncoded());
        } catch (Exception e2) {
            retrofit2.b.c(e2.getMessage(), e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f89849a == bVar.f89849a && this.b == bVar.b && this.f89852j == bVar.f89852j && this.f89853k == bVar.f89853k && this.f89850f.equals(bVar.f89850f)) {
            return this.f89851i.equals(bVar.f89851i);
        }
        return false;
    }

    @Override // org.bouncycastle.util.c
    public final synchronized byte[] getEncoded() {
        in.swiggy.dls.dodigitalmenu.databinding.f fVar;
        try {
            fVar = new in.swiggy.dls.dodigitalmenu.databinding.f();
            fVar.h(0);
            fVar.h(this.f89849a);
            long j2 = this.f89853k;
            fVar.h((int) (j2 >>> 32));
            fVar.h((int) j2);
            long j3 = this.f89852j;
            fVar.h((int) (j3 >>> 32));
            fVar.h((int) j3);
            ((ByteArrayOutputStream) fVar.f83356a).write(this.b ? 1 : 0);
            Iterator it = this.f89850f.iterator();
            while (it.hasNext()) {
                fVar.e((h) it.next());
            }
            Iterator it2 = this.f89851i.iterator();
            while (it2.hasNext()) {
                fVar.e((j) it2.next());
            }
        } catch (Throwable th) {
            throw th;
        }
        return ((ByteArrayOutputStream) fVar.f83356a).toByteArray();
    }

    public final int hashCode() {
        int iHashCode = (this.f89851i.hashCode() + ((this.f89850f.hashCode() + (((this.f89849a * 31) + (this.b ? 1 : 0)) * 31)) * 31)) * 31;
        long j2 = this.f89852j;
        int i2 = (iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f89853k;
        return i2 + ((int) (j3 ^ (j3 >>> 32)));
    }
}
