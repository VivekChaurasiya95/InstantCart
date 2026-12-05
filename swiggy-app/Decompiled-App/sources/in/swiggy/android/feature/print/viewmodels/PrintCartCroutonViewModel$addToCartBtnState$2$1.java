package in.swiggy.android.feature.print.viewmodels;

import com.google.mlkit.common.MlKitException;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PrintCartCroutonViewModel$addToCartBtnState$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX WARN: Code duplicated, block: B:100:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:40:0x0100  */
    /* JADX WARN: Code duplicated, block: B:46:0x011b  */
    /* JADX WARN: Code duplicated, block: B:49:0x013c  */
    /* JADX WARN: Code duplicated, block: B:53:0x016a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0180  */
    /* JADX WARN: Code duplicated, block: B:63:0x0193  */
    /* JADX WARN: Code duplicated, block: B:79:0x01de  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01b6 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.feature.print.model.k kVar;
        in.swiggy.android.feature.print.b bVar;
        HashMap map;
        ArrayList arrayList;
        in.swiggy.android.feature.print.b bVar2;
        in.swiggy.android.tejas.feature.print.c cVarA;
        String str;
        String strValueOf;
        in.swiggy.android.tejas.feature.print.c cVarA2;
        String strValueOf2;
        in.swiggy.android.tejas.feature.print.c cVarA3;
        String strC;
        in.swiggy.android.tejas.feature.print.c cVarA4;
        String strC2;
        String strE;
        ArrayList arrayList2;
        in.swiggy.android.tejas.feature.print.a aVar;
        in.swiggy.android.imCart.data.l lVarB;
        in.swiggy.android.tejas.feature.print.c cVarA5;
        p pVar = (p) this.receiver;
        in.swiggy.android.feature.print.c cVar = pVar.f49819d;
        in.swiggy.android.feature.print.model.k kVar2 = pVar.q;
        if (kVar2 == null) {
            kVar = pVar.q;
            if (kVar != null) {
                ArrayList<in.swiggy.android.feature.print.model.j> arrayList3 = kVar.b;
                arrayList2 = new ArrayList();
                for (in.swiggy.android.feature.print.model.j jVar : arrayList3) {
                    aVar = (in.swiggy.android.tejas.feature.print.a) cVar.f49719f.get(jVar.f49741a.b());
                    if (aVar != null) {
                        lVarB = null;
                    } else {
                        if (pVar.f49820e != null) {
                            Intrinsics.l("printDataParser");
                            throw null;
                        }
                        lVarB = in.swiggy.android.feature.print.d.b(jVar.f49741a.d(), aVar);
                    }
                    if (lVarB != null) {
                        arrayList2.add(lVarB);
                    }
                }
                ((in.swiggy.android.imCart.listeners.k) pVar.t.getF87262a()).o(new in.swiggy.android.imCart.operations.g(arrayList2));
            }
            bVar = pVar.f49827l;
            if (bVar != null) {
                Intrinsics.l("printActionsImpl");
                throw null;
            }
            EventType eventType = EventType.CLICK;
            map = new HashMap();
            arrayList = new ArrayList();
            Collection<in.swiggy.android.tejas.feature.print.a> collectionValues = cVar.f49719f.values();
            collectionValues.getClass();
            for (in.swiggy.android.tejas.feature.print.a aVar2 : collectionValues) {
                map.put("docID", aVar2.b());
                map.put("numOfPages", String.valueOf(aVar2.d()));
                cVarA = aVar2.a();
                str = "";
                if (cVarA != null || (strValueOf = String.valueOf(cVarA.b())) == null) {
                    strValueOf = "";
                }
                map.put("totalCopies", strValueOf);
                cVarA2 = aVar2.a();
                if (cVarA2 != null || (strValueOf2 = String.valueOf(cVarA2.d())) == null) {
                    strValueOf2 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                map.put("printBothSides", strValueOf2);
                cVarA3 = aVar2.a();
                if (cVarA3 != null || (strC = cVarA3.c()) == null) {
                    strC = "";
                }
                map.put("orientation", strC);
                cVarA4 = aVar2.a();
                if (cVarA4 != null && (strE = cVarA4.e()) != null) {
                    str = strE;
                }
                map.put("printType", str);
                try {
                    strC2 = kotlin.jvm.internal.m.t().c(map);
                    if (strC2 != null) {
                        arrayList.add(strC2);
                    }
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.h("PrintCartCroutonViewModel", e2.getMessage());
                }
            }
            in.swiggy.android.feature.print.b.d(bVar, eventType, "store-menu-print-customize-instamart", "click-add-to-cart", androidx.compose.ui.unit.a.q("docs", arrayList.toString()), 8);
            bVar2 = pVar.f49827l;
            if (bVar2 != null) {
                Intrinsics.l("printActionsImpl");
                throw null;
            }
            bVar2.a();
        } else {
            IFeatureFlags iFeatureFlags = pVar.f49825j;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            Integer intOrNull = StringsKt.toIntOrNull(in.swiggy.android.accounts.utils.b.r(iFeatureFlags).getMaxPages());
            int iIntValue = intOrNull != null ? intOrNull.intValue() : MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;
            Iterator it = kVar2.b.iterator();
            int iE = 0;
            while (it.hasNext()) {
                in.swiggy.android.tejas.print.data.i iVar = ((in.swiggy.android.feature.print.model.j) it.next()).f49741a;
                in.swiggy.android.tejas.feature.print.a aVar3 = (in.swiggy.android.tejas.feature.print.a) cVar.f49719f.get(iVar.b());
                iE += iVar.e() * ((aVar3 == null || (cVarA5 = aVar3.a()) == null) ? 0 : cVarA5.b());
            }
            if (iE > iIntValue) {
                String string = pVar.R3().getString(in.swiggy.android.print.v.page_limit_exceeded_title);
                String string2 = pVar.R3().getString(in.swiggy.android.print.v.ok_got_it_txt);
                in.swiggy.android.feature.print.b bVar3 = pVar.f49827l;
                if (bVar3 == null) {
                    Intrinsics.l("printActionsImpl");
                    throw null;
                }
                bVar3.e(string, pVar.R3().d(in.swiggy.android.print.v.page_limit_exceeded_warning, Integer.valueOf(iIntValue)), string2, null, new o(bVar3, string, string2, 0), null);
                in.swiggy.android.feature.print.b.d(bVar3, EventType.IMPRESSION, "store-menu-print-customize-instamart", "impression-error-popup", p0.g(new Pair("errorType", "compliance"), new Pair(EntityTileTextContainer.TITLE, string)), 8);
            } else {
                kVar = pVar.q;
                if (kVar != null) {
                    ArrayList<in.swiggy.android.feature.print.model.j> arrayList4 = kVar.b;
                    arrayList2 = new ArrayList();
                    while (r1.hasNext()) {
                        aVar = (in.swiggy.android.tejas.feature.print.a) cVar.f49719f.get(jVar.f49741a.b());
                        if (aVar != null) {
                            lVarB = null;
                        } else {
                            if (pVar.f49820e != null) {
                                Intrinsics.l("printDataParser");
                                throw null;
                            }
                            lVarB = in.swiggy.android.feature.print.d.b(jVar.f49741a.d(), aVar);
                        }
                        if (lVarB != null) {
                            arrayList2.add(lVarB);
                        }
                    }
                    ((in.swiggy.android.imCart.listeners.k) pVar.t.getF87262a()).o(new in.swiggy.android.imCart.operations.g(arrayList2));
                }
                bVar = pVar.f49827l;
                if (bVar != null) {
                    Intrinsics.l("printActionsImpl");
                    throw null;
                }
                EventType eventType2 = EventType.CLICK;
                map = new HashMap();
                arrayList = new ArrayList();
                Collection<in.swiggy.android.tejas.feature.print.a> collectionValues2 = cVar.f49719f.values();
                collectionValues2.getClass();
                while (r5.hasNext()) {
                    map.put("docID", aVar2.b());
                    map.put("numOfPages", String.valueOf(aVar2.d()));
                    cVarA = aVar2.a();
                    str = "";
                    if (cVarA != null) {
                        strValueOf = "";
                    } else {
                        strValueOf = "";
                    }
                    map.put("totalCopies", strValueOf);
                    cVarA2 = aVar2.a();
                    if (cVarA2 != null) {
                        strValueOf2 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                    } else {
                        strValueOf2 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                    }
                    map.put("printBothSides", strValueOf2);
                    cVarA3 = aVar2.a();
                    if (cVarA3 != null) {
                        strC = "";
                    } else {
                        strC = "";
                    }
                    map.put("orientation", strC);
                    cVarA4 = aVar2.a();
                    if (cVarA4 != null) {
                        str = strE;
                    }
                    map.put("printType", str);
                    strC2 = kotlin.jvm.internal.m.t().c(map);
                    if (strC2 != null) {
                        arrayList.add(strC2);
                    }
                }
                in.swiggy.android.feature.print.b.d(bVar, eventType2, "store-menu-print-customize-instamart", "click-add-to-cart", androidx.compose.ui.unit.a.q("docs", arrayList.toString()), 8);
                bVar2 = pVar.f49827l;
                if (bVar2 != null) {
                    Intrinsics.l("printActionsImpl");
                    throw null;
                }
                bVar2.a();
            }
        }
        return Unit.f87273a;
    }
}
