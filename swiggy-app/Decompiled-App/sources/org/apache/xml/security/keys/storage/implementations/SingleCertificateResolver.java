package org.apache.xml.security.keys.storage.implementations;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import org.apache.xml.security.keys.storage.StorageResolverSpi;
import retrofit2.b;

/* JADX INFO: loaded from: classes8.dex */
public class SingleCertificateResolver extends StorageResolverSpi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    X509Certificate f89125a;

    public static class InternalIterator implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f89126a = false;
        X509Certificate b;

        public InternalIterator(X509Certificate x509Certificate) {
            this.b = x509Certificate;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f89126a;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f89126a) {
                b.a();
                return null;
            }
            this.f89126a = true;
            return this.b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Can't remove keys from KeyStore");
        }
    }

    @Override // org.apache.xml.security.keys.storage.StorageResolverSpi
    public Iterator a() {
        return new InternalIterator(this.f89125a);
    }
}
