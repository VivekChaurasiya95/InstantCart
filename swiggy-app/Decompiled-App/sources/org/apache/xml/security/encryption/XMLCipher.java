package org.apache.xml.security.encryption;

import in.swiggy.android.dagger.j4;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* JADX INFO: loaded from: classes8.dex */
public class XMLCipher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Class f89079a;
    private static Log b;

    /* JADX INFO: renamed from: org.apache.xml.security.encryption.XMLCipher$1, reason: invalid class name */
    class AnonymousClass1 {
    }

    public class Factory {

        public class AgreementMethodImpl implements AgreementMethod {
        }

        public class CipherDataImpl implements CipherData {
        }

        public class CipherReferenceImpl implements CipherReference {
        }

        public class CipherValueImpl implements CipherValue {
        }

        public class EncryptedDataImpl extends EncryptedTypeImpl implements EncryptedData {
        }

        public class EncryptedKeyImpl extends EncryptedTypeImpl implements EncryptedKey {
        }

        public abstract class EncryptedTypeImpl {
        }

        public class EncryptionMethodImpl implements EncryptionMethod {
        }

        public class EncryptionPropertiesImpl implements EncryptionProperties {
        }

        public class EncryptionPropertyImpl implements EncryptionProperty {
        }

        public class ReferenceListImpl implements ReferenceList {

            public class DataReference extends ReferenceImpl {
            }

            public class KeyReference extends ReferenceImpl {
            }

            public abstract class ReferenceImpl implements Reference {
            }
        }

        public class TransformsImpl extends org.apache.xml.security.transforms.Transforms implements Transforms {
            @Override // org.apache.xml.security.utils.SignatureElementProxy, org.apache.xml.security.utils.ElementProxy
            public String d() {
                return "http://www.w3.org/2001/04/xmlenc#";
            }
        }
    }

    public class Serializer {
    }

    static {
        Class clsA = f89079a;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.encryption.XMLCipher");
            f89079a = clsA;
        }
        b = LogFactory.getLog(clsA.getName());
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }
}
