package com.google.android.exoplayer2.upstream.cache;

import android.util.SparseArray;
import androidx.camera.camera2.internal.f2;
import com.google.android.exoplayer2.util.x;
import defpackage.w;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements Comparable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f19553g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f19554h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f19555i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19556a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f19559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f19560f;

    public q(String str, long j2, long j3, long j4, File file) {
        this.f19556a = str;
        this.b = j2;
        this.f19557c = j3;
        this.f19558d = file != null;
        this.f19559e = file;
        this.f19560f = j4;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009f A[PHI: r2
  0x009f: PHI (r2v15 java.util.regex.Matcher) = (r2v10 java.util.regex.Matcher), (r2v8 java.util.regex.Matcher) binds: [B:26:0x0095, B:22:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    public static q b(File file, long j2, long j3, f2 f2Var) {
        File file2;
        long j4;
        String strGroup;
        File fileC;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            String name2 = file.getName();
            Matcher matcher = f19554h.matcher(name2);
            if (matcher.matches()) {
                strGroup = matcher.group(1);
                strGroup.getClass();
                int i2 = x.f19759a;
                int length = strGroup.length();
                int iEnd = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    if (strGroup.charAt(i4) == '%') {
                        i3++;
                    }
                }
                if (i3 != 0) {
                    int i5 = length - (i3 * 2);
                    StringBuilder sb = new StringBuilder(i5);
                    Matcher matcher2 = x.f19766i.matcher(strGroup);
                    while (i3 > 0 && matcher2.find()) {
                        String strGroup2 = matcher2.group(1);
                        strGroup2.getClass();
                        char c2 = (char) Integer.parseInt(strGroup2, 16);
                        sb.append((CharSequence) strGroup, iEnd, matcher2.start());
                        sb.append(c2);
                        iEnd = matcher2.end();
                        i3--;
                    }
                    if (iEnd < length) {
                        sb.append((CharSequence) strGroup, iEnd, length);
                    }
                    if (sb.length() != i5) {
                        strGroup = null;
                    } else {
                        strGroup = sb.toString();
                    }
                }
            } else {
                matcher = f19553g.matcher(name2);
                if (matcher.matches()) {
                    strGroup = matcher.group(1);
                    strGroup.getClass();
                } else {
                    strGroup = null;
                }
            }
            if (strGroup == null) {
                fileC = null;
            } else {
                File parentFile = file.getParentFile();
                com.google.android.exoplayer2.util.c.j(parentFile);
                int i6 = f2Var.R(strGroup).f19530a;
                String strGroup3 = matcher.group(2);
                strGroup3.getClass();
                long j5 = Long.parseLong(strGroup3);
                String strGroup4 = matcher.group(3);
                strGroup4.getClass();
                fileC = c(parentFile, i6, j5, Long.parseLong(strGroup4));
                if (!file.renameTo(fileC)) {
                    fileC = null;
                }
            }
            if (fileC != null) {
                file2 = fileC;
                name = fileC.getName();
            }
            return null;
        }
        file2 = file;
        Matcher matcher3 = f19555i.matcher(name);
        if (matcher3.matches()) {
            String strGroup5 = matcher3.group(1);
            strGroup5.getClass();
            String str = (String) ((SparseArray) f2Var.b).get(Integer.parseInt(strGroup5));
            if (str != null) {
                long length2 = j2 == -1 ? file2.length() : j2;
                if (length2 != 0) {
                    String strGroup6 = matcher3.group(2);
                    strGroup6.getClass();
                    long j6 = Long.parseLong(strGroup6);
                    if (j3 == -9223372036854775807L) {
                        String strGroup7 = matcher3.group(3);
                        strGroup7.getClass();
                        j4 = Long.parseLong(strGroup7);
                    } else {
                        j4 = j3;
                    }
                    return new q(str, j6, length2, j4, file2);
                }
            }
        }
        return null;
    }

    public static File c(File file, int i2, long j2, long j3) {
        StringBuilder sb = new StringBuilder(60);
        sb.append(i2);
        sb.append(CLConstants.DOT_SALT_DELIMETER);
        sb.append(j2);
        return new File(file, androidx.compose.ui.unit.a.k(j3, CLConstants.DOT_SALT_DELIMETER, ".v3.exo", sb));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(q qVar) {
        String str = qVar.f19556a;
        String str2 = this.f19556a;
        if (!str2.equals(str)) {
            return str2.compareTo(qVar.f19556a);
        }
        long j2 = this.b - qVar.b;
        if (j2 == 0) {
            return 0;
        }
        return j2 < 0 ? -1 : 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(44);
        sb.append("[");
        sb.append(this.b);
        sb.append(", ");
        return w.i(this.f19557c, "]", sb);
    }
}
