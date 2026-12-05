package in.swiggy.android.web;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Parcelable;
import android.webkit.WebChromeClient;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.web.intentChooser.CustomIntentChooserBottomSheetFragment;
import in.swiggy.android.web.intentChooser.CustomIntentChooserBottomSheetFragmentV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface k extends b {
    default void L(Uri uri) {
        PackageManager packageManager;
        Context contextQ;
        Intent intent = new Intent("android.intent.action.DIAL", uri);
        Context contextQ2 = Q();
        if (contextQ2 == null || (packageManager = contextQ2.getPackageManager()) == null || intent.resolveActivity(packageManager) == null || (contextQ = Q()) == null) {
            return;
        }
        contextQ.startActivity(intent);
    }

    LifecycleOwner M0();

    Context Q();

    default Intent R0(WebChromeClient.FileChooserParams fileChooserParams, in.swiggy.android.dls.titleBar.delegate.f fVar, boolean z, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar) {
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.web.utility.c.e(new in.swiggy.android.web.utility.c(Q(), fileChooserParams, fVar, z, iFeatureFlags, kVar, getC2()), arrayList, null, 2);
        Object obj = arrayList.get(arrayList.size() - 1);
        obj.getClass();
        Intent intent = (Intent) obj;
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            Intent intent2 = (Intent) next;
            ComponentName component = intent2.getComponent();
            if (Intrinsics.e(component != null ? component.getClassName() : null, "com.android.documentsui.DocumentsActivity")) {
                intent = intent2;
                break;
            }
        }
        arrayList.remove(intent);
        Intent intentCreateChooser = Intent.createChooser(intent, "Select source");
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Intent[0]));
        return intentCreateChooser;
    }

    default void b(boolean z, Uri uri) {
        uri.getClass();
        if (z) {
            L(uri);
            return;
        }
        in.swiggy.android.permission.d dVarF0 = f0();
        LifecycleOwner lifecycleOwnerM0 = M0();
        if (dVarF0 == null || lifecycleOwnerM0 == null) {
            return;
        }
        dVarF0.h();
        dVarF0.d().removeObservers(lifecycleOwnerM0);
        dVarF0.e().invoke();
        dVarF0.d().observe(lifecycleOwnerM0, new in.swiggy.android.mvvm.lifecycle.c(13, new in.swiggy.android.orderdetails.viewmodel.account.c(29, this, uri)));
    }

    in.swiggy.android.permission.d b0();

    in.swiggy.android.permission.d f0();

    default void j1(WebChromeClient.FileChooserParams fileChooserParams, in.swiggy.android.dls.titleBar.delegate.f fVar, boolean z, i iVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar, String str, in.swiggy.android.analytics.interfaces.a aVar2) {
        q1 q1VarBeginTransaction;
        if (getE2()) {
            startActivityForResult(R0(fileChooserParams, fVar, z, iFeatureFlags, kVar), 2);
            return;
        }
        String string = sharedPreferences.getString("android_enable_custom_intent_chooser_bottomsheet", "true");
        if (string == null) {
            string = "";
        }
        if (!com.facebook.appevents.j.O(string, com.facebook.appevents.j.O("true", false))) {
            startActivityForResult(R0(fileChooserParams, fVar, true, iFeatureFlags, kVar), 2);
            return;
        }
        if (com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_media_upload_card_revamp"), com.facebook.appevents.j.O("true", false))) {
            int i2 = CustomIntentChooserBottomSheetFragmentV2.c0;
            CustomIntentChooserBottomSheetFragmentV2 customIntentChooserBottomSheetFragmentV2J = in.swiggy.android.widget.grid.rxcards.view.di.b.J(str, ((in.swiggy.android.dependencyconfig.d) aVar).a());
            customIntentChooserBottomSheetFragmentV2J.x1(new in.swiggy.android.web.intentChooser.d(new in.swiggy.android.web.utility.c(Q(), fileChooserParams, fVar, z, iFeatureFlags, kVar, getC2()), new in.swiggy.android.web.intentChooser.b(customIntentChooserBottomSheetFragmentV2J, this), iVar, cVar, kVar, str, aVar2));
            Context contextQ = Q();
            contextQ.getClass();
            FragmentManager supportFragmentManager = ((FragmentActivity) contextQ).getSupportFragmentManager();
            q1VarBeginTransaction = supportFragmentManager != null ? supportFragmentManager.beginTransaction() : null;
            if (q1VarBeginTransaction != null) {
                q1VarBeginTransaction.g(0, customIntentChooserBottomSheetFragmentV2J, "CustomIntentChooserBottomSheetFragment", 1);
            }
            if (q1VarBeginTransaction != null) {
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                return;
            }
            return;
        }
        int i3 = CustomIntentChooserBottomSheetFragment.Y;
        CustomIntentChooserBottomSheetFragment customIntentChooserBottomSheetFragmentC = com.facebook.appevents.ml.g.C();
        customIntentChooserBottomSheetFragmentC.x1(new in.swiggy.android.web.intentChooser.c(new in.swiggy.android.web.utility.c(Q(), fileChooserParams, fVar, z, iFeatureFlags, kVar, getC2()), new in.swiggy.android.web.intentChooser.a(customIntentChooserBottomSheetFragmentC, this), iVar));
        Context contextQ2 = Q();
        contextQ2.getClass();
        FragmentManager supportFragmentManager2 = ((FragmentActivity) contextQ2).getSupportFragmentManager();
        q1VarBeginTransaction = supportFragmentManager2 != null ? supportFragmentManager2.beginTransaction() : null;
        if (q1VarBeginTransaction != null) {
            q1VarBeginTransaction.g(0, customIntentChooserBottomSheetFragmentC, "CustomIntentChooserBottomSheetFragment", 1);
        }
        if (q1VarBeginTransaction != null) {
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
    }

    default HashMap o() {
        return null;
    }

    default void p(String str, String str2, String str3, String str4) {
        str.getClass();
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra("android.intent.extra.EMAIL", new String[]{str});
        intent.putExtra("android.intent.extra.SUBJECT", str2);
        intent.putExtra("android.intent.extra.TEXT", str3);
        intent.putExtra("android.intent.extra.CC", str4);
        startActivity(intent);
    }

    default void r(WebChromeClient.FileChooserParams fileChooserParams, in.swiggy.android.dls.titleBar.delegate.f fVar, i iVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar, String str, in.swiggy.android.analytics.interfaces.a aVar2) {
        fVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar.getClass();
        str.getClass();
        aVar2.getClass();
        in.swiggy.android.permission.d dVarB0 = b0();
        LifecycleOwner lifecycleOwnerM0 = M0();
        androidx.navigation3.ui.e eVar = new androidx.navigation3.ui.e(this, fileChooserParams, fVar, iVar, sharedPreferences, iFeatureFlags, kVar, cVar, aVar, str, aVar2);
        if (dVarB0 == null || lifecycleOwnerM0 == null) {
            return;
        }
        eVar.invoke(dVarB0, lifecycleOwnerM0);
    }

    void startActivity(Intent intent);

    void startActivityForResult(Intent intent, int i2);
}
