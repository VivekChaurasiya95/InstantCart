package org.apache.xml.security.keys.keyresolver;

import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.io.a;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.keys.storage.StorageResolver;

/* JADX INFO: loaded from: classes8.dex */
public class KeyResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89093a;
    static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static List f89094c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static Class f89095f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected KeyResolverSpi f89096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected StorageResolver f89097e = null;

    public static class ResolverIterator implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator f89098a;
        int b;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f89098a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            this.b++;
            KeyResolver keyResolver = (KeyResolver) this.f89098a.next();
            if (keyResolver != null) {
                return keyResolver.f89096d;
            }
            a.s("utils.resolver.noClass");
            return null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Can't remove resolvers using the iterator");
        }
    }

    static {
        Class clsB = f89095f;
        if (clsB == null) {
            clsB = b("org.apache.xml.security.keys.keyresolver.KeyResolver");
            f89095f = clsB;
        }
        f89093a = LogFactory.getLog(clsB.getName());
        b = false;
        f89094c = null;
    }

    private KeyResolver(String str) {
        this.f89096d = null;
        KeyResolverSpi keyResolverSpi = (KeyResolverSpi) Class.forName(str).newInstance();
        this.f89096d = keyResolverSpi;
        keyResolverSpi.a(true);
    }

    public static void a() {
        if (b) {
            return;
        }
        f89094c = new ArrayList(10);
        b = true;
    }

    public static Class b(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    public static void a(String str) {
        f89094c.add(new KeyResolver(str));
    }
}
