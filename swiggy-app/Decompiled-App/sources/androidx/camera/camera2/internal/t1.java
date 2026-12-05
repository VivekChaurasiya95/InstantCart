package androidx.camera.camera2.internal;

import android.app.Application;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.window.OnBackInvokedDispatcher;
import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t1 {
    public static Bundle a(GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParams) {
        Bundle bundle = new Bundle();
        bundle.putString("arg_spin_id", giftCardCustomizationLaunchParams.f33176a);
        bundle.putBoolean("arg_launched_from_pdp", giftCardCustomizationLaunchParams.b);
        bundle.putParcelable("arg_customize_item_widget", giftCardCustomizationLaunchParams.f33177c);
        ArrayList arrayList = giftCardCustomizationLaunchParams.f33178d;
        if (arrayList != null) {
            bundle.putSerializable("arg_parent_data", arrayList);
        }
        return bundle;
    }

    public static androidx.camera.core.w b(androidx.camera.camera2.internal.compat.l lVar) {
        Long l2 = (Long) lVar.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
        if (l2 != null) {
            return (androidx.camera.core.w) androidx.camera.camera2.internal.compat.params.b.f981a.get(l2);
        }
        return null;
    }

    public static String c(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static Intent d(Application application, GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParams) {
        application.getClass();
        if (StringsKt.T(giftCardCustomizationLaunchParams.f33176a)) {
            return null;
        }
        Intent intent = new Intent();
        intent.setClassName(application, "in.swiggy.android.imPdp.views.IMPdpActivity");
        intent.putExtra("extra_gift_card_launch", true);
        intent.putExtras(a(giftCardCustomizationLaunchParams));
        return intent;
    }

    public static boolean e(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static GiftCardCustomizationLaunchParams f(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("arg_spin_id");
            if (string == null) {
                string = "";
            }
            if (!StringsKt.T(string)) {
                CustomizeItemWidget customizeItemWidget = Build.VERSION.SDK_INT >= 33 ? (CustomizeItemWidget) bundle.getParcelable("arg_customize_item_widget", CustomizeItemWidget.class) : (CustomizeItemWidget) bundle.getParcelable("arg_customize_item_widget");
                Serializable serializable = bundle.getSerializable("arg_parent_data");
                return new GiftCardCustomizationLaunchParams(string, bundle.getBoolean("arg_launched_from_pdp", false), customizeItemWidget, serializable instanceof ArrayList ? (ArrayList) serializable : null);
            }
        }
        return null;
    }

    public static final void g(androidx.compose.ui.window.q qVar, androidx.appcompat.app.e0 e0Var) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (e0Var == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = qVar.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, e0Var);
    }

    public static final void h(androidx.compose.ui.window.q qVar, androidx.appcompat.app.e0 e0Var) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (e0Var == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = qVar.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(e0Var);
    }

    public static final void i(CursorAnchorInfo.Builder builder, androidx.compose.ui.geometry.c cVar) {
        builder.setEditorBoundsInfo(new EditorBoundsInfo.Builder().setEditorBounds(com.facebook.appevents.c.C0(cVar)).setHandwritingBounds(com.facebook.appevents.c.C0(cVar)).build());
    }
}
