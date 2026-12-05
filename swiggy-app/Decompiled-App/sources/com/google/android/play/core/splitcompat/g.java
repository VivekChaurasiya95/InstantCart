package com.google.android.play.core.splitcompat;

import android.os.Build;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final Pattern b = Pattern.compile("lib/([^/]+)/(.*\\.so)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f22760a;

    public g(c cVar) {
        this.f22760a = cVar;
    }

    public static void b(b bVar, d dVar) throws IllegalAccessException, IOException, InvocationTargetException {
        ZipFile zipFile;
        try {
            zipFile = new ZipFile(bVar.a());
            try {
                String strB = bVar.b();
                HashMap map = new HashMap();
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    Matcher matcher = b.matcher(zipEntryNextElement.getName());
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        String strGroup2 = matcher.group(2);
                        LogInstrumentation.d("SplitCompat", "NativeLibraryExtractor: split '" + strB + "' has native library '" + strGroup2 + "' for ABI '" + strGroup + "'");
                        Set hashSet = (Set) map.get(strGroup);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map.put(strGroup, hashSet);
                        }
                        hashSet.add(new f(zipEntryNextElement, strGroup2));
                    }
                }
                HashMap map2 = new HashMap();
                for (String str : Build.SUPPORTED_ABIS) {
                    if (map.containsKey(str)) {
                        LogInstrumentation.d("SplitCompat", "NativeLibraryExtractor: there are native libraries for supported ABI " + str + "; will use this ABI");
                        for (f fVar : (Set) map.get(str)) {
                            String str2 = fVar.f22759a;
                            if (map2.containsKey(str2)) {
                                LogInstrumentation.d("SplitCompat", "NativeLibraryExtractor: skipping library " + str2 + " for ABI " + str + "; already present for a better ABI");
                            } else {
                                map2.put(str2, fVar);
                                LogInstrumentation.d("SplitCompat", "NativeLibraryExtractor: using library " + str2 + " for ABI " + str);
                            }
                        }
                    } else {
                        LogInstrumentation.d("SplitCompat", "NativeLibraryExtractor: there are no native libraries for supported ABI " + str);
                    }
                }
                dVar.f(zipFile, new HashSet(map2.values()));
                zipFile.close();
            } catch (IOException e2) {
                e = e2;
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (IOException e3) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e3);
                    }
                }
                throw e;
            }
        } catch (IOException e4) {
            e = e4;
            zipFile = null;
        }
    }

    public final HashSet a() throws IllegalAccessException, IOException, InvocationTargetException {
        LogInstrumentation.d("SplitCompat", "NativeLibraryExtractor: synchronizing native libraries");
        c cVar = this.f22760a;
        HashSet<b> hashSetA = cVar.a();
        ArrayList<String> arrayList = new ArrayList();
        File file = new File(cVar.g(), "native-libraries");
        c.e(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    arrayList.add(file2.getName());
                }
            }
        }
        for (String str : arrayList) {
            Iterator it = hashSetA.iterator();
            do {
                if (!it.hasNext()) {
                    LogInstrumentation.i("SplitCompat", "NativeLibraryExtractor: extracted split '" + str + "' has no corresponding split; deleting");
                    File file3 = new File(cVar.g(), "native-libraries");
                    c.e(file3);
                    File fileD = c.d(file3, str);
                    c.e(fileD);
                    c.c(fileD);
                    break;
                }
            } while (!((b) it.next()).b().equals(str));
        }
        HashSet hashSet = new HashSet();
        for (b bVar : hashSetA) {
            HashSet hashSet2 = new HashSet();
            b(bVar, new org.jose4j.jwa.e(this, hashSet2, bVar, 13));
            String strB = bVar.b();
            HashSet<File> hashSet3 = new HashSet();
            File file4 = new File(cVar.g(), "native-libraries");
            c.e(file4);
            File fileD2 = c.d(file4, strB);
            c.e(fileD2);
            File[] fileArrListFiles2 = fileD2.listFiles();
            if (fileArrListFiles2 != null) {
                for (File file5 : fileArrListFiles2) {
                    if (file5.isFile()) {
                        hashSet3.add(file5);
                    }
                }
            }
            for (File file6 : hashSet3) {
                if (!hashSet2.contains(file6)) {
                    String absolutePath = file6.getAbsolutePath();
                    String strB2 = bVar.b();
                    String absolutePath2 = bVar.a().getAbsolutePath();
                    StringBuilder sbW = w.w("NativeLibraryExtractor: file '", absolutePath, "' found in split '", strB2, "' that is not in the split file '");
                    sbW.append(absolutePath2);
                    sbW.append("'; removing");
                    LogInstrumentation.i("SplitCompat", sbW.toString());
                    File parentFile = file6.getParentFile().getParentFile();
                    File file7 = new File(cVar.g(), "native-libraries");
                    c.e(file7);
                    if (!parentFile.equals(file7)) {
                        defpackage.e.f("File to remove is not a native library");
                        return null;
                    }
                    c.c(file6);
                }
            }
            hashSet.addAll(hashSet2);
        }
        return hashSet;
    }

    public final void c(b bVar, HashSet hashSet, e eVar) {
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            String strB = bVar.b();
            String str = fVar.f22759a;
            c cVar = this.f22760a;
            cVar.getClass();
            File file = new File(cVar.g(), "native-libraries");
            c.e(file);
            File fileD = c.d(file, strB);
            c.e(fileD);
            File fileD2 = c.d(fileD, str);
            boolean z = false;
            if (fileD2.exists() && fileD2.length() == fVar.b.getSize() && !fileD2.canWrite()) {
                z = true;
            }
            eVar.v(fVar, fileD2, z);
        }
    }
}
