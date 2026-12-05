package in.swiggy.android.swiggylynx.plugin.cart;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ServeSize;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65077a;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        String str;
        String strO;
        boolean z = false;
        switch (this.f65077a) {
            case 0:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            case 1:
                kotlinx.serialization.json.g gVar2 = (kotlinx.serialization.json.g) obj;
                gVar2.getClass();
                gVar2.f88615c = true;
                return Unit.f87273a;
            case 2:
                kotlinx.serialization.json.g gVar3 = (kotlinx.serialization.json.g) obj;
                gVar3.getClass();
                gVar3.f88615c = true;
                return Unit.f87273a;
            case 3:
                w.l("LoginPlugin", (Throwable) obj);
                return Unit.f87273a;
            case 4:
                kotlinx.serialization.json.g gVar4 = (kotlinx.serialization.json.g) obj;
                gVar4.getClass();
                gVar4.f88615c = true;
                return Unit.f87273a;
            case 5:
                kotlinx.serialization.json.g gVar5 = (kotlinx.serialization.json.g) obj;
                gVar5.getClass();
                gVar5.f88615c = true;
                return Unit.f87273a;
            case 6:
                Exception exc = (Exception) obj;
                in.swiggy.android.swiggylynx.ui.h hVar = LynxActivity.Companion;
                exc.getClass();
                w.l("LynxActivity", exc);
                return Unit.f87273a;
            case 7:
                kotlinx.serialization.json.g gVar6 = (kotlinx.serialization.json.g) obj;
                gVar6.getClass();
                gVar6.f88614a = true;
                return Unit.f87273a;
            case 8:
                kotlinx.serialization.json.g gVar7 = (kotlinx.serialization.json.g) obj;
                gVar7.getClass();
                gVar7.f88614a = false;
                return Unit.f87273a;
            case 9:
                String str2 = (String) obj;
                str2.getClass();
                return new Pair(StringsKt.n0(str2, '='), StringsKt.i0('=', str2, ""));
            case 10:
                Exception exc2 = (Exception) obj;
                in.swiggy.android.swiggylynx.ui.fragment.h hVar2 = LynxFragment.Companion;
                exc2.getClass();
                if (LynxActivity.Companion.getClass().isAnonymousClass()) {
                    name = in.swiggy.android.swiggylynx.ui.h.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = in.swiggy.android.swiggylynx.ui.h.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, exc2);
                return Unit.f87273a;
            case 11:
                ((Boolean) obj).getClass();
                in.swiggy.android.swiggylynx.ui.fragment.h hVar3 = LynxFragment.Companion;
                return Unit.f87273a;
            case 12:
                return Unit.f87273a;
            case 13:
                return Unit.f87273a;
            case 14:
                kotlinx.serialization.json.g gVar8 = (kotlinx.serialization.json.g) obj;
                gVar8.getClass();
                gVar8.f88615c = true;
                return Unit.f87273a;
            case 15:
                return Unit.f87273a;
            case 16:
                kotlinx.serialization.json.g gVar9 = (kotlinx.serialization.json.g) obj;
                gVar9.getClass();
                gVar9.f88615c = true;
                return Unit.f87273a;
            case 17:
                kotlinx.serialization.json.g gVar10 = (kotlinx.serialization.json.g) obj;
                gVar10.getClass();
                gVar10.f88615c = true;
                return Unit.f87273a;
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Exception exc3 = (Exception) obj;
                exc3.getClass();
                w.l("GeoLocationPermission", exc3);
                return Unit.f87273a;
            case 20:
                Map.Entry entry = (Map.Entry) obj;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                entry.getClass();
                return entry.getKey() + "=" + entry.getValue();
            case 21:
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj;
                in.swiggy.android.tejas.feature.dishfirst.c cVar = in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE;
                aVar2.getClass();
                return aVar2.getMenuItem().getMenuItem().rating;
            case 22:
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar3 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj;
                in.swiggy.android.tejas.feature.dishfirst.c cVar2 = in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE;
                aVar3.getClass();
                return aVar3.getMenuItem().getMenuItem().mDescription;
            case 23:
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar4 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj;
                in.swiggy.android.tejas.feature.dishfirst.c cVar3 = in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE;
                aVar4.getClass();
                ServeSize serveSize = aVar4.getMenuItem().getMenuItem().serveSize;
                if (serveSize != null) {
                    return serveSize.getText();
                }
                return null;
            case 24:
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar5 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj;
                in.swiggy.android.tejas.feature.dishfirst.c cVar4 = in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE;
                aVar5.getClass();
                if (!aVar5.getHideRestaurantDetails() && (str = aVar5.getMenuItem().getRestaurant().mName) != null && !StringsKt.T(str)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 25:
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar6 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj;
                in.swiggy.android.tejas.feature.dishfirst.c cVar5 = in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE;
                aVar6.getClass();
                if (!aVar6.getHideRestaurantDetails() && (strO = aVar6.getMenuItem().getRestaurant().o()) != null && !StringsKt.T(strO)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 26:
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) obj;
                in.swiggy.android.tejas.feature.dishfirst.c cVar6 = in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE;
                menuItemV2Entity.getClass();
                return menuItemV2Entity.getData().getMenuItem().rating;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                MenuItemV2Entity menuItemV2Entity2 = (MenuItemV2Entity) obj;
                in.swiggy.android.tejas.feature.dishfirst.c cVar7 = in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE;
                menuItemV2Entity2.getClass();
                return menuItemV2Entity2.getData().getMenuItem().mDescription;
            case 28:
                MenuItemV2Entity menuItemV2Entity3 = (MenuItemV2Entity) obj;
                in.swiggy.android.tejas.feature.dishfirst.c cVar8 = in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE;
                menuItemV2Entity3.getClass();
                ServeSize serveSize2 = menuItemV2Entity3.getData().getMenuItem().serveSize;
                if (serveSize2 != null) {
                    return serveSize2.getText();
                }
                return null;
            default:
                MenuItemV2Entity menuItemV2Entity4 = (MenuItemV2Entity) obj;
                in.swiggy.android.tejas.feature.dishfirst.c cVar9 = in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE;
                menuItemV2Entity4.getClass();
                String str3 = menuItemV2Entity4.getData().getRestaurant().mName;
                if (str3 != null && !StringsKt.T(str3) && menuItemV2Entity4.getShowRestaurantInfo()) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ h(int i2) {
        this.f65077a = i2;
    }
}
