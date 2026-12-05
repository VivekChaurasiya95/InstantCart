package org.apache.xml.security.c14n.implementations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.w3c.dom.Attr;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public class NameSpaceSymbTable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final SymbMap f89073e;
    int b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f89076d = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List f89075c = new ArrayList(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SymbMap f89074a = (SymbMap) f89073e.clone();

    static {
        SymbMap symbMap = new SymbMap();
        f89073e = symbMap;
        NameSpaceSymbEntry nameSpaceSymbEntry = new NameSpaceSymbEntry("", null, true, "xmlns");
        nameSpaceSymbEntry.f89070d = "";
        symbMap.a("xmlns", nameSpaceSymbEntry);
    }

    public void a(Collection collection) {
        for (NameSpaceSymbEntry nameSpaceSymbEntry : this.f89074a.a()) {
            if (!nameSpaceSymbEntry.f89071e && nameSpaceSymbEntry.f89072f != null) {
                NameSpaceSymbEntry nameSpaceSymbEntry2 = (NameSpaceSymbEntry) nameSpaceSymbEntry.clone();
                e();
                this.f89074a.a(nameSpaceSymbEntry2.b, nameSpaceSymbEntry2);
                nameSpaceSymbEntry2.f89070d = nameSpaceSymbEntry2.f89069c;
                nameSpaceSymbEntry2.f89071e = true;
                collection.add(nameSpaceSymbEntry2.f89072f);
            }
        }
    }

    public Node b(String str, String str2, Attr attr) {
        String str3;
        NameSpaceSymbEntry nameSpaceSymbEntryA = this.f89074a.a(str);
        if (nameSpaceSymbEntryA != null && str2.equals(nameSpaceSymbEntryA.f89069c)) {
            if (nameSpaceSymbEntryA.f89071e) {
                return null;
            }
            NameSpaceSymbEntry nameSpaceSymbEntry = (NameSpaceSymbEntry) nameSpaceSymbEntryA.clone();
            e();
            this.f89074a.a(str, nameSpaceSymbEntry);
            nameSpaceSymbEntry.f89070d = str2;
            nameSpaceSymbEntry.f89071e = true;
            return nameSpaceSymbEntry.f89072f;
        }
        NameSpaceSymbEntry nameSpaceSymbEntry2 = new NameSpaceSymbEntry(str2, attr, true, str);
        nameSpaceSymbEntry2.f89070d = str2;
        e();
        this.f89074a.a(str, nameSpaceSymbEntry2);
        if (nameSpaceSymbEntryA == null || (str3 = nameSpaceSymbEntryA.f89070d) == null || !str3.equals(str2)) {
            return nameSpaceSymbEntry2.f89072f;
        }
        nameSpaceSymbEntry2.f89071e = true;
        return null;
    }

    public void c(String str) {
        if (this.f89074a.a(str) != null) {
            e();
            this.f89074a.a(str, null);
        }
    }

    public void d() {
        int size = this.f89075c.size();
        int i2 = size - 1;
        Object objRemove = this.f89075c.remove(i2);
        if (objRemove == null) {
            this.f89076d = false;
            return;
        }
        this.f89074a = (SymbMap) objRemove;
        if (i2 == 0) {
            this.f89076d = false;
        } else {
            this.f89076d = this.f89075c.get(size + (-2)) != this.f89074a;
        }
    }

    public final void e() {
        if (this.f89076d) {
            return;
        }
        List list = this.f89075c;
        list.set(list.size() - 1, this.f89074a);
        this.f89074a = (SymbMap) this.f89074a.clone();
        this.f89076d = true;
    }

    public int f() {
        return this.f89075c.size();
    }

    public void a() {
        this.b++;
        c();
    }

    public Attr b(String str) {
        NameSpaceSymbEntry nameSpaceSymbEntryA = this.f89074a.a(str);
        if (nameSpaceSymbEntryA == null || nameSpaceSymbEntryA.f89071e) {
            return null;
        }
        return nameSpaceSymbEntryA.f89072f;
    }

    public void c() {
        this.f89075c.add(null);
        this.f89076d = false;
    }

    public void d(String str) {
        NameSpaceSymbEntry nameSpaceSymbEntryA = this.f89074a.a(str);
        if (nameSpaceSymbEntryA == null || nameSpaceSymbEntryA.f89071e) {
            return;
        }
        e();
        this.f89074a.a(str, null);
    }

    public boolean e(String str) {
        NameSpaceSymbEntry nameSpaceSymbEntryA = this.f89074a.a(str);
        if (nameSpaceSymbEntryA == null || !nameSpaceSymbEntryA.f89071e) {
            return false;
        }
        e();
        this.f89074a.a(str, null);
        return false;
    }

    public Attr a(String str) {
        NameSpaceSymbEntry nameSpaceSymbEntryA = this.f89074a.a(str);
        if (nameSpaceSymbEntryA == null || nameSpaceSymbEntryA.f89071e) {
            return null;
        }
        NameSpaceSymbEntry nameSpaceSymbEntry = (NameSpaceSymbEntry) nameSpaceSymbEntryA.clone();
        e();
        this.f89074a.a(str, nameSpaceSymbEntry);
        nameSpaceSymbEntry.f89071e = true;
        nameSpaceSymbEntry.f89068a = this.b;
        nameSpaceSymbEntry.f89070d = nameSpaceSymbEntry.f89069c;
        return nameSpaceSymbEntry.f89072f;
    }

    public void b() {
        this.b--;
        d();
    }

    public boolean a(String str, String str2, Attr attr) {
        NameSpaceSymbEntry nameSpaceSymbEntryA = this.f89074a.a(str);
        if (nameSpaceSymbEntryA != null && str2.equals(nameSpaceSymbEntryA.f89069c)) {
            return false;
        }
        NameSpaceSymbEntry nameSpaceSymbEntry = new NameSpaceSymbEntry(str2, attr, false, str);
        e();
        this.f89074a.a(str, nameSpaceSymbEntry);
        if (nameSpaceSymbEntryA != null) {
            nameSpaceSymbEntry.f89070d = nameSpaceSymbEntryA.f89070d;
            String str3 = nameSpaceSymbEntryA.f89070d;
            if (str3 != null && str3.equals(str2)) {
                nameSpaceSymbEntry.f89071e = true;
            }
        }
        return true;
    }
}
