package in.swiggy.android.widget.menu.horizontal.carousel.compose.factory;

import defpackage.w;
import in.swiggy.android.referral.y;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.menu.carousel.model.c;
import in.swiggy.android.tejas.feature.menu.header.model.d;
import in.swiggy.android.widget.compose.kit.b0;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.grid.dish.first.compose.factory.j;
import in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.x0;
import kotlin.collections.y0;
import kotlin.collections.z;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75681a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75682c;

    public a(b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, String str) {
        aVar.getClass();
        b2Var.getClass();
        str.getClass();
        this.f75681a = aVar;
        this.b = b2Var;
        this.f75682c = str;
    }

    public static String e(c cVar) {
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        d dVarB = cVar.b();
        String strJ = (dVarB == null || (cVarA = dVarB.a()) == null) ? null : cVarA.j();
        if (strJ == null) {
            strJ = "";
        }
        return w.D("{\"section\":\"", strJ, "\"}");
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(c.class));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e5 A[PHI: r8
  0x00e5: PHI (r8v25 java.lang.String) = (r8v12 java.lang.String), (r8v26 java.lang.String) binds: [B:74:0x00e9, B:70:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb  */
    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        d dVarB;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        String strJ;
        String strF;
        String strD;
        ListingMenuItem data;
        MenuItem menuItem;
        String str;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA2;
        String str2;
        b bVar;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA3;
        listingCardEntity.getClass();
        c cVar = listingCardEntity instanceof c ? (c) listingCardEntity : null;
        if (cVar != null && (dVarB = cVar.b()) != null && (cVarA = dVarB.a()) != null && (strJ = cVarA.j()) != null) {
            if (StringsKt.T(strJ)) {
                strJ = null;
            }
            if (strJ != null) {
                String str3 = "menu_horizontal_carousel_" + cVar.getWidgetId() + "_" + hVar.f69877a;
                d dVarB2 = cVar.b();
                if (dVarB2 == null || (cVarA3 = dVarB2.a()) == null || (strF = cVarA3.f()) == null || StringsKt.T(strF)) {
                    strF = null;
                }
                List<in.swiggy.android.tejas.feature.menu.carousel.model.b> listA = cVar.a().a();
                ArrayList arrayList = new ArrayList();
                for (in.swiggy.android.tejas.feature.menu.carousel.model.b bVar2 : listA) {
                    MenuItemV2Entity menuItemV2EntityC = bVar2.c();
                    if (menuItemV2EntityC == null) {
                        bVar = null;
                    } else {
                        MenuItem menuItem2 = menuItemV2EntityC.getData().getMenuItem();
                        String strA = bVar2.a();
                        if (strA == null) {
                            strA = bVar2.b();
                            if (strA != null || StringsKt.T(strA)) {
                                strA = null;
                            }
                            if (strA == null) {
                                strA = menuItem2.mImagePath;
                                if (strA != null || StringsKt.T(strA)) {
                                    strA = null;
                                }
                                if (strA == null) {
                                    bVar = null;
                                }
                            }
                        } else {
                            if (StringsKt.T(strA)) {
                                strA = null;
                            }
                            if (strA == null) {
                                strA = bVar2.b();
                                if (strA != null) {
                                    strA = null;
                                } else {
                                    strA = null;
                                }
                                if (strA == null) {
                                    strA = menuItem2.mImagePath;
                                    if (strA != null) {
                                        strA = null;
                                    } else {
                                        strA = null;
                                    }
                                    if (strA == null) {
                                        bVar = null;
                                    }
                                }
                            }
                        }
                        String str4 = strA;
                        String str5 = menuItem2.mId;
                        String str6 = str5 == null ? "" : str5;
                        String strD2 = bVar2.d();
                        if (strD2 == null) {
                            strD2 = menuItem2.mName;
                            if (strD2 == null) {
                                str2 = "";
                            } else {
                                str2 = strD2;
                            }
                        } else {
                            if (StringsKt.T(strD2)) {
                                strD2 = null;
                            }
                            if (strD2 == null) {
                                strD2 = menuItem2.mName;
                                if (strD2 == null) {
                                    str2 = "";
                                } else {
                                    str2 = strD2;
                                }
                            } else {
                                str2 = strD2;
                            }
                        }
                        bVar = new b(str6, str2, str4, menuItem2.u() ? menuItem2.f() : menuItem2.h(), menuItemV2EntityC.getData().getRestaurant().q() && menuItem2.mIsInStock, menuItem2.y(), menuItem2.u() ? menuItem2.h() : null);
                    }
                    if (bVar != null) {
                        arrayList.add(bVar);
                    }
                }
                in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c cVar2 = new in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c(str3, strJ, strF, arrayList);
                if (!cVar2.f75696f.isEmpty()) {
                    in.swiggy.android.widget.menu.horizontal.carousel.compose.h hVar2 = new in.swiggy.android.widget.menu.horizontal.carousel.compose.h(cVar2, new j(this, cVar, cVar2, hVar, 2), new y(25, this, cVar, hVar));
                    MenuHorizontalCarouselComposeWidgetFactory$toItemSlots$1 menuHorizontalCarouselComposeWidgetFactory$toItemSlots$1 = new MenuHorizontalCarouselComposeWidgetFactory$toItemSlots$1(1, hVar2, in.swiggy.android.widget.menu.horizontal.carousel.compose.h.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
                    MenuHorizontalCarouselComposeWidgetFactory$toItemSlots$2 menuHorizontalCarouselComposeWidgetFactory$toItemSlots$2 = new MenuHorizontalCarouselComposeWidgetFactory$toItemSlots$2(0, hVar2, in.swiggy.android.widget.menu.horizontal.carousel.compose.h.class, "onImpression", "onImpression()V", 0);
                    d dVarB3 = cVar.b();
                    if (dVarB3 == null || (cVarA2 = dVarB3.a()) == null || (strD = cVarA2.d()) == null || StringsKt.T(strD)) {
                        strD = null;
                    }
                    Set setE = y0.e(strD);
                    ListBuilder listBuilderB = z.b();
                    listBuilderB.add(new b0(cVar2.f75693c, 6, (Set) null));
                    String widgetId = cVar.getWidgetId();
                    if (StringsKt.T(widgetId)) {
                        widgetId = null;
                    }
                    if (widgetId != null) {
                        listBuilderB.add(new b0(widgetId, 6, (Set) null));
                    }
                    if (!setE.isEmpty()) {
                        listBuilderB.add(new b0((String) null, 5, setE));
                    }
                    Iterator it = cVar.a().a().iterator();
                    while (it.hasNext()) {
                        MenuItemV2Entity menuItemV2EntityC2 = ((in.swiggy.android.tejas.feature.menu.carousel.model.b) it.next()).c();
                        if (menuItemV2EntityC2 != null && (data = menuItemV2EntityC2.getData()) != null && (menuItem = data.getMenuItem()) != null && (str = menuItem.mId) != null) {
                            if (StringsKt.T(str)) {
                                str = null;
                            }
                            if (str != null) {
                                listBuilderB.add(new b0(str, str, setE));
                            }
                        }
                    }
                    return new h0(hVar2.f75685d, menuHorizontalCarouselComposeWidgetFactory$toItemSlots$1, menuHorizontalCarouselComposeWidgetFactory$toItemSlots$2, null, null, null, false, null, null, null, null, z.a(listBuilderB), null, null, null, null, 63480);
                }
            }
        }
        return null;
    }
}
