package org.bouncycastle.crypto.examples;

import in.swiggy.android.web.intentChooser.b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.generators.DESedeKeyGenerator;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.util.encoders.a;

/* JADX INFO: loaded from: classes8.dex */
public class DESExample {
    private PaddedBufferedBlockCipher cipher;
    private boolean encrypt;

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    private BufferedInputStream f89500in;
    private byte[] key;
    private BufferedOutputStream out;

    public DESExample(String str, String str2, String str3, boolean z) {
        PrintStream printStream;
        StringBuilder sb;
        SecureRandom secureRandom;
        SecureRandom secureRandom2 = null;
        this.cipher = null;
        this.f89500in = null;
        this.out = null;
        this.key = null;
        this.encrypt = z;
        try {
            this.f89500in = new BufferedInputStream(new FileInputStream(str));
        } catch (FileNotFoundException unused) {
            System.err.println("Input file not found [" + str + "]");
            System.exit(1);
        }
        try {
            this.out = new BufferedOutputStream(new FileOutputStream(str2));
        } catch (IOException unused2) {
            System.err.println("Output file not created [" + str2 + "]");
            System.exit(1);
        }
        if (z) {
            try {
                secureRandom = new SecureRandom();
                try {
                    secureRandom.setSeed("www.bouncycastle.org".getBytes());
                } catch (Exception unused3) {
                    secureRandom2 = secureRandom;
                    try {
                        System.err.println("Hmmm, no SHA1PRNG, you need the Sun implementation");
                        System.exit(1);
                        secureRandom = secureRandom2;
                    } catch (IOException unused4) {
                        printStream = System.err;
                        sb = new StringBuilder("Could not decryption create key file [");
                    }
                }
            } catch (Exception unused5) {
            }
            KeyGenerationParameters keyGenerationParameters = new KeyGenerationParameters(secureRandom, 192);
            DESedeKeyGenerator dESedeKeyGenerator = new DESedeKeyGenerator();
            dESedeKeyGenerator.init(keyGenerationParameters);
            this.key = dESedeKeyGenerator.generateKey();
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str3));
            byte[] bArr = this.key;
            b bVar = a.f90047a;
            byte[] bArrD = a.d(bArr.length, bArr);
            bufferedOutputStream.write(bArrD, 0, bArrD.length);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            return;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(str3));
            int iAvailable = bufferedInputStream.available();
            byte[] bArr2 = new byte[iAvailable];
            bufferedInputStream.read(bArr2, 0, iAvailable);
            this.key = a.b(bArr2);
            return;
        } catch (IOException unused6) {
            printStream = System.err;
            sb = new StringBuilder("Decryption key file not found, or not valid [");
        }
        sb.append(str3);
        sb.append("]");
        printStream.println(sb.toString());
        System.exit(1);
    }

    public static void main(String[] strArr) {
        String str;
        boolean z = true;
        if (strArr.length < 2) {
            new DESExample();
            System.err.println("Usage: java " + DESExample.class.getName() + " infile outfile [keyfile]");
            System.exit(1);
        }
        String str2 = strArr[0];
        String str3 = strArr[1];
        if (strArr.length > 2) {
            str = strArr[2];
            z = false;
        } else {
            str = "deskey.dat";
        }
        new DESExample(str2, str3, str, z).process();
    }

    private void performDecrypt(byte[] bArr) {
        this.cipher.init(false, new KeyParameter(bArr));
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f89500in));
        byte[] bArr2 = null;
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    try {
                        break;
                    } catch (CryptoException unused) {
                        return;
                    }
                }
                byte[] bArrA = a.a(line);
                byte[] bArr3 = new byte[this.cipher.getOutputSize(bArrA.length)];
                int iProcessBytes = this.cipher.processBytes(bArrA, 0, bArrA.length, bArr3, 0);
                if (iProcessBytes > 0) {
                    this.out.write(bArr3, 0, iProcessBytes);
                }
                bArr2 = bArr3;
            } catch (IOException e2) {
                e2.printStackTrace();
                return;
            }
        }
        int iDoFinal = this.cipher.doFinal(bArr2, 0);
        if (iDoFinal > 0) {
            this.out.write(bArr2, 0, iDoFinal);
        }
    }

    private void performEncrypt(byte[] bArr) {
        PaddedBufferedBlockCipher paddedBufferedBlockCipher;
        this.cipher.init(true, new KeyParameter(bArr));
        byte[] bArr2 = new byte[47];
        byte[] bArr3 = new byte[this.cipher.getOutputSize(47)];
        while (true) {
            try {
                int i2 = this.f89500in.read(bArr2, 0, 47);
                paddedBufferedBlockCipher = this.cipher;
                if (i2 <= 0) {
                    try {
                        break;
                    } catch (CryptoException unused) {
                        return;
                    }
                }
                int iProcessBytes = paddedBufferedBlockCipher.processBytes(bArr2, 0, i2, bArr3, 0);
                if (iProcessBytes > 0) {
                    byte[] bArrD = a.d(iProcessBytes, bArr3);
                    this.out.write(bArrD, 0, bArrD.length);
                    this.out.write(10);
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                return;
            }
        }
        int iDoFinal = paddedBufferedBlockCipher.doFinal(bArr3, 0);
        if (iDoFinal > 0) {
            byte[] bArrD2 = a.d(iDoFinal, bArr3);
            this.out.write(bArrD2, 0, bArrD2.length);
            this.out.write(10);
        }
    }

    private void process() {
        this.cipher = new PaddedBufferedBlockCipher(new CBCBlockCipher(new DESedeEngine()));
        boolean z = this.encrypt;
        byte[] bArr = this.key;
        if (z) {
            performEncrypt(bArr);
        } else {
            performDecrypt(bArr);
        }
        try {
            this.f89500in.close();
            this.out.flush();
            this.out.close();
        } catch (IOException e2) {
            System.err.println("exception closing resources: " + e2.getMessage());
        }
    }

    public DESExample() {
        this.encrypt = true;
        this.cipher = null;
        this.f89500in = null;
        this.out = null;
        this.key = null;
    }
}
