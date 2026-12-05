package in.swiggy.android.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.IMLauncherActivity;
import in.swiggy.android.commons.utils.launchericons.LauncherType;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f68088a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f68089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.a f68090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.scheduling.d f68091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j0 f68092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f68093g;

    public s(SharedPreferences sharedPreferences, Context context, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.commoninterfaces.a aVar2) {
        sharedPreferences.getClass();
        context.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f68088a = sharedPreferences;
        this.b = context;
        this.f68089c = aVar;
        this.f68090d = aVar2;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f68091e = kotlinx.coroutines.scheduling.d.f88225a;
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f68092f = j0VarB;
        this.f68093g = j0VarB;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[Catch: Exception -> 0x0135, TryCatch #0 {Exception -> 0x0135, blocks: (B:14:0x002f, B:18:0x003a, B:61:0x0120, B:63:0x0128, B:21:0x0043, B:43:0x00a0, B:47:0x00ac, B:49:0x00f8, B:51:0x00fc, B:53:0x00ff, B:54:0x0103, B:55:0x010a, B:56:0x010b, B:57:0x0112, B:58:0x0113, B:22:0x0047, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:37:0x0080, B:39:0x0088, B:25:0x004e, B:27:0x0060), top: B:70:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007a A[Catch: Exception -> 0x0135, TryCatch #0 {Exception -> 0x0135, blocks: (B:14:0x002f, B:18:0x003a, B:61:0x0120, B:63:0x0128, B:21:0x0043, B:43:0x00a0, B:47:0x00ac, B:49:0x00f8, B:51:0x00fc, B:53:0x00ff, B:54:0x0103, B:55:0x010a, B:56:0x010b, B:57:0x0112, B:58:0x0113, B:22:0x0047, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:37:0x0080, B:39:0x0088, B:25:0x004e, B:27:0x0060), top: B:70:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x007d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0080 A[Catch: Exception -> 0x0135, TryCatch #0 {Exception -> 0x0135, blocks: (B:14:0x002f, B:18:0x003a, B:61:0x0120, B:63:0x0128, B:21:0x0043, B:43:0x00a0, B:47:0x00ac, B:49:0x00f8, B:51:0x00fc, B:53:0x00ff, B:54:0x0103, B:55:0x010a, B:56:0x010b, B:57:0x0112, B:58:0x0113, B:22:0x0047, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:37:0x0080, B:39:0x0088, B:25:0x004e, B:27:0x0060), top: B:70:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x011f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0120 A[Catch: Exception -> 0x0135, PHI: r12
  0x0120: PHI (r12v34 java.lang.Object) = (r12v22 java.lang.Object), (r12v1 java.lang.Object) binds: [B:59:0x011d, B:18:0x003a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0135, blocks: (B:14:0x002f, B:18:0x003a, B:61:0x0120, B:63:0x0128, B:21:0x0043, B:43:0x00a0, B:47:0x00ac, B:49:0x00f8, B:51:0x00fc, B:53:0x00ff, B:54:0x0103, B:55:0x010a, B:56:0x010b, B:57:0x0112, B:58:0x0113, B:22:0x0047, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:37:0x0080, B:39:0x0088, B:25:0x004e, B:27:0x0060), top: B:70:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0128 A[Catch: Exception -> 0x0135, TRY_LEAVE, TryCatch #0 {Exception -> 0x0135, blocks: (B:14:0x002f, B:18:0x003a, B:61:0x0120, B:63:0x0128, B:21:0x0043, B:43:0x00a0, B:47:0x00ac, B:49:0x00f8, B:51:0x00fc, B:53:0x00ff, B:54:0x0103, B:55:0x010a, B:56:0x010b, B:57:0x0112, B:58:0x0113, B:22:0x0047, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:37:0x0080, B:39:0x0088, B:25:0x004e, B:27:0x0060), top: B:70:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0132, code lost:
    
        if (b(r0) == r1) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) throws Throwable {
        LauncherIconsUtility$createShortcut$1 launcherIconsUtility$createShortcut$1;
        Context applicationContext;
        CommonAppApplication commonAppApplication;
        Integer numValueOf;
        Class<IMLauncherActivity> cls;
        Object objF;
        Integer num;
        if (continuationImpl instanceof LauncherIconsUtility$createShortcut$1) {
            launcherIconsUtility$createShortcut$1 = (LauncherIconsUtility$createShortcut$1) continuationImpl;
            int i2 = launcherIconsUtility$createShortcut$1.f67966e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                launcherIconsUtility$createShortcut$1.f67966e = i2 - Integer.MIN_VALUE;
            } else {
                launcherIconsUtility$createShortcut$1 = new LauncherIconsUtility$createShortcut$1(this, continuationImpl);
            }
        } else {
            launcherIconsUtility$createShortcut$1 = new LauncherIconsUtility$createShortcut$1(this, continuationImpl);
        }
        Object objE = launcherIconsUtility$createShortcut$1.f67964c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = launcherIconsUtility$createShortcut$1.f67966e;
        Context context = this.b;
        try {
            if (i3 == 0) {
                kotlin.l.b(objE);
                if (Intrinsics.e(this.f68088a.getString("enable_im_app_shortcut", "default"), "true")) {
                    launcherIconsUtility$createShortcut$1.f67966e = 1;
                    objE = e(launcherIconsUtility$createShortcut$1);
                    if (objE != obj) {
                        if (((Boolean) objE).booleanValue()) {
                            applicationContext = context.getApplicationContext();
                            if (applicationContext instanceof CommonAppApplication) {
                                commonAppApplication = (CommonAppApplication) applicationContext;
                            } else {
                                commonAppApplication = null;
                            }
                            if (commonAppApplication != null) {
                                numValueOf = Integer.valueOf(in.swiggy.android.u.im_launcher_icon);
                            } else {
                                numValueOf = null;
                            }
                            this.f68090d.getClass();
                            cls = IMLauncherActivity.class;
                            launcherIconsUtility$createShortcut$1.f67963a = numValueOf;
                            launcherIconsUtility$createShortcut$1.b = cls;
                            launcherIconsUtility$createShortcut$1.f67966e = 2;
                            objF = f(launcherIconsUtility$createShortcut$1);
                            if (objF == obj) {
                                num = numValueOf;
                                objE = objF;
                                if (((Boolean) objE).booleanValue()) {
                                }
                                launcherIconsUtility$createShortcut$1.f67963a = null;
                                launcherIconsUtility$createShortcut$1.b = null;
                                launcherIconsUtility$createShortcut$1.f67966e = 3;
                                objE = f(launcherIconsUtility$createShortcut$1);
                                if (objE != obj) {
                                    if (((Boolean) objE).booleanValue()) {
                                        launcherIconsUtility$createShortcut$1.f67963a = null;
                                        launcherIconsUtility$createShortcut$1.b = null;
                                        launcherIconsUtility$createShortcut$1.f67966e = 4;
                                    }
                                }
                            }
                        }
                    }
                    return obj;
                }
                return Unit.f87273a;
            }
            if (i3 == 1) {
                kotlin.l.b(objE);
                if (((Boolean) objE).booleanValue()) {
                    applicationContext = context.getApplicationContext();
                    if (applicationContext instanceof CommonAppApplication) {
                        commonAppApplication = (CommonAppApplication) applicationContext;
                    } else {
                        commonAppApplication = null;
                    }
                    if (commonAppApplication != null) {
                        numValueOf = Integer.valueOf(in.swiggy.android.u.im_launcher_icon);
                    } else {
                        numValueOf = null;
                    }
                    this.f68090d.getClass();
                    cls = IMLauncherActivity.class;
                    launcherIconsUtility$createShortcut$1.f67963a = numValueOf;
                    launcherIconsUtility$createShortcut$1.b = cls;
                    launcherIconsUtility$createShortcut$1.f67966e = 2;
                    objF = f(launcherIconsUtility$createShortcut$1);
                    if (objF == obj) {
                        num = numValueOf;
                        objE = objF;
                        if (((Boolean) objE).booleanValue()) {
                        }
                        launcherIconsUtility$createShortcut$1.f67963a = null;
                        launcherIconsUtility$createShortcut$1.b = null;
                        launcherIconsUtility$createShortcut$1.f67966e = 3;
                        objE = f(launcherIconsUtility$createShortcut$1);
                        if (objE != obj) {
                            if (((Boolean) objE).booleanValue()) {
                                launcherIconsUtility$createShortcut$1.f67963a = null;
                                launcherIconsUtility$createShortcut$1.b = null;
                                launcherIconsUtility$createShortcut$1.f67966e = 4;
                            }
                        }
                    }
                    return obj;
                }
            } else if (i3 == 2) {
                cls = launcherIconsUtility$createShortcut$1.b;
                num = launcherIconsUtility$createShortcut$1.f67963a;
                kotlin.l.b(objE);
                if (!((Boolean) objE).booleanValue() || cls == null || num == null) {
                    launcherIconsUtility$createShortcut$1.f67963a = null;
                    launcherIconsUtility$createShortcut$1.b = null;
                    launcherIconsUtility$createShortcut$1.f67966e = 3;
                    objE = f(launcherIconsUtility$createShortcut$1);
                    if (objE != obj) {
                        if (((Boolean) objE).booleanValue()) {
                            launcherIconsUtility$createShortcut$1.f67963a = null;
                            launcherIconsUtility$createShortcut$1.b = null;
                            launcherIconsUtility$createShortcut$1.f67966e = 4;
                        }
                    }
                    return obj;
                }
                Intent intent = new Intent(context, cls);
                intent.setAction("android.intent.action.VIEW");
                intent.putExtra("isFromPinnedShortcut", true);
                androidx.core.content.pm.a aVar = new androidx.core.content.pm.a();
                aVar.f9705a = context;
                aVar.b = "instamart_shortcut";
                aVar.f9707d = context.getString(in.swiggy.android.commonapp.m.launcher_icon_instamart);
                aVar.f9708e = context.getString(in.swiggy.android.commonapp.m.launcher_icon_instamart);
                int iIntValue = num.intValue();
                PorterDuff.Mode mode = IconCompat.f9755k;
                aVar.f9709f = IconCompat.e(context.getResources(), context.getPackageName(), iIntValue);
                aVar.f9706c = new Intent[]{intent};
                if (TextUtils.isEmpty(aVar.f9707d)) {
                    throw new IllegalArgumentException("Shortcut must have a non-empty label");
                }
                Intent[] intentArr = aVar.f9706c;
                if (intentArr == null || intentArr.length == 0) {
                    throw new IllegalArgumentException("Shortcut must have an intent");
                }
                androidx.appcompat.app.d0.I(context, aVar);
            } else if (i3 == 3) {
                kotlin.l.b(objE);
                if (((Boolean) objE).booleanValue()) {
                    launcherIconsUtility$createShortcut$1.f67963a = null;
                    launcherIconsUtility$createShortcut$1.b = null;
                    launcherIconsUtility$createShortcut$1.f67966e = 4;
                }
            } else {
                if (i3 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objE);
            }
            return Unit.f87273a;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("LauncherIconsUtility", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        if (kotlinx.coroutines.n.D(r7, r2, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ContinuationImpl continuationImpl) {
        LauncherIconsUtility$enableShortcutIfDisabled$1 launcherIconsUtility$enableShortcutIfDisabled$1;
        if (continuationImpl instanceof LauncherIconsUtility$enableShortcutIfDisabled$1) {
            launcherIconsUtility$enableShortcutIfDisabled$1 = (LauncherIconsUtility$enableShortcutIfDisabled$1) continuationImpl;
            int i2 = launcherIconsUtility$enableShortcutIfDisabled$1.f67968c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                launcherIconsUtility$enableShortcutIfDisabled$1.f67968c = i2 - Integer.MIN_VALUE;
            } else {
                launcherIconsUtility$enableShortcutIfDisabled$1 = new LauncherIconsUtility$enableShortcutIfDisabled$1(this, continuationImpl);
            }
        } else {
            launcherIconsUtility$enableShortcutIfDisabled$1 = new LauncherIconsUtility$enableShortcutIfDisabled$1(this, continuationImpl);
        }
        Object objE = launcherIconsUtility$enableShortcutIfDisabled$1.f67967a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = launcherIconsUtility$enableShortcutIfDisabled$1.f67968c;
        try {
            if (i3 == 0) {
                kotlin.l.b(objE);
                launcherIconsUtility$enableShortcutIfDisabled$1.f67968c = 1;
                objE = e(launcherIconsUtility$enableShortcutIfDisabled$1);
                if (objE == obj) {
                }
                return obj;
            }
            if (i3 == 1) {
                kotlin.l.b(objE);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objE);
            }
            return Unit.f87273a;
            if (((Boolean) objE).booleanValue()) {
                kotlinx.coroutines.scheduling.d dVar = this.f68091e;
                LauncherIconsUtility$enableShortcutIfDisabled$2 launcherIconsUtility$enableShortcutIfDisabled$2 = new LauncherIconsUtility$enableShortcutIfDisabled$2(this, null);
                launcherIconsUtility$enableShortcutIfDisabled$1.f67968c = 2;
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("LauncherIconsUtility", e2);
        }
        return Unit.f87273a;
    }

    public final boolean c() {
        Context context = this.b;
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, "in.swiggy.android.activities.IMLauncherActivity")) == 1;
    }

    public final boolean d() {
        if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) this.f68089c).a())) {
            return false;
        }
        return Intrinsics.e(this.f68088a.getString("enable_im_app_launcher_half_card_native", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true");
    }

    public final Object e(ContinuationImpl continuationImpl) {
        ArrayList arrayList;
        try {
            Object objB = kotlin.jvm.internal.m.t().b(this.f68088a.getString("im_black_listed_manufacturers_pinned_shortcut", "[\"xiaomi\", \"vivo\", \"huawei\"]"), new LauncherIconsUtility$getImBlackListedManufacturersForPinnedShortCut$type$1().getType());
            objB.getClass();
            arrayList = (ArrayList) objB;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("LauncherIconsUtility", e2);
            arrayList = new ArrayList();
        }
        String str = Build.MANUFACTURER;
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (!arrayList.isEmpty() && arrayList.contains(lowerCase)) {
            return Boolean.FALSE;
        }
        return kotlinx.coroutines.n.D(this.f68091e, new LauncherIconsUtility$isPinShortcutSupportedWithoutManufacturerCheck$2(this, null), continuationImpl);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        if (r7 == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ContinuationImpl continuationImpl) throws Throwable {
        LauncherIconsUtility$isPinnedShortcutExists$1 launcherIconsUtility$isPinnedShortcutExists$1;
        if (continuationImpl instanceof LauncherIconsUtility$isPinnedShortcutExists$1) {
            launcherIconsUtility$isPinnedShortcutExists$1 = (LauncherIconsUtility$isPinnedShortcutExists$1) continuationImpl;
            int i2 = launcherIconsUtility$isPinnedShortcutExists$1.f67972c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                launcherIconsUtility$isPinnedShortcutExists$1.f67972c = i2 - Integer.MIN_VALUE;
            } else {
                launcherIconsUtility$isPinnedShortcutExists$1 = new LauncherIconsUtility$isPinnedShortcutExists$1(this, continuationImpl);
            }
        } else {
            launcherIconsUtility$isPinnedShortcutExists$1 = new LauncherIconsUtility$isPinnedShortcutExists$1(this, continuationImpl);
        }
        Object objE = launcherIconsUtility$isPinnedShortcutExists$1.f67971a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = launcherIconsUtility$isPinnedShortcutExists$1.f67972c;
        try {
            if (i3 == 0) {
                kotlin.l.b(objE);
                launcherIconsUtility$isPinnedShortcutExists$1.f67972c = 1;
                objE = e(launcherIconsUtility$isPinnedShortcutExists$1);
                if (objE == obj) {
                }
                return obj;
            }
            if (i3 == 1) {
                kotlin.l.b(objE);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objE);
            }
            Boolean bool = (Boolean) objE;
            bool.getClass();
            return bool;
            if (!((Boolean) objE).booleanValue()) {
                return Boolean.FALSE;
            }
            kotlinx.coroutines.scheduling.d dVar = this.f68091e;
            LauncherIconsUtility$isPinnedShortcutExists$2 launcherIconsUtility$isPinnedShortcutExists$2 = new LauncherIconsUtility$isPinnedShortcutExists$2(this, null);
            launcherIconsUtility$isPinnedShortcutExists$1.f67972c = 2;
            objE = kotlinx.coroutines.n.D(dVar, launcherIconsUtility$isPinnedShortcutExists$2, launcherIconsUtility$isPinnedShortcutExists$1);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("LauncherIconsUtility", e2);
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        if (kotlinx.coroutines.n.D(r4, r8, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ContinuationImpl continuationImpl) throws Throwable {
        LauncherIconsUtility$removeShortcut$1 launcherIconsUtility$removeShortcut$1;
        if (continuationImpl instanceof LauncherIconsUtility$removeShortcut$1) {
            launcherIconsUtility$removeShortcut$1 = (LauncherIconsUtility$removeShortcut$1) continuationImpl;
            int i2 = launcherIconsUtility$removeShortcut$1.f67975c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                launcherIconsUtility$removeShortcut$1.f67975c = i2 - Integer.MIN_VALUE;
            } else {
                launcherIconsUtility$removeShortcut$1 = new LauncherIconsUtility$removeShortcut$1(this, continuationImpl);
            }
        } else {
            launcherIconsUtility$removeShortcut$1 = new LauncherIconsUtility$removeShortcut$1(this, continuationImpl);
        }
        Object objD = launcherIconsUtility$removeShortcut$1.f67974a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = launcherIconsUtility$removeShortcut$1.f67975c;
        kotlinx.coroutines.scheduling.d dVar = this.f68091e;
        try {
            if (i3 == 0) {
                kotlin.l.b(objD);
                launcherIconsUtility$removeShortcut$1.f67975c = 1;
                objD = kotlinx.coroutines.n.D(dVar, new LauncherIconsUtility$isPinShortcutSupportedWithoutManufacturerCheck$2(this, null), launcherIconsUtility$removeShortcut$1);
                if (objD == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                kotlin.l.b(objD);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objD);
            }
            return Unit.f87273a;
            if (((Boolean) objD).booleanValue()) {
                LauncherIconsUtility$removeShortcut$2 launcherIconsUtility$removeShortcut$2 = new LauncherIconsUtility$removeShortcut$2(this, null);
                launcherIconsUtility$removeShortcut$1.f67975c = 2;
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("LauncherIconsUtility", e2);
        }
        return Unit.f87273a;
    }

    public final void h(boolean z, kotlinx.coroutines.d0 d0Var) {
        d0Var.getClass();
        com.facebook.appevents.internal.e.P(this.f68088a, "user_in_im_half_card_clm_segment", Boolean.valueOf(z));
        if (Boolean.valueOf(z).equals(Boolean.TRUE) && k()) {
            kotlinx.coroutines.n.w(d0Var, null, null, new LauncherIconsUtility$setImLauncherClmSegment$1(this, null), 3);
        } else {
            kotlinx.coroutines.n.w(d0Var, null, null, new LauncherIconsUtility$setImLauncherClmSegment$2(this, null), 3);
        }
    }

    public final Object i(String str, boolean z, boolean z2, ContinuationImpl continuationImpl) {
        Object objA;
        Context context = this.b;
        String packageName = context.getPackageName();
        packageName.getClass();
        if (packageName.length() <= 0 || !Intrinsics.e(str, LauncherType.IM.getIcon())) {
            return Unit.f87273a;
        }
        if (z) {
            if (c()) {
                objA = Unit.f87273a;
            } else {
                context.getPackageManager().setComponentEnabledSetting(new ComponentName(packageName, "in.swiggy.android.activities.IMLauncherActivity"), 1, 1);
                if (z2 || (objA = a(continuationImpl)) != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objA = Unit.f87273a;
                }
            }
        } else if (c()) {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(packageName, "in.swiggy.android.activities.IMLauncherActivity"), 2, 1);
            objA = Unit.f87273a;
        } else {
            objA = Unit.f87273a;
        }
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }

    public final boolean k() {
        SharedPreferences sharedPreferences = this.f68088a;
        String string = sharedPreferences.getString("im_app_launcher_half_card_max_frequency_v2", APIConstants.AUTH_OUTSIDE_PAYU);
        return (string != null ? com.facebook.appevents.j.S(Integer.parseInt(APIConstants.AUTH_OUTSIDE_PAYU), string) : Integer.parseInt(APIConstants.AUTH_OUTSIDE_PAYU)) > sharedPreferences.getInt("im_app_launcher_half_card_local_frequency_v2", 0) && d() && !c();
    }
}
