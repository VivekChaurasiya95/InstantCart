package org.bouncycastle.crypto.util;

import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.security.SecureRandom;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.x509.a;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.util.c;

/* JADX INFO: loaded from: classes8.dex */
public class JournaledAlgorithm implements c, Serializable {
    private transient a algID;
    private transient JournalingSecureRandom journaling;

    public JournaledAlgorithm(a aVar, JournalingSecureRandom journalingSecureRandom) {
        if (aVar == null) {
            com.google.gson.internal.c.s("AlgorithmIdentifier passed to JournaledAlgorithm is null");
            throw null;
        }
        if (journalingSecureRandom == null) {
            com.google.gson.internal.c.s("JournalingSecureRandom passed to JournaledAlgorithm is null");
            throw null;
        }
        this.journaling = journalingSecureRandom;
        this.algID = aVar;
    }

    public static JournaledAlgorithm getState(File file, SecureRandom secureRandom) throws IOException, ClassNotFoundException {
        if (file == null) {
            com.google.gson.internal.c.s("File for loading is null in JournaledAlgorithm");
            return null;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        try {
            return new JournaledAlgorithm(h.D(bufferedInputStream), secureRandom);
        } finally {
            bufferedInputStream.close();
        }
    }

    private void initFromEncoding(byte[] bArr, SecureRandom secureRandom) {
        p pVarP = p.p(bArr);
        this.algID = a.h(pVarP.q(0));
        this.journaling = new JournalingSecureRandom(l.p(pVarP.q(1)).f89324a, secureRandom);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        initFromEncoding((byte[]) objectInputStream.readObject(), CryptoServicesRegistrar.getSecureRandom());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public a getAlgorithmIdentifier() {
        return this.algID;
    }

    @Override // org.bouncycastle.util.c
    public byte[] getEncoded() throws IOException {
        d dVar = new d();
        dVar.a(this.algID);
        dVar.a(new p0(this.journaling.getFullTranscript()));
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var.getEncoded();
    }

    public JournalingSecureRandom getJournalingSecureRandom() {
        return this.journaling;
    }

    public void storeState(File file) throws IOException {
        if (file == null) {
            com.google.gson.internal.c.s("file for storage is null in JournaledAlgorithm");
            return;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            storeState(fileOutputStream);
        } finally {
            fileOutputStream.close();
        }
    }

    public JournaledAlgorithm(byte[] bArr) {
        this(bArr, CryptoServicesRegistrar.getSecureRandom());
    }

    public static JournaledAlgorithm getState(InputStream inputStream, SecureRandom secureRandom) throws IOException, ClassNotFoundException {
        if (inputStream == null) {
            com.google.gson.internal.c.s("stream for loading is null in JournaledAlgorithm");
            return null;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            return new JournaledAlgorithm(h.D(bufferedInputStream), secureRandom);
        } finally {
            bufferedInputStream.close();
        }
    }

    public void storeState(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            outputStream.write(getEncoded());
        } else {
            com.google.gson.internal.c.s("output stream for storage is null in JournaledAlgorithm");
        }
    }

    public JournaledAlgorithm(byte[] bArr, SecureRandom secureRandom) {
        if (bArr == null) {
            com.google.gson.internal.c.s("encoding passed to JournaledAlgorithm is null");
            throw null;
        }
        if (secureRandom != null) {
            initFromEncoding(bArr, secureRandom);
        } else {
            com.google.gson.internal.c.s("random passed to JournaledAlgorithm is null");
            throw null;
        }
    }
}
