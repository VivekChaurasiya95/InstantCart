package org.apache.xml.security.transforms;

import in.swiggy.android.dagger.j4;
import java.io.OutputStream;
import java.util.HashMap;
import javax.xml.parsers.ParserConfigurationException;
import kotlinx.io.a;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.exceptions.AlgorithmAlreadyRegisteredException;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.ClassLoaderUtils;
import org.apache.xml.security.utils.SignatureElementProxy;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes8.dex */
public final class Transform extends SignatureElementProxy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Class f89164a;
    private static Log b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f89165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static HashMap f89166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static HashMap f89167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TransformSpi f89168f;

    static {
        Class clsA = f89164a;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.transforms.Transform");
            f89164a = clsA;
        }
        b = LogFactory.getLog(clsA.getName());
        f89165c = false;
        f89166d = null;
        f89167e = new HashMap();
    }

    public Transform(Document document, String str, NodeList nodeList) throws InvalidTransformException {
        super(document);
        this.f89168f = null;
        this.f89205k.setAttributeNS(null, "Algorithm", str);
        TransformSpi transformSpiD = d(str);
        this.f89168f = transformSpiD;
        if (transformSpiD == null) {
            throw new InvalidTransformException("signature.Transform.UnknownTransform", new Object[]{str});
        }
        if (b.isDebugEnabled()) {
            Log log = b;
            StringBuffer stringBuffer = new StringBuffer("Create URI \"");
            stringBuffer.append(str);
            stringBuffer.append("\" class \"");
            stringBuffer.append(this.f89168f.getClass());
            stringBuffer.append("\"");
            log.debug(stringBuffer.toString());
            Log log2 = b;
            StringBuffer stringBuffer2 = new StringBuffer("The NodeList is ");
            stringBuffer2.append(nodeList);
            log2.debug(stringBuffer2.toString());
        }
        if (nodeList != null) {
            for (int i2 = 0; i2 < nodeList.getLength(); i2++) {
                this.f89205k.appendChild(nodeList.item(i2).cloneNode(true));
            }
        }
    }

    private static TransformSpi d(String str) throws InvalidTransformException {
        try {
            Object obj = f89167e.get(str);
            if (obj != null) {
                return (TransformSpi) obj;
            }
            Class cls = (Class) f89166d.get(str);
            if (cls == null) {
                return null;
            }
            TransformSpi transformSpi = (TransformSpi) cls.newInstance();
            f89167e.put(str, transformSpi);
            return transformSpi;
        } catch (IllegalAccessException e2) {
            throw new InvalidTransformException("signature.Transform.UnknownTransform", new Object[]{str}, e2);
        } catch (InstantiationException e3) {
            throw new InvalidTransformException("signature.Transform.UnknownTransform", new Object[]{str}, e3);
        }
    }

    public XMLSignatureInput a(XMLSignatureInput xMLSignatureInput) {
        try {
            return this.f89168f.a(xMLSignatureInput, this);
        } catch (ParserConfigurationException e2) {
            throw new CanonicalizationException("signature.Transform.ErrorDuringTransform", new Object[]{b(), "ParserConfigurationException"}, e2);
        } catch (SAXException e3) {
            throw new CanonicalizationException("signature.Transform.ErrorDuringTransform", new Object[]{b(), "SAXException"}, e3);
        }
    }

    public String b() {
        return this.f89205k.getAttributeNS(null, "Algorithm");
    }

    @Override // org.apache.xml.security.utils.ElementProxy
    public String e() {
        return "Transform";
    }

    public Transform(Element element, String str) throws TransformationException, InvalidTransformException {
        super(element, str);
        this.f89168f = null;
        String attributeNS = element.getAttributeNS(null, "Algorithm");
        if (attributeNS == null || attributeNS.length() == 0) {
            throw new TransformationException("xml.WrongContent", new Object[]{"Algorithm", "Transform"});
        }
        TransformSpi transformSpiD = d(attributeNS);
        this.f89168f = transformSpiD;
        if (transformSpiD == null) {
            throw new InvalidTransformException("signature.Transform.UnknownTransform", new Object[]{attributeNS});
        }
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    private static Class b(String str) {
        return (Class) f89166d.get(str);
    }

    public XMLSignatureInput a(XMLSignatureInput xMLSignatureInput, OutputStream outputStream) throws CanonicalizationException {
        try {
            return this.f89168f.a(xMLSignatureInput, outputStream, this);
        } catch (ParserConfigurationException e2) {
            throw new CanonicalizationException("signature.Transform.ErrorDuringTransform", new Object[]{b(), "ParserConfigurationException"}, e2);
        } catch (SAXException e3) {
            throw new CanonicalizationException("signature.Transform.ErrorDuringTransform", new Object[]{b(), "SAXException"}, e3);
        }
    }

    public static Transform a(Document document, String str) {
        return a(document, str, null);
    }

    public static Transform a(Document document, String str, NodeList nodeList) {
        return new Transform(document, str, nodeList);
    }

    public static void a() {
        if (f89165c) {
            return;
        }
        f89166d = new HashMap(10);
        f89165c = true;
    }

    public static void a(String str, String str2) throws Throwable {
        Class clsB = b(str);
        if (clsB != null) {
            throw new AlgorithmAlreadyRegisteredException("algorithm.alreadyRegistered", new Object[]{str, clsB});
        }
        try {
            HashMap map = f89166d;
            Class clsA = f89164a;
            if (clsA == null) {
                clsA = a("org.apache.xml.security.transforms.Transform");
                f89164a = clsA;
            }
            map.put(str, ClassLoaderUtils.a(str2, clsA));
        } catch (ClassNotFoundException e2) {
            a.n(e2);
        }
    }
}
