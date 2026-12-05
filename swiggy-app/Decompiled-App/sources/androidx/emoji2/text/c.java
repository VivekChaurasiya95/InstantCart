package androidx.emoji2.text;

import android.content.pm.PackageManager;
import android.content.pm.Signature;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends in.swiggy.android.discovery.sheets.a {
    @Override // in.swiggy.android.discovery.sheets.a
    public final Signature[] E(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
