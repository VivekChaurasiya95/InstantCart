package org.apache.xml.security.keys.storage;

import in.swiggy.android.dagger.j4;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import retrofit2.b;

/* JADX INFO: loaded from: classes8.dex */
public class StorageResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89114a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Class f89115d;
    List b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Iterator f89116c = null;

    public static class StorageResolverIterator implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator f89117a;
        Iterator b;

        private Iterator a() {
            while (this.f89117a.hasNext()) {
                Iterator itA = ((StorageResolverSpi) this.f89117a.next()).a();
                if (itA.hasNext()) {
                    return itA;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Iterator it = this.b;
            if (it == null) {
                return false;
            }
            if (it.hasNext()) {
                return true;
            }
            Iterator itA = a();
            this.b = itA;
            return itA != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext()) {
                return this.b.next();
            }
            b.a();
            return null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Can't remove keys from KeyStore");
        }
    }

    static {
        Class clsA = f89115d;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.keys.storage.StorageResolver");
            f89115d = clsA;
        }
        f89114a = LogFactory.getLog(clsA.getName());
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }
}
