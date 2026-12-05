package com.amazon.identity.auth.device.authorization;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.utils.PackageSignatureUtil;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"PackageManagerGetSignatures"})
public class ThirdPartyServiceHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f14752a = new Object();

    public static final class TOKEN_KEYS {
    }

    public static m a(ArrayList arrayList) {
        arrayList.size();
        Iterator it = arrayList.iterator();
        m mVar = null;
        while (it.hasNext()) {
            m mVar2 = (m) it.next();
            if (mVar != null) {
                m.a aVar = mVar2.f14786a;
                m.a aVar2 = mVar.f14786a;
                aVar.getClass();
                int[] iArr = aVar.f88777a;
                try {
                    int[] iArr2 = aVar2.f88777a;
                    int iMin = Math.min(iArr.length, iArr2.length) - 1;
                    int iCompareTo = 0;
                    int i2 = 0;
                    while (i2 < iMin && iArr[i2] == iArr2[i2]) {
                        i2++;
                    }
                    Integer numValueOf = Integer.valueOf(iArr[i2]);
                    Integer numValueOf2 = Integer.valueOf(iArr2[i2]);
                    if (i2 != iArr.length || iArr.length != aVar2.f88777a.length) {
                        iCompareTo = (iArr2.length == iArr.length || !numValueOf.equals(numValueOf2)) ? numValueOf.compareTo(numValueOf2) : Integer.valueOf(iArr.length).compareTo(Integer.valueOf(iArr2.length));
                    }
                    if (iCompareTo > 0) {
                    }
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new ArrayIndexOutOfBoundsException("1=" + aVar.toString() + " vs 2=" + aVar2.toString() + " " + e2.getMessage());
                }
            }
            mVar = mVar2;
        }
        return mVar;
    }

    public static void clearCachedService(Context context) {
        synchronized (f14752a) {
            try {
                m mVar = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79013a;
                if (mVar != null) {
                    safeUnbind(context, mVar.f14787c, mVar.f14788d);
                    in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.g(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void safeUnbind(Context context, ServiceConnection serviceConnection, Intent intent) {
        if (intent != null) {
            intent.getComponent().getPackageName();
        }
        if (serviceConnection != null) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    public static void unbind(Context context) {
        ThirdPartyAuthorizationServiceConnection thirdPartyAuthorizationServiceConnection;
        synchronized (f14752a) {
            try {
                m mVar = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79013a;
                if (mVar != null && (thirdPartyAuthorizationServiceConnection = mVar.f14787c) != null) {
                    safeUnbind(context, thirdPartyAuthorizationServiceConnection, mVar.f14788d);
                    mVar.b = null;
                    mVar.f14787c = null;
                    mVar.f14788d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public IInterface getAuthorizationServiceInstance(Context context, boolean z) throws AuthError {
        m mVar;
        boolean zEquals;
        int i2 = j.a.f87218a;
        if (Looper.getMainLooper() != null && Looper.getMainLooper() == Looper.myLooper()) {
            defpackage.e.f("getAuthorizationServiceInstance started on main thread");
            return null;
        }
        synchronized (f14752a) {
            try {
                if (z) {
                    mVar = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79013a;
                    if (mVar != null) {
                        safeUnbind(context, mVar.f14787c, mVar.f14788d);
                        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.g(null);
                    }
                } else {
                    m mVar2 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79013a;
                    if (mVar2 != null) {
                        safeUnbind(context, mVar2.f14787c, mVar2.f14788d);
                        if (a(context)) {
                            return mVar2.b;
                        }
                        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.g(null);
                    }
                    mVar = null;
                }
                PackageManager packageManager = context.getPackageManager();
                Intent intent = new Intent();
                intent.setAction("com.amazon.identity.auth.device.authorization.MapAuthorizationService");
                List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                listQueryIntentServices.size();
                ArrayList arrayList = new ArrayList();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (mVar == null || !resolveInfo.serviceInfo.applicationInfo.packageName.equals(mVar.f14789e.serviceInfo.applicationInfo.packageName)) {
                        try {
                            String str = resolveInfo.serviceInfo.applicationInfo.packageName;
                            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(resolveInfo.serviceInfo.applicationInfo.packageName, 64);
                            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("com.amazon.software.fireos");
                            String.valueOf(zHasSystemFeature);
                            if (!zHasSystemFeature || !a(packageInfo)) {
                                Signature[] signatureArr = packageInfo.signatures;
                                if (signatureArr.length == 1) {
                                    try {
                                        zEquals = "2f19adeb284eb36f7f07786152b9a1d14b21653203ad0b04ebbf9c73ab6d7625".equals(PackageSignatureUtil.a(signatureArr[0], 2));
                                    } catch (IOException e2) {
                                        e2.getMessage();
                                        zEquals = false;
                                    } catch (NoSuchAlgorithmException e3) {
                                        e3.getMessage();
                                        zEquals = false;
                                    } catch (CertificateException e4) {
                                        e4.getMessage();
                                        zEquals = false;
                                    }
                                    if (!zEquals) {
                                    }
                                }
                            }
                            ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                            ComponentName componentName = new ComponentName(serviceInfo.applicationInfo.packageName, serviceInfo.name);
                            Bundle bundle = context.getPackageManager().getServiceInfo(componentName, 128).metaData;
                            if (bundle != null) {
                                boolean z2 = bundle.getBoolean("map.primary");
                                String string = bundle.getString("map.version");
                                if (!TextUtils.isEmpty(string) || z2) {
                                    arrayList.add(new m(z2 ? m.a.b : new m.a(string), new ThirdPartyAuthorizationServiceConnection(), resolveInfo, new Intent().setComponent(componentName)));
                                }
                            }
                        } catch (PackageManager.NameNotFoundException e5) {
                            e5.getMessage();
                        }
                    } else {
                        String str2 = resolveInfo.serviceInfo.name;
                    }
                }
                synchronized (f14752a) {
                    try {
                        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.g(a(arrayList));
                        if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79013a == null) {
                            return null;
                        }
                        a(context);
                        m mVar3 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79013a;
                        return mVar3 != null ? mVar3.b : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public AmazonAuthorizationServiceInterface getRemoteAndroidService(Context context, boolean z) throws AuthError {
        return (AmazonAuthorizationServiceInterface) getAuthorizationServiceInstance(context, z);
    }

    public static boolean a(PackageInfo packageInfo) {
        boolean zEquals = TextUtils.equals(packageInfo.packageName, "com.amazon.identity.auth.device.authorization");
        String.valueOf(zEquals);
        return zEquals;
    }

    public static boolean a(Context context) throws AuthError {
        boolean zBindService;
        if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79013a == null || new Date().getTime() > in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.b + 86400000) {
            return false;
        }
        m mVar = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79013a;
        ServiceInfo serviceInfo = mVar.f14789e.serviceInfo;
        ComponentName componentName = new ComponentName(serviceInfo.applicationInfo.packageName, serviceInfo.name);
        Intent intent = new Intent();
        intent.setComponent(componentName);
        ThirdPartyAuthorizationServiceConnection thirdPartyAuthorizationServiceConnection = new ThirdPartyAuthorizationServiceConnection();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        thirdPartyAuthorizationServiceConnection.setServiceListener(new l(context, mVar, thirdPartyAuthorizationServiceConnection, intent, countDownLatch));
        if (Build.VERSION.SDK_INT >= 34) {
            zBindService = context.bindService(intent, thirdPartyAuthorizationServiceConnection, 517);
        } else {
            zBindService = context.bindService(intent, thirdPartyAuthorizationServiceConnection, 5);
        }
        if (zBindService) {
            try {
                if (countDownLatch.await(10L, TimeUnit.SECONDS)) {
                    return true;
                }
                in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.g(null);
                throw new AuthError("Binding to authorization service has timed out!", AuthError.ERROR_TYPE.ERROR_THREAD);
            } catch (InterruptedException e2) {
                e2.getMessage();
                in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.g(null);
                throw new AuthError("Binding to authorization service has timed out!", e2, AuthError.ERROR_TYPE.ERROR_THREAD);
            }
        }
        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.g(null);
        intent.getComponent().flattenToString();
        return true;
    }
}
