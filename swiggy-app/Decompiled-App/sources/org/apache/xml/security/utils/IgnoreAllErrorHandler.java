package org.apache.xml.security.utils;

import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.feature.listing.v;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXParseException;

/* JADX INFO: loaded from: classes8.dex */
public class IgnoreAllErrorHandler implements ErrorHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89218a;
    static final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final boolean f89219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Class f89220d;

    static {
        Class clsA = f89220d;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.utils.IgnoreAllErrorHandler");
            f89220d = clsA;
        }
        f89218a = LogFactory.getLog(clsA.getName());
        b = System.getProperty("org.apache.xml.security.test.warn.on.exceptions", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
        f89219c = System.getProperty("org.apache.xml.security.test.throw.exceptions", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    @Override // org.xml.sax.ErrorHandler
    public void error(SAXParseException sAXParseException) throws SAXParseException {
        if (b) {
            f89218a.error("", sAXParseException);
        }
        if (f89219c) {
            throw sAXParseException;
        }
    }

    @Override // org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException sAXParseException) throws SAXParseException {
        if (b) {
            f89218a.warn("", sAXParseException);
        }
        if (f89219c) {
            throw sAXParseException;
        }
    }

    @Override // org.xml.sax.ErrorHandler
    public void warning(SAXParseException sAXParseException) throws SAXParseException {
        if (b) {
            f89218a.warn("", sAXParseException);
        }
        if (f89219c) {
            throw sAXParseException;
        }
    }
}
