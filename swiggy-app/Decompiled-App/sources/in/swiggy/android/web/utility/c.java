package in.swiggy.android.web.utility;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebChromeClient;
import androidx.activity.result.contract.i;
import androidx.core.content.FileProvider;
import androidx.databinding.ObservableArrayList;
import com.facebook.appevents.j;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.web.g;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f68646a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f68647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f68648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f68649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f68650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f68651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f68652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f68653i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f68654j;

    public c(Context context, WebChromeClient.FileChooserParams fileChooserParams, in.swiggy.android.dls.titleBar.delegate.f fVar, boolean z, IFeatureFlags iFeatureFlags, k kVar, boolean z2) {
        fVar.getClass();
        iFeatureFlags.getClass();
        kVar.getClass();
        this.f68647c = context;
        this.f68648d = fileChooserParams;
        this.f68649e = fVar;
        this.f68646a = z;
        this.f68650f = iFeatureFlags;
        this.f68651g = kVar;
        this.b = z2;
        this.f68652h = context != null ? context.getPackageManager() : null;
        final int i2 = 0;
        this.f68653i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.web.utility.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i3 = i2;
                boolean z3 = false;
                c cVar = this.b;
                switch (i3) {
                    case 0:
                        Context context2 = (Context) cVar.f68647c;
                        if (context2 != null && Build.VERSION.SDK_INT >= 33 && (string = in.swiggy.android.feature.logout.a.F(context2.getApplicationContext()).getString("android_enable_photo_picker_library_on_android_13_and_above", "true")) != null) {
                            String lowerCase = StringsKt.u0(string).toString().toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            if (lowerCase.equalsIgnoreCase("true")) {
                                z3 = true;
                            }
                        }
                        return Boolean.valueOf(z3);
                    default:
                        return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) cVar.f68650f).getValue("enable_media_upload_card_revamp"), false);
                }
            }
        });
        final int i3 = 1;
        this.f68654j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.web.utility.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i4 = i3;
                boolean z3 = false;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        Context context2 = (Context) cVar.f68647c;
                        if (context2 != null && Build.VERSION.SDK_INT >= 33 && (string = in.swiggy.android.feature.logout.a.F(context2.getApplicationContext()).getString("android_enable_photo_picker_library_on_android_13_and_above", "true")) != null) {
                            String lowerCase = StringsKt.u0(string).toString().toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            if (lowerCase.equalsIgnoreCase("true")) {
                                z3 = true;
                            }
                        }
                        return Boolean.valueOf(z3);
                    default:
                        return com.airbnb.lottie.compose.a.i("true", ((IFeatureFlags) cVar.f68650f).getValue("enable_media_upload_card_revamp"), false);
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c1, code lost:
    
        if ((androidx.activity.result.contract.e.d(r13) != null) != false) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(c cVar, ArrayList arrayList, ObservableArrayList observableArrayList, int i2) {
        String name;
        String[] strArr = null;
        if ((i2 & 1) != 0) {
            arrayList = null;
        }
        if ((i2 & 2) != 0) {
            observableArrayList = null;
        }
        Context context = (Context) cVar.f68647c;
        WebChromeClient.FileChooserParams fileChooserParams = (WebChromeClient.FileChooserParams) cVar.f68648d;
        String[] acceptTypes = fileChooserParams.getAcceptTypes();
        if (acceptTypes == null) {
            acceptTypes = new String[0];
        }
        boolean zU = x.u(acceptTypes, "image/*");
        boolean zU2 = x.u(acceptTypes, "video/*");
        boolean zU3 = x.u(acceptTypes, "application/pdf");
        if (j.C(Boolean.valueOf(zU)) && j.C(Boolean.valueOf(zU2)) && j.C(Boolean.valueOf(zU3))) {
            strArr = new String[]{"image/*"};
        }
        if (strArr != null) {
            acceptTypes = strArr;
        }
        if (fileChooserParams.isCaptureEnabled() && cVar.f68646a) {
            if (zU && zU2) {
                cVar.b(arrayList, observableArrayList);
                cVar.d(arrayList, observableArrayList);
            } else if (!zU && zU2) {
                cVar.d(arrayList, observableArrayList);
            } else {
                cVar.b(arrayList, observableArrayList);
            }
        }
        if (cVar.b) {
            try {
                if (((Boolean) ((Lazy) cVar.f68653i).getF87262a()).booleanValue()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : acceptTypes) {
                        if (Intrinsics.e(str, "video/*") || Intrinsics.e(str, "image/*")) {
                            arrayList2.add(str);
                        }
                    }
                    if (arrayList2.size() == acceptTypes.length && context != null) {
                        if (!androidx.activity.result.contract.e.f()) {
                        }
                        cVar.c(acceptTypes, arrayList, observableArrayList, context);
                        return;
                    }
                }
                cVar.a(acceptTypes, arrayList, observableArrayList);
            } catch (Exception e2) {
                if (c.class.isAnonymousClass()) {
                    name = c.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = c.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, new Throwable(defpackage.w.k("Failed-", e2.getMessage())));
                cVar.a(acceptTypes, arrayList, observableArrayList);
            }
        }
    }

    public void a(String[] strArr, ArrayList arrayList, ObservableArrayList observableArrayList) {
        ResolveInfo resolveInfo;
        k kVar = (k) this.f68651g;
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
        boolean zBooleanValue = ((Boolean) ((Lazy) this.f68654j).getF87262a()).booleanValue();
        PackageManager packageManager = (PackageManager) this.f68652h;
        if (zBooleanValue) {
            List<ResolveInfo> listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, Streams.DEFAULT_BUFFER_SIZE) : null;
            List<ResolveInfo> list = listQueryIntentActivities;
            if (list == null || list.isEmpty()) {
                listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, 0) : null;
            }
            if (listQueryIntentActivities == null || (resolveInfo = (ResolveInfo) CollectionsKt.W(0, listQueryIntentActivities)) == null) {
                return;
            }
            Intent intent2 = new Intent(intent);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            if (observableArrayList != null) {
                observableArrayList.add(new in.swiggy.android.web.intentChooser.e(kVar.getString(g.upload_media_file), kVar.f(h.upload_card_file), intent2));
            }
            if (arrayList != null) {
                arrayList.add(intent2);
                return;
            }
            return;
        }
        List<ResolveInfo> listQueryIntentActivities2 = packageManager != null ? packageManager.queryIntentActivities(intent, 0) : null;
        if (listQueryIntentActivities2 != null) {
            for (ResolveInfo resolveInfo2 : listQueryIntentActivities2) {
                Intent intent3 = new Intent(intent);
                ActivityInfo activityInfo2 = resolveInfo2.activityInfo;
                intent3.setComponent(new ComponentName(activityInfo2.packageName, activityInfo2.name));
                intent3.setPackage(resolveInfo2.activityInfo.packageName);
                if (observableArrayList != null) {
                    String string = resolveInfo2.loadLabel(packageManager).toString();
                    Drawable drawableLoadIcon = resolveInfo2.loadIcon(packageManager);
                    drawableLoadIcon.getClass();
                    observableArrayList.add(new in.swiggy.android.web.intentChooser.e(string, drawableLoadIcon, intent3));
                }
                if (arrayList != null) {
                    arrayList.add(intent3);
                }
            }
        }
    }

    public void b(ArrayList arrayList, ObservableArrayList observableArrayList) {
        List<ResolveInfo> listQueryIntentActivities;
        k kVar = (k) this.f68651g;
        in.swiggy.android.dls.titleBar.delegate.f fVar = (in.swiggy.android.dls.titleBar.delegate.f) this.f68649e;
        PackageManager packageManager = (PackageManager) this.f68652h;
        Context context = (Context) this.f68647c;
        File filesDir = context != null ? context.getFilesDir() : null;
        File file = filesDir != null ? new File(filesDir, String.format("help_%d.png", Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis())}, 1))) : null;
        Uri uriForFile = (file == null || context == null) ? null : FileProvider.getUriForFile(context, context.getPackageName() + ".fileProvider", file);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (((Boolean) ((Lazy) this.f68654j).getF87262a()).booleanValue()) {
            listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, Streams.DEFAULT_BUFFER_SIZE) : null;
            if (listQueryIntentActivities != null) {
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    Intent intent2 = new Intent(intent);
                    if (uriForFile != null) {
                        intent2.putExtra("output", uriForFile);
                    }
                    fVar.b = uriForFile;
                    if (packageManager == null || intent2.resolveActivity(packageManager) == null) {
                        w.l(c.class.getSimpleName(), new Throwable("Unable to Open Camera"));
                    } else {
                        if (observableArrayList != null) {
                            observableArrayList.add(new in.swiggy.android.web.intentChooser.e(kVar.getString(g.upload_media_camera), kVar.f(h.upload_card_camera), intent2));
                        }
                        if (arrayList != null) {
                            arrayList.add(intent2);
                        }
                    }
                }
                return;
            }
            return;
        }
        listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, 0) : null;
        if (listQueryIntentActivities != null) {
            for (ResolveInfo resolveInfo2 : listQueryIntentActivities) {
                Intent intent3 = new Intent(intent);
                if (uriForFile != null) {
                    intent3.putExtra("output", uriForFile);
                }
                fVar.b = uriForFile;
                if (packageManager == null || intent3.resolveActivity(packageManager) == null) {
                    w.l(c.class.getSimpleName(), new Throwable("Unable to Open Camera"));
                } else {
                    if (observableArrayList != null) {
                        String string = resolveInfo2.loadLabel(packageManager).toString();
                        Drawable drawableLoadIcon = resolveInfo2.loadIcon(packageManager);
                        drawableLoadIcon.getClass();
                        observableArrayList.add(new in.swiggy.android.web.intentChooser.e(string, drawableLoadIcon, intent3));
                    }
                    if (arrayList != null) {
                        arrayList.add(intent3);
                    }
                }
            }
        }
    }

    public void c(String[] strArr, ArrayList arrayList, ObservableArrayList observableArrayList, Context context) {
        Intent intentD;
        ResolveInfo resolveInfo;
        k kVar = (k) this.f68651g;
        PackageManager packageManager = (PackageManager) this.f68652h;
        int i2 = 1;
        boolean z = false;
        if (x.u(strArr, "video/*") && x.u(strArr, "image/*")) {
            intentD = new androidx.activity.result.contract.b(z, i2).d(context, com.payu.otpparser.d.o(androidx.activity.result.contract.g.f199a));
        } else {
            intentD = x.u(strArr, "video/*") ? new androidx.activity.result.contract.b(z, i2).d(context, com.payu.otpparser.d.o(i.f201a)) : new androidx.activity.result.contract.b(z, i2).d(context, com.payu.otpparser.d.o(androidx.activity.result.contract.h.f200a));
        }
        intentD.putExtra("android.intent.extra.MIME_TYPES", strArr);
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.setType("*/*");
        List<ResolveInfo> listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, 0) : null;
        if (((Boolean) ((Lazy) this.f68654j).getF87262a()).booleanValue()) {
            if (listQueryIntentActivities == null || ((ResolveInfo) CollectionsKt.W(0, listQueryIntentActivities)) == null) {
                return;
            }
            if (observableArrayList != null) {
                observableArrayList.add(new in.swiggy.android.web.intentChooser.e(kVar.getString(g.upload_media_file), kVar.f(h.upload_card_file), intentD));
            }
            if (arrayList != null) {
                arrayList.add(intentD);
                return;
            }
            return;
        }
        if (listQueryIntentActivities == null || (resolveInfo = (ResolveInfo) CollectionsKt.W(0, listQueryIntentActivities)) == null) {
            return;
        }
        if (observableArrayList != null) {
            String string = resolveInfo.loadLabel(packageManager).toString();
            Drawable drawableLoadIcon = resolveInfo.loadIcon(packageManager);
            drawableLoadIcon.getClass();
            observableArrayList.add(new in.swiggy.android.web.intentChooser.e(string, drawableLoadIcon, intentD));
        }
        if (arrayList != null) {
            arrayList.add(intentD);
        }
    }

    public void d(ArrayList arrayList, ObservableArrayList observableArrayList) {
        List<ResolveInfo> listQueryIntentActivities;
        k kVar = (k) this.f68651g;
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        boolean zBooleanValue = ((Boolean) ((Lazy) this.f68654j).getF87262a()).booleanValue();
        PackageManager packageManager = (PackageManager) this.f68652h;
        if (zBooleanValue) {
            listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, Streams.DEFAULT_BUFFER_SIZE) : null;
            if (listQueryIntentActivities != null) {
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    Intent intent2 = new Intent(intent);
                    resolveInfo.loadLabel(packageManager).toString().equals("CAMERA");
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
                    intent2.setPackage(resolveInfo.activityInfo.packageName);
                    if (observableArrayList != null) {
                        observableArrayList.add(new in.swiggy.android.web.intentChooser.e(kVar.getString(g.upload_media_video), kVar.f(h.upload_card_video), intent2));
                    }
                }
            }
        } else {
            listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, 0) : null;
            if (listQueryIntentActivities != null) {
                for (ResolveInfo resolveInfo2 : listQueryIntentActivities) {
                    Intent intent3 = new Intent(intent);
                    String string = resolveInfo2.loadLabel(packageManager).toString();
                    if (string.equals("CAMERA")) {
                        string = "CAMCORDER";
                    }
                    ActivityInfo activityInfo2 = resolveInfo2.activityInfo;
                    intent3.setComponent(new ComponentName(activityInfo2.packageName, activityInfo2.name));
                    intent3.setPackage(resolveInfo2.activityInfo.packageName);
                    if (observableArrayList != null) {
                        Drawable drawableLoadIcon = resolveInfo2.loadIcon(packageManager);
                        drawableLoadIcon.getClass();
                        observableArrayList.add(new in.swiggy.android.web.intentChooser.e(string, drawableLoadIcon, intent3));
                    }
                }
            }
        }
        if (arrayList != null) {
            arrayList.add(intent);
        }
    }

    public void f(AnalyticsData analyticsData, boolean z) {
        String clickObjectName = z ? analyticsData.getClickObjectName() : analyticsData.getImpressionObjectName();
        if (clickObjectName == null) {
            return;
        }
        Object obj = this.f68647c;
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) obj;
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        if (value == null) {
            value = "-";
        }
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        String context = analyticsData.getContext();
        if (context == null) {
            context = "-";
        }
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData == null) {
            extraData = p0.c();
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, clickObjectName, value, iIntValue, context, extraData);
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) obj;
        if (z) {
            aVar2.d(cVarS);
        } else {
            aVar2.a(cVarS);
        }
    }

    public c(in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData, List list, Map map, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3, String str, boolean z, boolean z2) {
        aVar.getClass();
        list.getClass();
        str.getClass();
        this.f68647c = aVar;
        this.f68648d = analyticsData;
        this.f68649e = list;
        this.f68650f = map;
        this.f68651g = linkedHashMap;
        this.f68652h = linkedHashMap2;
        this.f68653i = linkedHashMap3;
        this.f68654j = str;
        this.f68646a = z;
        this.b = z2;
    }
}
