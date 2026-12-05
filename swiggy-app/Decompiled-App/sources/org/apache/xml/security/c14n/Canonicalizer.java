package org.apache.xml.security.c14n;

import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import kotlinx.io.a;
import org.apache.xml.security.exceptions.AlgorithmAlreadyRegisteredException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public class Canonicalizer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f89037a = false;
    static Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected CanonicalizerSpi f89038c;

    private Canonicalizer(String str) throws InvalidCanonicalizerException {
        this.f89038c = null;
        try {
            CanonicalizerSpi canonicalizerSpi = (CanonicalizerSpi) b(str).newInstance();
            this.f89038c = canonicalizerSpi;
            canonicalizerSpi.f89039a = true;
        } catch (Exception unused) {
            throw new InvalidCanonicalizerException("signature.Canonicalizer.UnknownCanonicalizer", new Object[]{str});
        }
    }

    public static void a(String str, String str2) throws AlgorithmAlreadyRegisteredException {
        Class clsB = b(str);
        if (clsB != null) {
            throw new AlgorithmAlreadyRegisteredException("algorithm.alreadyRegistered", new Object[]{str, clsB});
        }
        try {
            b.put(str, Class.forName(str2));
        } catch (ClassNotFoundException unused) {
            a.s("c14n class not found");
        }
    }

    private static Class b(String str) {
        return (Class) b.get(str);
    }

    public static void a() {
        if (f89037a) {
            return;
        }
        b = new HashMap(10);
        f89037a = true;
    }

    public void a(OutputStream outputStream) {
        this.f89038c.a(outputStream);
    }

    public static final Canonicalizer a(String str) {
        return new Canonicalizer(str);
    }

    public byte[] a(Node node) {
        return this.f89038c.a(node);
    }

    public byte[] a(Node node, String str) {
        return this.f89038c.a(node, str);
    }
}
