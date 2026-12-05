package in.swiggy.android.dash.timeline.list.viewModel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.PaymentInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import in.swiggy.android.tejas.feature.timeline.model.header.HeaderInfo;
import in.swiggy.android.tejas.feature.timeline.model.header.TimelineHeaderInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.k0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends b {
    public final String D;
    public final OrderInfo E;
    public final String F;
    public final int G;
    public final Function1 H;
    public in.swiggy.android.dash.tracking.map.a I;
    public in.swiggy.android.dash.timeline.k J;
    public in.swiggy.android.commons.utils.a K;
    public in.swiggy.android.repositories.interfaces.a L;
    public in.swiggy.android.analytics.interfaces.a M;
    public in.swiggy.android.tejas.feature.statusupdate.a N;
    public final ObservableField O;
    public final ObservableArrayList P;
    public final ArrayList Q;
    public final in.swiggy.android.dash.analytics.a R;
    public final l S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, OrderInfo orderInfo, HeaderInfo headerInfo, TimelineState timelineState, String str2, int i2, Function1 function1, Function1 function2) {
        TimelineHeaderInfo timelineHeader;
        super(timelineState, function2);
        timelineState.getClass();
        this.D = str;
        this.E = orderInfo;
        this.F = str2;
        this.G = i2;
        this.H = function1;
        this.O = new ObservableField(8);
        this.P = new ObservableArrayList();
        this.Q = new ArrayList();
        this.R = new in.swiggy.android.dash.analytics.a(str, orderInfo, defpackage.w.m(timelineState.getTitle(), " , ", (headerInfo == null || (timelineHeader = headerInfo.getTimelineHeader()) == null) ? null : timelineHeader.getTime()));
        this.S = new l(this, 0);
    }

    /* JADX WARN: Code duplicated, block: B:214:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    @Override // in.swiggy.android.dash.timeline.list.viewModel.b
    public final void d(in.swiggy.android.composer.feature.referral.ui.pop.a aVar) {
        String screenType;
        List uiComponents;
        z lVar;
        List listC;
        in.swiggy.android.mvvm.base.a jVar;
        in.swiggy.android.mvvm.base.a fVar;
        TimelineState timelineState;
        List uiComponents2;
        MetaInfo meta;
        PaymentInfo paymentInfo;
        super.d(aVar);
        TimelineState timelineState2 = this.x;
        if (timelineState2 == null || (screenType = timelineState2.getScreenType()) == null) {
            screenType = "";
        }
        if (!screenType.equals("TRACKING")) {
            OrderInfo orderInfo = this.E;
            if (Intrinsics.e(orderInfo != null ? orderInfo.getJobType() : null, OrderInfo.JOB_TYPE_INSTAMART)) {
                this.f40987k.f(8);
            } else if (Intrinsics.e(orderInfo != null ? orderInfo.getOrderType() : null, OrderInfo.ORDER_TYPE_DASH_BUY) && com.facebook.appevents.j.C(orderInfo.getIsBuyAnythingOder())) {
                this.f40987k.f(8);
            }
        }
        TimelineState timelineState3 = this.x;
        this.O.f(Integer.valueOf((timelineState3 == null || (meta = timelineState3.getMeta()) == null || (paymentInfo = meta.getPaymentInfo()) == null || !paymentInfo.getShowPaidStamp()) ? 8 : 0));
        ObservableArrayList<in.swiggy.android.dash.c> observableArrayList = this.P;
        boolean zIsEmpty = observableArrayList.isEmpty();
        ArrayList arrayList = this.Q;
        if (!zIsEmpty && !arrayList.isEmpty()) {
            TimelineState timelineState4 = this.x;
            if (timelineState4 != null && (uiComponents2 = timelineState4.getUiComponents()) != null) {
                List list = uiComponents2;
                ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (arrayList.contains((String) it.next())) {
                            arrayList2.add(Unit.f87273a);
                        }
                    }
                }
            }
            for (in.swiggy.android.dash.c cVar : observableArrayList) {
                if ((cVar instanceof z) && (timelineState = this.x) != null) {
                    ((z) cVar).e(timelineState);
                }
            }
            return;
        }
        arrayList.clear();
        TimelineState timelineState5 = this.x;
        if (timelineState5 != null && (uiComponents = timelineState5.getUiComponents()) != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = uiComponents.iterator();
            while (true) {
                Iterator it3 = it2;
                if (it2.hasNext()) {
                    ObservableArrayList observableArrayList2 = observableArrayList;
                    String str = (String) it3.next();
                    str.getClass();
                    ArrayList arrayList4 = arrayList;
                    TimelineState timelineState6 = this.x;
                    if (timelineState6 != null) {
                        switch (str) {
                            case "item_info":
                                jVar = new in.swiggy.android.dash.timeline.list.viewModel.component.j(timelineState6, c());
                                break;
                            case "text_label":
                                jVar = new in.swiggy.android.dash.timeline.list.viewModel.component.t(timelineState6, b());
                                break;
                            case "image_text_with_map_popover":
                                in.swiggy.android.commons.utils.contextservice.c cVarA = a();
                                in.swiggy.android.analytics.interfaces.a aVar2 = this.M;
                                if (aVar2 == null) {
                                    Intrinsics.l("swiggyEventHandler");
                                    throw null;
                                }
                                fVar = new in.swiggy.android.dash.timeline.list.viewModel.component.f(timelineState6, cVarA, aVar2, this.H, this.R, f(), b());
                                break;
                            case "image_collection_view":
                                jVar = new in.swiggy.android.dash.timeline.list.viewModel.component.c(timelineState6, c(), a());
                                break;
                            case "image_with_map_popover":
                                jVar = new in.swiggy.android.dash.timeline.list.viewModel.component.h(timelineState6, a(), c(), this.H);
                                break;
                            case "image_title_subtitle_overlay":
                                in.swiggy.android.commons.utils.contextservice.c cVarA2 = a();
                                in.swiggy.android.analytics.interfaces.a aVar3 = this.M;
                                if (aVar3 == null) {
                                    Intrinsics.l("swiggyEventHandler");
                                    throw null;
                                }
                                fVar = new in.swiggy.android.dash.timeline.list.viewModel.component.g(timelineState6, cVarA2, aVar3, this.H, this.R, f());
                                break;
                            case "text_gif":
                                jVar = new in.swiggy.android.dash.timeline.list.viewModel.component.r(timelineState6, a(), b());
                                break;
                            case "bill_view_items":
                                fVar = new in.swiggy.android.dash.timeline.list.viewModel.component.a(timelineState6, this.E, this.F, true, c(), a(), f(), b());
                                break;
                            case "text_de_call":
                                in.swiggy.android.commonsui.view.fonts.d dVarB = b();
                                in.swiggy.android.commonsFeature.utils.a aVar4 = this.f40979c;
                                if (aVar4 == null) {
                                    Intrinsics.l("deImageUtil");
                                    throw null;
                                }
                                jVar = new in.swiggy.android.dash.timeline.list.viewModel.component.q(timelineState6, dVarB, this.y, aVar4);
                                break;
                            case "payment_view":
                                in.swiggy.android.dash.timeline.k kVarF = f();
                                in.swiggy.android.repositories.interfaces.a aVar5 = this.L;
                                if (aVar5 == null) {
                                    Intrinsics.l(LogSubCategory.Action.USER);
                                    throw null;
                                }
                                in.swiggy.android.tejas.feature.statusupdate.a aVar6 = this.N;
                                if (aVar6 == null) {
                                    Intrinsics.l("orderStatusUpdateManager");
                                    throw null;
                                }
                                in.swiggy.android.analytics.interfaces.a aVar7 = this.M;
                                if (aVar7 == null) {
                                    Intrinsics.l("swiggyEventHandler");
                                    throw null;
                                }
                                fVar = new in.swiggy.android.dash.timeline.list.viewModel.component.o(timelineState6, this.D, this.E, this.G, this.F, kVarF, aVar5, aVar6, aVar7, c(), b());
                                break;
                            case "source-destination-info":
                                jVar = new in.swiggy.android.dash.timeline.list.viewModel.component.p(timelineState6);
                                break;
                            case "map_timeline":
                                in.swiggy.android.mvvm.services.k kVarC = c();
                                in.swiggy.android.commons.utils.contextservice.c cVarA3 = a();
                                in.swiggy.android.commons.utils.a aVar8 = this.K;
                                if (aVar8 == null) {
                                    Intrinsics.l("appBuildDetails");
                                    throw null;
                                }
                                in.swiggy.android.dash.tracking.map.a aVar9 = this.I;
                                if (aVar9 == null) {
                                    Intrinsics.l("mapService");
                                    throw null;
                                }
                                fVar = new in.swiggy.android.dash.timeline.list.viewModel.component.k(timelineState6, kVarC, cVarA3, aVar8, aVar9, this.H);
                                break;
                            case "view_options":
                                fVar = new in.swiggy.android.dash.timeline.list.viewModel.component.u(timelineState6, this.D, c(), a(), f());
                                break;
                            case "item_detail_view":
                                in.swiggy.android.commons.utils.contextservice.c cVarA4 = a();
                                in.swiggy.android.analytics.interfaces.a aVar10 = this.M;
                                if (aVar10 == null) {
                                    Intrinsics.l("swiggyEventHandler");
                                    throw null;
                                }
                                fVar = new in.swiggy.android.dash.timeline.list.viewModel.component.i(timelineState6, cVarA4, aVar10, b(), c(), this.R, f());
                                break;
                            case "text_label_center":
                                jVar = new in.swiggy.android.dash.timeline.list.viewModel.component.s(timelineState6, b());
                                break;
                            case "carousel_info":
                                jVar = new in.swiggy.android.dash.timeline.list.viewModel.component.d(timelineState6, a());
                                break;
                            case "bill_view":
                                fVar = new in.swiggy.android.dash.timeline.list.viewModel.component.a(timelineState6, this.E, this.F, false, c(), a(), f(), b());
                                break;
                            default:
                                jVar = null;
                                break;
                        }
                        jVar = fVar;
                    } else {
                        jVar = null;
                    }
                    if (jVar != null) {
                        arrayList3.add(jVar);
                    }
                    it2 = it3;
                    arrayList = arrayList4;
                    observableArrayList = observableArrayList2;
                } else {
                    ObservableArrayList observableArrayList3 = observableArrayList;
                    ArrayList arrayList5 = arrayList;
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj : arrayList3) {
                        if (((z) obj).d()) {
                            arrayList6.add(obj);
                        }
                    }
                    for (Iterator it4 = arrayList6.iterator(); it4.hasNext(); it4 = it4) {
                        arrayList5.add(((z) it4.next()).f41205a);
                    }
                    in.swiggy.android.mvvm.services.k kVarC2 = c();
                    List listJ = a0.j(new in.swiggy.android.dash.utils.a(new String[]{"view_options"}, new in.swiggy.android.dash.timeline.list.viewModel.component.l(kVarC2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp), 0, 30, false)), new in.swiggy.android.dash.utils.a(new String[]{"text_label_center"}, new in.swiggy.android.dash.timeline.list.viewModel.component.l(0, 0, 31, false)));
                    List listC2 = kotlin.collections.z.c(new in.swiggy.android.dash.utils.a(new String[]{"payment_view", "map_timeline", "image_title_subtitle_overlay"}, new in.swiggy.android.dash.timeline.list.viewModel.component.l(0, 0, 31, false)));
                    List listC3 = kotlin.collections.z.c(new in.swiggy.android.dash.utils.a(new String[]{"item_detail_view"}, new in.swiggy.android.dash.timeline.list.viewModel.component.l(0, kVarC2.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), 29, false)));
                    List listJ2 = a0.j(new in.swiggy.android.dash.utils.a(new String[]{in.swiggy.android.dash.timeline.list.b.a("bill_view_items", "text_label"), in.swiggy.android.dash.timeline.list.b.a("bill_view_items", "text_label_center"), in.swiggy.android.dash.timeline.list.b.a("bill_view_items", "text_gif"), in.swiggy.android.dash.timeline.list.b.a("bill_view_items", "payment_view")}, new in.swiggy.android.dash.timeline.list.viewModel.component.l(kVarC2.n(in.swiggy.android.commonsui.ui.g.dimen_10dp), 0, 26, true)), new in.swiggy.android.dash.utils.a(new String[]{in.swiggy.android.dash.timeline.list.b.a("view_options", "text_label"), in.swiggy.android.dash.timeline.list.b.a("view_options", "text_label_center"), in.swiggy.android.dash.timeline.list.b.a("view_options", "text_gif")}, new in.swiggy.android.dash.timeline.list.viewModel.component.l(kVarC2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp), kVarC2.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), 24, true)), new in.swiggy.android.dash.utils.a(new String[]{in.swiggy.android.dash.timeline.list.b.a("text_label", "item_detail_view"), in.swiggy.android.dash.timeline.list.b.a("text_gif", "item_detail_view"), in.swiggy.android.dash.timeline.list.b.a("text_de_call", "item_detail_view")}, new in.swiggy.android.dash.timeline.list.viewModel.component.l(true, kVarC2.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), kVarC2.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), kVarC2.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), kVarC2.n(in.swiggy.android.commonsui.ui.g.dimen_12dp))), new in.swiggy.android.dash.utils.a(new String[]{in.swiggy.android.dash.timeline.list.b.a("image_text_with_map_popover", "text_gif"), in.swiggy.android.dash.timeline.list.b.a("image_text_with_map_popover", "text_de_call"), in.swiggy.android.dash.timeline.list.b.a("image_with_map_popover", "text_gif"), in.swiggy.android.dash.timeline.list.b.a("image_with_map_popover", "text_de_call"), in.swiggy.android.dash.timeline.list.b.a("map_timeline", "text_gif"), in.swiggy.android.dash.timeline.list.b.a("map_timeline", "text_de_call")}, new in.swiggy.android.dash.timeline.list.viewModel.component.l(0, kVarC2.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), 25, false)));
                    in.swiggy.android.dash.timeline.list.a aVar11 = in.swiggy.android.dash.timeline.list.b.f40973a;
                    ArrayList arrayListJ0 = CollectionsKt.j0(kotlin.collections.z.c(aVar11), CollectionsKt.j0(arrayList6, kotlin.collections.z.c(aVar11)));
                    IntRange intRangeK = kotlin.ranges.r.k(0, arrayListJ0.size() - 1);
                    ArrayList<Pair> arrayList7 = new ArrayList(b0.q(intRangeK, 10));
                    Iterator it5 = intRangeK.iterator();
                    while (((kotlin.ranges.j) it5).f87490c) {
                        int iNextInt = ((k0) it5).nextInt();
                        arrayList7.add(new Pair(arrayListJ0.get(iNextInt), arrayListJ0.get(iNextInt + 1)));
                    }
                    ArrayList arrayList8 = new ArrayList();
                    for (Pair pair : arrayList7) {
                        z zVar = (z) pair.f87263a;
                        z zVar2 = (z) pair.b;
                        String str2 = zVar.f41205a;
                        String str3 = aVar11.f41205a;
                        if (str2.equals(str3)) {
                            lVar = (z) in.swiggy.android.widget.rxcards.viewmodels.rig.h.u(zVar2.f41205a, listJ);
                        } else if (str2.equals("item_detail_view") && zVar2.f41205a.equals(str3)) {
                            lVar = (z) in.swiggy.android.widget.rxcards.viewmodels.rig.h.u(str2, listC3);
                        } else {
                            if (zVar2.f41205a.equals(str3)) {
                                lVar = (in.swiggy.android.dash.timeline.list.viewModel.component.l) in.swiggy.android.widget.rxcards.viewmodels.rig.h.u(str2, listC2);
                                if (lVar == null) {
                                    lVar = new in.swiggy.android.dash.timeline.list.viewModel.component.l(0, kVarC2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp), 29, false);
                                }
                            } else {
                                lVar = (in.swiggy.android.dash.timeline.list.viewModel.component.l) in.swiggy.android.widget.rxcards.viewmodels.rig.h.u(in.swiggy.android.dash.timeline.list.b.a(str2, zVar2.f41205a), listJ2);
                                if (lVar == null) {
                                    lVar = new in.swiggy.android.dash.timeline.list.viewModel.component.l(0, kVarC2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp), 29, false);
                                }
                            }
                            if (lVar != null || (listC = a0.j(zVar, lVar)) == null) {
                                listC = kotlin.collections.z.c(zVar);
                            }
                            f0.u(listC, arrayList8);
                        }
                        if (lVar != null) {
                            listC = kotlin.collections.z.c(zVar);
                        } else {
                            listC = kotlin.collections.z.c(zVar);
                        }
                        f0.u(listC, arrayList8);
                    }
                    List listQ0 = CollectionsKt.q0(arrayList8, new IntRange(1, arrayList8.size() - 1, 1));
                    if (listQ0 != null) {
                        observableArrayList3.clear();
                        observableArrayList = observableArrayList3;
                        observableArrayList.addAll(listQ0);
                    } else {
                        observableArrayList = observableArrayList3;
                    }
                }
            }
        }
        if (observableArrayList.size() == 0) {
            this.v.f(8);
        }
    }

    public final in.swiggy.android.dash.timeline.k f() {
        in.swiggy.android.dash.timeline.k kVar = this.J;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("timelineFragmentService");
        throw null;
    }
}
