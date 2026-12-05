package org.apache.xml.security.transforms;

import in.swiggy.android.dagger.j4;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.SignatureElementProxy;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes8.dex */
public class Transforms extends SignatureElementProxy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89170a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Class f89171c;
    Element[] b;

    static {
        Class clsB = f89171c;
        if (clsB == null) {
            clsB = b("org.apache.xml.security.transforms.Transforms");
            f89171c = clsB;
        }
        f89170a = LogFactory.getLog(clsB.getName());
    }

    public Transforms(Element element, String str) throws TransformationException {
        super(element, str);
        if (a() == 0) {
            throw new TransformationException("xml.WrongContent", new Object[]{"Transform", "Transforms"});
        }
    }

    public static Class b(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    public XMLSignatureInput a(XMLSignatureInput xMLSignatureInput, OutputStream outputStream) throws TransformationException {
        try {
            int iA = a() - 1;
            for (int i2 = 0; i2 < iA; i2++) {
                Transform transformA = a(i2);
                if (f89170a.isDebugEnabled()) {
                    Log log = f89170a;
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Perform the (");
                    stringBuffer.append(i2);
                    stringBuffer.append(")th ");
                    stringBuffer.append(transformA.b());
                    stringBuffer.append(" transform");
                    log.debug(stringBuffer.toString());
                }
                xMLSignatureInput = transformA.a(xMLSignatureInput);
            }
            return iA >= 0 ? a(iA).a(xMLSignatureInput, outputStream) : xMLSignatureInput;
        } catch (IOException e2) {
            throw new TransformationException("empty", e2);
        } catch (CanonicalizationException e3) {
            throw new TransformationException("empty", e3);
        } catch (InvalidCanonicalizerException e4) {
            throw new TransformationException("empty", e4);
        }
    }

    @Override // org.apache.xml.security.utils.ElementProxy
    public String e() {
        return "Transforms";
    }

    public Transforms(Document document) {
        super(document);
        XMLUtils.b(this.f89205k);
    }

    public int a() {
        if (this.b == null) {
            this.b = XMLUtils.a(this.f89205k.getFirstChild(), "Transform");
        }
        return this.b.length;
    }

    public Transforms() {
    }

    public Transform a(int i2) throws TransformationException {
        try {
            if (this.b == null) {
                this.b = XMLUtils.a(this.f89205k.getFirstChild(), "Transform");
            }
            return new Transform(this.b[i2], this.f89206l);
        } catch (XMLSecurityException e2) {
            throw new TransformationException("empty", e2);
        }
    }

    public void a(String str) throws TransformationException {
        try {
            if (f89170a.isDebugEnabled()) {
                Log log = f89170a;
                StringBuffer stringBuffer = new StringBuffer("Transforms.addTransform(");
                stringBuffer.append(str);
                stringBuffer.append(")");
                log.debug(stringBuffer.toString());
            }
            a(Transform.a(this.f89207m, str));
        } catch (InvalidTransformException e2) {
            throw new TransformationException("empty", e2);
        }
    }

    private void a(Transform transform) {
        if (f89170a.isDebugEnabled()) {
            Log log = f89170a;
            StringBuffer stringBuffer = new StringBuffer("Transforms.addTransform(");
            stringBuffer.append(transform.b());
            stringBuffer.append(")");
            log.debug(stringBuffer.toString());
        }
        this.f89205k.appendChild(transform.k());
        XMLUtils.b(this.f89205k);
    }
}
