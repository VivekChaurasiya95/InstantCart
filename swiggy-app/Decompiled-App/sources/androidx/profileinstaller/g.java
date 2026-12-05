package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import androidx.appcompat.app.w;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f11329a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f11330c = {48, 49, 53, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f11331d = {48, 49, 48, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f11332e = {48, 48, 57, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f11333f = {48, 48, 53, 0};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f11334g = {48, 48, 49, 0};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f11335h = {48, 48, 49, 0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f11336i = {48, 48, 50, 0};

    public static byte[] a(b[] bVarArr, byte[] bArr) throws IOException {
        int i2 = 0;
        int length = 0;
        for (b bVar : bVarArr) {
            length += ((((bVar.f11320d * 2) + 7) & (-8)) / 8) + (bVar.f11318a * 2) + d((String) bVar.f11322f, (String) bVar.f11323g, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + bVar.f11319c;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, f11332e)) {
            int length2 = bVarArr.length;
            while (i2 < length2) {
                b bVar2 = bVarArr[i2];
                m(byteArrayOutputStream, bVar2, d((String) bVar2.f11322f, (String) bVar2.f11323g, bArr));
                l(byteArrayOutputStream, bVar2);
                i2++;
            }
        } else {
            for (b bVar3 : bVarArr) {
                m(byteArrayOutputStream, bVar3, d((String) bVar3.f11322f, (String) bVar3.f11323g, bArr));
            }
            int length3 = bVarArr.length;
            while (i2 < length3) {
                l(byteArrayOutputStream, bVarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        androidx.compose.runtime.f.h("The bytes saved do not match expectation. actual=", byteArrayOutputStream.size(), length, " expected=");
        return null;
    }

    public static boolean b(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = b(file2) && z;
        }
        return z;
    }

    public static void c(Context context, w wVar) {
        if (b(Build.VERSION.SDK_INT >= 34 ? context.createDeviceProtectedStorageContext().getCacheDir() : context.createDeviceProtectedStorageContext().getCodeCacheDir())) {
            wVar.g(14, null);
        } else {
            wVar.g(15, null);
        }
    }

    public static String d(String str, String str2, byte[] bArr) {
        byte[] bArr2 = f11334g;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f11333f;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return l.v(l.y(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int[] e(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int iO = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iO += (int) o.O(byteArrayInputStream, 2);
            iArr[i3] = iO;
        }
        return iArr;
    }

    public static b[] f(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, b[] bVarArr) throws IOException {
        byte[] bArr3 = f11335h;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f11336i)) {
                defpackage.e.f("Unsupported meta version");
                return null;
            }
            int iO = (int) o.O(fileInputStream, 2);
            byte[] bArrN = o.N(fileInputStream, (int) o.O(fileInputStream, 4), (int) o.O(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                defpackage.e.f("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrN);
            try {
                b[] bVarArrH = h(byteArrayInputStream, bArr2, iO, bVarArr);
                byteArrayInputStream.close();
                return bVarArrH;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f11330c, bArr2)) {
            defpackage.e.f("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            defpackage.e.f("Unsupported meta version");
            return null;
        }
        int iO2 = (int) o.O(fileInputStream, 1);
        byte[] bArrN2 = o.N(fileInputStream, (int) o.O(fileInputStream, 4), (int) o.O(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            defpackage.e.f("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrN2);
        try {
            b[] bVarArrG = g(byteArrayInputStream2, iO2, bVarArr);
            byteArrayInputStream2.close();
            return bVarArrG;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static b[] g(ByteArrayInputStream byteArrayInputStream, int i2, b[] bVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new b[0];
        }
        if (i2 != bVarArr.length) {
            defpackage.e.f("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i2];
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iO = (int) o.O(byteArrayInputStream, 2);
            iArr[i3] = (int) o.O(byteArrayInputStream, 2);
            strArr[i3] = new String(o.M(byteArrayInputStream, iO), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            b bVar = bVarArr[i4];
            if (!((String) bVar.f11323g).equals(strArr[i4])) {
                defpackage.e.f("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i5 = iArr[i4];
            bVar.f11318a = i5;
            bVar.f11324h = e(byteArrayInputStream, i5);
        }
        return bVarArr;
    }

    public static b[] h(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, b[] bVarArr) throws IOException {
        b bVar;
        if (byteArrayInputStream.available() == 0) {
            return new b[0];
        }
        if (i2 != bVarArr.length) {
            defpackage.e.f("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            o.O(byteArrayInputStream, 2);
            String str = new String(o.M(byteArrayInputStream, (int) o.O(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jO = o.O(byteArrayInputStream, 4);
            int iO = (int) o.O(byteArrayInputStream, 2);
            if (bVarArr.length <= 0) {
                bVar = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i4 = 0;
            while (true) {
                if (i4 >= bVarArr.length) {
                    bVar = null;
                    break;
                }
                if (((String) bVarArr[i4].f11323g).equals(strSubstring)) {
                    bVar = bVarArr[i4];
                    break;
                }
                i4++;
            }
            if (bVar == null) {
                defpackage.e.f("Missing profile key: ".concat(str));
                return null;
            }
            bVar.f11321e = jO;
            int[] iArrE = e(byteArrayInputStream, iO);
            if (Arrays.equals(bArr, f11334g)) {
                bVar.f11318a = iO;
                bVar.f11324h = iArrE;
            }
        }
        return bVarArr;
    }

    public static b[] i(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, f11331d)) {
            defpackage.e.f("Unsupported version");
            return null;
        }
        int iO = (int) o.O(fileInputStream, 1);
        byte[] bArrN = o.N(fileInputStream, (int) o.O(fileInputStream, 4), (int) o.O(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            defpackage.e.f("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrN);
        try {
            b[] bVarArrJ = j(byteArrayInputStream, str, iO);
            byteArrayInputStream.close();
            return bVarArrJ;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static b[] j(ByteArrayInputStream byteArrayInputStream, String str, int i2) throws IOException {
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new b[0];
        }
        b[] bVarArr = new b[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int iO = (int) o.O(byteArrayInputStream, 2);
            int iO2 = (int) o.O(byteArrayInputStream, 2);
            bVarArr[i4] = new b(str, new String(o.M(byteArrayInputStream, iO), StandardCharsets.UTF_8), o.O(byteArrayInputStream, 4), iO2, (int) o.O(byteArrayInputStream, 4), (int) o.O(byteArrayInputStream, 4), new int[iO2], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i2) {
            b bVar = bVarArr[i5];
            int iAvailable = byteArrayInputStream.available();
            int i6 = bVar.f11319c;
            int i7 = bVar.f11320d;
            TreeMap treeMap = (TreeMap) bVar.f11325i;
            int i8 = iAvailable - i6;
            int iO3 = i3;
            while (byteArrayInputStream.available() > i8) {
                iO3 += (int) o.O(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iO3), 1);
                int iO4 = (int) o.O(byteArrayInputStream, 2);
                while (iO4 > 0) {
                    o.O(byteArrayInputStream, 2);
                    int iO5 = (int) o.O(byteArrayInputStream, 1);
                    if (iO5 != 6 && iO5 != 7) {
                        while (iO5 > 0) {
                            o.O(byteArrayInputStream, 1);
                            int i9 = i3;
                            int i10 = i5;
                            for (int iO6 = (int) o.O(byteArrayInputStream, 1); iO6 > 0; iO6--) {
                                o.O(byteArrayInputStream, 2);
                            }
                            iO5--;
                            i3 = i9;
                            i5 = i10;
                        }
                    }
                    iO4--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i11 = i3;
            int i12 = i5;
            if (byteArrayInputStream.available() != i8) {
                defpackage.e.f("Read too much data during profile line parse");
                return null;
            }
            bVar.f11324h = e(byteArrayInputStream, bVar.f11318a);
            BitSet bitSetValueOf = BitSet.valueOf(o.M(byteArrayInputStream, (((i7 * 2) + 7) & (-8)) / 8));
            for (int i13 = i11; i13 < i7; i13++) {
                int i14 = bitSetValueOf.get(i13) ? 2 : i11;
                if (bitSetValueOf.get(i13 + i7)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | numValueOf.intValue()));
                }
            }
            i5 = i12 + 1;
            i3 = i11;
        }
        return bVarArr;
    }

    public static boolean k(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, b[] bVarArr) throws IOException {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f11330c;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f11331d;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrA = a(bVarArr, bArr3);
                o.h0(byteArrayOutputStream, bVarArr.length, 1);
                o.h0(byteArrayOutputStream, bArrA.length, 4);
                byte[] bArrS = o.s(bArrA);
                o.h0(byteArrayOutputStream, bArrS.length, 4);
                byteArrayOutputStream.write(bArrS);
                return true;
            }
            byte[] bArr4 = f11333f;
            if (Arrays.equals(bArr, bArr4)) {
                o.h0(byteArrayOutputStream, bVarArr.length, 1);
                for (b bVar : bVarArr) {
                    int size = ((TreeMap) bVar.f11325i).size() * 4;
                    String strD = d((String) bVar.f11322f, (String) bVar.f11323g, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    o.i0(byteArrayOutputStream, strD.getBytes(charset).length);
                    o.i0(byteArrayOutputStream, ((int[]) bVar.f11324h).length);
                    o.h0(byteArrayOutputStream, size, 4);
                    o.h0(byteArrayOutputStream, bVar.b, 4);
                    byteArrayOutputStream.write(strD.getBytes(charset));
                    Iterator it = ((TreeMap) bVar.f11325i).keySet().iterator();
                    while (it.hasNext()) {
                        o.i0(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        o.i0(byteArrayOutputStream, 0);
                    }
                    for (int i3 : (int[]) bVar.f11324h) {
                        o.i0(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr5 = f11332e;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrA2 = a(bVarArr, bArr5);
                o.h0(byteArrayOutputStream, bVarArr.length, 1);
                o.h0(byteArrayOutputStream, bArrA2.length, 4);
                byte[] bArrS2 = o.s(bArrA2);
                o.h0(byteArrayOutputStream, bArrS2.length, 4);
                byteArrayOutputStream.write(bArrS2);
                return true;
            }
            byte[] bArr6 = f11334g;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            o.i0(byteArrayOutputStream, bVarArr.length);
            for (b bVar2 : bVarArr) {
                String str = (String) bVar2.f11322f;
                TreeMap treeMap = (TreeMap) bVar2.f11325i;
                String strD2 = d(str, (String) bVar2.f11323g, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                o.i0(byteArrayOutputStream, strD2.getBytes(charset2).length);
                o.i0(byteArrayOutputStream, treeMap.size());
                o.i0(byteArrayOutputStream, ((int[]) bVar2.f11324h).length);
                o.h0(byteArrayOutputStream, bVar2.b, 4);
                byteArrayOutputStream.write(strD2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    o.i0(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : (int[]) bVar2.f11324h) {
                    o.i0(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            o.i0(byteArrayOutputStream2, bVarArr.length);
            int i5 = 2;
            int i6 = 2;
            for (b bVar3 : bVarArr) {
                o.h0(byteArrayOutputStream2, bVar3.b, 4);
                o.h0(byteArrayOutputStream2, bVar3.f11321e, 4);
                o.h0(byteArrayOutputStream2, bVar3.f11320d, 4);
                String strD3 = d((String) bVar3.f11322f, (String) bVar3.f11323g, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strD3.getBytes(charset3).length;
                o.i0(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(strD3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            k kVar = new k(FileSectionType.DEX_FILES, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(kVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            for (int i8 = 0; i8 < bVarArr.length; i8++) {
                try {
                    b bVar4 = bVarArr[i8];
                    o.i0(byteArrayOutputStream3, i8);
                    o.i0(byteArrayOutputStream3, bVar4.f11318a);
                    i7 = i7 + 4 + (bVar4.f11318a * i5);
                    int[] iArr = (int[]) bVar4.f11324h;
                    int length3 = iArr.length;
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < length3) {
                        int i11 = iArr[i9];
                        o.i0(byteArrayOutputStream3, i11 - i10);
                        i9++;
                        i5 = i5;
                        i10 = i11;
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            k kVar2 = new k(FileSectionType.CLASSES, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(kVar2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i12 = 0;
            int i13 = 0;
            while (i12 < bVarArr.length) {
                try {
                    b bVar5 = bVarArr[i12];
                    Iterator it3 = ((TreeMap) bVar5.f11325i).entrySet().iterator();
                    int iIntValue = i2;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        n(byteArrayOutputStream5, iIntValue, bVar5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            o(byteArrayOutputStream6, bVar5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            o.i0(byteArrayOutputStream4, i12);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i13 + 6;
                            ArrayList arrayList4 = arrayList3;
                            o.h0(byteArrayOutputStream4, length4, 4);
                            o.i0(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i13 = i14 + length4;
                            i12++;
                            arrayList3 = arrayList4;
                            i2 = 0;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i13 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray5.length);
            }
            k kVar3 = new k(FileSectionType.METHODS, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList2.add(kVar3);
            long size2 = 12 + ((long) (arrayList2.size() * 16));
            o.h0(byteArrayOutputStream, arrayList2.size(), 4);
            int i15 = 0;
            while (i15 < arrayList2.size()) {
                k kVar4 = (k) arrayList2.get(i15);
                FileSectionType fileSectionType = kVar4.f11343a;
                byte[] bArr7 = kVar4.b;
                o.h0(byteArrayOutputStream, fileSectionType.getValue(), 4);
                o.h0(byteArrayOutputStream, size2, 4);
                if (kVar4.f11344c) {
                    long length5 = bArr7.length;
                    byte[] bArrS3 = o.s(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrS3);
                    o.h0(byteArrayOutputStream, bArrS3.length, 4);
                    o.h0(byteArrayOutputStream, length5, 4);
                    length = bArrS3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    o.h0(byteArrayOutputStream, bArr7.length, 4);
                    o.h0(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i15++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i16 = 0; i16 < arrayList6.size(); i16++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i16));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, b bVar) throws IOException {
        o(byteArrayOutputStream, bVar);
        int i2 = bVar.f11320d;
        int[] iArr = (int[]) bVar.f11324h;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            o.i0(byteArrayOutputStream, i5 - i4);
            i3++;
            i4 = i5;
        }
        byte[] bArr = new byte[(((i2 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : ((TreeMap) bVar.f11325i).entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i6 = iIntValue / 8;
                bArr[i6] = (byte) (bArr[i6] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i7 = iIntValue + i2;
                int i8 = i7 / 8;
                bArr[i8] = (byte) ((1 << (i7 % 8)) | bArr[i8]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void m(ByteArrayOutputStream byteArrayOutputStream, b bVar, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        o.i0(byteArrayOutputStream, str.getBytes(charset).length);
        o.i0(byteArrayOutputStream, bVar.f11318a);
        o.h0(byteArrayOutputStream, bVar.f11319c, 4);
        o.h0(byteArrayOutputStream, bVar.b, 4);
        o.h0(byteArrayOutputStream, bVar.f11320d, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void n(ByteArrayOutputStream byteArrayOutputStream, int i2, b bVar) throws IOException {
        int i3 = bVar.f11320d;
        byte[] bArr = new byte[(((Integer.bitCount(i2 & (-2)) * i3) + 7) & (-8)) / 8];
        for (Map.Entry entry : ((TreeMap) bVar.f11325i).entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (i5 != 1 && (i5 & i2) != 0) {
                    if ((i5 & iIntValue2) == i5) {
                        int i6 = (i4 * i3) + iIntValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void o(ByteArrayOutputStream byteArrayOutputStream, b bVar) throws IOException {
        int i2 = 0;
        for (Map.Entry entry : ((TreeMap) bVar.f11325i).entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                o.i0(byteArrayOutputStream, iIntValue - i2);
                o.i0(byteArrayOutputStream, 0);
                i2 = iIntValue;
            }
        }
    }
}
