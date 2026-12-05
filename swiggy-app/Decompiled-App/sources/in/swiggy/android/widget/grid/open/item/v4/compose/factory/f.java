package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.widget.compose.kit.a2;
import in.swiggy.android.widget.compose.kit.x1;
import in.swiggy.android.widget.compose.kit.z1;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72518a;
    public final /* synthetic */ i b;

    public /* synthetic */ f(i iVar, int i2) {
        this.f72518a = i2;
        this.b = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00fd  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        PrebookInfo prebookInfo;
        switch (this.f72518a) {
            case 0:
                in.swiggy.android.imCart.operations.i iVar = (in.swiggy.android.imCart.operations.i) obj;
                i iVar2 = this.b;
                c0 c0Var = iVar2.f72524c;
                q0 q0Var = iVar2.f72529h;
                if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                    in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) iVar;
                    in.swiggy.android.imCart.data.l lVar = fVar.b;
                    boolean zH = i.h(iVar2, fVar.f52421a, fVar.f52426g);
                    IMProductWithAnalytics iMProductWithAnalytics = iVar2.f72523a;
                    if (zH) {
                        String overlayImageText = iMProductWithAnalytics.getItem().getOverlayImageText();
                        boolean zIsSwitchItem = lVar.f52274c.isSwitchItem();
                        boolean z = fVar.f52428i;
                        if (zIsSwitchItem && !StringsKt.T(overlayImageText) && (fVar.f52427h || z)) {
                            int i2 = in.swiggy.android.imCart.customisation.b.b.get();
                            if (z) {
                                i2++;
                            }
                            int i3 = i2;
                            in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = new in.swiggy.android.widget.instamart.item.kit.interfaces.c();
                            in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar2 = iVar2.v;
                            if (cVar2 != null) {
                                cVar2.a();
                            }
                            iVar2.v = cVar;
                            u1 u1Var = iVar2.s;
                            if (u1Var != null) {
                                u1Var.e(null);
                            }
                            iVar2.s = kotlinx.coroutines.n.w(iVar2.f72527f, null, null, new BaseGridOpenItemV4ComposeViewModel$handleSwitchItemAnimation$1(iVar2, i3, cVar, overlayImageText, null), 3);
                        }
                        if (q0Var.getValue() instanceof in.swiggy.android.widget.grid.open.item.v4.compose.kit.j) {
                            in.swiggy.android.imCart.u uVar = c0Var.b;
                            if (!lVar.f52275d) {
                                if (iVar2.x) {
                                    uVar.e(lVar.f52274c.getSpinId(), iVar2.w(), new b(iVar2, 1));
                                } else {
                                    InstamartProduct item = iMProductWithAnalytics.getItem();
                                    boolean z2 = ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) q0Var.getValue()).a() > 1;
                                    boolean zBooleanValue = ((Boolean) c0Var.o.getF87262a()).booleanValue();
                                    item.getClass();
                                    List<Variation> variations = item.getVariations();
                                    if (!variations.isEmpty() && ((z2 && zBooleanValue) || variations.size() > 1 || ((prebookInfo = ((Variation) CollectionsKt.U(variations)).getPrebookInfo()) != null && prebookInfo.getShowHalfCard()))) {
                                        uVar.f(null);
                                    } else {
                                        uVar.e(lVar.f52274c.getSpinId(), iVar2.w(), new b(iVar2, 1));
                                    }
                                }
                            }
                        }
                    }
                } else if (iVar instanceof in.swiggy.android.imCart.operations.e) {
                    in.swiggy.android.imCart.operations.e eVar = (in.swiggy.android.imCart.operations.e) iVar;
                    if (i.h(iVar2, eVar.f52417a, eVar.f52420e)) {
                        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar3 = iVar2.v;
                        if (cVar3 != null) {
                            cVar3.a();
                        }
                        iVar2.v = null;
                        u1 u1Var2 = iVar2.s;
                        if (u1Var2 != null) {
                            u1Var2.e(null);
                        }
                    }
                } else if (iVar instanceof in.swiggy.android.imCart.operations.d) {
                    in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar4 = iVar2.v;
                    if (cVar4 != null) {
                        cVar4.a();
                    }
                    iVar2.v = null;
                    u1 u1Var3 = iVar2.s;
                    if (u1Var3 != null) {
                        u1Var3.e(null);
                    }
                    if (q0Var.getValue() instanceof in.swiggy.android.widget.grid.open.item.v4.compose.kit.j) {
                        in.swiggy.android.imCart.u uVar2 = c0Var.b;
                        OfferCallout offerCalloutW = iVar2.w();
                        uVar2.b(offerCalloutW != null ? offerCalloutW.getOfferId() : null, iVar);
                    }
                }
                break;
            default:
                a2 a2Var = (a2) obj;
                x1 x1Var = a2Var instanceof x1 ? (x1) a2Var : null;
                i iVar3 = this.b;
                if (x1Var != null) {
                    i.p(iVar3, x1Var.f69997a, x1Var.b);
                }
                z1 z1Var = a2Var instanceof z1 ? (z1) a2Var : null;
                if (z1Var != null) {
                    com.airbnb.lottie.compose.a.B(z1Var.f70007a, iVar3.w, null);
                }
                break;
        }
        return Unit.f87273a;
    }
}
