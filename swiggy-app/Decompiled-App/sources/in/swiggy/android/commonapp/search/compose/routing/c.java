package in.swiggy.android.commonapp.search.compose.routing;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.view.f0;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.facebook.appevents.j;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp.navigator.k;
import in.swiggy.android.commonapp.navigator.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.SearchResultDeeplinkData;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.nh;
import in.swiggy.android.perfmetrics.g;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.s;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CommonAppApplication f31734a;
    public final in.swiggy.android.commons.utils.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f31735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f31736d;

    public c(CommonAppApplication commonAppApplication, in.swiggy.android.commons.utils.a aVar, d dVar, IFeatureFlags iFeatureFlags) {
        commonAppApplication.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f31734a = commonAppApplication;
        this.b = aVar;
        this.f31735c = dVar;
        this.f31736d = iFeatureFlags;
    }

    public static String a(String str) {
        Object failure;
        String string;
        try {
            kotlin.k kVar = Result.b;
            Uri uri = Uri.parse(str);
            if (uri == null || (failure = uri.getQueryParameter("extra_mro_cart_scope")) == null) {
                failure = Uri.parse(str).getQueryParameter(AuthorizationResponseParser.SCOPE);
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        String str2 = (String) failure;
        if (str2 == null || (string = StringsKt.u0(str2).toString()) == null || StringsKt.T(string)) {
            return null;
        }
        return string;
    }

    public static void d(SearchRoute searchRoute) {
        ArrayList arrayList = h.f62128j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else if (Intrinsics.e(((g) ((Pair) arrayList.get(size)).f87263a).b, "explore")) {
                arrayList.remove(size);
            }
        }
        if (StringsKt.T(searchRoute.getF34585a())) {
            return;
        }
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        com.swiggy.gandalf.widgets.v2.h.A("-", "explore_compose");
    }

    public static String e(l lVar, String str) {
        Object next;
        String string;
        String string2 = lVar.b().getString("extra_mro_cart_scope");
        String string3 = lVar.b().getString("extra_inherited_mro_cart_scope");
        Object obj = null;
        String strA = str != null ? a(str) : null;
        Uri uriA = lVar.a();
        Iterator it = s.l(s.g(x.r(new String[]{string2, string3, strA, (uriA == null || (string = uriA.toString()) == null) ? null : a(string)})), new SearchLaunchIntentProviderImpl$resolveCartScope$1(MroCartScope.INSTANCE)).iterator();
        do {
            f0 f0Var = (f0) it;
            if (f0Var.hasNext()) {
                next = f0Var.next();
            }
            return (String) obj;
        } while (MroCartScope.INSTANCE.fromScopeValue((String) next) == null);
        obj = next;
        return (String) obj;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005e A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x006c A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072 A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0086 A[Catch: Exception -> 0x0156, TRY_LEAVE, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009f A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7 A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cf A[Catch: Exception -> 0x0156, TRY_LEAVE, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da A[Catch: Exception -> 0x0156, TRY_ENTER, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00e2 A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f2 A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00fa A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0102 A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0107 A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x010c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0113 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x0118 A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x011d A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0123  */
    /* JADX WARN: Code duplicated, block: B:79:0x0124  */
    /* JADX WARN: Code duplicated, block: B:81:0x0127  */
    /* JADX WARN: Code duplicated, block: B:84:0x0134  */
    /* JADX WARN: Code duplicated, block: B:85:0x0136  */
    /* JADX WARN: Code duplicated, block: B:87:0x0139 A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0009, B:6:0x001e, B:9:0x002d, B:13:0x0037, B:15:0x0045, B:17:0x0052, B:19:0x005e, B:21:0x006c, B:24:0x0072, B:26:0x0078, B:28:0x007e, B:31:0x0086, B:34:0x0097, B:37:0x009f, B:39:0x00ad, B:42:0x00b7, B:44:0x00bd, B:47:0x00c7, B:49:0x00cf, B:56:0x00da, B:59:0x00e2, B:61:0x00f2, B:64:0x00fa, B:67:0x0102, B:70:0x010d, B:75:0x0118, B:82:0x0128, B:87:0x0139, B:90:0x0143, B:76:0x011d, B:68:0x0107), top: B:94:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0141  */
    public final SearchRoute b(l lVar, boolean z) {
        Bundle bundleB;
        Object obj;
        String string;
        Boolean bool;
        boolean zE;
        d dVar;
        boolean zE2;
        Object obj2;
        String strB;
        boolean z2;
        a aVarI;
        String string2;
        String str;
        SearchResultDeeplinkData searchResultDeeplinkDataA;
        Uri uriA;
        try {
            if (!Intrinsics.e(lVar.b().getString("type"), in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE)) {
                String string3 = lVar.b().getString("screenSource");
                if (string3 == null) {
                    string3 = "food";
                }
                String str2 = string3;
                if (org.slf4j.helpers.g.o(str2)) {
                    if (z) {
                        bundleB = lVar.b();
                        obj = bundleB.get("deeplink_uri");
                        if (obj instanceof String) {
                            string = (String) obj;
                        } else {
                            string = null;
                        }
                        if (string == null) {
                            uriA = lVar.a();
                            if (uriA != null) {
                                string = uriA.toString();
                            } else {
                                string = null;
                            }
                        }
                        if (!d.c(bundleB, string)) {
                            Object obj3 = bundleB.get("show_submit_feedback");
                            bool = Boolean.TRUE;
                            zE = Intrinsics.e(obj3, bool);
                            dVar = this.f31735c;
                            if (zE) {
                                zE2 = Intrinsics.e(bundleB.get("show_submit_feedback_toast"), bool);
                                if (bundleB.containsKey("show_submit_feedback_toast")) {
                                    obj2 = bundleB.get("query");
                                    if (obj2 instanceof String) {
                                        strB = (String) obj2;
                                    } else {
                                        strB = null;
                                    }
                                    if (strB == null) {
                                        strB = "";
                                    }
                                    if (zE2) {
                                        z2 = lVar.b().getBoolean(Labels.System.KEYBOARD, false);
                                        if (StringsKt.T(strB)) {
                                            if (StringsKt.T(strB)) {
                                                aVarI = null;
                                            } else if (string != null) {
                                                aVarI = dVar.h(bundleB, string);
                                            } else {
                                                aVarI = dVar.i(bundleB);
                                            }
                                            if (!StringsKt.T(strB)) {
                                            }
                                            if (aVarI != null) {
                                                strB = aVarI.b();
                                            } else {
                                                if (StringsKt.T(strB)) {
                                                    strB = null;
                                                }
                                                if (strB == null) {
                                                    strB = "";
                                                }
                                            }
                                            string2 = lVar.b().getString("launchReferrer");
                                            if (string2 == null) {
                                                str = "";
                                            } else {
                                                str = string2;
                                            }
                                            if (aVarI != null) {
                                                searchResultDeeplinkDataA = aVarI.a();
                                            } else {
                                                searchResultDeeplinkDataA = null;
                                            }
                                            return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                                        }
                                        if (StringsKt.T(strB)) {
                                            aVarI = null;
                                        } else if (string != null) {
                                            aVarI = dVar.h(bundleB, string);
                                        } else {
                                            aVarI = dVar.i(bundleB);
                                        }
                                        if (!StringsKt.T(strB)) {
                                        }
                                        if (aVarI != null) {
                                            strB = aVarI.b();
                                        } else {
                                            if (StringsKt.T(strB)) {
                                                strB = null;
                                            }
                                            if (strB == null) {
                                                strB = "";
                                            }
                                        }
                                        string2 = lVar.b().getString("launchReferrer");
                                        if (string2 == null) {
                                            str = "";
                                        } else {
                                            str = string2;
                                        }
                                        if (aVarI != null) {
                                            searchResultDeeplinkDataA = aVarI.a();
                                        } else {
                                            searchResultDeeplinkDataA = null;
                                        }
                                        return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                                    }
                                    z2 = lVar.b().getBoolean(Labels.System.KEYBOARD, false);
                                    if (StringsKt.T(strB)) {
                                        if (StringsKt.T(strB)) {
                                            aVarI = null;
                                        } else if (string != null) {
                                            aVarI = dVar.h(bundleB, string);
                                        } else {
                                            aVarI = dVar.i(bundleB);
                                        }
                                        if (!StringsKt.T(strB)) {
                                        }
                                        if (aVarI != null) {
                                            strB = aVarI.b();
                                        } else {
                                            if (StringsKt.T(strB)) {
                                                strB = null;
                                            }
                                            if (strB == null) {
                                                strB = "";
                                            }
                                        }
                                        string2 = lVar.b().getString("launchReferrer");
                                        if (string2 == null) {
                                            str = "";
                                        } else {
                                            str = string2;
                                        }
                                        if (aVarI != null) {
                                            searchResultDeeplinkDataA = aVarI.a();
                                        } else {
                                            searchResultDeeplinkDataA = null;
                                        }
                                        return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                                    }
                                    if (StringsKt.T(strB)) {
                                        aVarI = null;
                                    } else if (string != null) {
                                        aVarI = dVar.h(bundleB, string);
                                    } else {
                                        aVarI = dVar.i(bundleB);
                                    }
                                    if (!StringsKt.T(strB)) {
                                    }
                                    if (aVarI != null) {
                                        strB = aVarI.b();
                                    } else {
                                        if (StringsKt.T(strB)) {
                                            strB = null;
                                        }
                                        if (strB == null) {
                                            strB = "";
                                        }
                                    }
                                    string2 = lVar.b().getString("launchReferrer");
                                    if (string2 == null) {
                                        str = "";
                                    } else {
                                        str = string2;
                                    }
                                    if (aVarI != null) {
                                        searchResultDeeplinkDataA = aVarI.a();
                                    } else {
                                        searchResultDeeplinkDataA = null;
                                    }
                                    return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                                }
                                obj2 = bundleB.get("query");
                                if (obj2 instanceof String) {
                                    strB = (String) obj2;
                                } else {
                                    strB = null;
                                }
                                if (strB == null) {
                                    strB = "";
                                }
                                if (zE2) {
                                    z2 = lVar.b().getBoolean(Labels.System.KEYBOARD, false);
                                    if (StringsKt.T(strB)) {
                                        if (StringsKt.T(strB)) {
                                            aVarI = null;
                                        } else if (string != null) {
                                            aVarI = dVar.h(bundleB, string);
                                        } else {
                                            aVarI = dVar.i(bundleB);
                                        }
                                        if (!StringsKt.T(strB)) {
                                        }
                                        if (aVarI != null) {
                                            strB = aVarI.b();
                                        } else {
                                            if (StringsKt.T(strB)) {
                                                strB = null;
                                            }
                                            if (strB == null) {
                                                strB = "";
                                            }
                                        }
                                        string2 = lVar.b().getString("launchReferrer");
                                        if (string2 == null) {
                                            str = "";
                                        } else {
                                            str = string2;
                                        }
                                        if (aVarI != null) {
                                            searchResultDeeplinkDataA = aVarI.a();
                                        } else {
                                            searchResultDeeplinkDataA = null;
                                        }
                                        return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                                    }
                                    if (StringsKt.T(strB)) {
                                        aVarI = null;
                                    } else if (string != null) {
                                        aVarI = dVar.h(bundleB, string);
                                    } else {
                                        aVarI = dVar.i(bundleB);
                                    }
                                    if (!StringsKt.T(strB)) {
                                    }
                                    if (aVarI != null) {
                                        strB = aVarI.b();
                                    } else {
                                        if (StringsKt.T(strB)) {
                                            strB = null;
                                        }
                                        if (strB == null) {
                                            strB = "";
                                        }
                                    }
                                    string2 = lVar.b().getString("launchReferrer");
                                    if (string2 == null) {
                                        str = "";
                                    } else {
                                        str = string2;
                                    }
                                    if (aVarI != null) {
                                        searchResultDeeplinkDataA = aVarI.a();
                                    } else {
                                        searchResultDeeplinkDataA = null;
                                    }
                                    return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                                }
                                z2 = lVar.b().getBoolean(Labels.System.KEYBOARD, false);
                                if (StringsKt.T(strB)) {
                                    if (StringsKt.T(strB)) {
                                        aVarI = null;
                                    } else if (string != null) {
                                        aVarI = dVar.h(bundleB, string);
                                    } else {
                                        aVarI = dVar.i(bundleB);
                                    }
                                    if (!StringsKt.T(strB)) {
                                    }
                                    if (aVarI != null) {
                                        strB = aVarI.b();
                                    } else {
                                        if (StringsKt.T(strB)) {
                                            strB = null;
                                        }
                                        if (strB == null) {
                                            strB = "";
                                        }
                                    }
                                    string2 = lVar.b().getString("launchReferrer");
                                    if (string2 == null) {
                                        str = "";
                                    } else {
                                        str = string2;
                                    }
                                    if (aVarI != null) {
                                        searchResultDeeplinkDataA = aVarI.a();
                                    } else {
                                        searchResultDeeplinkDataA = null;
                                    }
                                    return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                                }
                                if (StringsKt.T(strB)) {
                                    aVarI = null;
                                } else if (string != null) {
                                    aVarI = dVar.h(bundleB, string);
                                } else {
                                    aVarI = dVar.i(bundleB);
                                }
                                if (!StringsKt.T(strB)) {
                                }
                                if (aVarI != null) {
                                    strB = aVarI.b();
                                } else {
                                    if (StringsKt.T(strB)) {
                                        strB = null;
                                    }
                                    if (strB == null) {
                                        strB = "";
                                    }
                                }
                                string2 = lVar.b().getString("launchReferrer");
                                if (string2 == null) {
                                    str = "";
                                } else {
                                    str = string2;
                                }
                                if (aVarI != null) {
                                    searchResultDeeplinkDataA = aVarI.a();
                                } else {
                                    searchResultDeeplinkDataA = null;
                                }
                                return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                            }
                            zE2 = Intrinsics.e(bundleB.get("show_submit_feedback_toast"), bool);
                            if (bundleB.containsKey("show_submit_feedback_toast")) {
                                obj2 = bundleB.get("query");
                                if (obj2 instanceof String) {
                                    strB = (String) obj2;
                                } else {
                                    strB = null;
                                }
                                if (strB == null) {
                                    strB = "";
                                }
                                if (zE2) {
                                    z2 = lVar.b().getBoolean(Labels.System.KEYBOARD, false);
                                    if (StringsKt.T(strB)) {
                                        if (StringsKt.T(strB)) {
                                            aVarI = null;
                                        } else if (string != null) {
                                            aVarI = dVar.h(bundleB, string);
                                        } else {
                                            aVarI = dVar.i(bundleB);
                                        }
                                        if (!StringsKt.T(strB)) {
                                        }
                                        if (aVarI != null) {
                                            strB = aVarI.b();
                                        } else {
                                            if (StringsKt.T(strB)) {
                                                strB = null;
                                            }
                                            if (strB == null) {
                                                strB = "";
                                            }
                                        }
                                        string2 = lVar.b().getString("launchReferrer");
                                        if (string2 == null) {
                                            str = "";
                                        } else {
                                            str = string2;
                                        }
                                        if (aVarI != null) {
                                            searchResultDeeplinkDataA = aVarI.a();
                                        } else {
                                            searchResultDeeplinkDataA = null;
                                        }
                                        return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                                    }
                                    if (StringsKt.T(strB)) {
                                        aVarI = null;
                                    } else if (string != null) {
                                        aVarI = dVar.h(bundleB, string);
                                    } else {
                                        aVarI = dVar.i(bundleB);
                                    }
                                    if (!StringsKt.T(strB)) {
                                    }
                                    if (aVarI != null) {
                                        strB = aVarI.b();
                                    } else {
                                        if (StringsKt.T(strB)) {
                                            strB = null;
                                        }
                                        if (strB == null) {
                                            strB = "";
                                        }
                                    }
                                    string2 = lVar.b().getString("launchReferrer");
                                    if (string2 == null) {
                                        str = "";
                                    } else {
                                        str = string2;
                                    }
                                    if (aVarI != null) {
                                        searchResultDeeplinkDataA = aVarI.a();
                                    } else {
                                        searchResultDeeplinkDataA = null;
                                    }
                                    return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                                }
                                z2 = lVar.b().getBoolean(Labels.System.KEYBOARD, false);
                                if (StringsKt.T(strB)) {
                                    if (StringsKt.T(strB)) {
                                        aVarI = null;
                                    } else if (string != null) {
                                        aVarI = dVar.h(bundleB, string);
                                    } else {
                                        aVarI = dVar.i(bundleB);
                                    }
                                    if (!StringsKt.T(strB)) {
                                    }
                                    if (aVarI != null) {
                                        strB = aVarI.b();
                                    } else {
                                        if (StringsKt.T(strB)) {
                                            strB = null;
                                        }
                                        if (strB == null) {
                                            strB = "";
                                        }
                                    }
                                    string2 = lVar.b().getString("launchReferrer");
                                    if (string2 == null) {
                                        str = "";
                                    } else {
                                        str = string2;
                                    }
                                    if (aVarI != null) {
                                        searchResultDeeplinkDataA = aVarI.a();
                                    } else {
                                        searchResultDeeplinkDataA = null;
                                    }
                                    return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                                }
                                if (StringsKt.T(strB)) {
                                    aVarI = null;
                                } else if (string != null) {
                                    aVarI = dVar.h(bundleB, string);
                                } else {
                                    aVarI = dVar.i(bundleB);
                                }
                                if (!StringsKt.T(strB)) {
                                }
                                if (aVarI != null) {
                                    strB = aVarI.b();
                                } else {
                                    if (StringsKt.T(strB)) {
                                        strB = null;
                                    }
                                    if (strB == null) {
                                        strB = "";
                                    }
                                }
                                string2 = lVar.b().getString("launchReferrer");
                                if (string2 == null) {
                                    str = "";
                                } else {
                                    str = string2;
                                }
                                if (aVarI != null) {
                                    searchResultDeeplinkDataA = aVarI.a();
                                } else {
                                    searchResultDeeplinkDataA = null;
                                }
                                return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                            }
                            obj2 = bundleB.get("query");
                            if (obj2 instanceof String) {
                                strB = (String) obj2;
                            } else {
                                strB = null;
                            }
                            if (strB == null) {
                                strB = "";
                            }
                            if (zE2) {
                                z2 = lVar.b().getBoolean(Labels.System.KEYBOARD, false);
                                if (StringsKt.T(strB)) {
                                    if (StringsKt.T(strB)) {
                                        aVarI = null;
                                    } else if (string != null) {
                                        aVarI = dVar.h(bundleB, string);
                                    } else {
                                        aVarI = dVar.i(bundleB);
                                    }
                                    if (!StringsKt.T(strB)) {
                                    }
                                    if (aVarI != null) {
                                        strB = aVarI.b();
                                    } else {
                                        if (StringsKt.T(strB)) {
                                            strB = null;
                                        }
                                        if (strB == null) {
                                            strB = "";
                                        }
                                    }
                                    string2 = lVar.b().getString("launchReferrer");
                                    if (string2 == null) {
                                        str = "";
                                    } else {
                                        str = string2;
                                    }
                                    if (aVarI != null) {
                                        searchResultDeeplinkDataA = aVarI.a();
                                    } else {
                                        searchResultDeeplinkDataA = null;
                                    }
                                    return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                                }
                                if (StringsKt.T(strB)) {
                                    aVarI = null;
                                } else if (string != null) {
                                    aVarI = dVar.h(bundleB, string);
                                } else {
                                    aVarI = dVar.i(bundleB);
                                }
                                if (!StringsKt.T(strB)) {
                                }
                                if (aVarI != null) {
                                    strB = aVarI.b();
                                } else {
                                    if (StringsKt.T(strB)) {
                                        strB = null;
                                    }
                                    if (strB == null) {
                                        strB = "";
                                    }
                                }
                                string2 = lVar.b().getString("launchReferrer");
                                if (string2 == null) {
                                    str = "";
                                } else {
                                    str = string2;
                                }
                                if (aVarI != null) {
                                    searchResultDeeplinkDataA = aVarI.a();
                                } else {
                                    searchResultDeeplinkDataA = null;
                                }
                                return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                            }
                            z2 = lVar.b().getBoolean(Labels.System.KEYBOARD, false);
                            if (StringsKt.T(strB)) {
                                if (StringsKt.T(strB)) {
                                    aVarI = null;
                                } else if (string != null) {
                                    aVarI = dVar.h(bundleB, string);
                                } else {
                                    aVarI = dVar.i(bundleB);
                                }
                                if (!StringsKt.T(strB)) {
                                }
                                if (aVarI != null) {
                                    strB = aVarI.b();
                                } else {
                                    if (StringsKt.T(strB)) {
                                        strB = null;
                                    }
                                    if (strB == null) {
                                        strB = "";
                                    }
                                }
                                string2 = lVar.b().getString("launchReferrer");
                                if (string2 == null) {
                                    str = "";
                                } else {
                                    str = string2;
                                }
                                if (aVarI != null) {
                                    searchResultDeeplinkDataA = aVarI.a();
                                } else {
                                    searchResultDeeplinkDataA = null;
                                }
                                return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                            }
                            if (StringsKt.T(strB)) {
                                aVarI = null;
                            } else if (string != null) {
                                aVarI = dVar.h(bundleB, string);
                            } else {
                                aVarI = dVar.i(bundleB);
                            }
                            if (!StringsKt.T(strB)) {
                            }
                            if (aVarI != null) {
                                strB = aVarI.b();
                            } else {
                                if (StringsKt.T(strB)) {
                                    strB = null;
                                }
                                if (strB == null) {
                                    strB = "";
                                }
                            }
                            string2 = lVar.b().getString("launchReferrer");
                            if (string2 == null) {
                                str = "";
                            } else {
                                str = string2;
                            }
                            if (aVarI != null) {
                                searchResultDeeplinkDataA = aVarI.a();
                            } else {
                                searchResultDeeplinkDataA = null;
                            }
                            return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                        }
                    } else {
                        IFeatureFlags iFeatureFlags = this.f31736d;
                        if (((in.swiggy.android.dependencyconfig.d) this.b).a() == AppType.Swiggy && j.O(iFeatureFlags.getValue("enable_compose_search_food"), true) && j.O(iFeatureFlags.getValue("food_compose_migration_m1"), false)) {
                            bundleB = lVar.b();
                            obj = bundleB.get("deeplink_uri");
                            if (obj instanceof String) {
                                string = (String) obj;
                            } else {
                                string = null;
                            }
                            if (string == null) {
                                uriA = lVar.a();
                                if (uriA != null) {
                                    string = uriA.toString();
                                } else {
                                    string = null;
                                }
                            }
                            if (!d.c(bundleB, string)) {
                                Object obj4 = bundleB.get("show_submit_feedback");
                                bool = Boolean.TRUE;
                                zE = Intrinsics.e(obj4, bool);
                                dVar = this.f31735c;
                                if (zE || dVar.f(bundleB, string)) {
                                    zE2 = Intrinsics.e(bundleB.get("show_submit_feedback_toast"), bool);
                                    if ((bundleB.containsKey("show_submit_feedback_toast") || (bundleB.get("show_submit_feedback_toast") instanceof Boolean)) && (!bundleB.containsKey("query") || (bundleB.get("query") instanceof String))) {
                                        obj2 = bundleB.get("query");
                                        if (obj2 instanceof String) {
                                            strB = (String) obj2;
                                        } else {
                                            strB = null;
                                        }
                                        if (strB == null) {
                                            strB = "";
                                        }
                                        if (zE2 || dVar.d(bundleB, string)) {
                                            z2 = lVar.b().getBoolean(Labels.System.KEYBOARD, false);
                                            if (StringsKt.T(strB) || !d.a(string)) {
                                                if (StringsKt.T(strB)) {
                                                    aVarI = null;
                                                } else if (string != null) {
                                                    aVarI = dVar.h(bundleB, string);
                                                } else {
                                                    aVarI = dVar.i(bundleB);
                                                }
                                                if (!StringsKt.T(strB) || aVarI != null) {
                                                    if (aVarI != null) {
                                                        strB = aVarI.b();
                                                    } else {
                                                        if (StringsKt.T(strB)) {
                                                            strB = null;
                                                        }
                                                        if (strB == null) {
                                                            strB = "";
                                                        }
                                                    }
                                                    string2 = lVar.b().getString("launchReferrer");
                                                    if (string2 == null) {
                                                        str = "";
                                                    } else {
                                                        str = string2;
                                                    }
                                                    if (aVarI != null) {
                                                        searchResultDeeplinkDataA = aVarI.a();
                                                    } else {
                                                        searchResultDeeplinkDataA = null;
                                                    }
                                                    return new SearchRoute(strB, str2, str, z2, searchResultDeeplinkDataA, zE2, zE, e(lVar, string), bundleB.getString("autoSuggestLimit"), z);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final boolean c() {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            Activity activityM = this.f31734a.m();
            ComposeHostActivity composeHostActivity = activityM instanceof ComposeHostActivity ? (ComposeHostActivity) activityM : null;
            ComposeHostRoute composeHostRouteB = composeHostActivity != null ? composeHostActivity.J0().b() : null;
            SearchRoute searchRoute = composeHostRouteB instanceof SearchRoute ? (SearchRoute) composeHostRouteB : null;
            boolean z = false;
            if (searchRoute != null && nh.b(searchRoute)) {
                z = true;
            }
            failure = Boolean.valueOf(z);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }
}
