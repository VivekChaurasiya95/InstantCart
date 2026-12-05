package org.apache.xml.security.utils;

import kotlinx.io.a;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes8.dex */
public abstract class SignatureElementProxy extends ElementProxy {
    public SignatureElementProxy(Document document) {
        if (document == null) {
            a.s("Document is null");
            throw null;
        }
        this.f89207m = document;
        this.f89205k = XMLUtils.a(document, e());
    }

    @Override // org.apache.xml.security.utils.ElementProxy
    public String d() {
        return "http://www.w3.org/2000/09/xmldsig#";
    }

    public SignatureElementProxy() {
    }

    public SignatureElementProxy(Element element, String str) {
        super(element, str);
    }
}
