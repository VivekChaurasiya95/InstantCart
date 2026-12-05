package org.apache.commons.io.file;

import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileVisitResult;
import java.security.spec.InvalidKeySpecException;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.output.AbstractByteArrayOutputStream;
import org.apache.commons.io.output.ThresholdingOutputStream;
import org.apache.commons.io.output.UnsynchronizedByteArrayOutputStream;
import org.apache.xml.security.signature.XMLSignatureException;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.jose4j.lang.JoseException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements AbstractByteArrayOutputStream.InputStreamConstructor, IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88928a;

    public /* synthetic */ d(int i2) {
        this.f88928a = i2;
    }

    public static /* bridge */ /* synthetic */ FileVisitResult a(Object obj) {
        return (FileVisitResult) obj;
    }

    public static /* synthetic */ void e(int i2, int i3) throws EOFException {
        throw new EOFException("DEF length " + i2 + ((Object) " object truncated by ") + i3);
    }

    public static /* synthetic */ void h(Exception exc) throws XMLSignatureException {
        throw new XMLSignatureException("empty", exc);
    }

    public static /* synthetic */ void j(Object obj) throws InvalidKeySpecException {
        throw new InvalidKeySpecException(obj.toString());
    }

    public static /* synthetic */ void m(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void n(Object obj, String str) {
        throw new IllegalArgumentException(str + ((Object) obj.toString()));
    }

    public static /* synthetic */ void r(String str) throws InvalidCipherTextException {
        throw new InvalidCipherTextException(str);
    }

    public static /* synthetic */ void t(String str, int i2, int i3, Object obj) throws IOException {
        throw new IOException(str + i2 + obj + i3);
    }

    public static /* synthetic */ void u(String str, Throwable th) throws JoseException {
        throw new JoseException(str + th, th);
    }

    public static /* synthetic */ void w(Object obj, String str) throws InvalidKeySpecException {
        throw new InvalidKeySpecException(str + obj + ((Object) CLConstants.DOT_SALT_DELIMETER));
    }

    public static /* synthetic */ void x(String str) {
        throw new OutputLengthException(str);
    }

    public static /* synthetic */ void y(String str) {
        throw new DataLengthException(str);
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return ThresholdingOutputStream.lambda$static$0((ThresholdingOutputStream) obj);
    }

    @Override // org.apache.commons.io.output.AbstractByteArrayOutputStream.InputStreamConstructor
    public InputStream construct(byte[] bArr, int i2, int i3) {
        switch (this.f88928a) {
            case 16:
                return new ByteArrayInputStream(bArr, i2, i3);
            default:
                return UnsynchronizedByteArrayOutputStream.lambda$toInputStream$1(bArr, i2, i3);
        }
    }
}
