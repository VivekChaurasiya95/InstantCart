package in.swiggy.android.swiggylynx.plugin.dynamicXPWP;

import android.content.SharedPreferences;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.repositories.saveablecontexts.h;
import in.swiggy.android.swiggylynx.plugin.dynamicXPWP.request.DynamicKeysRequestPayload;
import in.swiggy.android.swiggylynx.plugin.dynamicXPWP.response.DynamicKeysResponsePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface c extends d {

    @NotNull
    public static final b Companion = b.f65309a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        Companion.getClass();
        if (Intrinsics.e(dVar, b.b)) {
            f fVar = cVar.f26938c;
            fVar.getClass();
            DynamicKeysRequestPayload dynamicKeysRequestPayload = (DynamicKeysRequestPayload) fVar;
            String str = cVar.b;
            a aVar = (a) this;
            str.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            List<String> list = dynamicKeysRequestPayload.b;
            SharedPreferences sharedPreferences = aVar.b;
            if (list != null) {
                for (String str2 : list) {
                    linkedHashMap2.put(str2, sharedPreferences.getString(str2, null));
                }
            }
            List<String> list2 = dynamicKeysRequestPayload.f65311a;
            if (list2 != null) {
                for (String str3 : list2) {
                    h hVar = (h) aVar.f65308c;
                    if (hVar.g(str3)) {
                        linkedHashMap.put(str3, hVar.b(str3, ""));
                    } else {
                        linkedHashMap.put(str3, sharedPreferences.getString(str3, null));
                    }
                }
            }
            DynamicKeysResponsePayload dynamicKeysResponsePayload = new DynamicKeysResponsePayload();
            dynamicKeysResponsePayload.f65313a = linkedHashMap;
            dynamicKeysResponsePayload.b = linkedHashMap2;
            swiggyLynxWebView.b(str, 0, null, dynamicKeysResponsePayload, DynamicKeysResponsePayload.INSTANCE.serializer());
        }
    }
}
