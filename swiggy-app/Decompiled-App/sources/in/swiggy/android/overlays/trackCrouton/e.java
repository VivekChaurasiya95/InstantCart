package in.swiggy.android.overlays.trackCrouton;

import com.swiggy.platform.shared.marketplace.v2.BusinessLine;
import defpackage.w;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.overlays.h;
import in.swiggy.android.overlays.i;
import in.swiggy.android.overlays.j;
import in.swiggy.android.overlays.k;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonOrderStatus;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f61470a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.overlays.trackCrouton.analytics.a f61471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f61472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CoroutineContext f61473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CoroutineContext f61474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f61475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.croutonFramework.a f61476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f61477i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q0 f61478j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f61479k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.overlays.trackCrouton.logs.e f61480l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f f61481m;
    public in.swiggy.android.overlays.trackCrouton.dataSource.a n;
    public Map o;
    public u1 p;

    public e(dagger.a aVar, i iVar, in.swiggy.android.overlays.trackCrouton.analytics.a aVar2, Function1 function1, boolean z, in.swiggy.android.croutonFramework.a aVar3, int i2) {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
        kotlinx.coroutines.android.d dVar2 = m.f88127a;
        int i3 = 0;
        boolean z2 = (i2 & 64) != 0 ? false : z;
        aVar.getClass();
        dVar.getClass();
        dVar2.getClass();
        this.f61470a = aVar;
        this.b = iVar;
        this.f61471c = aVar2;
        this.f61472d = function1;
        this.f61473e = dVar;
        this.f61474f = dVar2;
        this.f61475g = z2;
        this.f61476h = aVar3;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new j(false));
        this.f61477i = q0VarA;
        this.f61478j = q0VarA;
        this.f61479k = LazyKt.lazy(new b(this, i3));
        z zVar = in.swiggy.android.commons.utils.f.b().getDefault();
        zVar.getClass();
        this.f61480l = new in.swiggy.android.overlays.trackCrouton.logs.e(zVar);
        this.f61481m = new f(false, false, false, "", false, false, false, false, false, false);
        this.o = p0.c();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:85:0x0240  */
    /* JADX WARN: Code duplicated, block: B:88:0x024b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final e eVar, final in.swiggy.android.overlays.trackCrouton.dataSource.a aVar) {
        int i2;
        int iIntValue;
        boolean z;
        Pair pair;
        Integer numD;
        Icon icon;
        String str;
        Integer intOrNull;
        int i3;
        List listSplit$default;
        eVar.getClass();
        BusinessLine businessLine = aVar.f61463g;
        String str2 = aVar.f61469m;
        LinearGradientWithOrientation linearGradientWithOrientation = aVar.f61468l;
        CroutonOrderStatus croutonOrderStatus = aVar.f61462f;
        String str3 = aVar.f61460d;
        String str4 = aVar.f61458a;
        String str5 = aVar.f61465i;
        String str6 = aVar.f61459c;
        String string = aVar.b;
        if (Intrinsics.e(businessLine.getId(), "FOOD")) {
            i iVar = eVar.b;
            if (StringsKt.T(string)) {
                switch (str5.hashCode()) {
                    case -1431725382:
                        if (str5.equals("picked_up")) {
                            string = iVar.getString(n.track_order_picked_up);
                        }
                        break;
                    case -804109473:
                        if (str5.equals("confirmed")) {
                            string = iVar.getString(n.track_order_received);
                        }
                        break;
                    case -242327420:
                        if (str5.equals(Order.ORDER_STATUS_DELIVERED)) {
                            string = iVar.getString(n.track_order_delivered);
                        }
                        break;
                    case 96784904:
                        if (str5.equals("error")) {
                            string = iVar.getString(h.track_crouton_other_error);
                        }
                        break;
                    case 422194963:
                        if (str5.equals(Order.ORDER_STATUS_PROCESSING)) {
                            string = iVar.getString(n.track_order_received);
                        }
                        break;
                    case 476588369:
                        if (str5.equals("cancelled")) {
                            string = iVar.getString(n.track_order_cancelled);
                        }
                        break;
                }
            }
            if (!StringsKt.T(string)) {
                in.swiggy.android.overlays.trackCrouton.ui.a aVarB = eVar.b();
                aVarB.getClass();
                str4.getClass();
                in.swiggy.android.overlays.trackCrouton.ui.b bVarB = aVarB.b(str4);
                in.swiggy.android.utils.toolargetool.d.R(bVarB, string);
                aVarB.g(bVarB, str4);
            }
            if (!StringsKt.T(Intrinsics.e(str5, "error") ? com.bumptech.glide.d.e0(str6) ? w.m(str6, ". ", iVar.getString(h.track_error_message)) : iVar.getString(h.track_error_message) : str6)) {
                in.swiggy.android.overlays.trackCrouton.ui.a aVarB2 = eVar.b();
                aVarB2.getClass();
                str4.getClass();
                str6.getClass();
                in.swiggy.android.overlays.trackCrouton.ui.b bVarB2 = aVarB2.b(str4);
                in.swiggy.android.utils.toolargetool.d.P(bVarB2, str6);
                aVarB2.g(bVarB2, str4);
            }
            if (str3 != null) {
                i3 = 0;
                listSplit$default = StringsKt__StringsKt.split$default(str3, new String[]{" "}, false, 0, 6, null);
            } else {
                i3 = 0;
                listSplit$default = null;
            }
            Pair pair2 = (listSplit$default == null || listSplit$default.size() < 2) ? new Pair("", "") : new Pair(listSplit$default.get(i3), listSplit$default.get(1));
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB3 = eVar.b();
            aVarB3.getClass();
            str4.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB3 = aVarB3.b(str4);
            in.swiggy.android.utils.toolargetool.d.U(bVarB3, pair2);
            aVarB3.g(bVarB3, str4);
            Integer numD2 = d(aVar);
            if (numD2 == null) {
                numD2 = c(str5);
            }
            boolean zE = Intrinsics.e(str5, "cancelled");
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB4 = eVar.b();
            aVarB4.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB4 = aVarB4.b(str4);
            in.swiggy.android.utils.toolargetool.d.T(bVarB4, numD2);
            aVarB4.g(bVarB4, str4);
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB5 = eVar.b();
            aVarB5.getClass();
            croutonOrderStatus.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB5 = aVarB5.b(str4);
            in.swiggy.android.utils.toolargetool.d.O(bVarB5, croutonOrderStatus, zE, false);
            aVarB5.g(bVarB5, str4);
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB6 = eVar.b();
            aVarB6.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB6 = aVarB6.b(str4);
            in.swiggy.android.utils.toolargetool.d.N(bVarB6, linearGradientWithOrientation);
            aVarB6.g(bVarB6, str4);
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB7 = eVar.b();
            icon = Intrinsics.e(str2, "undo_12") ? Icon.UNDO_12DP : null;
            aVarB7.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB7 = aVarB7.b(str4);
            in.swiggy.android.utils.toolargetool.d.S(bVarB7, icon);
            aVarB7.g(bVarB7, str4);
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB8 = eVar.b();
            final int i4 = 0;
            Function1 function1 = new Function1(eVar) { // from class: in.swiggy.android.overlays.trackCrouton.a
                public final /* synthetic */ e b;

                {
                    this.b = eVar;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = i4;
                    int iIntValue2 = ((Integer) obj).intValue();
                    switch (i5) {
                        case 0:
                            this.b.i(iIntValue2, aVar);
                            break;
                        case 1:
                            this.b.h(iIntValue2, aVar);
                            break;
                        case 2:
                            this.b.i(iIntValue2, aVar);
                            break;
                        default:
                            this.b.h(iIntValue2, aVar);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            aVarB8.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB8 = aVarB8.b(str4);
            in.swiggy.android.utils.toolargetool.d.M(bVarB8, new in.swiggy.android.feature.collection.compose.b(28, aVarB8, str4, function1));
            aVarB8.g(bVarB8, str4);
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB9 = eVar.b();
            final int i5 = 1;
            Function1 function2 = new Function1(eVar) { // from class: in.swiggy.android.overlays.trackCrouton.a
                public final /* synthetic */ e b;

                {
                    this.b = eVar;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i6 = i5;
                    int iIntValue2 = ((Integer) obj).intValue();
                    switch (i6) {
                        case 0:
                            this.b.i(iIntValue2, aVar);
                            break;
                        case 1:
                            this.b.h(iIntValue2, aVar);
                            break;
                        case 2:
                            this.b.i(iIntValue2, aVar);
                            break;
                        default:
                            this.b.h(iIntValue2, aVar);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            aVarB9.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB9 = aVarB9.b(str4);
            in.swiggy.android.utils.toolargetool.d.K(bVarB9, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(27, function2, aVarB9));
            aVarB9.g(bVarB9, str4);
            return;
        }
        if (!StringsKt.T(string)) {
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB10 = eVar.b();
            aVarB10.getClass();
            str4.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB10 = aVarB10.b(str4);
            in.swiggy.android.utils.toolargetool.d.R(bVarB10, string);
            aVarB10.g(bVarB10, str4);
        }
        if (!StringsKt.T(str6)) {
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB11 = eVar.b();
            aVarB11.getClass();
            str4.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB11 = aVarB11.b(str4);
            in.swiggy.android.utils.toolargetool.d.P(bVarB11, str6);
            aVarB11.g(bVarB11, str4);
        }
        if (str3 != null) {
            i2 = 0;
            List listSplit$default2 = StringsKt__StringsKt.split$default(str3, new String[]{" "}, false, 0, 6, null);
            if (listSplit$default2 != null && (str = (String) CollectionsKt.firstOrNull(listSplit$default2)) != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
                iIntValue = intOrNull.intValue();
            }
            z = 1;
            z = 1;
            z = 1;
            z = 1;
            z = 1;
            z = 1;
            z = 1;
            z = 1;
            if (str3 != null || iIntValue < 1) {
                pair = new Pair("", "");
            } else {
                pair = new Pair(String.valueOf(iIntValue), iIntValue > 1 ? "mins" : "min");
            }
            numD = d(aVar);
            if (numD == null) {
                numD = c(str5);
            }
            boolean zE2 = Intrinsics.e(str5, "cancelled");
            if (!Intrinsics.e(str5, "processing_return") && !Intrinsics.e(str5, "processing_replacement") && !Intrinsics.e(str5, "confirmed_return") && !Intrinsics.e(str5, "confirmed_replacement") && !Intrinsics.e(str5, "picked_up_return") && !Intrinsics.e(str5, "picked_up_replacement") && !Intrinsics.e(str5, "delivered_return") && !Intrinsics.e(str5, "delivered_replacement")) {
                z = i2;
            }
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB12 = eVar.b();
            aVarB12.getClass();
            str4.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB12 = aVarB12.b(str4);
            in.swiggy.android.utils.toolargetool.d.U(bVarB12, pair);
            aVarB12.g(bVarB12, str4);
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB13 = eVar.b();
            aVarB13.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB13 = aVarB13.b(str4);
            in.swiggy.android.utils.toolargetool.d.T(bVarB13, numD);
            aVarB13.g(bVarB13, str4);
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB14 = eVar.b();
            aVarB14.getClass();
            croutonOrderStatus.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB14 = aVarB14.b(str4);
            in.swiggy.android.utils.toolargetool.d.O(bVarB14, croutonOrderStatus, zE2, z);
            aVarB14.g(bVarB14, str4);
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB15 = eVar.b();
            aVarB15.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB15 = aVarB15.b(str4);
            in.swiggy.android.utils.toolargetool.d.N(bVarB15, linearGradientWithOrientation);
            aVarB15.g(bVarB15, str4);
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB16 = eVar.b();
            icon = Intrinsics.e(str2, "undo_12") ? Icon.UNDO_12DP : null;
            aVarB16.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB16 = aVarB16.b(str4);
            in.swiggy.android.utils.toolargetool.d.S(bVarB16, icon);
            aVarB16.g(bVarB16, str4);
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB17 = eVar.b();
            final int i6 = 2;
            Function1 function3 = new Function1(eVar) { // from class: in.swiggy.android.overlays.trackCrouton.a
                public final /* synthetic */ e b;

                {
                    this.b = eVar;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i7 = i6;
                    int iIntValue2 = ((Integer) obj).intValue();
                    switch (i7) {
                        case 0:
                            this.b.i(iIntValue2, aVar);
                            break;
                        case 1:
                            this.b.h(iIntValue2, aVar);
                            break;
                        case 2:
                            this.b.i(iIntValue2, aVar);
                            break;
                        default:
                            this.b.h(iIntValue2, aVar);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            aVarB17.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB17 = aVarB17.b(str4);
            in.swiggy.android.utils.toolargetool.d.M(bVarB17, new in.swiggy.android.feature.collection.compose.b(28, aVarB17, str4, function3));
            aVarB17.g(bVarB17, str4);
            in.swiggy.android.overlays.trackCrouton.ui.a aVarB18 = eVar.b();
            final int i7 = 3;
            Function1 function4 = new Function1(eVar) { // from class: in.swiggy.android.overlays.trackCrouton.a
                public final /* synthetic */ e b;

                {
                    this.b = eVar;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i8 = i7;
                    int iIntValue2 = ((Integer) obj).intValue();
                    switch (i8) {
                        case 0:
                            this.b.i(iIntValue2, aVar);
                            break;
                        case 1:
                            this.b.h(iIntValue2, aVar);
                            break;
                        case 2:
                            this.b.i(iIntValue2, aVar);
                            break;
                        default:
                            this.b.h(iIntValue2, aVar);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            aVarB18.getClass();
            in.swiggy.android.overlays.trackCrouton.ui.b bVarB18 = aVarB18.b(str4);
            in.swiggy.android.utils.toolargetool.d.K(bVarB18, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(27, function4, aVarB18));
            aVarB18.g(bVarB18, str4);
        }
        i2 = 0;
        iIntValue = i2;
        z = 1;
        z = 1;
        z = 1;
        z = 1;
        z = 1;
        z = 1;
        z = 1;
        z = 1;
        if (str3 != null) {
            pair = new Pair("", "");
        } else {
            pair = new Pair("", "");
        }
        numD = d(aVar);
        if (numD == null) {
            numD = c(str5);
        }
        boolean zE3 = Intrinsics.e(str5, "cancelled");
        if (!Intrinsics.e(str5, "processing_return")) {
            z = i2;
        }
        in.swiggy.android.overlays.trackCrouton.ui.a aVarB19 = eVar.b();
        aVarB19.getClass();
        str4.getClass();
        in.swiggy.android.overlays.trackCrouton.ui.b bVarB19 = aVarB19.b(str4);
        in.swiggy.android.utils.toolargetool.d.U(bVarB19, pair);
        aVarB19.g(bVarB19, str4);
        in.swiggy.android.overlays.trackCrouton.ui.a aVarB110 = eVar.b();
        aVarB110.getClass();
        in.swiggy.android.overlays.trackCrouton.ui.b bVarB110 = aVarB110.b(str4);
        in.swiggy.android.utils.toolargetool.d.T(bVarB110, numD);
        aVarB110.g(bVarB110, str4);
        in.swiggy.android.overlays.trackCrouton.ui.a aVarB111 = eVar.b();
        aVarB111.getClass();
        croutonOrderStatus.getClass();
        in.swiggy.android.overlays.trackCrouton.ui.b bVarB111 = aVarB111.b(str4);
        in.swiggy.android.utils.toolargetool.d.O(bVarB111, croutonOrderStatus, zE3, z);
        aVarB111.g(bVarB111, str4);
        in.swiggy.android.overlays.trackCrouton.ui.a aVarB112 = eVar.b();
        aVarB112.getClass();
        in.swiggy.android.overlays.trackCrouton.ui.b bVarB112 = aVarB112.b(str4);
        in.swiggy.android.utils.toolargetool.d.N(bVarB112, linearGradientWithOrientation);
        aVarB112.g(bVarB112, str4);
        in.swiggy.android.overlays.trackCrouton.ui.a aVarB113 = eVar.b();
        if (Intrinsics.e(str2, "undo_12")) {
        }
        aVarB113.getClass();
        in.swiggy.android.overlays.trackCrouton.ui.b bVarB113 = aVarB113.b(str4);
        in.swiggy.android.utils.toolargetool.d.S(bVarB113, icon);
        aVarB113.g(bVarB113, str4);
        in.swiggy.android.overlays.trackCrouton.ui.a aVarB114 = eVar.b();
        final int i8 = 2;
        Function1 function5 = new Function1(eVar) { // from class: in.swiggy.android.overlays.trackCrouton.a
            public final /* synthetic */ e b;

            {
                this.b = eVar;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i9 = i8;
                int iIntValue2 = ((Integer) obj).intValue();
                switch (i9) {
                    case 0:
                        this.b.i(iIntValue2, aVar);
                        break;
                    case 1:
                        this.b.h(iIntValue2, aVar);
                        break;
                    case 2:
                        this.b.i(iIntValue2, aVar);
                        break;
                    default:
                        this.b.h(iIntValue2, aVar);
                        break;
                }
                return Unit.f87273a;
            }
        };
        aVarB114.getClass();
        in.swiggy.android.overlays.trackCrouton.ui.b bVarB114 = aVarB114.b(str4);
        in.swiggy.android.utils.toolargetool.d.M(bVarB114, new in.swiggy.android.feature.collection.compose.b(28, aVarB114, str4, function5));
        aVarB114.g(bVarB114, str4);
        in.swiggy.android.overlays.trackCrouton.ui.a aVarB115 = eVar.b();
        final int i9 = 3;
        Function1 function6 = new Function1(eVar) { // from class: in.swiggy.android.overlays.trackCrouton.a
            public final /* synthetic */ e b;

            {
                this.b = eVar;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10 = i9;
                int iIntValue2 = ((Integer) obj).intValue();
                switch (i10) {
                    case 0:
                        this.b.i(iIntValue2, aVar);
                        break;
                    case 1:
                        this.b.h(iIntValue2, aVar);
                        break;
                    case 2:
                        this.b.i(iIntValue2, aVar);
                        break;
                    default:
                        this.b.h(iIntValue2, aVar);
                        break;
                }
                return Unit.f87273a;
            }
        };
        aVarB115.getClass();
        in.swiggy.android.overlays.trackCrouton.ui.b bVarB115 = aVarB115.b(str4);
        in.swiggy.android.utils.toolargetool.d.K(bVarB115, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(27, function6, aVarB115));
        aVarB115.g(bVarB115, str4);
    }

    public static Integer c(String str) {
        String str2;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1706590244:
                if (!lowerCase.equals("processing_return")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_resto);
            case -1577524217:
                if (!lowerCase.equals("delivery_reached")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_bike_icon);
            case -1529659642:
                if (!lowerCase.equals("delivery_pickedup")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_bike_icon);
            case -1431725382:
                if (!lowerCase.equals("picked_up")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_bike_icon);
            case -1160620615:
                if (!lowerCase.equals("delivery_assigned")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_resto);
            case -804109473:
                if (!lowerCase.equals("confirmed")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_resto);
            case -242327420:
                if (!lowerCase.equals(Order.ORDER_STATUS_DELIVERED)) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_bike_icon);
            case -160710483:
                if (!lowerCase.equals("scheduled")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_resto);
            case 96784904:
                str2 = "error";
                lowerCase.equals(str2);
                return null;
            case 115408909:
                if (!lowerCase.equals("picked_up_replacement")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_bike_icon);
            case 117496114:
                if (!lowerCase.equals("confirmed_replacement")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_resto);
            case 227408469:
                if (!lowerCase.equals("picked_up_return")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_bike_icon);
            case 422194963:
                if (!lowerCase.equals(Order.ORDER_STATUS_PROCESSING)) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_resto);
            case 452786388:
                if (!lowerCase.equals("delivery_confirmed")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_resto);
            case 476588369:
                str2 = "cancelled";
                lowerCase.equals(str2);
                return null;
            case 522806999:
                if (!lowerCase.equals("delivered_replacement")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_bike_icon);
            case 902853410:
                if (!lowerCase.equals("delivery_arrived")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_bike_icon);
            case 1018838544:
                if (!lowerCase.equals("confirmed_return")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_resto);
            case 1029635403:
                if (!lowerCase.equals("delivered_return")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_bike_icon);
            case 1465412754:
                if (!lowerCase.equals("delivery_unassigned")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_resto);
            case 1622202086:
                if (!lowerCase.equals("processing_replacement")) {
                    return null;
                }
                return Integer.valueOf(in.swiggy.android.overlays.e.ic_resto);
            default:
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Integer d(in.swiggy.android.overlays.trackCrouton.dataSource.a aVar) {
        String str = aVar.f61461e;
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1449562513:
                if (str.equals("delivery_rider")) {
                    return Integer.valueOf(in.swiggy.android.overlays.e.ic_bike_icon);
                }
                return null;
            case -311623516:
                if (str.equals("order_processing")) {
                    return Integer.valueOf(in.swiggy.android.overlays.e.ic_resto);
                }
                return null;
            case 100464713:
                if (str.equals("irctc")) {
                    return Integer.valueOf(in.swiggy.android.overlays.e.ic_train);
                }
                return null;
            case 1621438106:
                if (str.equals("order_completed")) {
                    return Integer.valueOf(in.swiggy.android.overlays.e.ic_crouton_home_filled);
                }
                return null;
            default:
                return null;
        }
    }

    public final in.swiggy.android.overlays.trackCrouton.ui.a b() {
        return (in.swiggy.android.overlays.trackCrouton.ui.a) this.f61479k.getF87262a();
    }

    public final void e(String str, boolean z) {
        j jVar = new j(z);
        q0 q0Var = this.f61477i;
        q0Var.getClass();
        q0Var.l(null, jVar);
        this.f61480l.c(str, false);
    }

    public final Object f(SuspendLambda suspendLambda) throws Throwable {
        Map map = this.o;
        if (!map.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    e("INIT_NO_ACTIVE", false);
                    break;
                }
            } while (((in.swiggy.android.overlays.trackCrouton.dataSource.a) ((Map.Entry) it.next()).getValue()).f61462f != CroutonOrderStatus.ACTIVE);
        } else {
            e("INIT_NO_ACTIVE", false);
            break;
        }
        this.n = null;
        Object objD = kotlinx.coroutines.n.D(this.f61473e, new TrackCroutonViewModel$initTrackV4$2(this, null), suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objD != coroutineSingletons) {
            objD = Unit.f87273a;
        }
        return objD == coroutineSingletons ? objD : Unit.f87273a;
    }

    public final boolean g() {
        return this.f61478j.getValue() instanceof k;
    }

    public final void h(int i2, in.swiggy.android.overlays.trackCrouton.dataSource.a aVar) {
        Function1 function1 = this.f61472d;
        if (function1 != null) {
            function1.invoke(aVar);
        }
        boolean z = this.o.size() > 1;
        in.swiggy.android.overlays.trackCrouton.analytics.a aVar2 = this.f61471c;
        aVar2.getClass();
        aVar.getClass();
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
        in.swiggy.android.feature.logout.a.S(fVar, "action-type", "action");
        in.swiggy.android.feature.logout.a.S(fVar, "biz-line", aVar.f61463g.getId());
        in.swiggy.android.feature.logout.a.S(fVar, "is_multi_order", String.valueOf(z));
        aVar2.b.d(aVar2.b.f(i2 + 1, aVar2.f61454a, "click-tracking-crouton", aVar.f61458a, fVar.b().toString()));
    }

    public final void i(int i2, in.swiggy.android.overlays.trackCrouton.dataSource.a aVar) {
        boolean z = this.o.size() > 1;
        in.swiggy.android.overlays.trackCrouton.analytics.a aVar2 = this.f61471c;
        aVar2.getClass();
        aVar.getClass();
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
        in.swiggy.android.feature.logout.a.S(fVar, "action-type", "close");
        in.swiggy.android.feature.logout.a.S(fVar, "biz-line", aVar.f61463g.getId());
        in.swiggy.android.feature.logout.a.S(fVar, "is_multi_order", String.valueOf(z));
        aVar2.b.d(aVar2.b.f(i2 + 1, aVar2.f61454a, "click-tracking-crouton", aVar.f61458a, fVar.b().toString()));
    }

    public final boolean j() {
        Map map = this.o;
        if (map.isEmpty()) {
            return false;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (((in.swiggy.android.overlays.trackCrouton.dataSource.a) ((Map.Entry) it.next()).getValue()).f61462f == CroutonOrderStatus.ACTIVE) {
                return true;
            }
        }
        return false;
    }

    public final void k(boolean z) {
        u1 u1Var = this.p;
        if (u1Var != null) {
            u1Var.e(null);
        }
        k kVar = new k(z);
        q0 q0Var = this.f61477i;
        q0Var.getClass();
        q0Var.l(null, kVar);
        this.f61480l.c("", true);
    }

    public final void l(boolean z) {
        in.swiggy.android.overlays.trackCrouton.ui.a aVarB = b();
        aVarB.f61560e.f(Boolean.valueOf(z));
        Iterator it = aVarB.f61561f.values().iterator();
        while (it.hasNext()) {
            in.swiggy.android.utils.toolargetool.d.Q((in.swiggy.android.overlays.trackCrouton.ui.b) it.next(), z);
        }
    }

    public final void m(boolean z) {
        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar = this.n;
        String id = aVar != null ? aVar.f61463g.getId() : null;
        if (Intrinsics.e(id, "FOOD")) {
            if (!this.f61481m.f61482a) {
                e("FOOD_GATE_FALSE", false);
                return;
            } else if (j()) {
                k(z);
                return;
            } else {
                e("FOOD_NO_ACTIVE", z);
                return;
            }
        }
        boolean zE = Intrinsics.e(id, "GIFTING");
        f fVar = this.f61481m;
        if (zE) {
            if (!fVar.f61483c) {
                e("GIFTING_GATE_FALSE", false);
                return;
            } else if (j()) {
                k(z);
                return;
            } else {
                e("GIFTING_NO_ACTIVE", z);
                return;
            }
        }
        if (!fVar.b) {
            e("DASH_GATE_FALSE", false);
        } else if (j()) {
            k(z);
        } else {
            e("DASH_NO_ACTIVE", z);
        }
    }

    public final void n(f fVar) {
        this.f61481m = fVar;
        in.swiggy.android.overlays.trackCrouton.logs.e eVar = this.f61480l;
        List listE0 = CollectionsKt.E0(this.o.values());
        eVar.getClass();
        listE0.getClass();
        eVar.f61500h = fVar;
        eVar.f61499g = listE0;
        this.f61480l.f61501i = this.n;
        m(false);
    }
}
