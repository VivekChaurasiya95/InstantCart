package in.swiggy.android.commonapp.search.compose.presearch;

import androidx.compose.foundation.lazy.e0;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mxn.j;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import in.swiggy.android.tejas.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryPresentation;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryTitleStyle;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryWidgetBackground;
import in.swiggy.android.widget.presearchquery.compose.d0;
import in.swiggy.android.widget.presearchquery.compose.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.o0;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f31392a;
    public final /* synthetic */ f b;

    public /* synthetic */ a(c cVar, f fVar) {
        this.f31392a = cVar;
        this.b = fVar;
    }

    public final List a(int i2) {
        l lVar;
        List listI;
        h0 h0Var;
        a aVar = this;
        f fVar = aVar.b;
        h hVar = fVar instanceof h ? (h) fVar : null;
        if (hVar == null || (lVar = (l) hVar.c()) == null || (listI = lVar.i()) == null) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (obj instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) obj2;
            if (bVar.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_GRADIENT_SEARCHES && !bVar.a().e().isEmpty()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int i3 = 0;
        for (Iterator it = arrayList2.iterator(); it.hasNext(); it = it) {
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar2 = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) next;
            c cVar = aVar.f31392a;
            in.swiggy.android.web.intentChooser.b bVar3 = cVar.f31398f;
            in.swiggy.android.widget.compose.kit.h hVar2 = new in.swiggy.android.widget.compose.kit.h(2, 3, "presearch", false, o0.b(new Pair(q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class), "VARIANT_V2")), null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33554408);
            k kVar = cVar.f31399g;
            Boolean bool = Boolean.FALSE;
            FoodPreSearchIdeasForYouGateway$createSlots$1$controller$1 foodPreSearchIdeasForYouGateway$createSlots$1$controller$1 = new FoodPreSearchIdeasForYouGateway$createSlots$1$controller$1(0, cVar, c.class, "suggestionPillExtras", "suggestionPillExtras()Ljava/util/Map;", 0);
            e0 e0Var = new e0(i2, i3, 2);
            bVar2.getClass();
            in.swiggy.android.widget.presearchquery.compose.factory.c cVarA = in.swiggy.android.widget.presearchquery.compose.factory.f.a(bVar2, hVar2, (in.swiggy.android.widget.presearchquery.compose.factory.k) bVar3.f68557c, (in.swiggy.android.analytics.interfaces.a) bVar3.b, kVar, bool, null, foodPreSearchIdeasForYouGateway$createSlots$1$controller$1, e0Var, 192);
            if (cVarA == null) {
                h0Var = null;
            } else {
                d0 d0Var = (d0) cVarA.p.getValue();
                Integer numValueOf = Integer.valueOf(j.ai_branding_icon_glow);
                String str = d0Var.f76156c;
                PreSearchQueryPresentation preSearchQueryPresentation = d0Var.f76157d;
                o oVar = d0Var.f76158e;
                String str2 = d0Var.f76159f;
                PreSearchQueryTitleStyle preSearchQueryTitleStyle = d0Var.f76160g;
                kotlinx.collections.immutable.b bVar4 = d0Var.f76161h;
                int i5 = d0Var.f76162i;
                int i6 = d0Var.f76163j;
                boolean z = d0Var.f76164k;
                boolean z2 = d0Var.f76165l;
                boolean z3 = d0Var.f76166m;
                boolean z4 = d0Var.n;
                float f2 = d0Var.o;
                float f3 = d0Var.p;
                PreSearchQueryWidgetBackground preSearchQueryWidgetBackground = d0Var.q;
                Integer num = d0Var.r;
                String str3 = d0Var.s;
                long j2 = d0Var.u;
                str.getClass();
                preSearchQueryPresentation.getClass();
                oVar.getClass();
                preSearchQueryTitleStyle.getClass();
                bVar4.getClass();
                preSearchQueryWidgetBackground.getClass();
                h0Var = new h0(i.a(new d0(str, preSearchQueryPresentation, oVar, str2, preSearchQueryTitleStyle, bVar4, i5, i6, z, z2, z3, z4, f2, f3, preSearchQueryWidgetBackground, num, str3, numValueOf, j2)), new b(cVarA, 0), new FoodPreSearchIdeasForYouGateway$createSlots$1$2(0, cVarA, in.swiggy.android.widget.presearchquery.compose.factory.c.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
            }
            if (h0Var != null) {
                arrayList3.add(h0Var);
            }
            aVar = this;
            i3 = i4;
        }
        return arrayList3;
    }
}
