package com.amazon.android.apay.commonlibrary.commonlib.manager;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import com.amazon.android.apay.commonlibrary.commonlib.service.a;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.android.apay.commonlibrary.commonlib.utils.MshopUtil;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayError;
import in.juspay.hyper.constants.LogCategory;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/commonlib/manager/BoundServiceManager;", "", "()V", "bindConnection", "", LogCategory.CONTEXT, "Landroid/content/Context;", "createBoundServiceConnection", "Companion", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BoundServiceManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f14628a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/commonlib/manager/BoundServiceManager$Companion;", "", "()V", "isMshopInstalled", "", "isMshopInstalled$annotations", "()Z", "setMshopInstalled", "(Z)V", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isMshopInstalled$annotations() {
        }

        public final boolean isMshopInstalled() {
            return BoundServiceManager.f14628a;
        }

        public final void setMshopInstalled(boolean z) {
            BoundServiceManager.f14628a = z;
        }

        public Companion() {
        }
    }

    public static final boolean isMshopInstalled() {
        return INSTANCE.isMshopInstalled();
    }

    public static final void setMshopInstalled(boolean z) {
        INSTANCE.setMshopInstalled(z);
    }

    public final void a(Context context) throws PackageManager.NameNotFoundException {
        Object next;
        PackageInfo packageInfo;
        Intent intent = new Intent("com.amazon.mShop.kuber.service.PREFETCH_SERVICE");
        intent.putExtra("PREFETCH_SERVICE_USECASE", "WALLET");
        context.getClass();
        List<ResolveInfo> listQueryIntentServices = context.getApplicationContext().getPackageManager().queryIntentServices(new Intent("com.amazon.mShop.kuber.service.PREFETCH_SERVICE"), 0);
        listQueryIntentServices.getClass();
        Iterator<T> it = listQueryIntentServices.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                packageInfo = context.getPackageManager().getPackageInfo(((ResolveInfo) next).serviceInfo.applicationInfo.packageName, Build.VERSION.SDK_INT >= 28 ? 134217728 : 64);
                packageInfo.getClass();
            }
        } while (!MshopUtil.c(packageInfo));
        ResolveInfo resolveInfo = (ResolveInfo) next;
        ServiceInfo serviceInfo = resolveInfo != null ? resolveInfo.serviceInfo : null;
        if (serviceInfo != null) {
            f14628a = true;
            intent.setComponent(new ComponentName(serviceInfo.applicationInfo.packageName, serviceInfo.name));
            a aVar = new a(context);
            int i2 = Build.VERSION.SDK_INT;
            Executor executor = aVar.b;
            if (i2 >= 34) {
                context.bindService(intent, 517, executor, aVar);
            } else if (i2 >= 29) {
                context.bindService(intent, 69, executor, aVar);
            } else {
                context.bindService(intent, aVar, 69);
            }
        }
    }

    public final void createBoundServiceConnection(@NotNull Context context) {
        context.getClass();
        if (context == null) {
            throw new AmazonPayError("Initialisation Error", "[App Initialization Error] context can not be null");
        }
        if (!(context instanceof Activity) && !context.equals(context.getApplicationContext())) {
            throw new AmazonPayError("Initialisation Error", "[App Initialization Error]Context object should be either an Activity or the ApplicationContext");
        }
        try {
            a(context);
        } catch (Exception e2) {
            e2.getMessage();
            InstrumentUtil.addMetricEvent("boundServiceConnectionException", "BoundService", context, "420", e.b(e2));
        }
    }
}
