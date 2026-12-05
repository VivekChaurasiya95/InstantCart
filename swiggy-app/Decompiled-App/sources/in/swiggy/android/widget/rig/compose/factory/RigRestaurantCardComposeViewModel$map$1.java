package in.swiggy.android.widget.rig.compose.factory;

import android.content.SharedPreferences;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.rig.compose.kit.c1;
import in.swiggy.android.widget.rig.compose.kit.d1;
import in.swiggy.android.widget.rig.compose.kit.s0;
import in.swiggy.android.widget.rig.compose.kit.t0;
import in.swiggy.android.widget.rig.compose.kit.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RigRestaurantCardComposeViewModel$map$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.rig.compose.kit.n, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        io.reactivex.disposables.b bVar;
        in.swiggy.android.widget.rig.compose.kit.n nVar = (in.swiggy.android.widget.rig.compose.kit.n) obj;
        nVar.getClass();
        final b0 b0Var = (b0) this.receiver;
        kotlinx.coroutines.flow.q0 q0Var = b0Var.H;
        if (!b0Var.B && ((Boolean) b0Var.o.invoke()).booleanValue()) {
            if (nVar.equals(v0.f77826a)) {
                b0Var.A();
            } else if (nVar instanceof d1) {
                float fC = kotlin.ranges.r.c(((d1) nVar).f77679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                if (b0Var.x != fC) {
                    b0Var.x = fC;
                    if (fC < 0.05f) {
                        b0Var.g();
                    }
                    if (fC < 1.0f) {
                        io.reactivex.disposables.b bVar2 = b0Var.G;
                        if (bVar2 != null) {
                            bVar2.dispose();
                        }
                        b0Var.G = null;
                        b0Var.z = c0.a(b0Var.z, false, false, false, null, null, 7);
                    }
                    b0Var.h();
                }
                if (fC >= 1.0f) {
                    b0Var.A();
                    if (Intrinsics.e(b0Var.q, "food-page") && b0Var.z.f77469d == null && ((bVar = b0Var.G) == null || bVar.isDisposed())) {
                        Object value = q0Var.getValue();
                        value.getClass();
                        if (((c1) value).f77664h.f77734a) {
                            io.reactivex.disposables.b bVarC = b0Var.n.c(new Runnable() { // from class: in.swiggy.android.widget.rig.compose.factory.w
                                /* JADX WARN: Code duplicated, block: B:28:0x0054 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:16:0x0039, B:18:0x0041, B:20:0x0047, B:28:0x0054), top: B:56:0x0039 }] */
                                /* JADX WARN: Code duplicated, block: B:47:0x00a3  */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    y yVar;
                                    in.swiggy.android.apputils.models.h tooltipData;
                                    Object failure;
                                    int i2;
                                    String tooltipText;
                                    b0 b0Var2 = b0Var;
                                    b0Var2.G = null;
                                    if (b0Var2.B || !((Boolean) b0Var2.o.invoke()).booleanValue() || b0Var2.x < 1.0f || b0Var2.z.f77468c) {
                                        return;
                                    }
                                    SharedPreferences sharedPreferences = b0Var2.f77460h;
                                    in.swiggy.android.widget.restaurant.commons.services.i iVar = b0Var2.f77459g;
                                    in.swiggy.android.apputils.models.a aVarA = iVar.a();
                                    if (aVarA == null || (tooltipData = aVarA.getTooltipData()) == null) {
                                        yVar = null;
                                    } else {
                                        try {
                                            kotlin.k kVar = Result.b;
                                            in.swiggy.android.apputils.models.b bVarB = iVar.b();
                                            if (bVarB == null || (tooltipText = bVarB.getTooltipText()) == null) {
                                                failure = tooltipData.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String();
                                            } else {
                                                String str = tooltipText.length() > 0 ? tooltipText : null;
                                                if (str != null) {
                                                    failure = str;
                                                } else {
                                                    failure = tooltipData.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String();
                                                }
                                            }
                                        } catch (Throwable th) {
                                            kotlin.k kVar2 = Result.b;
                                            failure = new Result.Failure(th);
                                        }
                                        boolean z = failure instanceof Result.Failure;
                                        Object obj2 = failure;
                                        if (z) {
                                            obj2 = null;
                                        }
                                        String str2 = (String) obj2;
                                        if (str2 == null) {
                                            yVar = null;
                                        } else {
                                            if (StringsKt.T(str2)) {
                                                str2 = null;
                                            }
                                            if (str2 == null || (i2 = sharedPreferences.getInt("is_tooltip_shown_freq", 0)) >= tooltipData.getFrequency() || in.swiggy.android.widget.restaurant.commons.services.i.n) {
                                                yVar = null;
                                            } else {
                                                sharedPreferences.edit().putInt("is_tooltip_shown_freq", i2 + 1).apply();
                                                in.swiggy.android.widget.restaurant.commons.services.i.n = true;
                                                yVar = new y(str2, tooltipData.getDuration() * 1000);
                                            }
                                        }
                                    }
                                    if (yVar != null) {
                                        b0Var2.z = c0.a(b0Var2.z, false, false, false, yVar.f77593a, Long.valueOf(yVar.b), 7);
                                        b0Var2.h();
                                        in.swiggy.android.analytics.interfaces.a aVar = b0Var2.f77461i;
                                        String str3 = b0Var2.q;
                                        AnalyticsData analyticsData = b0Var2.b;
                                        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
                                        if (extraData == null) {
                                            extraData = kotlin.collections.p0.c();
                                        }
                                        aVar.a(aVar.s(str3, "impression-explicit-tooltip", "-", 9999, "explicit icon", extraData));
                                    }
                                }
                            }, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, TimeUnit.MILLISECONDS);
                            b0Var.v.b(bVarC);
                            b0Var.G = bVarC;
                        }
                    }
                }
            } else if (nVar instanceof in.swiggy.android.widget.rig.compose.kit.z) {
                b0Var.v(((in.swiggy.android.widget.rig.compose.kit.z) nVar).f77851a);
            } else if (nVar instanceof t0) {
                t0 t0Var = (t0) nVar;
                Restaurant restaurant = b0Var.p;
                Object value2 = q0Var.getValue();
                value2.getClass();
                List list = ((c1) value2).f77663g.f77822a;
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((s0) it.next()).f77800a);
                }
                Set setI0 = CollectionsKt.I0(arrayList);
                Set setI1 = CollectionsKt.I0(t0Var.f77807a);
                ListBuilder listBuilderB = kotlin.collections.z.b();
                if (!setI0.isEmpty() && CollectionsKt.Y(setI1, setI0).isEmpty()) {
                    listBuilderB.add("offers");
                }
                if (restaurant.isPromoted && !t0Var.f77808c) {
                    listBuilderB.add("AdTag");
                }
                ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
                if (restaurant.q() && !listBuilderA.isEmpty()) {
                    in.swiggy.android.apputils.usecase.d dVar = b0Var.f77463k;
                    String str = restaurant.mId;
                    str.getClass();
                    String str2 = restaurant.mName;
                    str2.getClass();
                    dVar.b(new in.swiggy.android.apputils.usecase.c(str, str2, restaurant.isPromoted, listBuilderA, b0Var.f77456d, b0Var.u.getWidgetId(), "RestaurantItemViewModel"));
                }
            }
        }
        return Unit.f87273a;
    }
}
