package com.bureau.checkRoot;

import android.os.Build;
import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import io.michaelrocks.paranoid.Deobfuscator$checkRoot$Release;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.NoSuchElementException;
import java.util.Scanner;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class VerifyRoot {
    private boolean loggingEnabled = true;

    private String[] mountReader() {
        try {
            InputStream inputStream = Runtime.getRuntime().exec(Deobfuscator$checkRoot$Release.getString(-1652812056249L)).getInputStream();
            if (inputStream == null) {
                return null;
            }
            return new Scanner(inputStream).useDelimiter(Deobfuscator$checkRoot$Release.getString(-1678581860025L)).next().split(Deobfuscator$checkRoot$Release.getString(-1691466761913L));
        } catch (IOException | NoSuchElementException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private String[] propsReader() {
        try {
            InputStream inputStream = Runtime.getRuntime().exec(Deobfuscator$checkRoot$Release.getString(-1596977481401L)).getInputStream();
            if (inputStream == null) {
                return null;
            }
            return new Scanner(inputStream).useDelimiter(Deobfuscator$checkRoot$Release.getString(-1631337219769L)).next().split(Deobfuscator$checkRoot$Release.getString(-1644222121657L));
        } catch (IOException | NoSuchElementException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public boolean canLoadNativeLibrary() {
        return VerifyRootNative.f15683a;
    }

    public boolean checkForBinary(String str) {
        boolean z = false;
        for (String str2 : a.a()) {
            String strO = l.o(str2, str);
            if (new File(str2, str).exists()) {
                StringBuilder sbY = l.y(strO);
                sbY.append(Deobfuscator$checkRoot$Release.getString(-1519668070073L));
                LogInstrumentation.v("checkRoot", h.l().concat(sbY.toString()));
                z = true;
            }
        }
        return z;
    }

    public boolean checkForDangerousProps() {
        HashMap map = new HashMap();
        map.put(Deobfuscator$checkRoot$Release.getString(-1700056696505L), Deobfuscator$checkRoot$Release.getString(-1760186238649L));
        map.put(Deobfuscator$checkRoot$Release.getString(-1768776173241L), Deobfuscator$checkRoot$Release.getString(-1811725846201L));
        String[] strArrPropsReader = propsReader();
        if (strArrPropsReader == null) {
            return false;
        }
        boolean z = false;
        for (String str : strArrPropsReader) {
            for (String str2 : map.keySet()) {
                if (str.contains(str2)) {
                    String str3 = Deobfuscator$checkRoot$Release.getString(-1820315780793L) + ((String) map.get(str2)) + Deobfuscator$checkRoot$Release.getString(-1828905715385L);
                    if (str.contains(str3)) {
                        StringBuilder sbY = l.y(str2);
                        sbY.append(Deobfuscator$checkRoot$Release.getString(-1837495649977L));
                        sbY.append(str3);
                        sbY.append(Deobfuscator$checkRoot$Release.getString(-1854675519161L));
                        LogInstrumentation.v("checkRoot", h.l().concat(sbY.toString()));
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public boolean checkForMagiskBinary() {
        return checkForBinary(Deobfuscator$checkRoot$Release.getString(-1489603299001L));
    }

    public boolean checkForNativeLibraryReadAccess() {
        try {
            new VerifyRootNative().setLogDebugMessages(this.loggingEnabled);
            return true;
        } catch (UnsatisfiedLinkError unused) {
            return false;
        }
    }

    public boolean checkForRWPaths() {
        String[] strArrMountReader = mountReader();
        int i2 = 0;
        if (strArrMountReader == null) {
            return false;
        }
        int length = strArrMountReader.length;
        int i3 = 0;
        boolean z = false;
        while (i3 < length) {
            String str = strArrMountReader[i3];
            String[] strArrSplit = str.split(Deobfuscator$checkRoot$Release.getString(-1901920159417L));
            if (strArrSplit.length < 6) {
                h.m(Deobfuscator$checkRoot$Release.getString(-1910510094009L) + str);
            } else {
                String str2 = strArrSplit[2];
                String strReplace = strArrSplit[5];
                String[] strArr = a.b;
                int length2 = strArr.length;
                int i4 = i2;
                while (i4 < length2) {
                    String str3 = strArr[i4];
                    if (str2.equalsIgnoreCase(str3)) {
                        strReplace = strReplace.replace(Deobfuscator$checkRoot$Release.getString(-2039359112889L), Deobfuscator$checkRoot$Release.getString(-2047949047481L)).replace(Deobfuscator$checkRoot$Release.getString(-2052244014777L), Deobfuscator$checkRoot$Release.getString(-2060833949369L));
                        String[] strArrSplit2 = strReplace.split(Deobfuscator$checkRoot$Release.getString(-2065128916665L));
                        int length3 = strArrSplit2.length;
                        for (int i5 = i2; i5 < length3; i5++) {
                            if (strArrSplit2[i5].equalsIgnoreCase(Deobfuscator$checkRoot$Release.getString(-2073718851257L))) {
                                StringBuilder sbY = l.y(str3);
                                sbY.append(Deobfuscator$checkRoot$Release.getString(-2086603753145L));
                                sbY.append(str);
                                LogInstrumentation.v("checkRoot", h.l().concat(sbY.toString()));
                                z = true;
                                break;
                            }
                        }
                    }
                    i4++;
                    i2 = 0;
                }
            }
            i3++;
            i2 = 0;
        }
        return z;
    }

    public boolean checkForRootNative() {
        if (!canLoadNativeLibrary()) {
            h.m(Deobfuscator$checkRoot$Release.getString(-2292762183353L));
            return false;
        }
        String[] strArrA = a.a();
        int length = strArrA.length;
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            strArr[i2] = strArrA[i2] + Deobfuscator$checkRoot$Release.getString(-2524690417337L);
        }
        VerifyRootNative verifyRootNative = new VerifyRootNative();
        try {
            verifyRootNative.setLogDebugMessages(this.loggingEnabled);
            return verifyRootNative.checkForRoot(strArr) > 0;
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public boolean checkSuExists() {
        Process processExec;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{Deobfuscator$checkRoot$Release.getString(-2254107477689L), Deobfuscator$checkRoot$Release.getString(-2279877281465L)});
            try {
                boolean z = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null;
                processExec.destroy();
                return z;
            } catch (Throwable unused) {
                if (processExec != null) {
                    processExec.destroy();
                }
                return false;
            }
        } catch (Throwable unused2) {
            processExec = null;
        }
    }

    public boolean detectRootCloakingApps() {
        return canLoadNativeLibrary() && !checkForNativeLibraryReadAccess();
    }

    public boolean detectTestKeys() {
        String str = Build.TAGS;
        return str != null && str.contains(Deobfuscator$checkRoot$Release.getString(-1446653626041L));
    }

    public boolean isRooted() {
        return checkForBinary(Deobfuscator$checkRoot$Release.getString(-1433768724153L)) || checkForDangerousProps() || checkForRWPaths() || detectTestKeys() || checkSuExists() || checkForRootNative() || checkForMagiskBinary();
    }
}
