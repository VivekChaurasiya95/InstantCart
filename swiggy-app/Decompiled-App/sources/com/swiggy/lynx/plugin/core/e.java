package com.swiggy.lynx.plugin.core;

import android.content.SharedPreferences;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.b bVar, com.swiggy.lynx.model.request.c cVar, final SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        Object obj;
        Object next;
        String str;
        String str2;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        final String str3 = cVar.b;
        com.swiggy.lynx.model.request.f fVar = cVar.f26938c;
        f.f26974a.getClass();
        if (Intrinsics.e(dVar, d.b)) {
            fVar.getClass();
            i iVar = (i) bVar;
            str3.getClass();
            in.swiggy.android.permission.d dVar2 = iVar.Y;
            AppCompatActivity appCompatActivity = iVar.f65759f;
            if (appCompatActivity == null || dVar2 == null) {
                return;
            }
            MutableLiveData mutableLiveData = dVar2.f62156f;
            dVar2.h();
            mutableLiveData.removeObservers(appCompatActivity);
            dVar2.f62154d.invoke();
            mutableLiveData.observe(appCompatActivity, new in.swiggy.android.mvvm.lifecycle.c(8, new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.e(iVar, str3, swiggyLynxWebView, 0)));
            return;
        }
        if (Intrinsics.e(dVar, d.f26959c)) {
            fVar.getClass();
            ((c) bVar).D((com.swiggy.lynx.plugin.core.dialogalert.c) fVar, str3, swiggyLynxWebView);
            return;
        }
        if (Intrinsics.e(dVar, d.f26960d)) {
            fVar.getClass();
            com.swiggy.lynx.plugin.core.dialogconfirm.c cVar3 = (com.swiggy.lynx.plugin.core.dialogconfirm.c) fVar;
            String str4 = cVar3.f26970a;
            List list = cVar3.f26971c;
            c cVar4 = (c) bVar;
            str3.getClass();
            String str5 = cVar3.b;
            List list2 = list;
            Iterator it = list2.iterator();
            do {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((com.swiggy.lynx.plugin.core.common.c) next).f26957c, "primary"));
            final com.swiggy.lynx.plugin.core.common.c cVar5 = (com.swiggy.lynx.plugin.core.common.c) next;
            for (Object obj2 : list2) {
                if (Intrinsics.e(((com.swiggy.lynx.plugin.core.common.c) obj2).f26957c, "secondary")) {
                    obj = obj2;
                    break;
                }
            }
            final com.swiggy.lynx.plugin.core.common.c cVar6 = (com.swiggy.lynx.plugin.core.common.c) obj;
            com.afollestad.materialdialogs.b bVar2 = new com.afollestad.materialdialogs.b(cVar4.b);
            bVar2.a();
            if (str5.length() > 0) {
                com.afollestad.materialdialogs.b.e(bVar2, str5);
            }
            if (str4.length() > 0) {
                com.afollestad.materialdialogs.b.b(bVar2, str4);
            }
            if (cVar5 != null && (str2 = cVar5.b) != null && str2.length() > 0) {
                com.afollestad.materialdialogs.b.d(bVar2, str2, new Function1<com.afollestad.materialdialogs.b, Unit>() { // from class: com.swiggy.lynx.plugin.core.CoreRequestPlugin$processDialogConfirm$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        com.afollestad.materialdialogs.b bVar3 = (com.afollestad.materialdialogs.b) obj3;
                        bVar3.getClass();
                        bVar3.dismiss();
                        com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str3, null, new com.swiggy.lynx.plugin.core.dialogconfirm.f(cVar5.f26956a), com.swiggy.lynx.plugin.core.dialogconfirm.f.Companion.serializer(), 6);
                        return Unit.f87273a;
                    }
                });
            }
            if (cVar6 != null && (str = cVar6.b) != null && str.length() > 0) {
                com.afollestad.materialdialogs.b.c(bVar2, str, new Function1<com.afollestad.materialdialogs.b, Unit>() { // from class: com.swiggy.lynx.plugin.core.CoreRequestPlugin$processDialogConfirm$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        com.afollestad.materialdialogs.b bVar3 = (com.afollestad.materialdialogs.b) obj3;
                        bVar3.getClass();
                        bVar3.dismiss();
                        com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str3, null, new com.swiggy.lynx.plugin.core.dialogconfirm.f(cVar6.f26956a), com.swiggy.lynx.plugin.core.dialogconfirm.f.Companion.serializer(), 6);
                        return Unit.f87273a;
                    }
                });
            }
            bVar2.show();
            return;
        }
        if (Intrinsics.e(dVar, d.f26961e)) {
            bVar.v(fVar, str3, swiggyLynxWebView);
            return;
        }
        if (!Intrinsics.e(dVar, d.f26962f)) {
            if (Intrinsics.e(dVar, d.f26963g)) {
                fVar.getClass();
                bVar.i((com.swiggy.lynx.plugin.core.webnavigate.c) fVar, str3, swiggyLynxWebView, cVar2);
                return;
            }
            if (!Intrinsics.e(dVar, d.f26964h)) {
                Intrinsics.e(dVar, d.f26965i);
                return;
            }
            fVar.getClass();
            com.swiggy.lynx.plugin.core.showheader.f fVar2 = (com.swiggy.lynx.plugin.core.showheader.f) fVar;
            c cVar7 = (c) bVar;
            str3.getClass();
            cVar7.f26954e = fVar2.f26986c;
            cVar7.f26953d = fVar2.f26988e;
            new Handler(cVar7.b.getMainLooper()).post(new b(fVar2, cVar2, cVar7));
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str3, 0, null, aVar, aVar.serializer());
            return;
        }
        fVar.getClass();
        com.swiggy.lynx.plugin.core.storage.c cVar8 = (com.swiggy.lynx.plugin.core.storage.c) fVar;
        Lazy lazy = ((c) bVar).f26952c;
        str3.getClass();
        String str6 = cVar8.f26997a;
        HashMap map = cVar8.b;
        int iHashCode = str6.hashCode();
        if (iHashCode == 70454) {
            if (str6.equals(APIConstants.HTTP_REQUEST_TYPE_GET)) {
                HashMap map2 = new HashMap();
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object f87262a = lazy.getF87262a();
                    f87262a.getClass();
                    map2.put(key, ((SharedPreferences) f87262a).getString((String) entry.getKey(), (String) entry.getValue()));
                }
                swiggyLynxWebView.b(str3, 0, null, new com.swiggy.lynx.plugin.core.storage.f(map2), com.swiggy.lynx.plugin.core.storage.f.Companion.serializer());
                return;
            }
            return;
        }
        if (iHashCode == 2537853) {
            if (str6.equals("SAVE")) {
                for (Map.Entry entry2 : map.entrySet()) {
                    Object f87262a2 = lazy.getF87262a();
                    f87262a2.getClass();
                    ((SharedPreferences) f87262a2).edit().putString((String) entry2.getKey(), (String) entry2.getValue()).apply();
                }
                com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.b(str3, 0, null, aVar2, aVar2.serializer());
                return;
            }
            return;
        }
        if (iHashCode == 2012838315 && str6.equals("DELETE")) {
            for (Map.Entry entry3 : map.entrySet()) {
                Object f87262a3 = lazy.getF87262a();
                f87262a3.getClass();
                ((SharedPreferences) f87262a3).edit().remove((String) entry3.getKey()).apply();
            }
            com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str3, 0, null, aVar3, aVar3.serializer());
        }
    }
}
