package com.google.android.play.core.splitcompat;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22757a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f22758c;

    public c(Context context) {
        this.b = context;
        this.f22757a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
    }

    public static void c(File file) throws IOException {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                c(file2);
            }
        }
        if (!file.exists() || file.delete()) {
            return;
        }
        kotlinx.io.a.B(w.D("Failed to delete '", file.getAbsolutePath(), "'"));
    }

    public static File d(File file, String str) {
        File file2 = new File(file, str);
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            return file2;
        }
        com.google.gson.internal.c.t("split ID cannot be placed in target directory");
        return null;
    }

    public static void e(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            com.google.gson.internal.c.t("File input must be directory when it exists.");
        } else {
            file.mkdirs();
            if (file.isDirectory()) {
                return;
            }
            kotlinx.io.a.B("Unable to create directory: ".concat(String.valueOf(file.getAbsolutePath())));
        }
    }

    public HashSet a() throws IOException {
        File file = new File(g(), "verified-splits");
        e(file);
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && file2.getName().endsWith(".apk") && !file2.canWrite()) {
                    String name = file2.getName();
                    hashSet.add(new b(file2, name.substring(0, name.length() - 4)));
                }
            }
        }
        return hashSet;
    }

    public void b() throws IOException {
        File fileF = f();
        String[] list = fileF.list();
        if (list != null) {
            for (String str : list) {
                long j2 = this.f22757a;
                if (!str.equals(Long.toString(j2))) {
                    File file = new File(fileF, str);
                    StringBuilder sbO = androidx.compose.ui.unit.a.o(j2, "FileStorage: removing directory for different version code (directory = ", file.toString(), ", current version code = ");
                    sbO.append(")");
                    LogInstrumentation.d("SplitCompat", sbO.toString());
                    c(file);
                }
            }
        }
    }

    public File f() throws IOException {
        if (((File) this.f22758c) == null) {
            this.f22758c = ((Context) this.b).getFilesDir();
        }
        File file = new File((File) this.f22758c, "splitcompat");
        e(file);
        return file;
    }

    public File g() throws IOException {
        File file = new File(f(), Long.toString(this.f22757a));
        e(file);
        return file;
    }

    public c(long j2, Set set, Map map) {
        set.getClass();
        map.getClass();
        this.f22757a = j2;
        this.b = set;
        this.f22758c = map;
    }
}
