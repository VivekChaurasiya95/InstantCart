package com.newrelic.agent.android.util;

import android.content.Context;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class OfflineStorage {
    private static final String OFFLINE_STORAGE = "nr_offline_storage";
    private static File offlineStorage;
    static final long DEFAULT_OFFLINE_STORAGE_TTL = 604800000;
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private static String offlineFilePath = "";
    private static final int DEFAULT_MAX_OFFLINE_Storage_SIZE = 104857600;
    private static int offlineStorageSize = DEFAULT_MAX_OFFLINE_Storage_SIZE;
    private static long offlineStorageTTL = 604800000;

    public OfflineStorage(Context context) {
        try {
            File file = new File(context.getFilesDir(), OFFLINE_STORAGE);
            offlineStorage = file;
            if (file.exists()) {
                return;
            }
            offlineStorage.mkdirs();
        } catch (Exception e2) {
            log.error("OfflineStorage: ", e2);
        }
    }

    public static long getOfflineStorageTTL() {
        return offlineStorageTTL;
    }

    public static void setMaxOfflineStorageSize(int i2) {
        if (i2 <= 0) {
            log.error("Offline storage size cannot be smaller than 0");
            i2 = DEFAULT_MAX_OFFLINE_Storage_SIZE;
        }
        if (i2 > DEFAULT_MAX_OFFLINE_Storage_SIZE) {
            log.info("Offline Storage size sets to104857600");
        }
        offlineStorageSize = i2;
    }

    public static void setOfflineStorageTTL(long j2) {
        offlineStorageTTL = j2;
    }

    public void cleanOfflineFiles() {
        try {
            File[] fileArrListFiles = offlineStorage.listFiles();
            if (fileArrListFiles.length > 0) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
        } catch (Exception e2) {
            log.error("OfflineStorage: ", e2);
        }
    }

    public Map<String, String> getAllOfflineData() {
        HashMap map = new HashMap();
        try {
            File file = offlineStorage;
            if (file != null) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles.length > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - offlineStorageTTL;
                    for (int i2 = 0; i2 < fileArrListFiles.length; i2++) {
                        if (fileArrListFiles[i2].lastModified() < jCurrentTimeMillis) {
                            fileArrListFiles[i2].delete();
                        } else {
                            try {
                                map.put(fileArrListFiles[i2].getAbsolutePath(), new BufferedReader(new FileReader(fileArrListFiles[i2])).readLine());
                            } catch (Exception e2) {
                                log.error("OfflineStorage: ", e2);
                            }
                        }
                    }
                }
            }
        } catch (Exception e3) {
            log.error("OfflineStorage: ", e3);
        }
        return map;
    }

    public String getOfflineFilePath() {
        return offlineFilePath;
    }

    public File getOfflineStorage() {
        return offlineStorage;
    }

    public int getOfflineStorageSize() {
        return offlineStorageSize;
    }

    public double getTotalFileSize() {
        double length = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        try {
            File file = offlineStorage;
            if (file == null) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    length += file2.length();
                }
            }
            return length;
        } catch (Exception e2) {
            log.error("OfflineStorage: ", e2);
            return length;
        }
    }

    public boolean persistHarvestDataToDisk(String str) {
        try {
            long length = str.getBytes().length;
            if (length > offlineStorageSize) {
                return false;
            }
            double totalFileSize = getTotalFileSize() + length;
            if (totalFileSize > offlineStorageSize) {
                File[] fileArrListFiles = offlineStorage.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.newrelic.agent.android.util.OfflineStorage.1
                        @Override // java.util.Comparator
                        public int compare(File file, File file2) {
                            return Long.compare(file.lastModified(), file2.lastModified());
                        }
                    });
                    for (File file : fileArrListFiles) {
                        if (file.length() > 0) {
                            long length2 = file.length();
                            if (file.delete()) {
                                totalFileSize -= length2;
                            }
                        }
                        if (totalFileSize <= offlineStorageSize) {
                            break;
                        }
                    }
                }
                if (totalFileSize > offlineStorageSize) {
                    return false;
                }
            }
            if (!offlineStorage.exists()) {
                offlineStorage.mkdirs();
            }
            File file2 = new File(offlineStorage.getAbsolutePath(), "payload_" + System.currentTimeMillis());
            if (!file2.exists()) {
                file2.createNewFile();
                setOfflineFilePath(file2.getAbsolutePath());
            }
            FileWriter fileWriter = new FileWriter(file2, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.write(str);
            bufferedWriter.close();
            fileWriter.close();
            return true;
        } catch (Exception e2) {
            log.error("OfflineStorage: ", e2);
            return false;
        }
    }

    public void setOfflineFilePath(String str) {
        offlineFilePath = str;
    }

    public void setOfflineStorage(File file) {
        offlineStorage = file;
    }

    public void setOfflineStorageSize(int i2) {
        offlineStorageSize = i2;
    }
}
