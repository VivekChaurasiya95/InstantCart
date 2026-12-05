package org.apache.xml.security.utils;

import java.util.ArrayList;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes8.dex */
public class HelperNodeList implements NodeList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f89208a;
    boolean b;

    public HelperNodeList(boolean z) {
        this.f89208a = new ArrayList(20);
        this.b = z;
    }

    @Override // org.w3c.dom.NodeList
    public int getLength() {
        return this.f89208a.size();
    }

    @Override // org.w3c.dom.NodeList
    public Node item(int i2) {
        return (Node) this.f89208a.get(i2);
    }

    public HelperNodeList() {
        this(false);
    }
}
