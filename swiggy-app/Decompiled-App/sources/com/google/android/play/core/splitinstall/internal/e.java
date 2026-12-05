package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.content.res.XmlResourceParser;
import android.os.Build;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.play.core.splitcompat.c f22801a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.play.core.integrity.d f22802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PackageInfo f22803d;

    public e(Context context, com.google.android.play.core.splitcompat.c cVar) {
        com.google.android.play.core.integrity.d dVar = new com.google.android.play.core.integrity.d();
        this.f22801a = cVar;
        this.b = context;
        this.f22802c = dVar;
    }

    public final boolean a(File[] fileArr) throws XmlPullParserException, IOException {
        PackageInfo packageInfo;
        long j2;
        Context context = this.b;
        if (this.f22803d == null) {
            try {
                this.f22803d = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
        }
        packageInfo = this.f22803d;
        long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        AssetManager assetManager = (AssetManager) o.g();
        int length = fileArr.length;
        do {
            length--;
            if (length < 0) {
                return true;
            }
            XmlResourceParser xmlResourceParserOpenXmlResourceParser = assetManager.openXmlResourceParser(com.moengage.pushbase.a.Y(assetManager, fileArr[length]), "AndroidManifest.xml");
            com.google.android.play.core.integrity.d dVar = this.f22802c;
            dVar.f22678a = xmlResourceParserOpenXmlResourceParser;
            if (xmlResourceParserOpenXmlResourceParser == null) {
                throw new XmlPullParserException("Manifest file needs to be loaded before parsing.");
            }
            while (true) {
                int next = ((XmlResourceParser) dVar.f22678a).next();
                if (next != 2) {
                    if (next != 1) {
                    }
                }
                throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
            }
            if (!((XmlResourceParser) dVar.f22678a).getName().equals("manifest")) {
                throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
            }
            String attributeValue = ((XmlResourceParser) dVar.f22678a).getAttributeValue("http://schemas.android.com/apk/res/android", "versionCode");
            String attributeValue2 = ((XmlResourceParser) dVar.f22678a).getAttributeValue("http://schemas.android.com/apk/res/android", "versionCodeMajor");
            if (attributeValue == null) {
                throw new XmlPullParserException("Manifest entry doesn't contain 'versionCode' attribute.");
            }
            try {
                int i2 = Integer.parseInt(attributeValue);
                if (attributeValue2 == null) {
                    j2 = i2;
                } else {
                    try {
                        j2 = (((long) Integer.parseInt(attributeValue2)) << 32) | (((long) i2) & 4294967295L);
                    } catch (NumberFormatException e2) {
                        throw new XmlPullParserException(w.k("Couldn't parse versionCodeMajor to int: ", e2.getMessage()));
                    }
                }
            } catch (NumberFormatException e3) {
                throw new XmlPullParserException(w.k("Couldn't parse versionCode to int: ", e3.getMessage()));
            }
        } while (longVersionCode == j2);
        return false;
    }

    public final boolean b(File[] fileArr) {
        PackageInfo packageInfo;
        String absolutePath;
        X509Certificate x509Certificate;
        Context context = this.b;
        ArrayList<X509Certificate> arrayList = null;
        if (this.f22803d == null) {
            try {
                this.f22803d = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
        }
        packageInfo = this.f22803d;
        if (packageInfo != null && packageInfo.signatures != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Signature signature : packageInfo.signatures) {
                try {
                    x509Certificate = (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
                } catch (CertificateException e2) {
                    LogInstrumentation.e("SplitCompat", "Cannot decode certificate.", e2);
                    x509Certificate = null;
                }
                if (x509Certificate != null) {
                    arrayList2.add(x509Certificate);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            LogInstrumentation.e("SplitCompat", "No app certificates found.");
            return false;
        }
        int length = fileArr.length;
        while (true) {
            length--;
            if (length < 0) {
                return true;
            }
            try {
                absolutePath = fileArr[length].getAbsolutePath();
                try {
                    X509Certificate[][] x509CertificateArrD = o.d(absolutePath);
                    if (x509CertificateArrD == null || x509CertificateArrD.length == 0 || x509CertificateArrD[0].length == 0) {
                        break;
                    }
                    if (arrayList.isEmpty()) {
                        LogInstrumentation.e("SplitCompat", "No certificates found for app.");
                    } else {
                        for (X509Certificate x509Certificate2 : arrayList) {
                            int length2 = x509CertificateArrD.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length2) {
                                    LogInstrumentation.i("SplitCompat", "There's an app certificate that doesn't sign the split.");
                                } else if (!x509CertificateArrD[i2][0].equals(x509Certificate2)) {
                                    i2++;
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    LogInstrumentation.e("SplitCompat", "Downloaded split " + absolutePath + " is not signed.", e3);
                }
                LogInstrumentation.e("SplitCompat", "Split verification failure.");
                return false;
            } catch (Exception e4) {
                LogInstrumentation.e("SplitCompat", "Split verification error.", e4);
                return false;
            }
        }
        LogInstrumentation.e("SplitCompat", "Downloaded split " + absolutePath + " is not signed.");
        LogInstrumentation.e("SplitCompat", "Split verification failure.");
        return false;
    }
}
