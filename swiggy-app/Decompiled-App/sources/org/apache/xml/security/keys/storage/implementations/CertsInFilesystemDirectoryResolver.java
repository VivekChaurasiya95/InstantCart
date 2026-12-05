package org.apache.xml.security.keys.storage.implementations;

import in.swiggy.android.dagger.j4;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.keys.storage.StorageResolverSpi;

/* JADX INFO: loaded from: classes8.dex */
public class CertsInFilesystemDirectoryResolver extends StorageResolverSpi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89118a;
    static Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f89119c;

    public static class FilesystemIterator implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List f89120a;
        int b = 0;

        public FilesystemIterator(List list) {
            this.f89120a = list;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b < this.f89120a.size();
        }

        @Override // java.util.Iterator
        public Object next() {
            List list = this.f89120a;
            int i2 = this.b;
            this.b = i2 + 1;
            return list.get(i2);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Can't remove keys from KeyStore");
        }
    }

    static {
        Class clsA = b;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.keys.storage.implementations.CertsInFilesystemDirectoryResolver");
            b = clsA;
        }
        f89118a = LogFactory.getLog(clsA.getName());
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    @Override // org.apache.xml.security.keys.storage.StorageResolverSpi
    public Iterator a() {
        return new FilesystemIterator(this.f89119c);
    }
}
