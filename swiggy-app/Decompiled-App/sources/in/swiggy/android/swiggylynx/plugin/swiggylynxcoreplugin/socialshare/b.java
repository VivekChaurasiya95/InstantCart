package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.commons.utils.c0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.OpenShareSheetPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.CustomIntentBottomSheetFragment;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.whatsapp.WhatsappSharePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d {

    @NotNull
    public static final a Companion = a.f65833a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.d] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v5, types: [in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        Activity activity;
        Boolean boolValueOf;
        Exception exc;
        ?? r12;
        ?? r1;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str = cVar.b;
        f fVar = cVar.f26938c;
        Companion.getClass();
        if (!Intrinsics.e(dVar, a.b)) {
            if (Intrinsics.e(dVar, a.f65834c)) {
                fVar.getClass();
                WhatsappSharePayload whatsappSharePayload = (WhatsappSharePayload) fVar;
                AppCompatActivity appCompatActivity = ((d) this).b;
                str.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.setPackage("com.whatsapp");
                intent.putExtra("android.intent.extra.TEXT", whatsappSharePayload.f65866a);
                try {
                    appCompatActivity.startActivity(intent);
                } catch (Exception e2) {
                    in.swiggy.android.orderdetails.utils.b.a0(appCompatActivity, whatsappSharePayload.b, 0);
                    w.h("SwiggyLynxCorePlugin", e2.getMessage());
                }
                com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
                return;
            }
            if (Intrinsics.e(dVar, a.f65835d)) {
                fVar.getClass();
                OpenShareSheetPayload openShareSheetPayload = (OpenShareSheetPayload) fVar;
                d dVar2 = (d) this;
                str.getClass();
                try {
                    AppCompatActivity appCompatActivity2 = dVar2.b;
                    Intent action = new Intent().setAction("android.intent.action.SEND");
                    action.putExtra("androidx.core.app.EXTRA_CALLING_PACKAGE", appCompatActivity2.getPackageName());
                    action.putExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE", appCompatActivity2.getPackageName());
                    action.addFlags(524288);
                    Context baseContext = appCompatActivity2;
                    while (true) {
                        if (!(baseContext instanceof ContextWrapper)) {
                            activity = null;
                            break;
                        } else {
                            if (baseContext instanceof Activity) {
                                activity = (Activity) baseContext;
                                break;
                            }
                            baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        }
                    }
                    if (activity != null) {
                        ComponentName componentName = activity.getComponentName();
                        action.putExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY", componentName);
                        action.putExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY", componentName);
                    }
                    action.setType("text/plain");
                    action.putExtra("android.intent.extra.TEXT", (CharSequence) openShareSheetPayload.f65700a);
                    action.setAction("android.intent.action.SEND");
                    action.removeExtra("android.intent.extra.STREAM");
                    action.setClipData(null);
                    action.setFlags(action.getFlags() & (-2));
                    appCompatActivity2.startActivity(Intent.createChooser(action, null));
                    com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.b(str, 0, null, aVar2, aVar2.serializer());
                    return;
                } catch (Exception e3) {
                    w.h("SharePlugin", e3.getMessage());
                    String message = e3.getMessage();
                    com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.a(str, 1, message, aVar3, aVar3.serializer());
                    return;
                }
            }
            return;
        }
        fVar.getClass();
        ShareRequestPayload shareRequestPayload = (ShareRequestPayload) fVar;
        String str2 = shareRequestPayload.f65832e;
        ?? r10 = (d) this;
        str.getClass();
        w.e("TOFU", "ShareRequestPayload " + shareRequestPayload);
        if (str2 != null) {
            boolValueOf = Boolean.valueOf(str2.length() > 0);
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.e(boolValueOf, Boolean.TRUE)) {
            r10.E(shareRequestPayload, str, swiggyLynxWebView);
            return;
        }
        AppCompatActivity appCompatActivity3 = r10.b;
        String str3 = shareRequestPayload.f65829a;
        String str4 = shareRequestPayload.b;
        try {
            if (str2 == null) {
                r10.E(shareRequestPayload, str, swiggyLynxWebView);
                return;
            }
            File filesDir = appCompatActivity3.getFilesDir();
            Regex regex = c0.f31945a;
            filesDir.getClass();
            c0.e(filesDir, str2);
            Uri uriForFile = FileProvider.getUriForFile(appCompatActivity3, appCompatActivity3.getApplication().getPackageName() + ".dataprovider", c0.d(filesDir));
            uriForFile.getClass();
            String string = r10.f65864c.getString("android_story_flow_enabled", "true");
            if (string == null) {
                string = "";
            }
            ?? Equals = string.equals("true");
            try {
                if (Equals != 0) {
                    try {
                        List listD = r10.D(uriForFile, shareRequestPayload);
                        ArrayList arrayList = new ArrayList();
                        Iterator it = listD.iterator();
                        while (it.hasNext()) {
                            Intent intentB = ((h) it.next()).b();
                            if (intentB != null) {
                                arrayList.add(intentB);
                            }
                        }
                        if (arrayList.size() > 1) {
                            try {
                                try {
                                    Fragment fragmentFindFragmentByTag = appCompatActivity3.getSupportFragmentManager().findFragmentByTag("CustomIntentBottomSheetFragment");
                                    if (fragmentFindFragmentByTag != null) {
                                        try {
                                            CustomIntentBottomSheetFragment customIntentBottomSheetFragment = fragmentFindFragmentByTag instanceof CustomIntentBottomSheetFragment ? (CustomIntentBottomSheetFragment) fragmentFindFragmentByTag : null;
                                            if (customIntentBottomSheetFragment != null) {
                                                customIntentBottomSheetFragment.dismissAllowingStateLoss();
                                            }
                                        } catch (Exception e4) {
                                            exc = e4;
                                            r1 = swiggyLynxWebView;
                                            r12 = r1;
                                            w.i("SharePlugin", "shareImage failed, falling back to text", exc);
                                            r10.E(shareRequestPayload, str, r12);
                                        }
                                    }
                                    in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.b bVar = CustomIntentBottomSheetFragment.Companion;
                                    String str5 = r10.f65865d;
                                    bVar.getClass();
                                    CustomIntentBottomSheetFragment customIntentBottomSheetFragmentA = in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.b.a(uriForFile, str4, str3, str5);
                                    FragmentManager supportFragmentManager = appCompatActivity3.getSupportFragmentManager();
                                    supportFragmentManager.getClass();
                                    in.swiggy.android.dodineoutwidgets.di.a.M(customIntentBottomSheetFragmentA, supportFragmentManager, "CustomIntentBottomSheetFragment", true);
                                    com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                                    swiggyLynxWebView.b(str, 0, null, aVar4, aVar4.serializer());
                                    return;
                                } catch (Exception e5) {
                                    e = e5;
                                    Equals = swiggyLynxWebView;
                                    exc = e;
                                    r1 = Equals;
                                    r12 = r1;
                                    w.i("SharePlugin", "shareImage failed, falling back to text", exc);
                                    r10.E(shareRequestPayload, str, r12);
                                }
                            } catch (Exception e6) {
                                r1 = swiggyLynxWebView;
                                exc = e6;
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                        exc = e;
                        r12 = swiggyLynxWebView;
                        w.i("SharePlugin", "shareImage failed, falling back to text", exc);
                        r10.E(shareRequestPayload, str, r12);
                    }
                }
                try {
                    Intent intentB2 = c0.b(uriForFile, str3, str4);
                    if (intentB2.resolveActivity(appCompatActivity3.getPackageManager()) != null) {
                        appCompatActivity3.startActivity(intentB2);
                    }
                    com.swiggy.lynx.model.response.a aVar5 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.b(str, 0, null, aVar5, aVar5.serializer());
                } catch (Exception e8) {
                    e = e8;
                    swiggyLynxWebView = swiggyLynxWebView;
                    exc = e;
                    r12 = swiggyLynxWebView;
                    w.i("SharePlugin", "shareImage failed, falling back to text", exc);
                    r10.E(shareRequestPayload, str, r12);
                }
            } catch (Exception e9) {
                e = e9;
            }
        } catch (Exception e10) {
            e = e10;
        }
    }
}
