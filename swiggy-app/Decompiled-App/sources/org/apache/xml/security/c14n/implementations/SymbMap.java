package org.apache.xml.security.c14n.implementations;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
class SymbMap implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f89077a = 23;
    NameSpaceSymbEntry[] b = new NameSpaceSymbEntry[23];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f89078c = new String[23];

    public int a(Object obj) {
        String str;
        String[] strArr = this.f89078c;
        int length = strArr.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        String str2 = strArr[iHashCode];
        if (str2 != null && !str2.equals(obj)) {
            int i2 = length - 1;
            do {
                iHashCode = iHashCode == i2 ? 0 : iHashCode + 1;
                str = strArr[iHashCode];
                if (str == null) {
                    break;
                }
            } while (!str.equals(obj));
        }
        return iHashCode;
    }

    public Object clone() {
        try {
            SymbMap symbMap = (SymbMap) super.clone();
            NameSpaceSymbEntry[] nameSpaceSymbEntryArr = new NameSpaceSymbEntry[this.b.length];
            symbMap.b = nameSpaceSymbEntryArr;
            NameSpaceSymbEntry[] nameSpaceSymbEntryArr2 = this.b;
            System.arraycopy(nameSpaceSymbEntryArr2, 0, nameSpaceSymbEntryArr, 0, nameSpaceSymbEntryArr2.length);
            String[] strArr = new String[this.f89078c.length];
            symbMap.f89078c = strArr;
            String[] strArr2 = this.f89078c;
            System.arraycopy(strArr2, 0, strArr, 0, strArr2.length);
            return symbMap;
        } catch (CloneNotSupportedException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public List a() {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            NameSpaceSymbEntry[] nameSpaceSymbEntryArr = this.b;
            if (i2 >= nameSpaceSymbEntryArr.length) {
                return arrayList;
            }
            NameSpaceSymbEntry nameSpaceSymbEntry = nameSpaceSymbEntryArr[i2];
            if (nameSpaceSymbEntry != null && !"".equals(nameSpaceSymbEntry.f89069c)) {
                arrayList.add(this.b[i2]);
            }
            i2++;
        }
    }

    public NameSpaceSymbEntry a(String str) {
        return this.b[a((Object) str)];
    }

    public void a(int i2) {
        String[] strArr = this.f89078c;
        int length = strArr.length;
        NameSpaceSymbEntry[] nameSpaceSymbEntryArr = this.b;
        this.f89078c = new String[i2];
        this.b = new NameSpaceSymbEntry[i2];
        while (true) {
            int i3 = length - 1;
            if (length <= 0) {
                return;
            }
            String str = strArr[i3];
            if (str != null) {
                int iA = a((Object) str);
                this.f89078c[iA] = str;
                this.b[iA] = nameSpaceSymbEntryArr[i3];
            }
            length = i3;
        }
    }

    public void a(String str, NameSpaceSymbEntry nameSpaceSymbEntry) {
        int iA = a((Object) str);
        String[] strArr = this.f89078c;
        String str2 = strArr[iA];
        strArr[iA] = str;
        this.b[iA] = nameSpaceSymbEntry;
        if (str2 == null || !str2.equals(str)) {
            int i2 = this.f89077a - 1;
            this.f89077a = i2;
            if (i2 == 0) {
                int length = this.b.length;
                this.f89077a = length;
                a(length << 2);
            }
        }
    }
}
