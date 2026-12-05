package in.swiggy.android.dash.tracking;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dash.databinding.t;
import in.swiggy.android.dash.orderdetails.viewmodels.c0;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Card;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.DecoratedCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.ExtraLargeCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.LargeCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaCollectionCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.SmallCard;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41291a;
    public final /* synthetic */ n b;

    public /* synthetic */ j(n nVar, int i2) {
        this.f41291a = i2;
        this.b = nVar;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0107  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String text;
        Integer numB;
        int i2;
        int i3 = this.f41291a;
        int i4 = 0;
        n nVar = this.b;
        switch (i3) {
            case 0:
                TrackingService trackingService = nVar.H;
                if (trackingService.f41207c == null) {
                    trackingService.f41207c = BottomSheetBehavior.y(((t) trackingService.f41206a.t1()).A);
                }
                BottomSheetBehavior bottomSheetBehavior = trackingService.f41207c;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.L(4);
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.dash.tracking.cards.viewmodels.d dVar = (in.swiggy.android.dash.tracking.cards.viewmodels.d) obj;
                dVar.getClass();
                nVar.F.remove(dVar);
                return Unit.f87273a;
            case 2:
                String str = (String) obj;
                str.getClass();
                nVar.t(str);
                return Unit.f87273a;
            case 3:
                String str2 = (String) obj;
                str2.getClass();
                nVar.H.b(str2);
                return Unit.f87273a;
            case 4:
                String str3 = (String) obj;
                str3.getClass();
                nVar.t(str3);
                return Unit.f87273a;
            case 5:
                String str4 = (String) obj;
                str4.getClass();
                nVar.H.b(str4);
                return Unit.f87273a;
            case 6:
                String str5 = (String) obj;
                str5.getClass();
                nVar.t(str5);
                return Unit.f87273a;
            case 7:
                String str6 = (String) obj;
                str6.getClass();
                nVar.t(str6);
                return Unit.f87273a;
            case 8:
                String str7 = (String) obj;
                str7.getClass();
                nVar.t(str7);
                return Unit.f87273a;
            case 9:
                String str8 = (String) obj;
                str8.getClass();
                nVar.t(str8);
                return Unit.f87273a;
            case 10:
                List list = (List) obj;
                ObservableArrayList observableArrayList = nVar.F;
                observableArrayList.removeAll(nVar.G);
                list.getClass();
                int i5 = 0;
                for (Object obj2 : list) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        a0.p();
                        throw null;
                    }
                    Card card = (Card) obj2;
                    if (card instanceof SmallCard) {
                        observableArrayList.add(new in.swiggy.android.dash.tracking.cards.viewmodels.n((SmallCard) card, nVar.J, nVar.N, nVar.y, i5, nVar.u, nVar.J0));
                    } else if (card instanceof LargeCard) {
                        observableArrayList.add(new in.swiggy.android.dash.tracking.cards.viewmodels.h((LargeCard) card, nVar.J, nVar.N, nVar.y, i5, nVar.u));
                    } else if (card instanceof ExtraLargeCard) {
                        observableArrayList.add(new in.swiggy.android.dash.tracking.cards.viewmodels.g((ExtraLargeCard) card, nVar.J, nVar.N, nVar.y, i5, nVar.u));
                    } else if (card instanceof DecoratedCard) {
                        observableArrayList.add(new in.swiggy.android.dash.tracking.cards.viewmodels.f((DecoratedCard) card, nVar.J, nVar.N, nVar.y, i5, nVar.u));
                    } else if (card instanceof MediaCollectionCard) {
                        MediaCollectionCard mediaCollectionCard = (MediaCollectionCard) card;
                        in.swiggy.android.tejas.feature.tracking.b bVar = nVar.S;
                        String str9 = nVar.n;
                        in.swiggy.android.dash.tracking.cards.a aVar = nVar.J;
                        int i7 = i5;
                        in.swiggy.android.commons.utils.contextservice.c cVar = nVar.N;
                        in.swiggy.android.mvvm.services.k kVar = nVar.f40958m;
                        io.reactivex.disposables.a aVar2 = nVar.q;
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.y;
                        SharedPreferences sharedPreferences = nVar.u;
                        in.swiggy.android.analytics.newrelic.b bVar2 = nVar.z;
                        if (bVar2 == null) {
                            Intrinsics.l("newrelic");
                            throw null;
                        }
                        observableArrayList.add(new in.swiggy.android.dash.tracking.cards.viewmodels.j(mediaCollectionCard, bVar, str9, aVar, cVar, kVar, aVar2, aVar3, i7, sharedPreferences, bVar2));
                    } else {
                        continue;
                    }
                    observableArrayList.add(new c0(nVar.f40958m.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                    i5 = i6;
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.tejas.feature.tracking.model.consumable.c cVar2 = (in.swiggy.android.tejas.feature.tracking.model.consumable.c) obj;
                in.swiggy.android.dash.tracking.header.a aVar4 = nVar.I0;
                in.swiggy.android.tejas.feature.tracking.model.consumable.a aVarB = cVar2.b();
                boolean z = nVar.i0;
                TimelineResponseData timelineResponseData = nVar.P;
                ObservableFloat observableFloat = aVar4.f41283l;
                in.swiggy.android.analytics.interfaces.a aVar5 = aVar4.b;
                ObservableInt observableInt = aVar4.f41276e;
                in.swiggy.android.mvvm.services.k kVar2 = aVar4.f41273a;
                String strC = aVarB != null ? aVarB.c() : null;
                int iIntValue = (aVarB == null || (numB = aVarB.b()) == null) ? 0 : numB.intValue();
                aVar4.f41280i.f(kVar2.n(z ? in.swiggy.android.commonsui.ui.g.dimen_50dp : in.swiggy.android.commonsui.ui.g.dimen_16dp));
                if (iIntValue <= 0) {
                    observableInt.f(8);
                } else if (Intrinsics.e(strC != null ? Boolean.valueOf(!StringsKt.T(strC)) : null, Boolean.TRUE)) {
                    aVar4.f41277f.f(strC);
                    aVar4.f41278g.f(iIntValue + kVar2.j(in.swiggy.android.dash.k.eta_mins_plural, iIntValue));
                    aVar4.f41279h.f(com.facebook.appevents.internal.e.Q(aVarB != null ? aVarB.a() : null, kVar2.a(in.swiggy.android.dash.e.eta_default_bg)));
                    observableInt.f(0);
                } else {
                    observableInt.f(8);
                }
                in.swiggy.android.tejas.feature.tracking.model.network.c cVarD = aVarB != null ? aVarB.d() : null;
                ObservableField observableField = aVar4.f41274c;
                if (Intrinsics.e((cVarD == null || (text = cVarD.getText()) == null) ? null : Boolean.valueOf(!StringsKt.T(text)), Boolean.TRUE)) {
                    aVar4.f41281j.f(cVarD != null ? cVarD.getText() : null);
                    aVar4.f41282k.f(com.facebook.appevents.internal.e.Q(cVarD != null ? cVarD.getTextColor() : null, kVar2.a(com.swiggy.lynx.b.black)));
                    observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    aVar5.a(aVar5.q("store-track", "impression-badge", timelineResponseData != null ? timelineResponseData.getOrderId() : null, RegionUtil.REGION_STRING_NA, cVarD != null ? cVarD.getText() : null));
                } else {
                    observableFloat.f(kVar2.s(in.swiggy.android.commonsui.ui.g.dimen_12dp));
                    i4 = 8;
                }
                observableField.f(Integer.valueOf(i4));
                nVar.R.k(cVar2);
                return Unit.f87273a;
            default:
                for (Object obj3 : nVar.F) {
                    int i8 = i4 + 1;
                    if (i4 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.dash.c cVar3 = (in.swiggy.android.dash.c) obj3;
                    if (cVar3 instanceof in.swiggy.android.dash.tracking.cards.viewmodels.j) {
                        int i9 = nVar.X;
                        if (i4 > nVar.Y || i9 > i4) {
                            for (in.swiggy.android.dash.c cVar4 : ((in.swiggy.android.dash.tracking.cards.viewmodels.j) cVar3).f41255m) {
                                in.swiggy.android.dash.tracking.cards.viewmodels.m mVar = cVar4 instanceof in.swiggy.android.dash.tracking.cards.viewmodels.m ? (in.swiggy.android.dash.tracking.cards.viewmodels.m) cVar4 : null;
                                if (mVar != null) {
                                    mVar.f41261l.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
                                }
                            }
                        } else {
                            in.swiggy.android.dash.tracking.cards.viewmodels.j jVar = (in.swiggy.android.dash.tracking.cards.viewmodels.j) cVar3;
                            int i10 = jVar.s;
                            if (i10 != -1 && (i2 = jVar.u) != -1) {
                                jVar.e(jVar.r, i10, jVar.t, i2, jVar.v);
                            }
                        }
                    }
                    i4 = i8;
                }
                return Unit.f87273a;
        }
    }
}
