package in.swiggy.android.compose.screen.host;

import android.graphics.Color;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuMatchHourCoordinator$observeMatchState$2 extends FunctionReferenceImpl implements Function1<in.swiggy.matchhours_kit.state.f, Unit> {
    /* JADX WARN: Code duplicated, block: B:59:0x012f  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strA;
        Object failure;
        Integer num;
        String strA2;
        List listE;
        in.swiggy.matchhours.state.a aVar;
        in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
        fVar.getClass();
        td tdVar = (td) this.receiver;
        in.swiggy.android.commons.utils.contextservice.c cVar = tdVar.f35647c;
        in.swiggy.matchhours.viewmodel.b bVar = tdVar.f35646a;
        aa aaVar = tdVar.b;
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.c cVar2 = tdVar.f35650f;
        if (cVar2 != null) {
            if (Intrinsics.e(cVar2.d(), IplFloatyWidget.FloatyType.FLOATY_TYPE_FOOD_DEALS.INSTANCE) && (aVar = bVar.s) != null && ((in.swiggy.matchhours.state.b) aVar).f85146g) {
                aaVar.b();
            } else {
                String strB = fVar.a().f85349g;
                if (strB == null && (strB = cVar2.b()) == null) {
                    strB = "";
                }
                if (tdVar.f35651g) {
                    in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                    strA = in.swiggy.android.commonsui.utils.dls.j.b(tdVar.f35648d, false, null, null, false, false, 511).b(com.google.android.play.core.appupdate.b.Q(24.0f, bVar2.f31949a), com.google.android.play.core.appupdate.b.Q(24.0f, bVar2.f31949a), strB);
                } else {
                    strA = in.swiggy.android.commons.utils.contextservice.c.a(tdVar.f35647c, strB, kotlin.collections.p0.e(new Pair("bannerId", fVar.a().f85353k)));
                }
                String str = strA;
                tdVar.f35651g = true;
                String strC = fVar.a().f85348f;
                if (strC == null) {
                    strC = cVar2.c();
                }
                if (strC == null || StringsKt.T(strC)) {
                    strC = null;
                }
                if (strC != null) {
                    try {
                        kotlin.k kVar = Result.b;
                        failure = Integer.valueOf(Color.parseColor(strC));
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    if (failure instanceof Result.Failure) {
                        failure = null;
                    }
                    num = (Integer) failure;
                } else {
                    num = null;
                }
                IplFloatyWidget.FloatyType floatyType = fVar.a().f85354l;
                if (floatyType == null || (strA2 = in.swiggy.matchhours.utils.b.a(floatyType)) == null) {
                    strA2 = "-";
                }
                MenuMatchHourCoordinator$showMatchHour$1 menuMatchHourCoordinator$showMatchHour$1 = new MenuMatchHourCoordinator$showMatchHour$1(0, bVar, in.swiggy.matchhours.viewmodel.b.class, "onTimesUpStateFinish", "onTimesUpStateFinish()V", 0);
                str.getClass();
                z9 z9Var = aaVar.o;
                if (z9Var == null) {
                    aaVar.b();
                } else {
                    String str2 = z9Var.f35988a;
                    Long l2 = fVar.a().f85347e;
                    if (l2 != null) {
                        long jLongValue = l2.longValue();
                        long jLongValue2 = ((((Number) z9Var.f35998l.invoke()).longValue() - z9Var.f35992f) / 1000) + z9Var.f35991e;
                        if (jLongValue <= jLongValue2 || jLongValue >= z9Var.f35989c) {
                            aaVar.b();
                        } else {
                            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar = fVar.a().b;
                            if (fVar instanceof in.swiggy.matchhours_kit.state.d) {
                                if (eVar != null) {
                                    listE = eVar.h();
                                } else {
                                    listE = null;
                                }
                            } else if (!(fVar instanceof in.swiggy.matchhours_kit.state.a) || eVar == null) {
                                listE = null;
                            } else {
                                listE = eVar.e();
                            }
                            if (listE == null) {
                                listE = EmptyList.f87280a;
                            }
                            List list = listE;
                            Long lC = eVar != null ? eVar.c() : null;
                            long jLongValue3 = lC != null ? lC.longValue() : 2L;
                            if (jLongValue3 < 0) {
                                jLongValue3 = 0;
                            }
                            long j2 = jLongValue3 * 1000;
                            List listM = eVar != null ? eVar.m() : null;
                            if (listM == null) {
                                listM = EmptyList.f87280a;
                            }
                            String strV = androidx.camera.camera2.internal.l.v(androidx.compose.ui.unit.a.o(jLongValue, "match|", str2, CLConstants.SALT_DELIMETER), CLConstants.SALT_DELIMETER, strA2);
                            String str3 = z9Var.b;
                            long jLongValue4 = ((Number) aaVar.f34639h.invoke()).longValue();
                            long j3 = z9Var.f35995i;
                            String str4 = strA2;
                            boolean z = z9Var.f35996j;
                            boolean z2 = z9Var.f35997k;
                            Function0 function0 = aaVar.f34639h;
                            Long l3 = lC;
                            long size = listM.size();
                            long jLongValue5 = l3 != null ? l3.longValue() : 0L;
                            aaVar.a(new x9(strV, str2, str3, jLongValue, jLongValue2, jLongValue4, j3, z, z2, str4, function0, new y9(list, listM, j2, size * (jLongValue5 >= 0 ? jLongValue5 : 0L) * 1000, str, num, menuMatchHourCoordinator$showMatchHour$1)));
                        }
                    } else {
                        aaVar.b();
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}
