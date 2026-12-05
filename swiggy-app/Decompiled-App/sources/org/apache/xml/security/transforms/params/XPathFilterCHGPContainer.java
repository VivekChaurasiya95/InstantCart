package org.apache.xml.security.transforms.params;

import org.apache.xml.security.transforms.TransformParam;
import org.apache.xml.security.utils.ElementProxy;

/* JADX INFO: loaded from: classes8.dex */
public class XPathFilterCHGPContainer extends ElementProxy implements TransformParam {
    private XPathFilterCHGPContainer() {
    }

    @Override // org.apache.xml.security.utils.ElementProxy
    public final String d() {
        return "http://www.nue.et-inf.uni-siegen.de/~geuer-pollmann/#xpathFilter";
    }

    @Override // org.apache.xml.security.utils.ElementProxy
    public final String e() {
        return "XPathAlternative";
    }
}
