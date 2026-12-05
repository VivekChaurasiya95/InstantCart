package in.swiggy.android.widget.restaurant.collection.header.compose;

import android.content.Context;
import android.os.Handler;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.r1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import coil3.network.g;
import com.google.android.exoplayer2.source.j0;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.threedsui.constants.UIConstant;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.restaurant.highlights.compose.kit.e;
import in.swiggy.android.widget.restaurant.highlights.compose.kit.f;
import in.swiggy.android.widget.rig.compose.c0;
import in.swiggy.android.widget.rig.compose.kit.RigBaseOneType;
import in.swiggy.android.widget.rig.compose.kit.b1;
import in.swiggy.android.widget.rig.compose.kit.e1;
import in.swiggy.android.widget.rig.compose.kit.i;
import in.swiggy.android.widget.rig.compose.kit.i1;
import in.swiggy.android.widget.rig.compose.kit.k0;
import in.swiggy.android.widget.rig.compose.kit.t1;
import in.swiggy.android.widget.rig.compose.kit.w1;
import in.swiggy.android.widget.rig.compose.t0;
import in.swiggy.android.widget.rig.compose.y0;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import in.swiggy.android.widget.searchsuggestion.itemnew.compose.SearchSuggestionItemNewTrailingIcon;
import in.swiggy.android.widget.searchsuggestion.itemnew.compose.d;
import in.swiggy.dls.componentkit.orderitemcard.models.l;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;
import in.swiggy.dls.im.componentkit.items.j1;
import java.util.IdentityHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77158a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f77159c;

    public /* synthetic */ a(q qVar, l lVar, int i2) {
        this.f77158a = 25;
        this.b = qVar;
        this.f77159c = lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f2;
        Object objInvoke;
        String str;
        in.swiggy.dls.componentkit.searchbar.hint.a aVar;
        int i2 = this.f77158a;
        int i3 = 0;
        Object obj3 = this.b;
        Object obj4 = this.f77159c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                c.a((in.swiggy.android.widget.restaurant.collection.header.compose.kit.b) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.nux.fragments.b.h((e) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                g.n((f) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.q.h((i) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                c0.l((in.swiggy.android.widget.rig.compose.kit.q) obj4, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 5:
                String str2 = (String) obj4;
                TextStyleV2 textStyleV2 = (TextStyleV2) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    t0.f(str2, textStyleV2, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).getClass();
                t0.s((b1) obj4, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 7:
                ((Integer) obj2).getClass();
                t0.q((k0) obj4, (Function1) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 8:
                ((Integer) obj2).getClass();
                y0.k((i1) obj4, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 9:
                ((Integer) obj2).getClass();
                y0.b((e1) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 10:
                ((Integer) obj2).getClass();
                y0.i((RigBaseOneType) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.i1.f((w1) obj4, (q) obj3, (m) obj, j.t(49));
                return Unit.f87273a;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.i1.h((t1) obj4, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.h((in.swiggy.android.widget.searchsuggestion.itemnew.compose.c) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.t((in.swiggy.android.widget.searchsuggestion.itemnew.compose.j) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.o((in.swiggy.android.widget.searchsuggestion.itemnew.compose.f) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.j((d) obj4, (q) obj3, (m) obj, j.t(7));
                return Unit.f87273a;
            case 17:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.u((SearchSuggestionItemNewTrailingIcon) obj4, (TextColor) obj3, (m) obj, j.t(7));
                return Unit.f87273a;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.q((in.swiggy.android.widget.searchsuggestion.itemnew.compose.i) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.searchsuggestion.itemnew.compose.l lVar = (in.swiggy.android.widget.searchsuggestion.itemnew.compose.l) obj4;
                String str3 = (String) obj3;
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    r1 r1Var = new r1(1.0f, true);
                    if (lVar.f78220f != null) {
                        i0Var2.j0(-1185039967);
                        i0Var2.j0(1043118094);
                        h.u(i0Var2, false, (d0) i0Var2.k(e0.f44707a), false);
                        f2 = 8.0f;
                    } else {
                        i0Var2.j0(-1184937481);
                        i0Var2.s(false);
                        f2 = 0.0f;
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.s(lVar, str3, k.d(r1Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 20:
                Function2 function2 = (Function2) obj4;
                in.swiggy.android.widget.slot.list.compose.a aVar2 = (in.swiggy.android.widget.slot.list.compose.a) obj3;
                Integer num = (Integer) obj;
                num.intValue();
                h0 h0Var = (h0) obj2;
                h0Var.getClass();
                if (function2 != null && (objInvoke = function2.invoke(num, h0Var)) != null) {
                    return objInvoke;
                }
                aVar2.getClass();
                IdentityHashMap identityHashMap = aVar2.f78328a;
                Object objValueOf = identityHashMap.get(h0Var);
                if (objValueOf == null) {
                    long j2 = aVar2.b;
                    aVar2.b = 1 + j2;
                    objValueOf = Long.valueOf(j2);
                    identityHashMap.put(h0Var, objValueOf);
                }
                return Long.valueOf(((Number) objValueOf).longValue());
            case 21:
                in.swiggy.android.widget.staggered.grid.compose.kit.h hVar = (in.swiggy.android.widget.staggered.grid.compose.kit.h) obj4;
                y yVar = (y) obj3;
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    androidx.transition.h.o(hVar, yVar, null, i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 22:
                ((Integer) obj2).getClass();
                o.i((in.swiggy.android.widget.stores.compose.kit.a) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 23:
                in.swiggy.android.widget.text.info.widget.compose.kit.b bVar = (in.swiggy.android.widget.text.info.widget.compose.kit.b) obj4;
                y yVar2 = (y) obj3;
                m mVar4 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.d(bVar, yVar2, null, i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.widgetlist.menufooter.di.a.f((in.swiggy.android.widget.unserviceable.restaurant.compose.c) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 25:
                ((Integer) obj2).getClass();
                g.m((q) obj3, (l) obj4, (m) obj, j.t(7));
                return Unit.f87273a;
            case 26:
                SearchQueryHintLayout searchQueryHintLayout = (SearchQueryHintLayout) obj4;
                in.swiggy.dls.componentkit.searchbar.hint.a aVar3 = ((in.swiggy.dls.componentkit.searchbar.hint.b) obj3).b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                if (!zBooleanValue) {
                    int i4 = SearchQueryHintLayout.f82001j;
                    if (!zBooleanValue2 || (str = aVar3.f82014f) == null || StringsKt.T(str)) {
                        searchQueryHintLayout.l(null);
                    } else {
                        searchQueryHintLayout.l(new in.swiggy.dls.componentkit.searchbar.hint.c(i3, searchQueryHintLayout, aVar3.f82014f));
                    }
                } else if (searchQueryHintLayout.f82005e) {
                    searchQueryHintLayout.f82005e = false;
                    in.swiggy.dls.componentkit.searchbar.hint.b bVar2 = searchQueryHintLayout.b;
                    long j3 = bVar2 != null ? bVar2.f82018e : UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
                    searchQueryHintLayout.f82002a.b.setText((bVar2 == null || (aVar = bVar2.b) == null) ? null : aVar.f82011c);
                    in.swiggy.dls.componentkit.searchbar.hint.g gVar = searchQueryHintLayout.f82006f;
                    if (gVar != null) {
                        in.swiggy.dls.componentkit.searchbar.hint.b bVar3 = searchQueryHintLayout.b;
                        Handler handler = bVar3 != null ? bVar3.f82020g : null;
                        searchQueryHintLayout.f82008h = handler;
                        if (handler != null) {
                            if (gVar == null) {
                                Intrinsics.l("animationRunnable");
                                throw null;
                            }
                            handler.postDelayed(gVar, j3);
                        }
                    }
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Context context = (Context) obj3;
                String str4 = (String) obj;
                String str5 = (String) obj2;
                str4.getClass();
                str5.getClass();
                kotlin.jvm.functions.c cVar = ((j1) obj4).f83854a.f83817c;
                context.getClass();
                return (j0) cVar.invoke(context, str4, str5);
            case 28:
                ((Integer) obj2).getClass();
                in.swiggy.dls.im.componentkit.items.compose.c.b((in.swiggy.dls.im.componentkit.items.compose.b) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.dls.im.componentkit.items.compose.c.a((in.swiggy.dls.im.componentkit.items.compose.a) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f77158a = i2;
        this.f77159c = obj;
        this.b = obj2;
    }

    public /* synthetic */ a(Object obj, Object obj2, int i2, int i3) {
        this.f77158a = i3;
        this.f77159c = obj;
        this.b = obj2;
    }
}
