package in.swiggy.android.swiggylynx.plugin.menulistplugin;

import androidx.databinding.ObservableBoolean;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.CurationCollectionPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.ShowMenuletPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.UpdateMenuItemListPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends d {

    @NotNull
    public static final a Companion = a.f65414a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str = cVar.b;
        f fVar = cVar.f26938c;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            fVar.getClass();
            str.getClass();
            ViewCartLynxActivity.C1.f((CurationCollectionPayload) fVar);
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
            return;
        }
        if (!Intrinsics.e(dVar, a.f65415c)) {
            if (Intrinsics.e(dVar, a.f65416d)) {
                fVar.getClass();
                str.getClass();
                boolean z = ((ShowMenuletPayload) fVar).f65784a;
                ObservableBoolean observableBoolean = ViewCartLynxActivity.T1;
                observableBoolean.f(z);
                observableBoolean.b();
                com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.b(str, 0, null, aVar2, aVar2.serializer());
                return;
            }
            return;
        }
        fVar.getClass();
        UpdateMenuItemListPayload updateMenuItemListPayload = (UpdateMenuItemListPayload) fVar;
        str.getClass();
        String str2 = updateMenuItemListPayload.f65785a;
        String str3 = updateMenuItemListPayload.b;
        str2.getClass();
        str3.getClass();
        ViewCartLynxActivity.x1.f(str2);
        ViewCartLynxActivity.y1.f(str3);
        if (str3.length() >= 5) {
            ViewCartLynxActivity.A1.f(str3.substring(0, 5));
        }
        com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar3, aVar3.serializer());
    }
}
