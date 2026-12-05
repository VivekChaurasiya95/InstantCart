package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c0 implements in.swiggy.android.commons.utils.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43407a;
    public final /* synthetic */ f0 b;

    public /* synthetic */ c0(f0 f0Var, int i2) {
        this.f43407a = i2;
        this.b = f0Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x024e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0250  */
    /* JADX WARN: Code duplicated, block: B:105:0x0254 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0256  */
    /* JADX WARN: Code duplicated, block: B:109:0x0266  */
    /* JADX WARN: Code duplicated, block: B:111:0x026c  */
    /* JADX WARN: Code duplicated, block: B:112:0x026e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0272  */
    /* JADX WARN: Code duplicated, block: B:116:0x027c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0286 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0288  */
    /* JADX WARN: Code duplicated, block: B:119:0x029f  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:123:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:127:0x02af  */
    /* JADX WARN: Code duplicated, block: B:130:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:141:0x0308  */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    /* JADX WARN: Code duplicated, block: B:89:0x020a  */
    /* JADX WARN: Code duplicated, block: B:91:0x020e  */
    /* JADX WARN: Code duplicated, block: B:93:0x022f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0237 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0239  */
    /* JADX WARN: Code duplicated, block: B:98:0x023f  */
    /* JADX WARN: Code duplicated, block: B:99:0x024a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.commons.utils.e0
    public final void run() {
        MenuItemInCart menuItemInCart;
        in.swiggy.android.apputils.f fVar;
        boolean z;
        ICartService iCartService;
        in.swiggy.android.apputils.f fVar2;
        ICartService iCartService2;
        boolean zD0;
        in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart;
        int iE;
        String str;
        in.swiggy.android.customisationsheets.utils.b bVar;
        String str2;
        int i2 = this.f43407a;
        boolean zJ = true;
        f0 f0Var = this.b;
        switch (i2) {
            case 0:
                ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = f0Var.p;
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = f0Var.Z;
                ObservableInt observableInt = f0Var.v;
                ObservableInt observableInt2 = f0Var.C;
                int iM0 = 0;
                boolean z2 = false;
                for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList) {
                    if (aVar2 instanceof d) {
                        d dVar = (d) aVar2;
                        AddonGroup addonGroup = dVar.r;
                        boolean zW3 = dVar.W3();
                        if (zW3) {
                            observableInt.f(f0Var.p.indexOf(dVar));
                            observableInt.b();
                            if (f0Var.E.b) {
                                dVar.c4(String.format(f0Var.f4().getString(in.swiggy.android.dish.j.category_min_addons_error_for_menu_customization), Arrays.copyOf(new Object[]{Integer.valueOf(addonGroup.mMinAddons)}, 1)), false);
                            } else {
                                aVar.G(String.format(f0Var.f4().getString(in.swiggy.android.dish.j.category_min_addons_error), Arrays.copyOf(new Object[]{Integer.valueOf(addonGroup.mMinAddons), addonGroup.mName}, 2)));
                            }
                            if (addonGroup.mMinAddons > dVar.x) {
                                String str3 = f0Var.c4().mName;
                                String str4 = addonGroup.mId;
                                String str5 = addonGroup.mName;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                String strK = androidx.camera.core.impl.utils.executor.i.k("{}", "dish-name", str3);
                                if (str4 == null) {
                                    str4 = "";
                                }
                                String strM = androidx.camera.core.impl.utils.executor.i.m(strK, "customisation-group-id", str4);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                String strM2 = androidx.camera.core.impl.utils.executor.i.m(strM, "customisation-group-name", str5);
                                in.swiggy.android.analytics.interfaces.a aVarJ4 = f0Var.j4();
                                String str6 = f0Var.c4().mId;
                                str6.getClass();
                                Restaurant restaurant = f0Var.f43425g;
                                aVarJ4.a(aVarJ4.q("menu", "impression-customisation-filter-error", str6, (restaurant == null || (str2 = restaurant.mId) == null) ? "" : str2, strM2 == null ? "{}" : strM2));
                            }
                            z2 = zW3;
                            if (z2) {
                                return;
                            }
                            if (!f0Var.f43427i && f0Var.f43426h != null) {
                                String strA = in.swiggy.android.tejas.commons.oldapi.utils.b.a(f0Var.d4(), f0Var.c4().mId, f0Var.e4());
                                in.swiggy.android.apputils.f fVar3 = f0Var.W;
                                if (fVar3 == null) {
                                    Intrinsics.l("flowUtil");
                                    throw null;
                                }
                                boolean z3 = fVar3.b.b;
                                ICartService iCartService3 = f0Var.H;
                                if (z3) {
                                    if (iCartService3 == null) {
                                        Intrinsics.l("cartService");
                                        throw null;
                                    }
                                    in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart2 = iCartService3.getDineoutCart();
                                    if (dineoutCart2 != null) {
                                        iM0 = ((in.swiggy.android.docart.cart.a) dineoutCart2).e(f0Var.c4());
                                    }
                                } else {
                                    if (iCartService3 == null) {
                                        Intrinsics.l("cartService");
                                        throw null;
                                    }
                                    iM0 = iCartService3.getCart().m0(f0Var.f43426h);
                                }
                                if (f0Var.D) {
                                    observableInt2.f(iM0);
                                }
                                MenuItemInCart menuItemInCart2 = f0Var.f43426h;
                                menuItemInCart2.getClass();
                                if (!Intrinsics.e(menuItemInCart2.i(), strA) || iM0 != observableInt2.b) {
                                    ICartService iCartService4 = f0Var.H;
                                    if (iCartService4 == null) {
                                        Intrinsics.l("cartService");
                                        throw null;
                                    }
                                    m0 m0VarA = m0.a(iCartService4.getCart().o(), 0L);
                                    in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar3 = f0Var.Z;
                                    MenuItem menuItemC4 = f0Var.c4();
                                    MenuItemInCart menuItemInCart3 = f0Var.f43426h;
                                    menuItemInCart3.getClass();
                                    HashMap<String, List<Addon>> map = menuItemInCart3.mAddons;
                                    MenuItemInCart menuItemInCart4 = f0Var.f43426h;
                                    menuItemInCart4.getClass();
                                    Map<String, Variation> map2 = menuItemInCart4.mVariants;
                                    MenuItemInCart menuItemInCart5 = f0Var.f43426h;
                                    menuItemInCart5.getClass();
                                    aVar3.H(menuItemC4, 0, map, map2, menuItemInCart5.n(), null);
                                    ICartService iCartService5 = f0Var.H;
                                    if (iCartService5 == null) {
                                        Intrinsics.l("cartService");
                                        throw null;
                                    }
                                    if (iCartService5.getCart().isEmpty()) {
                                        ICartService iCartService6 = f0Var.H;
                                        if (iCartService6 == null) {
                                            Intrinsics.l("cartService");
                                            throw null;
                                        }
                                        iCartService6.getCart().h(m0VarA);
                                    }
                                    in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar4 = f0Var.Z;
                                    MenuItem menuItemC5 = f0Var.c4();
                                    int i3 = observableInt2.b;
                                    HashMap mapD4 = f0Var.d4();
                                    LinkedHashMap linkedHashMapE4 = f0Var.e4();
                                    MenuItemInCart menuItemInCart6 = f0Var.f43426h;
                                    menuItemInCart6.getClass();
                                    aVar4.H(menuItemC5, i3, mapD4, linkedHashMapE4, menuItemInCart6.n(), f0Var.f43425g);
                                }
                            } else if (f0Var.I) {
                                menuItemInCart = new MenuItemInCart();
                                menuItemInCart.v(f0Var.c4());
                                menuItemInCart.y(f0Var.d4());
                                menuItemInCart.z(f0Var.e4());
                                menuItemInCart.w("");
                                fVar = f0Var.W;
                                if (fVar == null) {
                                    Intrinsics.l("flowUtil");
                                    throw null;
                                }
                                z = fVar.b.b;
                                iCartService = f0Var.H;
                                if (z) {
                                    if (iCartService == null) {
                                        Intrinsics.l("cartService");
                                        throw null;
                                    }
                                    dineoutCart = iCartService.getDineoutCart();
                                    if (dineoutCart != null) {
                                        iE = ((in.swiggy.android.docart.cart.a) dineoutCart).e(f0Var.c4());
                                    } else {
                                        iE = 0;
                                    }
                                    if (iE <= 0) {
                                        zJ = false;
                                    }
                                } else {
                                    if (iCartService == null) {
                                        Intrinsics.l("cartService");
                                        throw null;
                                    }
                                    zJ = iCartService.getCart().J(f0Var.c4());
                                }
                                fVar2 = f0Var.W;
                                if (fVar2 == null) {
                                    Intrinsics.l("flowUtil");
                                    throw null;
                                }
                                if (fVar2.b.b) {
                                    zD0 = zJ;
                                } else {
                                    iCartService2 = f0Var.H;
                                    if (iCartService2 == null) {
                                        Intrinsics.l("cartService");
                                        throw null;
                                    }
                                    zD0 = iCartService2.getCart().d0(menuItemInCart);
                                }
                                if (!zJ) {
                                    aVar.E(f0Var.c4(), f0Var.f43425g, menuItemInCart);
                                } else if (!zD0) {
                                    f0Var.Z.H(f0Var.c4(), 1, f0Var.d4(), f0Var.e4(), "", f0Var.f43425g);
                                }
                            } else {
                                f0Var.Z.H(f0Var.c4(), f0Var.D ? 1 : observableInt2.b, f0Var.d4(), f0Var.e4(), "", f0Var.f43425g);
                            }
                            aVar.y();
                            in.swiggy.android.analytics.interfaces.a aVarJ5 = f0Var.j4();
                            String strG4 = f0Var.g4();
                            if (Intrinsics.e(f0Var.z, "checkout") || f0Var.A) {
                                str = "add-item";
                            } else {
                                str = "update-item";
                            }
                            in.swiggy.android.analytics.gtm.c cVarF = aVarJ5.f(9999, strG4, "click-customization-half-card-item", str, f0.W3(f0Var, 5));
                            cVarF.getClass();
                            f0Var.j4().d(cVarF);
                            bVar = f0Var.f43429k;
                            if (bVar != null) {
                                bVar.a();
                                return;
                            }
                            return;
                        }
                        z2 = zW3;
                    }
                }
                if (z2) {
                    if (!f0Var.f43427i) {
                        if (f0Var.I) {
                            menuItemInCart = new MenuItemInCart();
                            menuItemInCart.v(f0Var.c4());
                            menuItemInCart.y(f0Var.d4());
                            menuItemInCart.z(f0Var.e4());
                            menuItemInCart.w("");
                            fVar = f0Var.W;
                            if (fVar == null) {
                                Intrinsics.l("flowUtil");
                                throw null;
                            }
                            z = fVar.b.b;
                            iCartService = f0Var.H;
                            if (z) {
                                if (iCartService == null) {
                                    Intrinsics.l("cartService");
                                    throw null;
                                }
                                dineoutCart = iCartService.getDineoutCart();
                                if (dineoutCart != null) {
                                    iE = ((in.swiggy.android.docart.cart.a) dineoutCart).e(f0Var.c4());
                                } else {
                                    iE = 0;
                                }
                                if (iE <= 0) {
                                    zJ = false;
                                }
                            } else {
                                if (iCartService == null) {
                                    Intrinsics.l("cartService");
                                    throw null;
                                }
                                zJ = iCartService.getCart().J(f0Var.c4());
                            }
                            fVar2 = f0Var.W;
                            if (fVar2 == null) {
                                Intrinsics.l("flowUtil");
                                throw null;
                            }
                            if (fVar2.b.b) {
                                zD0 = zJ;
                            } else {
                                iCartService2 = f0Var.H;
                                if (iCartService2 == null) {
                                    Intrinsics.l("cartService");
                                    throw null;
                                }
                                zD0 = iCartService2.getCart().d0(menuItemInCart);
                            }
                            if (!zJ) {
                                aVar.E(f0Var.c4(), f0Var.f43425g, menuItemInCart);
                            } else if (!zD0) {
                                f0Var.Z.H(f0Var.c4(), 1, f0Var.d4(), f0Var.e4(), "", f0Var.f43425g);
                            }
                        } else {
                            f0Var.Z.H(f0Var.c4(), f0Var.D ? 1 : observableInt2.b, f0Var.d4(), f0Var.e4(), "", f0Var.f43425g);
                        }
                    } else if (f0Var.I) {
                        menuItemInCart = new MenuItemInCart();
                        menuItemInCart.v(f0Var.c4());
                        menuItemInCart.y(f0Var.d4());
                        menuItemInCart.z(f0Var.e4());
                        menuItemInCart.w("");
                        fVar = f0Var.W;
                        if (fVar == null) {
                            Intrinsics.l("flowUtil");
                            throw null;
                        }
                        z = fVar.b.b;
                        iCartService = f0Var.H;
                        if (z) {
                            if (iCartService == null) {
                                Intrinsics.l("cartService");
                                throw null;
                            }
                            dineoutCart = iCartService.getDineoutCart();
                            if (dineoutCart != null) {
                                iE = ((in.swiggy.android.docart.cart.a) dineoutCart).e(f0Var.c4());
                            } else {
                                iE = 0;
                            }
                            if (iE <= 0) {
                                zJ = false;
                            }
                        } else {
                            if (iCartService == null) {
                                Intrinsics.l("cartService");
                                throw null;
                            }
                            zJ = iCartService.getCart().J(f0Var.c4());
                        }
                        fVar2 = f0Var.W;
                        if (fVar2 == null) {
                            Intrinsics.l("flowUtil");
                            throw null;
                        }
                        if (fVar2.b.b) {
                            zD0 = zJ;
                        } else {
                            iCartService2 = f0Var.H;
                            if (iCartService2 == null) {
                                Intrinsics.l("cartService");
                                throw null;
                            }
                            zD0 = iCartService2.getCart().d0(menuItemInCart);
                        }
                        if (!zJ) {
                            aVar.E(f0Var.c4(), f0Var.f43425g, menuItemInCart);
                        } else if (!zD0) {
                            f0Var.Z.H(f0Var.c4(), 1, f0Var.d4(), f0Var.e4(), "", f0Var.f43425g);
                        }
                    } else {
                        f0Var.Z.H(f0Var.c4(), f0Var.D ? 1 : observableInt2.b, f0Var.d4(), f0Var.e4(), "", f0Var.f43425g);
                    }
                    aVar.y();
                    in.swiggy.android.analytics.interfaces.a aVarJ6 = f0Var.j4();
                    String strG5 = f0Var.g4();
                    if (Intrinsics.e(f0Var.z, "checkout")) {
                        str = "add-item";
                    } else {
                        str = "add-item";
                    }
                    in.swiggy.android.analytics.gtm.c cVarF2 = aVarJ6.f(9999, strG5, "click-customization-half-card-item", str, f0.W3(f0Var, 5));
                    cVarF2.getClass();
                    f0Var.j4().d(cVarF2);
                    bVar = f0Var.f43429k;
                    if (bVar != null) {
                        bVar.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                ObservableBoolean observableBoolean = f0Var.c1;
                ObservableBoolean observableBoolean2 = f0Var.w;
                observableBoolean.f(!observableBoolean2.b);
                observableBoolean2.f(!observableBoolean2.b);
                boolean z4 = f0Var.c1.b;
                ObservableField observableField = f0Var.C0;
                if (z4) {
                    observableField.f(f0Var.f4().getString(in.swiggy.android.dish.j.customized_half_cut_hide_customized_items));
                } else {
                    observableField.f(f0Var.f4().getString(in.swiggy.android.dish.j.customized_half_cut_view_customized_items));
                }
                f0Var.U3(113);
                return;
        }
    }
}
