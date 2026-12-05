package org.apache.xml.security.transforms.implementations;

import java.util.Iterator;
import java.util.Set;
import org.apache.xml.security.signature.NodeFilter;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
class XPath2NodeFilter implements NodeFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f89179a;
    boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f89180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Set f89181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Set f89182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Set f89183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f89184g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f89185h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f89186i = -1;

    public XPath2NodeFilter(Set set, Set set2, Set set3) {
        this.f89181d = set;
        this.f89179a = !set.isEmpty();
        this.f89182e = set2;
        this.b = !set2.isEmpty();
        this.f89183f = set3;
        this.f89180c = !set3.isEmpty();
    }

    public static boolean b(Node node, Set set) {
        return set.contains(node);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    @Override // org.apache.xml.security.signature.NodeFilter
    public int a(Node node, int i2) {
        int i3;
        int i4;
        if (this.b) {
            int i5 = this.f89184g;
            if (i5 == -1 || i2 <= i5) {
                if (b(node, this.f89182e)) {
                    this.f89184g = i2;
                } else {
                    this.f89184g = -1;
                }
            }
            if (this.f89184g != -1) {
                i3 = -1;
            } else {
                i3 = 1;
            }
        } else {
            i3 = 1;
        }
        if (i3 != -1 && this.f89180c && ((i4 = this.f89185h) == -1 || i2 <= i4)) {
            if (b(node, this.f89183f)) {
                this.f89185h = i2;
            } else {
                this.f89185h = -1;
                i3 = 0;
            }
        }
        if (i2 <= this.f89186i) {
            this.f89186i = -1;
        }
        if (i3 == 1) {
            return 1;
        }
        if (!this.f89179a) {
            return i3;
        }
        if (this.f89186i == -1 && b(node, this.f89181d)) {
            this.f89186i = i2;
        }
        return this.f89186i != -1 ? 1 : 0;
    }

    @Override // org.apache.xml.security.signature.NodeFilter
    public int a(Node node) {
        int i2;
        if (this.b && a(node, this.f89182e)) {
            i2 = -1;
        } else {
            i2 = (!this.f89180c || a(node, this.f89183f)) ? 1 : 0;
        }
        if (i2 == 1) {
            return 1;
        }
        if (this.f89179a) {
            return a(node, this.f89181d) ? 1 : 0;
        }
        return i2;
    }

    public static boolean a(Node node, Set set) {
        if (set.contains(node)) {
            return true;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (XMLUtils.a((Node) it.next(), node)) {
                return true;
            }
        }
        return false;
    }
}
