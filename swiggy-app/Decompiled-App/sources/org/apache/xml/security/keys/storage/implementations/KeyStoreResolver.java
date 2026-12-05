package org.apache.xml.security.keys.storage.implementations;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.Certificate;
import java.util.Enumeration;
import java.util.Iterator;
import org.apache.xml.security.keys.storage.StorageResolverSpi;
import retrofit2.b;

/* JADX INFO: loaded from: classes8.dex */
public class KeyStoreResolver extends StorageResolverSpi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    KeyStore f89121a;

    public static class KeyStoreIterator implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        KeyStore f89123a;
        Enumeration b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Certificate f89124c = null;

        public KeyStoreIterator(KeyStore keyStore) {
            this.b = null;
            try {
                this.f89123a = keyStore;
                this.b = keyStore.aliases();
            } catch (KeyStoreException unused) {
                this.b = new Enumeration(this) { // from class: org.apache.xml.security.keys.storage.implementations.KeyStoreResolver.1

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    private final KeyStoreIterator f89122a;

                    {
                        this.f89122a = this;
                    }

                    @Override // java.util.Enumeration
                    public boolean hasMoreElements() {
                        return false;
                    }

                    @Override // java.util.Enumeration
                    public Object nextElement() {
                        return null;
                    }
                };
            }
        }

        private Certificate a() {
            while (this.b.hasMoreElements()) {
                try {
                    Certificate certificate = this.f89123a.getCertificate((String) this.b.nextElement());
                    if (certificate != null) {
                        return certificate;
                    }
                } catch (KeyStoreException unused) {
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f89124c == null) {
                this.f89124c = a();
            }
            return this.f89124c != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f89124c == null) {
                Certificate certificateA = a();
                this.f89124c = certificateA;
                if (certificateA == null) {
                    b.a();
                    return null;
                }
            }
            Certificate certificate = this.f89124c;
            this.f89124c = null;
            return certificate;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Can't remove keys from KeyStore");
        }
    }

    @Override // org.apache.xml.security.keys.storage.StorageResolverSpi
    public Iterator a() {
        return new KeyStoreIterator(this.f89121a);
    }
}
