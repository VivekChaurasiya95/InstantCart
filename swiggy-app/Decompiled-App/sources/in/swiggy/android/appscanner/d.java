package in.swiggy.android.appscanner;

import android.content.pm.PackageManager;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f30205a = new LinkedHashMap();

    public static final boolean a(PackageManager packageManager, String str) {
        packageManager.getClass();
        str.getClass();
        try {
            return packageManager.getPackageInfo(str, 128) != null;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }
}
