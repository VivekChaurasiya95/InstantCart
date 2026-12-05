package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f22826c = new com.google.android.play.core.appupdate.internal.l("SplitInstallInfoProvider", 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22827a;
    public final String b;

    public n(Context context) {
        this.f22827a = context;
        this.b = context.getPackageName();
    }

    public static String b(String str) {
        return str.startsWith("config.") ? "" : str.split("\\.config\\.", 2)[0];
    }

    public static boolean d(String str) {
        return str.startsWith("config.") || str.contains(".config.");
    }

    public static final HashSet e(PackageInfo packageInfo) {
        HashSet hashSet = new HashSet();
        for (String str : f(packageInfo)) {
            if (!d(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public static final HashSet f(PackageInfo packageInfo) {
        HashSet hashSet;
        Bundle bundle = packageInfo.applicationInfo.metaData;
        HashSet hashSet2 = new HashSet();
        if (bundle != null) {
            String string = bundle.getString("com.android.dynamic.apk.fused.modules");
            if (string == null || string.isEmpty()) {
                f22826c.a("App has no fused modules.", new Object[0]);
            } else {
                Collections.addAll(hashSet2, string.split(",", -1));
                hashSet2.remove("");
                hashSet2.remove("base");
            }
        }
        String[] strArr = packageInfo.splitNames;
        if (strArr != null) {
            f22826c.a("Adding splits from package manager: %s", Arrays.toString(strArr));
            Collections.addAll(hashSet2, strArr);
        } else {
            f22826c.a("No splits are found or app cannot be found in package manager.", new Object[0]);
        }
        com.google.android.play.core.splitcompat.h hVar = (com.google.android.play.core.splitcompat.h) m.f22823a.get();
        if (hVar == null) {
            return hashSet2;
        }
        com.google.android.play.core.splitcompat.a aVar = hVar.f22761a;
        synchronized (aVar.f22754c) {
            hashSet = new HashSet(aVar.f22754c);
        }
        hashSet2.addAll(hashSet);
        return hashSet2;
    }

    public final com.google.android.gms.dynamic.d a(Bundle bundle) {
        com.google.android.gms.dynamic.d dVarB = null;
        com.google.android.play.core.appupdate.internal.l lVar = f22826c;
        if (bundle == null) {
            lVar.e("No metadata found in Context.", new Object[0]);
            return null;
        }
        int i2 = bundle.getInt("com.android.vending.splits");
        if (i2 == 0) {
            lVar.e("No metadata found in AndroidManifest.", new Object[0]);
            return null;
        }
        try {
            XmlResourceParser xml = this.f22827a.getResources().getXml(i2);
            com.google.android.exoplayer2.text.cea.i iVar = new com.google.android.exoplayer2.text.cea.i(11);
            while (xml.next() != 1) {
                try {
                    if (xml.getEventType() == 2) {
                        if (xml.getName().equals("splits")) {
                            while (xml.next() != 3) {
                                if (xml.getEventType() == 2) {
                                    if (xml.getName().equals("module")) {
                                        String strX = in.swiggy.android.discovery.b.X("name", xml);
                                        if (strX != null) {
                                            while (xml.next() != 3) {
                                                if (xml.getEventType() == 2) {
                                                    if (xml.getName().equals("language")) {
                                                        while (xml.next() != 3) {
                                                            if (xml.getEventType() == 2) {
                                                                if (xml.getName().equals("entry")) {
                                                                    String strX2 = in.swiggy.android.discovery.b.X(PayU3DS2Constants.KEY, xml);
                                                                    String strX3 = in.swiggy.android.discovery.b.X("split", xml);
                                                                    in.swiggy.android.discovery.b.Y(xml);
                                                                    if (strX2 != null && strX3 != null) {
                                                                        iVar.A(strX, strX2, strX3);
                                                                    }
                                                                } else {
                                                                    in.swiggy.android.discovery.b.Y(xml);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        in.swiggy.android.discovery.b.Y(xml);
                                                    }
                                                }
                                            }
                                        } else {
                                            in.swiggy.android.discovery.b.Y(xml);
                                        }
                                    } else {
                                        in.swiggy.android.discovery.b.Y(xml);
                                    }
                                }
                            }
                        } else {
                            in.swiggy.android.discovery.b.Y(xml);
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    LogInstrumentation.e("SplitInstall", "Error while parsing splits.xml", e);
                } catch (IllegalStateException e3) {
                    e = e3;
                    LogInstrumentation.e("SplitInstall", "Error while parsing splits.xml", e);
                } catch (XmlPullParserException e4) {
                    e = e4;
                    LogInstrumentation.e("SplitInstall", "Error while parsing splits.xml", e);
                }
            }
            dVarB = iVar.B();
            if (dVarB == null) {
                lVar.e("Can't parse languages metadata.", new Object[0]);
            }
            return dVarB;
        } catch (Resources.NotFoundException unused) {
            lVar.e("Resource with languages metadata doesn't exist.", new Object[0]);
            return null;
        }
    }

    public final HashSet c() {
        PackageInfo packageInfo;
        try {
            packageInfo = this.f22827a.getPackageManager().getPackageInfo(this.b, 128);
        } catch (PackageManager.NameNotFoundException unused) {
            f22826c.b("App is not found in PackageManager", new Object[0]);
            packageInfo = null;
        }
        return (packageInfo == null || packageInfo.applicationInfo == null) ? new HashSet() : e(packageInfo);
    }
}
