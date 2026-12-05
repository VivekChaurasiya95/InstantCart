package org.apache.xml.security.algorithms;

import org.apache.xml.security.utils.SignatureElementProxy;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Algorithm extends SignatureElementProxy {
    public Algorithm(Document document, String str) {
        super(document);
        a(str);
    }

    public void a(String str) {
        if (str != null) {
            this.f89205k.setAttributeNS(null, "Algorithm", str);
        }
    }

    public Algorithm(Element element, String str) {
        super(element, str);
    }

    public String a() {
        return this.f89205k.getAttributeNS(null, "Algorithm");
    }
}
