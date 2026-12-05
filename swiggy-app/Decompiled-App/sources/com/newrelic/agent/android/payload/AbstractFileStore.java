package com.newrelic.agent.android.payload;

import android.content.Context;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.w;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Streams;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFileStore<T> {
    public static final String BAK_SUFFIX = ".bak";
    public static final String FILE_SUFFIX = ".json";
    private static final int MAX_SAFE_ID_LENGTH = 128;
    public static final String TMP_SUFFIX = ".tmp";
    private final String corruptMetric;
    protected final File dir;
    private final String evictMetric;
    protected final int maxCount;
    private final String tag;
    protected static final AgentLog log = AgentLogManager.getAgentLog();
    private static final Pattern SAFE_ID = Pattern.compile("[A-Za-z0-9._-]+");

    public AbstractFileStore(Context context, String str, int i2, String str2, String str3, String str4) {
        this.dir = new File(context.getFilesDir(), str);
        this.maxCount = i2 <= 0 ? Integer.MAX_VALUE : i2;
        this.evictMetric = str2;
        this.corruptMetric = str3;
        this.tag = str4;
        ensureDir();
        sweepTransientFiles();
    }

    private void cleanupTmp(File file, String str) {
        if (!file.exists() || file.delete()) {
            return;
        }
        log.debug(l.w(new StringBuilder(), this.tag, ".writeAtomic: failed to cleanup tmp for [", str, "]"));
    }

    private void ensureDir() {
        if (this.dir.exists() || this.dir.mkdirs()) {
            return;
        }
        log.error(this.tag + ": failed to create cache dir [" + this.dir.getAbsolutePath() + "]");
    }

    private void evictUntilUnderCap() {
        if (this.maxCount == Integer.MAX_VALUE) {
            return;
        }
        File[] fileArrListStoreFiles = listStoreFiles();
        if (fileArrListStoreFiles.length < this.maxCount) {
            return;
        }
        Arrays.sort(fileArrListStoreFiles, Comparator.comparingLong(new a()));
        for (int i2 = 0; fileArrListStoreFiles.length - i2 >= this.maxCount && i2 < fileArrListStoreFiles.length; i2++) {
            if (!fileArrListStoreFiles[i2].delete()) {
                log.debug(this.tag + ".evictUntilUnderCap: failed to delete [" + fileArrListStoreFiles[i2].getName() + "]");
            } else if (this.evictMetric != null) {
                StatsEngine.get().inc(this.evictMetric);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$listStoreFiles$0(File file, String str) {
        return str.endsWith(FILE_SUFFIX);
    }

    private File[] listStoreFiles() {
        File[] fileArrListFiles = this.dir.listFiles(new w(3));
        return fileArrListFiles == null ? new File[0] : fileArrListFiles;
    }

    private T parseFile(File file) throws Exception {
        String strSlurpString = Streams.slurpString(file, StandardCharsets.UTF_8.name());
        String name = file.getName();
        if (name.endsWith(FILE_SUFFIX)) {
            name = defpackage.w.f(5, 0, name);
        }
        return deserialize(name, strSlurpString);
    }

    public static String safeFilename(String str) {
        if (str.length() <= 128 && SAFE_ID.matcher(str).matches()) {
            return str;
        }
        return "h_" + sha256Hex(str);
    }

    private static String sha256Hex(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            return Integer.toHexString(str.hashCode());
        }
    }

    private void sweepTransientFiles() {
        File[] fileArrListFiles = this.dir.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (name.endsWith(TMP_SUFFIX)) {
                if (!file.delete()) {
                    log.debug(l.w(new StringBuilder(), this.tag, ".sweepTransientFiles: failed to delete tmp [", name, "]"));
                }
            } else if (name.endsWith(BAK_SUFFIX)) {
                File file2 = new File(this.dir, defpackage.w.f(4, 0, name).concat(FILE_SUFFIX));
                if (file2.exists()) {
                    if (!file.delete()) {
                        log.debug(l.w(new StringBuilder(), this.tag, ".sweepTransientFiles: failed to delete stale bak [", name, "]"));
                    }
                } else if (!file.renameTo(file2)) {
                    AgentLog agentLog = log;
                    agentLog.error(l.w(new StringBuilder(), this.tag, ".sweepTransientFiles: failed to restore bak [", name, "]"));
                    if (!file.delete()) {
                        agentLog.debug(l.w(new StringBuilder(), this.tag, ".sweepTransientFiles: failed to delete unrecoverable bak [", name, "]"));
                    }
                }
            }
        }
    }

    private boolean writeAtomic(String str, String str2) {
        File file;
        File file2 = new File(this.dir, l.o(str, TMP_SUFFIX));
        File file3 = new File(this.dir, l.o(str, FILE_SUFFIX));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2, false);
            try {
                fileOutputStream.write(str2.getBytes(StandardCharsets.UTF_8));
                fileOutputStream.flush();
                fileOutputStream.close();
                if (file2.renameTo(file3)) {
                    return true;
                }
                if (file3.exists()) {
                    file = new File(this.dir, l.o(str, BAK_SUFFIX));
                    if (file.exists() && !file.delete()) {
                        log.error(l.w(new StringBuilder(), this.tag, ".writeAtomic: stale backup blocks overwrite for [", str, "]"));
                        cleanupTmp(file2, str);
                        return false;
                    }
                    if (!file3.renameTo(file)) {
                        log.error(l.w(new StringBuilder(), this.tag, ".writeAtomic: cannot move existing target aside for [", str, "]"));
                        cleanupTmp(file2, str);
                        return false;
                    }
                } else {
                    file = null;
                }
                if (file2.renameTo(file3)) {
                    if (file != null && !file.delete()) {
                        log.debug(l.w(new StringBuilder(), this.tag, ".writeAtomic: failed to cleanup backup for [", str, "]"));
                    }
                    return true;
                }
                AgentLog agentLog = log;
                agentLog.error(l.w(new StringBuilder(), this.tag, ".writeAtomic: rename failed for [", str, "]"));
                if (file != null && !file.renameTo(file3)) {
                    agentLog.error(l.w(new StringBuilder(), this.tag, ".writeAtomic: failed to restore backup for [", str, "]"));
                }
                cleanupTmp(file2, str);
                return false;
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e2) {
            AgentLog agentLog2 = log;
            StringBuilder sb = new StringBuilder();
            androidx.compose.ui.unit.a.z(sb, this.tag, ".writeAtomic: failed writing tmp for [", str, "]: ");
            sb.append(e2);
            agentLog2.error(sb.toString());
            cleanupTmp(file2, str);
            return false;
        }
    }

    public final synchronized void clearInternal() {
        File[] fileArrListFiles = this.dir.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (!file.delete()) {
                log.debug(this.tag + ".clearInternal: failed to delete [" + file.getName() + "]");
            }
        }
    }

    public final synchronized int countInternal() {
        return listStoreFiles().length;
    }

    public final synchronized void deleteInternal(String str) {
        if (str != null) {
            if (!str.isEmpty()) {
                File file = new File(this.dir, safeFilename(str) + FILE_SUFFIX);
                if (file.exists() && !file.delete()) {
                    log.debug(this.tag + ".deleteInternal: failed to delete [" + file.getName() + "]");
                }
            }
        }
    }

    public abstract T deserialize(String str, String str2) throws Exception;

    public final synchronized List<T> fetchAllInternal() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListStoreFiles = listStoreFiles();
        if (fileArrListStoreFiles.length == 0) {
            return arrayList;
        }
        Arrays.sort(fileArrListStoreFiles, Comparator.comparingLong(new a()));
        for (File file : fileArrListStoreFiles) {
            try {
                arrayList.add(parseFile(file));
            } catch (Exception e2) {
                AgentLog agentLog = log;
                agentLog.debug(this.tag + ": corrupt file [" + file.getName() + "]: " + e2);
                if (!file.delete()) {
                    agentLog.debug(this.tag + ": failed to delete corrupt file [" + file.getName() + "]");
                }
                if (this.corruptMetric != null) {
                    StatsEngine.get().inc(this.corruptMetric);
                }
            }
        }
        return arrayList;
    }

    public final String getRootPath() {
        return this.dir.getAbsolutePath();
    }

    public abstract String keyOf(T t);

    public abstract String serialize(T t);

    public final synchronized boolean storeInternal(T t) {
        if (t == null) {
            return false;
        }
        try {
            String strKeyOf = keyOf(t);
            if (strKeyOf == null || strKeyOf.isEmpty()) {
                log.warn(this.tag + ".storeInternal: empty key for entry");
                return false;
            }
            try {
                String strSafeFilename = safeFilename(strKeyOf);
                if (!new File(this.dir, strSafeFilename + FILE_SUFFIX).exists()) {
                    evictUntilUnderCap();
                }
                return writeAtomic(strSafeFilename, serialize(t));
            } catch (Exception e2) {
                log.error(this.tag + ".storeInternal: ", e2);
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
