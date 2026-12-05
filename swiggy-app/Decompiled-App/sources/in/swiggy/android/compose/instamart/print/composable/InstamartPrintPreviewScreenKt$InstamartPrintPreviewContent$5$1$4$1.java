package in.swiggy.android.compose.instamart.print.composable;

import com.google.mlkit.common.MlKitException;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.instamart.print.viewmodel.PrintPreviewDialogState$Kind;
import in.swiggy.android.compose.instamart.print.viewmodel.a0;
import in.swiggy.android.compose.screen.host.u1;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:41:0x0101  */
    /* JADX WARN: Code duplicated, block: B:48:0x011d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0136  */
    /* JADX WARN: Code duplicated, block: B:60:0x014b  */
    /* JADX WARN: Code duplicated, block: B:78:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00c6 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.feature.print.model.k kVar;
        ArrayList arrayList;
        in.swiggy.android.tejas.feature.print.c cVarA;
        String strValueOf;
        String str;
        in.swiggy.android.tejas.feature.print.c cVarA2;
        String strValueOf2;
        String str2;
        in.swiggy.android.tejas.feature.print.c cVarA3;
        String strC;
        String str3;
        in.swiggy.android.tejas.feature.print.c cVarA4;
        String strE;
        String strC2;
        ArrayList arrayList2;
        in.swiggy.android.tejas.feature.print.a aVar;
        in.swiggy.android.imCart.data.l lVarB;
        in.swiggy.android.tejas.feature.print.c cVarA5;
        in.swiggy.android.compose.instamart.print.viewmodel.k kVar2 = (in.swiggy.android.compose.instamart.print.viewmodel.k) this.receiver;
        in.swiggy.android.mvvm.services.k kVar3 = kVar2.f33697g;
        in.swiggy.android.feature.print.c cVar = kVar2.f33694d;
        in.swiggy.android.feature.print.model.k kVar4 = cVar.f49717d;
        LinkedHashMap linkedHashMap = cVar.f49719f;
        if (kVar4 != null) {
            Integer intOrNull = StringsKt.toIntOrNull(in.swiggy.android.accounts.utils.b.r(kVar2.f33702l).getMaxPages());
            int iIntValue = intOrNull != null ? intOrNull.intValue() : MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;
            int iE = 0;
            for (in.swiggy.android.feature.print.model.j jVar : kVar4.b) {
                in.swiggy.android.tejas.feature.print.a aVar2 = (in.swiggy.android.tejas.feature.print.a) linkedHashMap.get(jVar.f49741a.b());
                iE += jVar.f49741a.e() * ((aVar2 == null || (cVarA5 = aVar2.a()) == null) ? 0 : cVarA5.b());
            }
            if (iE <= iIntValue) {
                kVar = cVar.f49717d;
                if (kVar != null) {
                    ArrayList<in.swiggy.android.feature.print.model.j> arrayList3 = kVar.b;
                    arrayList2 = new ArrayList();
                    for (in.swiggy.android.feature.print.model.j jVar2 : arrayList3) {
                        aVar = (in.swiggy.android.tejas.feature.print.a) linkedHashMap.get(jVar2.f49741a.b());
                        if (aVar != null) {
                            in.swiggy.android.feature.print.d dVar = kVar2.f33695e;
                            in.swiggy.android.tejas.print.data.o oVarD = jVar2.f49741a.d();
                            dVar.getClass();
                            lVarB = in.swiggy.android.feature.print.d.b(oVarD, aVar);
                        } else {
                            lVarB = null;
                        }
                        if (lVarB != null) {
                            arrayList2.add(lVarB);
                        }
                    }
                    ((in.swiggy.android.imCart.listeners.k) kVar2.X.getF87262a()).o(new in.swiggy.android.imCart.operations.g(arrayList2));
                }
                EventType eventType = EventType.CLICK;
                arrayList = new ArrayList();
                Collection<in.swiggy.android.tejas.feature.print.a> collectionValues = linkedHashMap.values();
                collectionValues.getClass();
                for (in.swiggy.android.tejas.feature.print.a aVar3 : collectionValues) {
                    Pair pair = new Pair("docID", aVar3.b());
                    Pair pair2 = new Pair("numOfPages", String.valueOf(aVar3.d()));
                    cVarA = aVar3.a();
                    if (cVarA != null || (strValueOf = String.valueOf(cVarA.b())) == null) {
                        strValueOf = "";
                        str = strValueOf;
                    } else {
                        str = "";
                    }
                    Pair pair3 = new Pair("totalCopies", strValueOf);
                    cVarA2 = aVar3.a();
                    if (cVarA2 != null || (strValueOf2 = String.valueOf(cVarA2.d())) == null) {
                        strValueOf2 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                    }
                    str2 = str;
                    Pair pair4 = new Pair("printBothSides", strValueOf2);
                    cVarA3 = aVar3.a();
                    if (cVarA3 != null || (strC = cVarA3.c()) == null) {
                        strC = str2;
                        str3 = strC;
                    } else {
                        str3 = str2;
                    }
                    Pair pair5 = new Pair("orientation", strC);
                    cVarA4 = aVar3.a();
                    if (cVarA4 != null || (strE = cVarA4.e()) == null) {
                        strE = str3;
                    }
                    try {
                        strC2 = kotlin.jvm.internal.m.t().c(p0.e(pair, pair2, pair3, pair4, pair5, new Pair("printType", strE)));
                        if (strC2 != null) {
                            arrayList.add(strC2);
                        }
                    } catch (Exception e2) {
                        w.h("InstamartPrintPreviewViewModel", e2.getMessage());
                    }
                }
                in.swiggy.android.compose.instamart.print.viewmodel.k.j4(kVar2, eventType, "click-add-to-cart", androidx.compose.ui.unit.a.q("docs", arrayList.toString()), 8);
                kVar2.s.f34619a.a(u1.f35670a);
            } else {
                String string = kVar3.getString(in.swiggy.android.print.v.page_limit_exceeded_title);
                q0 q0Var = kVar2.A;
                a0 a0Var = new a0(PrintPreviewDialogState$Kind.PAGE_LIMIT, string, kVar3.d(in.swiggy.android.print.v.page_limit_exceeded_warning, Integer.valueOf(iIntValue)), kVar3.getString(in.swiggy.android.print.v.ok_got_it_txt), (String) null, 48);
                q0Var.getClass();
                q0Var.l(null, a0Var);
                in.swiggy.android.compose.instamart.print.viewmodel.k.j4(kVar2, EventType.IMPRESSION, "impression-error-popup", p0.g(new Pair("errorType", "compliance"), new Pair(EntityTileTextContainer.TITLE, string)), 8);
            }
        } else {
            kVar = cVar.f49717d;
            if (kVar != null) {
                ArrayList<in.swiggy.android.feature.print.model.j> arrayList4 = kVar.b;
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    aVar = (in.swiggy.android.tejas.feature.print.a) linkedHashMap.get(jVar2.f49741a.b());
                    if (aVar != null) {
                        in.swiggy.android.feature.print.d dVar2 = kVar2.f33695e;
                        in.swiggy.android.tejas.print.data.o oVarD2 = jVar2.f49741a.d();
                        dVar2.getClass();
                        lVarB = in.swiggy.android.feature.print.d.b(oVarD2, aVar);
                    } else {
                        lVarB = null;
                    }
                    if (lVarB != null) {
                        arrayList2.add(lVarB);
                    }
                }
                ((in.swiggy.android.imCart.listeners.k) kVar2.X.getF87262a()).o(new in.swiggy.android.imCart.operations.g(arrayList2));
            }
            EventType eventType2 = EventType.CLICK;
            arrayList = new ArrayList();
            Collection<in.swiggy.android.tejas.feature.print.a> collectionValues2 = linkedHashMap.values();
            collectionValues2.getClass();
            while (r3.hasNext()) {
                Pair pair6 = new Pair("docID", aVar3.b());
                Pair pair7 = new Pair("numOfPages", String.valueOf(aVar3.d()));
                cVarA = aVar3.a();
                if (cVarA != null) {
                    strValueOf = "";
                    str = strValueOf;
                } else {
                    strValueOf = "";
                    str = strValueOf;
                }
                Pair pair8 = new Pair("totalCopies", strValueOf);
                cVarA2 = aVar3.a();
                if (cVarA2 != null) {
                    strValueOf2 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                } else {
                    strValueOf2 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                str2 = str;
                Pair pair9 = new Pair("printBothSides", strValueOf2);
                cVarA3 = aVar3.a();
                if (cVarA3 != null) {
                    strC = str2;
                    str3 = strC;
                } else {
                    strC = str2;
                    str3 = strC;
                }
                Pair pair10 = new Pair("orientation", strC);
                cVarA4 = aVar3.a();
                if (cVarA4 != null) {
                    strE = str3;
                } else {
                    strE = str3;
                }
                strC2 = kotlin.jvm.internal.m.t().c(p0.e(pair6, pair7, pair8, pair9, pair10, new Pair("printType", strE)));
                if (strC2 != null) {
                    arrayList.add(strC2);
                }
            }
            in.swiggy.android.compose.instamart.print.viewmodel.k.j4(kVar2, eventType2, "click-add-to-cart", androidx.compose.ui.unit.a.q("docs", arrayList.toString()), 8);
            kVar2.s.f34619a.a(u1.f35670a);
        }
        return Unit.f87273a;
    }
}
